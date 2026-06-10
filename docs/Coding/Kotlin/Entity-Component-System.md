```kotlin
object EntityManager {
    const val MAX_ENTITIES = 512
    
    // ===== Entity Storage (Parallel Arrays) =====
    val entityActive = BooleanArray(MAX_ENTITIES)
    val entityMask = IntArray(MAX_ENTITIES)
    
    // ===== Transform Component =====
    val posX = FloatArray(MAX_ENTITIES)
    val posY = FloatArray(MAX_ENTITIES)
    val tileX = IntArray(MAX_ENTITIES)
    val tileY = IntArray(MAX_ENTITIES)
    val directionFacing = ByteArray(MAX_ENTITIES) // 0=N, 1=E, 2=S, 3=W
    
    // ===== Sprite Component =====
    val spriteAtlasIndex = ShortArray(MAX_ENTITIES)
    val spriteFrameIndex = ShortArray(MAX_ENTITIES)
    val spriteAnimationState = ByteArray(MAX_ENTITIES) // FSM state
    
    // ===== Collision Component =====
    val collisionMask = ByteArray(MAX_ENTITIES)
    
    // ===== NPC/AI Component =====
    val aiState = ByteArray(MAX_ENTITIES) // FSM state
    val aiTimer = IntArray(MAX_ENTITIES)
    
    var nextEntityId = 0
}

// ===== Component Bitmask Flags =====
const val MASK_TRANSFORM = 1 shl 0    // Position, direction
const val MASK_SPRITE = 1 shl 1       // Visual representation
const val MASK_COLLISION = 1 shl 2    // Collision detection
const val MASK_PLAYER = 1 shl 3       // Player-controlled
const val MASK_NPC = 1 shl 4          // NPC with AI
const val MASK_ITEM = 1 shl 5         // Pickupable item
```
