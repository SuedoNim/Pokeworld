```kotlin
// app/src/main/java/com/example/pokemonengine/profiling/FrameProfiler.kt

class FrameProfiler {
    data class FrameMetrics(
        val inputTimeMs: Long,
        val logicTimeMs: Long,
        val renderTimeMs: Long,
        val totalTimeMs: Long
    )
    
    private val metrics = mutableListOf<FrameMetrics>()
    
    fun profileFrame(
        inputDuration: Long,
        logicDuration: Long,
        renderDuration: Long
    ) {
        metrics.add(FrameMetrics(
            inputTimeMs = inputDuration / 1_000_000,
            logicTimeMs = logicDuration / 1_000_000,
            renderTimeMs = renderDuration / 1_000_000,
            totalTimeMs = (inputDuration + logicDuration + renderDuration) / 1_000_000
        ))
    }
    
    fun getAverageMetrics(): FrameMetrics {
        if (metrics.isEmpty()) return FrameMetrics(0, 0, 0, 0)
        
        return FrameMetrics(
            inputTimeMs = metrics.map { it.inputTimeMs }.average().toLong(),
            logicTimeMs = metrics.map { it.logicTimeMs }.average().toLong(),
            renderTimeMs = metrics.map { it.renderTimeMs }.average().toLong(),
            totalTimeMs = metrics.map { it.totalTimeMs }.average().toLong()
        )
    }
    
    fun printReport() {
        val avg = getAverageMetrics()
        println("""
            Frame Timing Report:
            - Input:  ${avg.inputTimeMs}ms
            - Logic:  ${avg.logicTimeMs}ms
            - Render: ${avg.renderTimeMs}ms
            - Total:  ${avg.totalTimeMs}ms
        """.trimIndent())
    }
}
```
