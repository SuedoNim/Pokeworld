# 📜 Low-Allocation Engineering & Coding Patterns

This guide enforces the strict programming rules, allocation limits, and algorithmic structural choices mandatory when modifying code within this repository.

---

## 🚫 1. Absolute Memory Rules (Banned Expressions inside Frames)

Any code block executing inside the recurring frame loop path (`run()`, `tick()`, `render()`, `draw()`, `forEachMatchingEntity`) must maintain a **zero-heap allocation footprint**.

### Banned Code Constructs inside Frames
1. **Dynamic String Building:** Expressions like `"Player Pos: " + x` are prohibited. String creation allocates objects instantly. Use preallocated text arrays or raw character buffers instead.
2. **Lambda Allocations:** Avoid using un-inlined functional loop wrappers like `.forEach { ... }` or `.map { ... }`. These generate temporary object records on every execution call. Use standard, raw indexed loops (`for (i in 0 until count)`) instead.
3. **Implicit Primitives Boxing:** Avoid mixing primitive data types with generic object wrapper styles (e.g., passing raw integer variables into collections requiring custom object mappings). This causes hidden allocation costs via standard boxing overheads.
4. **On-the-fly Object Configurations:** Creating drawing tools or bounding layouts like `Paint()` or `Rect()` inside execution loops is strictly forbidden. Preallocate all tools within configuration headers during initial startup cycles.

---

## 🗜️ 2. Low-Level Bitmask Operations & Token Patterns

The engine uses compact bitwise flags and structured token schemas instead of high-overhead enumerations or complex structural class trees.

```kotlin
// Absolute System Bit Flag Mappings
public const val MASK_NONE: Int      = 0
public const val MASK_TRANSFORM: Int = 1 shl 0
public const val MASK_SPRITE: Int    = 1 shl 1
public const val MASK_COLLISION: Int = 1 shl 2
public const val MASK_NPC_AGENT: Int = 1 shl 3

// Bitwise Verification Syntax Pattern Example
if ((maskArray[entityId] and MASK_SPRITE) == MASK_SPRITE) {
    // Process sprite-dependent actions safely without heap impact
}
```

## 🗜️ 3. Explicit Implementation Code Templates

🛑 Anti-Pattern Example (Rejects Validation Cycles)

``` Kotlin
// CRITICAL FAULT: Allocates multiple Iterator references, boxes integers, and creates heavy Canvas layout tools every single frame update!
fun renderEntitiesFaulty(canvas: Canvas) {
    val visibleList = mutableListOf<Entity>() 
    for (e in ecsSystemList) {
        if (e.hasComponent("Sprite")) {
            visibleList.add(e)
        }
    }
    visibleList.forEach { entity ->
        val p = Paint() // CRITICAL BUG: Allocates a new heap object inside the render loop!
        p.color = Color.RED
        canvas.drawRect(Rect(entity.x, entity.y, 16, 16), p) // CRITICAL BUG: Heavy Rect creation!
    }
}
```

Production Pattern Example (Conforms to Repository Standards)

``` Kotlin
// CORRECT PATTERN: Absolute zero-allocation looping style using preallocated components and flat indexes.
private val systemRenderFillPaint: Paint = Paint().apply { color = Color.RED }
private val systemStructuralCacheBounds: Rect = Rect()

public fun renderEntitiesValid(canvas: Canvas) {
    val totalActiveRecords = EntityManager.nextEntityId
    val targetComponentRequirementFlags = MASK_TRANSFORM or MASK_SPRITE

    for (entityId in 0 until totalActiveRecords) {
        val entityMaskComponentConfiguration = EntityManager.maskArray[entityId]
        
        // Fast bitwise flag check execution block
        if ((entityMaskComponentConfiguration and targetComponentRequirementFlags) == targetComponentRequirementFlags) {
            val drawPxX = EntityManager.renderX[entityId].toInt()
            val drawPxY = EntityManager.renderY[entityId].toInt()

            // Safe property adjustments performed directly on preallocated tools
            systemStructuralCacheBounds.set(drawPxX, drawPxY, drawPxX + 16, drawPxY + 16)
            canvas.drawRect(systemStructuralCacheBounds, systemRenderFillPaint)
        }
    }
}
```

Production Pattern Example (Conforms to Repository Standards)

``` Kotlin
// CORRECT PATTERN: Absolute zero-allocation looping style using preallocated components and flat indexes.
private val systemRenderFillPaint: Paint = Paint().apply { color = Color.RED }
private val systemStructuralCacheBounds: Rect = Rect()

public fun renderEntitiesValid(canvas: Canvas) {
    val totalActiveRecords = EntityManager.nextEntityId
    val targetComponentRequirementFlags = MASK_TRANSFORM or MASK_SPRITE

    for (entityId in 0 until totalActiveRecords) {
        val entityMaskComponentConfiguration = EntityManager.maskArray[entityId]
        
        // Fast bitwise flag check execution block
        if ((entityMaskComponentConfiguration and targetComponentRequirementFlags) == targetComponentRequirementFlags) {
            val drawPxX = EntityManager.renderX[entityId].toInt()
            val drawPxY = EntityManager.renderY[entityId].toInt()

            // Safe property adjustments performed directly on preallocated tools
            systemStructuralCacheBounds.set(drawPxX, drawPxY, drawPxX + 16, drawPxY + 16)
            canvas.drawRect(systemStructuralCacheBounds, systemRenderFillPaint)
        }
    }
}
```

## 🧮 4. Zero-Copy FlatBuffer Navigation Patterns

When parsing statistics, level geometries, or combat data tables, never extract sub-table arrays or instantiate intermediate structural wrapper records. Query properties directly from the underlying binary data array using absolute indexing addresses.

``` Kotlin
// CORRECT PATTERN: Extracting stats instantly from raw byte arrays using data pointer offsets.
public fun lookupSpeciesMaxHp(speciesBufferByteBuffer: ByteBuffer, targetSpeciesOffsetIndexId: Int): Int {
    // Read properties instantly from underlying byte pointers without heap unpack allocations
    val flatbufferTableBaseMemoryAddressOffset = speciesBufferByteBuffer.getInt(targetSpeciesOffsetIndexId)
    val targetPropertyFieldMemoryAddressOffset = 4 // Predetermined index coordinate fields compiled by schema definitions
    
    return speciesBufferByteBuffer.get(flatbufferTableBaseMemoryAddressOffset + targetPropertyFieldMemoryAddressOffset).toInt() and 0xFF
}
```

