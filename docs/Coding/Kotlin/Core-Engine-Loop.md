```kotlin
private val targetFrameTimeNanos = 33_333_333L // ~30 FPS target, but adaptive

fun gameLoop() {
    while (isRunning) {
        val frameStartNanos = System.nanoTime()
        
        // ============ PHASE 1: Input Polling ============
        val inputState = inputManager.pollInputs() // Volatile read
        
        // ============ PHASE 2: Logic Update ============
        val elapsedMs = (frameStartNanos - lastFrameTimeNanos) / 1_000_000
        ecsEngine.update(elapsedMs, inputState)
        worldLoader.updateChunkStreaming(playerPosition)
        
        // ============ PHASE 3: Render ============
        renderCanvas(virtualFramebuffer)
        
        // ============ PHASE 4: Frame Rate Management ============
        val frameElapsedNanos = System.nanoTime() - frameStartNanos
        
        if (frameElapsedNanos < targetFrameTimeNanos) {
            // Frame finished early: sleep precisely
            val sleepNanos = targetFrameTimeNanos - frameElapsedNanos
            Thread.sleep(sleepNanos / 1_000_000, (sleepNanos % 1_000_000).toInt())
        } else if (frameElapsedNanos > targetFrameTimeNanos * 2) {
            // Frame took too long: skip next frame
            autoFrameSkip = true
        }
        
        lastFrameTimeNanos = frameStartNanos
    }
}
```