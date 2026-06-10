```kotlin
sealed class GameEvent {
    abstract val timestamp: Long
}

// Movement Events
data class EntityMovedEvent(
    val entityId: Int,
    val fromX: Int, val fromY: Int,
    val toX: Int, val toY: Int,
    override val timestamp: Long = System.nanoTime()
) : GameEvent()

// Combat Events
data class CombatStartedEvent(
    val playerTeamId: Int,
    val enemyTeamId: Int,
    override val timestamp: Long = System.nanoTime()
) : GameEvent()

data class MoveExecutedEvent(
    val attackerId: Int,
    val defenderId: Int,
    val moveId: Short,
    val damageDealt: Int,
    val effectiveness: Float, // 0.5, 1.0, 2.0
    override val timestamp: Long = System.nanoTime()
) : GameEvent()

// Region Events
data class RegionEnteredEvent(
    val regionId: Int,
    val playerTeamId: Int,
    override val timestamp: Long = System.nanoTime()
) : GameEvent()

// ===== Event Queue (Lock-Free) =====
object EventManager {
    private val eventQueue = ArrayDeque<GameEvent>(capacity = 1024)
    
    fun emit(event: GameEvent) {
        eventQueue.addLast(event) // No locks
    }
    
    fun drain(): List<GameEvent> {
        val events = eventQueue.toList()
        eventQueue.clear()
        return events
    }
}
```
