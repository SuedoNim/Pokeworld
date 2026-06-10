```kotlin
// app/src/main/java/com/example/pokemonengine/profiling/FPSCounter.kt

class FPSCounter {
    private var frameCount = 0
    private var lastSecondTime = System.nanoTime()
    private var currentFPS = 0
    
    fun recordFrame() {
        frameCount++
        val currentTime = System.nanoTime()
        
        if (currentTime - lastSecondTime >= 1_000_000_000L) {
            currentFPS = frameCount
            frameCount = 0
            lastSecondTime = currentTime
        }
    }
    
    fun getFPS(): Int = currentFPS
    
    fun renderDebugOverlay(canvas: Canvas) {
        val paint = Paint().apply {
            color = Color.WHITE
            textSize = 32f
        }
        
        canvas.drawText("FPS: $currentFPS", 10f, 30f, paint)
    }
}
```
