package com.game.engine.physics

/**
 * High-performance Entity-Component System engine.
 * Eliminates garbage collection loops by packing structural components into parallel primitive arrays.
 */
object EntityManager {
    private const val MAX_ENTITIES = 512
    
    // Living Bitmask definitions
    private const val COMPONENT_NONE     = 0
    const val COMPONENT_TRANSFORM = 1 shl 0
    const val COMPONENT_SPRITE    = 1 shl 1
    const val COMPONENT_NPC       = 1 shl 2

    // Allocation Component Storage Columns
    val maskArray = IntArray(MAX_ENTITIES)
    val tileX = IntArray(MAX_ENTITIES)
    val tileY = IntArray(MAX_ENTITIES)
    val renderX = FloatArray(MAX_ENTITIES)
    val renderY = FloatArray(MAX_ENTITIES)
    val spriteSheetId = ShortArray(MAX_ENTITIES)
    val spriteFrameIndex = UByteArray(MAX_ENTITIES)
    val behaviorFlags = IntArray(MAX_ENTITIES) // Bitmask for direction or dialogue trees

    private var nextEntityId = 0

    fun createEntity(componentsMask: Int): Int {
        val id = nextEntityId++
        if (id >= MAX_ENTITIES) throw IllegalStateException("Exceeded maximum engine entity boundaries.")
        maskArray[id] = componentsMask
        return id
    }

    fun purgeAllEntities() {
        nextEntityId = 0
        maskArray.fill(COMPONENT_NONE)
    }

    /**
     * Iterates quickly over rendering properties without generating iterator allocation footprints.
     */
    inline fun forEachMatchingEntity(targetMask: Int, action: (id: Int) -> Unit) {
        for (id in 0 until nextEntityId) {
            if ((maskArray[id] and targetMask) == targetMask) {
                action(id)
            }
        }
    }
}