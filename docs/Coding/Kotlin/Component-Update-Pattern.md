```kotlin
// ===== Iteration Pattern (No Allocations) =====
fun updateNPCs(elapsedMs: Int) {
    val totalEntities = EntityManager.nextEntityId
    
    for (entityId in 0 until totalEntities) {
        if (!EntityManager.entityActive[entityId]) continue
        
        val mask = EntityManager.entityMask[entityId]
        if ((mask and (MASK_NPC or MASK_TRANSFORM)) == 0) continue
        
        // ===== NPC AI State Machine =====
        val currentState = EntityManager.aiState[entityId]
        val timer = EntityManager.aiTimer[entityId]
        
        when (currentState) {
            NPC_STATE_IDLE -> {
                EntityManager.aiTimer[entityId]--
                if (timer <= 0) {
                    // Transition to patrol
                    EntityManager.aiState[entityId] = NPC_STATE_PATROL
                    EntityManager.aiTimer[entityId] = 120 // 4 seconds at 30 FPS
                    EventManager.emit(NPCStateChangedEvent(entityId, NPC_STATE_PATROL))
                }
            }
            NPC_STATE_PATROL -> {
                // Simple movement logic
                val newX = (EntityManager.tileX[entityId] + Random.nextInt(-1, 2)) % MAP_WIDTH
                val newY = (EntityManager.tileY[entityId] + Random.nextInt(-1, 2)) % MAP_HEIGHT
                
                if (isWalkable(newX, newY)) {
                    EntityManager.tileX[entityId] = newX
                    EntityManager.tileY[entityId] = newY
                    EventManager.emit(EntityMovedEvent(entityId, 0, 0, newX, newY))
                }
            }
        }
    }
}
```
