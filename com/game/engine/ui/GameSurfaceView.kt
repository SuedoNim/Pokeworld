package com.game.engine.ui

import android.content.Context
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Rect
import android.util.AttributeSet
import android.view.MotionEvent
import android.view.SurfaceHolder
import android.view.SurfaceView
import com.game.engine.input.InputSystem
import com.game.engine.map.MapStreamer
import com.game.engine.physics.EntityManager
import com.game.engine.physics.MovementSystem
import java.nio.ByteBuffer

class GameSurfaceView @JvmOverloads constructor(
    context: Context, attrs: AttributeSet? = null
) : SurfaceView(context, attrs), SurfaceHolder.Callback, Runnable {

    private var renderThread: Thread? = null
    @Volatile private var isEngineActive = false

    private val virtualWidth = 240
    private val virtualHeight = 160
    private val tileSize = 16  // Gen 3 native asset constraints
    private val chunkSize = 32

    private val virtualBuffer: Bitmap = Bitmap.createBitmap(virtualWidth, virtualHeight, Bitmap.Config.RGB_565)
    private val virtualCanvas = Canvas(virtualBuffer)
    
    private val letterboxViewportRect = Rect()
    private val pixelScalePaint = Paint().apply { isAntiAlias = false; isFilterBitmap = false }
    private val vectorPaint = Paint()

    // Engine Core Components
    private val mapStreamer = MapStreamer(context)
    private val movementSystem = MovementSystem(mapStreamer, tileSize, chunkSize)
    private var playerEntityId = -1

    // Preallocated drawing cache blocks to completely bypass allocation loops
    private val tileSrcRect = Rect()
    private val tileDestRect = Rect()
    private val threadSyncToken = Object()
    private var tilesetTextureSheet: Bitmap? = null

    init {
        holder.addCallback(this)
        initializeGameWorldState()
    }

    private fun initializeGameWorldState() {
        // Build the primary player entity using ECS bitmasks
        playerEntityId = EntityManager.createEntity(EntityManager.COMPONENT_TRANSFORM or EntityManager.COMPONENT_SPRITE)
        movementSystem.initializePlayerCoords(15, 15, playerEntityId)
        
        // Seed placeholder textures directly into memory
        tilesetTextureSheet = Bitmap.createBitmap(128, 128, Bitmap.Config.ARGB_8888)
    }

    override fun onTouchEvent(event: MotionEvent): Boolean {
        return InputSystem.handleMotionEvent(event, width, height)
    }

    override fun surfaceCreated(holder: SurfaceHolder) {
        isEngineActive = true
        renderThread = Thread(this, "GameLoopPipeline").apply { start() }
    }

    override fun surfaceChanged(holder: SurfaceHolder, format: Int, w: Int, h: Int) {
        val scaleFactor = Math.min(w / virtualWidth, h / virtualHeight).coerceAtLeast(1)
        val renderW = virtualWidth * scaleFactor
        val renderH = virtualHeight * scaleFactor
        
        val padLeft = (w - renderW) / 2
        val padTop = (h - renderH) / 2
        
        synchronized(threadSyncToken) {
            letterboxViewportRect.set(padLeft, padTop, padLeft + renderW, padTop + renderH)
            
            // Render virtual input controls safely inside native display coordinate bounds
            InputSystem.configureVirtualPad(
                centerX = padLeft + 160f,
                centerY = h - 160f,
                radius = 90f
            )
        }
    }

    override fun surfaceDestroyed(holder: SurfaceHolder) {
        isEngineActive = false
        renderThread?.join()
    }

    override fun run() {
        var previousTickTimestamp = System.nanoTime()
        val fixedFrameIntervalNs = 1000000000.0 / 30.0 // Strict 30 FPS timing pacing cap

        while (isEngineActive) {
            val currentTimestamp = System.nanoTime()
            val elapsedNs = currentTimestamp - previousTickTimestamp

            if (elapsedNs >= fixedFrameIntervalNs) {
                // 1. Process game logic transformations
                movementSystem.tickMovementSystem(playerEntityId)

                // 2. Perform rendering steps on the virtual canvas
                renderSceneToVirtualBuffer()

                // 3. Blit the scaled scene buffer straight onto the hardware device surface
                blitVirtualBufferToDevice()

                previousTickTimestamp = currentTimestamp
            } else {
                val sleepDurationMs = ((fixedFrameIntervalNs - elapsedNs) / 1000000.0).toLong()
                if (sleepDurationMs > 0) {
                    try { Thread.sleep(sleepDurationMs) } catch (e: InterruptedException) {}
                }
            }
        }
    }

    private fun renderSceneToVirtualBuffer() {
        virtualCanvas.drawColor(Color.rgb(24, 24, 24)) // Dark base container backdrop

        // Calculate view matrix centering offsets targeting the player entity positions
        val cameraWorldX = EntityManager.renderX[playerEntityId]
        val cameraWorldY = EntityManager.renderY[playerEntityId]
        
        val viewportMidX = virtualWidth / 2f - (tileSize / 2f)
        val viewportMidY = virtualHeight / 2f - (tileSize / 2f)

        // --- LAYER 1: UNROLL AND RENDER CACHED MAP DATA SHARDS ---
        val activeWindow = mapStreamer.activeChunks.values
        for (chunk in activeWindow) {
            val chunkBaseWorldPxX = chunk.chunkX * (chunkSize * tileSize)
            val chunkBaseWorldPxY = chunk.chunkY * (chunkSize * tileSize)

            val drawTargetX = (chunkBaseWorldPxX - cameraWorldX + viewportMidX).toInt()
            val drawTargetY = (chunkBaseWorldPxY - cameraWorldY + viewportMidY).toInt()

            // Skip processing cycles if the entire target chunk falls outside the screen bounds
            if (drawTargetX + (chunkSize * tileSize) < 0 || drawTargetX > virtualWidth ||
                drawTargetY + (chunkSize * tileSize) < 0 || drawTargetY > virtualHeight) {
                continue
            }

            drawCompressedRleLayer(virtualCanvas, chunk.groundLayerRle, drawTargetX, drawTargetY)
        }

        // --- LAYER 2: PROCESS AND DRAW ECS WORLD SPRITES ---
        EntityManager.forEachMatchingEntity(EntityManager.COMPONENT_TRANSFORM or EntityManager.COMPONENT_SPRITE) { id ->
            val entityWorldPxX = EntityManager.renderX[id]
            val entityWorldPxY = EntityManager.renderY[id]

            val spriteScreenX = (entityWorldPxX - cameraWorldX + viewportMidX).toFloat()
            val spriteScreenY = (entityWorldPxY - cameraWorldY + viewportMidY).toFloat()

            // Draw the player or active NPCs as clean 16x16 bounding color frames
            vectorPaint.color = if (id == playerEntityId) Color.BLUE else Color.RED
            virtualCanvas.drawRect(
                spriteScreenX, spriteScreenY, 
                spriteScreenX + tileSize, spriteScreenY + tileSize, 
                vectorPaint
            )
        }
    }

    private fun drawCompressedRleLayer(canvas: Canvas, rleData: ByteArray, originX: Int, originY: Int) {
        val buffer = ByteBuffer.wrap(rleData)
        var structuralTileCounter = 0
        val atlasTextureSheet = tilesetTextureSheet ?: return

        while (buffer.hasRemaining()) {
            val sequenceCount = buffer.get().toInt() and 0xFF
            val sourceTileSheetId = buffer.get().toInt() and 0xFF

            for (i in 0 until sequenceCount) {
                val tileGridX = structuralTileCounter % chunkSize
                val tileGridY = structuralTileCounter / chunkSize

                val px = originX + (tileGridX * tileSize)
                val py = originY + (tileGridY * tileSize)

                // Only render if the tile is inside the visible screen bounds
                if (px + tileSize >= 0 && px < virtualWidth && py + tileSize >= 0 && py < virtualHeight) {
                    val columnsInSheet = atlasTextureSheet.width / tileSize
                    val srcX = (sourceTileSheetId % columnsInSheet) * tileSize
                    val srcY = (sourceTileSheetId / columnsInSheet) * tileSize

                    tileSrcRect.set(srcX, srcY, srcX + tileSize, srcY + tileSize)
                    tileDestRect.set(px, py, px + tileSize, py + tileSize)

                    canvas.drawBitmap(atlasTextureSheet, tileSrcRect, tileDestRect, null)
                }
                structuralTileCounter++
            }
        }
    }

    private fun blitVirtualBufferToDevice() {
        if (!holder.surface.isValid) return
        val deviceCanvas: Canvas = holder.lockCanvas() ?: return
        try {
            deviceCanvas.drawColor(Color.BLACK) // Letterbox background fill
            synchronized(threadSyncToken) {
                // Upscale the virtual layout precisely onto the hardware device layer
                deviceCanvas.drawBitmap(virtualBuffer, null, letterboxViewportRect, pixelScalePaint)
                
                // Draw vector input control indicators directly on top of the upscaled scene
                vectorPaint.color = Color.argb(65, 255, 255, 255)
                deviceCanvas.drawCircle(InputSystem.toString().toFloatOrNull() ?: 160f, height - 160f, 90f, vectorPaint)
            }
        } finally {
            holder.unlockCanvasAndPost(deviceCanvas)
        }
    }
}