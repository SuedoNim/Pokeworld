```kotlin
// ========== ECS System Tests ==========
@Test
fun testNPCMovementFSM() {
    val npcId = EntityManager.createEntity()
    EntityManager.entityMask[npcId] = MASK_NPC or MASK_TRANSFORM
    EntityManager.aiState[npcId] = NPC_STATE_IDLE
    EntityManager.aiTimer[npcId] = 10
    
    // Update 10 times
    repeat(10) { updateNPCs(33) }
    
    // Should still be idle
    assert(EntityManager.aiState[npcId] == NPC_STATE_IDLE)
    
    // Update 10 more times
    repeat(10) { updateNPCs(33) }
    
    // Should transition to patrol
    assert(EntityManager.aiState[npcId] == NPC_STATE_PATROL)
}

@Test
fun testPlayerMovement() {
    val playerId = EntityManager.createEntity()
    EntityManager.entityMask[playerId] = MASK_PLAYER or MASK_TRANSFORM
    EntityManager.tileX[playerId] = 50
    EntityManager.tileY[playerId] = 50
    
    val inputState = InputState(up = true)
    updatePlayer(playerId, inputState)
    
    assert(EntityManager.tileY[playerId] == 49) // Moved north
}

// ========== Combat System Tests ==========
@Test
fun testDamageCalculation() {
    val attacker = createTestPokemon(dexId = 4, level = 5) // Charmander
    val defender = createTestPokemon(dexId = 1, level = 5) // Bulbasaur
    val move = getMoveData(1) // Scratch
    
    val damage = calculateDamage(attacker, defender, move)
    
    // Fire vs Grass should be 2x effective
    assert(damage > 5) // Base damage for Scratch at Lv5
}

@Test
fun testTypeEffectiveness() {
    val fireMove = Move(type = TYPE_FIRE)
    val grassDefender = Pokemon(type1 = TYPE_GRASS)
    
    val effectiveness = getTypeEffectiveness(fireMove.type, grassDefender.type1)
    
    assert(effectiveness == 2.0f) // Fire > Grass
}

// ========== World Streaming Tests ==========
@Test
fun testChunkLoading() {
    val worldLoader = WorldLoader()
    worldLoader.updateChunkStreaming(Vec2i(50, 50))
    
    // Should have loaded 9 chunks (3×3 grid)
    assert(worldLoader.getLoadedChunkCount() == 9)
}

@Test
fun testRegionTransition() {
    val region1 = loadRegion(1)
    val region2 = loadRegion(2)
    
    worldLoader.transitionRegion(region1.id, region2.id)
    
    assert(worldLoader.getCurrentRegion() == region2.id)
    assert(!worldLoader.hasLoadedRegion(region1.id))
}
```

## 3.1 Unit Tests - ECS System

```kotlin
// app/src/test/java/com/example/pokemonengine/ecs/EntityManagerTest.kt

import org.junit.Before
import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class EntityManagerTest {
    
    @Before
    fun setUp() {
        EntityManager.reset()
    }
    
    @Test
    fun testCreateEntity() {
        val entityId = EntityManager.createEntity()
        
        assertEquals(entityId, 0)
        assertTrue(EntityManager.entityActive[entityId])
    }
    
    @Test
    fun testComponentMask() {
        val entityId = EntityManager.createEntity()
        EntityManager.entityMask[entityId] = MASK_TRANSFORM or MASK_SPRITE
        
        val hasMask = (EntityManager.entityMask[entityId] and MASK_TRANSFORM) != 0
        assertTrue(hasMask)
    }
    
    @Test
    fun testEntityDeactivation() {
        val entityId = EntityManager.createEntity()
        EntityManager.deactivateEntity(entityId)
        
        val isActive = EntityManager.entityActive[entityId]
        assertTrue(!isActive)
    }
}
```

## 3.2 Combat System Tests

```kotlin
// app/src/test/java/com/example/pokemonengine/combat/DamageCalculationTest.kt

import org.junit.Test
import kotlin.test.assertEquals

class DamageCalculationTest {
    
    @Test
    fun testBaseDamageFormula() {
        val attacker = createTestPokemon(
            dexId = 4,      // Charmander
            level = 5,
            baseSpAtk = 60
        )
        val defender = createTestPokemon(
            dexId = 1,      // Bulbasaur
            level = 5,
            baseSpDef = 65
        )
        val move = Move(
            moveId = 1,
            power = 40,
            type = TYPE_FIRE
        )
        
        val damage = calculateDamage(attacker, defender, move)
        
        // Expected: ~13-15 damage
        assertTrue(damage in 12..16)
    }
    
    @Test
    fun testTypeEffectiveness() {
        val fireMove = Move(type = TYPE_FIRE)
        val grassDefender = Pokemon(type1 = TYPE_GRASS)
        
        val effectiveness = getTypeEffectiveness(fireMove.type, grassDefender.type1)
        
        assertEquals(effectiveness, 2.0f)
    }
    
    @Test
    fun testDualTypeEffectiveness() {
        val fireMove = Move(type = TYPE_FIRE)
        val grassPoisonDefender = Pokemon(type1 = TYPE_GRASS, type2 = TYPE_POISON)
        
        val eff1 = getTypeEffectiveness(fireMove.type, grassPoisonDefender.type1)
        val eff2 = getTypeEffectiveness(fireMove.type, grassPoisonDefender.type2)
        
        assertEquals(eff1 * eff2, 2.0f) // 2.0 * 1.0
    }
    
    @Test
    fun testCriticalHitDamage() {
        val baseDamage = 10
        val criticalDamage = calculateDamageWithModifiers(
            baseDamage = baseDamage,
            isCriticalHit = true,
            typeEffectiveness = 1.0f,
            stab = 1.0f
        )
        
        assertEquals(criticalDamage, baseDamage * 2)
    }
    
    @Test
    fun testSTABDamage() {
        val baseDamage = 10
        val fireCharizard = Pokemon(type1 = TYPE_FIRE)
        val fireMove = Move(type = TYPE_FIRE)
        
        val stabDamage = calculateDamageWithModifiers(
            baseDamage = baseDamage,
            isCriticalHit = false,
            typeEffectiveness = 1.0f,
            stab = 1.5f // Fire move from Fire Pokémon
        )
        
        assertEquals(stabDamage, (baseDamage * 1.5).toInt())
    }
}
```

## 3.3 World Streaming Tests

```kotlin
// app/src/test/java/com/example/pokemonengine/world/ChunkStreamingTest.kt

import org.junit.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ChunkStreamingTest {
    
    @Test
    fun testChunkLoading() {
        val worldLoader = WorldLoader()
        val playerPos = Vec2i(50, 50)
        
        worldLoader.updateChunkStreaming(playerPos)
        
        assertEquals(worldLoader.getLoadedChunkCount(), 9) // 3×3 grid
    }
    
    @Test
    fun testChunkUnloading() {
        val worldLoader = WorldLoader()
        
        // Load chunks at position (50, 50)
        worldLoader.updateChunkStreaming(Vec2i(50, 50))
        assertEquals(worldLoader.getLoadedChunkCount(), 9)
        
        // Move far away to (200, 200)
        worldLoader.updateChunkStreaming(Vec2i(200, 200))
        
        // Old chunks should be unloaded
        assertEquals(worldLoader.getLoadedChunkCount(), 9)
        assertTrue(!worldLoader.hasChunk(0, 0))
    }
    
    @Test
    fun testPreloading() {
        val worldLoader = WorldLoader()
        
        // Player moving north
        worldLoader.updateChunkStreaming(Vec2i(50, 30))
        
        // North chunks should be pre-loaded
        val northChunkLoaded = worldLoader.hasChunk(1, 0)
        assertTrue(northChunkLoaded)
    }
}
```
