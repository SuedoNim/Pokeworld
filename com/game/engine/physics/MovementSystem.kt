package com.game.engine.physics

import com.game.engine.input.InputSystem
import com.game.engine.map.ChunkKey
import com.game.engine.map.MapStreamer
import java.nio.ByteBuffer

class MovementSystem(
    private val mapStreamer: MapStreamer,
    private val tileSize: Int,
    private val chunkSize: Int
) {
    private val stepDelta = 0.0625f // Enforces exact 16-frame movement steps at 30 FPS
    
    // Tracks state variables using primitives to keep the heap completely clean
    var isPlayerMoving = false
        private set
    private var moveProgress = 0.0f
    
    private var srcTileX = 0
    private var srcTileY = 0
    private var targetTileX = 0
    private var targetTileY = 0
    
    var currentFacingDir = InputSystem.BIT_DOWN
        private set

    fun initializePlayerCoords(startX: Int, startY: Int, playerEntityId: Int) {
        srcTileX = startX
        srcTileY = startY
        targetTileX = startX
        targetTileY = startY
        
        EntityManager.tileX[playerEntityId] = startX
        EntityManager.tileY[playerEntityId] = startY
        EntityManager.renderX[playerEntityId] = (startX * tileSize).toFloat()
        EntityManager.renderY[playerEntityId] = (startY * tileSize).toFloat()
    }

    fun tickMovementSystem(playerEntityId: Int) {
        if (isPlayerMoving) {
            moveProgress += stepDelta
            if (moveProgress >= 1.0f) {
                // Lock the player entity cleanly into the target destination tile bounds
                srcTileX = targetTileX
                srcTileY = targetTileY
                moveProgress = 0.0f
                isPlayerMoving = false
                
                EntityManager.tileX[playerEntityId] = srcTileX
                EntityManager.tileY[playerEntityId] = srcTileY
                EntityManager.renderX[playerEntityId] = (srcTileX * tileSize).toFloat()
                EntityManager.renderY[playerEntityId] = (srcTileY * tileSize).toFloat()
                
                // Fire background asset pre-fetching updates
                mapStreamer.updatePlayerMatrixPosition(srcTileX, srcTileY) { /* Handle portal warps */ }
            } else {
                // Apply a linear interpolation calculation across frame steps
                val startPxX = (srcTileX * tileSize).toFloat()
                val startPxY = (srcTileY * tileSize).toFloat()
                val targetPxX = (targetTileX * tileSize).toFloat()
                val targetPxY = (targetTileY * tileSize).toFloat()

                EntityManager.renderX[playerEntityId] = startPxX + (targetPxX - startPxX) * moveProgress
                EntityManager.renderY[playerEntityId] = startPxY + (targetPxY - startPxY) * moveProgress
            }
        } else {
            // Check volatile atomic bitmask structures for any new player inputs
            val input = InputSystem.activeInputMask
            if (input != InputSystem.BIT_NONE) {
                var nextX = srcTileX
                var nextY = srcTileY

                when (input) {
                    InputSystem.BIT_UP    -> { nextY--; currentFacingDir = InputSystem.BIT_UP }
                    InputSystem.BIT_DOWN  -> { nextY++; currentFacingDir = InputSystem.BIT_DOWN }
                    InputSystem.BIT_LEFT  -> { nextX--; currentFacingDir = InputSystem.BIT_LEFT }
                    InputSystem.BIT_RIGHT -> { nextX++; currentFacingDir = InputSystem.BIT_RIGHT }
                }

                // Verify tile passability metrics against the map's compressed byte layouts
                if (!evaluateBinaryRlePassability(nextX, nextY)) {
                    targetTileX = nextX
                    targetTileY = nextY
                    isPlayerMoving = true
                    moveProgress = 0.0f
                }
            }
        }
    }

    private fun evaluateBinaryRlePassability(globalX: Int, globalY: Int): Boolean {
        val cx = if (globalX >= 0) globalX / chunkSize else (globalX - chunkSize + 1) / chunkSize
        val cy = if (globalY >= 0) globalY / chunkSize else (globalY - chunkSize + 1) / chunkSize

        val targetChunk = mapStreamer.activeChunks[ChunkKey(cx, cy)] ?: return true // Block movement if the chunk data is still streaming

        val localX = ((globalX % chunkSize) + chunkSize) % chunkSize
        val localY = ((globalY % chunkSize) + chunkSize) % chunkSize
        val targetLocalFlatIndex = localY * chunkSize + localX

        val collisionBuffer = ByteBuffer.wrap(targetChunk.collisionMaskRle)
        var parsedIndexCount = 0

        while (collisionBuffer.hasRemaining()) {
            val runLength = collisionBuffer.get().toInt() and 0xFF
            val collisionFlagValue = collisionBuffer.get().toInt() and 0xFF // 0 = Walkable, 1 = Solid Wall

            if (targetLocalFlatIndex >= parsedIndexCount && targetLocalFlatIndex < parsedIndexCount + runLength) {
                return collisionFlagValue == 1
            }
            parsedIndexCount += runLength
        }
        return true
    }
}