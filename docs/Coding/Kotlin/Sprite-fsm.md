```kotlin
const val SPRITE_STATE_IDLE = 0
const val SPRITE_STATE_WALKING_N = 1
const val SPRITE_STATE_WALKING_E = 2
const val SPRITE_STATE_WALKING_S = 3
const val SPRITE_STATE_WALKING_W = 4
const val SPRITE_STATE_RUNNING = 5
const val SPRITE_STATE_ATTACKING = 6
const val SPRITE_STATE_DAMAGED = 7

class SpriteAnimationSystem {
    // Sprite animation frame data (pre-loaded)
    // spriteId -> List<Frame>
    private val spriteFrameData = mutableMapOf<Short, List<SpriteFrame>>()
    
    data class SpriteFrame(
        val frameIndex: Short,
        val durationMs: Int
    )
    
    fun updateAnimations(elapsedMs: Int) {
        val totalEntities = EntityManager.nextEntityId
        
        for (entityId in 0 until totalEntities) {
            if (!EntityManager.entityActive[entityId]) continue
            if ((EntityManager.entityMask[entityId] and MASK_SPRITE) == 0) continue
            
            val currentState = EntityManager.spriteAnimationState[entityId]
            val atlasId = EntityManager.spriteAtlasIndex[entityId]
            
            // Get animation frames for this state
            val frames = spriteFrameData[atlasId] ?: continue
            val animFrame = frames.getOrNull(currentState) ?: continue
            
            // Update frame timing
            EntityManager.spriteFrameIndex[entityId] = animFrame.frameIndex
        }
    }
    
    // State transition example (movement)
    fun transitionToWalking(entityId: Int, direction: Byte) {
        val newState = SPRITE_STATE_WALKING_N + direction
        EntityManager.spriteAnimationState[entityId] = newState.toByte()
        EventManager.emit(SpriteStateChangedEvent(entityId, newState))
    }
}
```
