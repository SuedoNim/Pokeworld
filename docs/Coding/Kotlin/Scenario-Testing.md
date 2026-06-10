```kotlin
@Test
fun testCombatRoundWithEvents() {
    val playerTeam = listOf(createTestPokemon(4, 5)) // Charmander
    val opponentTeam = listOf(createTestPokemon(1, 5)) // Bulbasaur
    
    val combatSystem = CombatSystem(playerTeam, opponentTeam)
    val events = mutableListOf<GameEvent>()
    
    // Subscribe to events
    EventManager.onEvent { events.add(it) }
    
    // Execute one round
    val playerMove = Move(1) // Scratch
    combatSystem.executePlayerMove(playerMove)
    
    // Verify events emitted
    assert(events.any { it is MoveExecutedEvent })
    assert(events.any { it is EntityHealthChangedEvent })
    
    // Opponent should take damage
    assert(opponentTeam[0].currentHP < opponentTeam[0].maxHP)
}

@Test
fun testFullGameLoop() {
    val engine = GameEngine()
    engine.init()
    
    // Run 1 second of game time
    repeat(30) { // 30 frames at 30 FPS
        engine.update(33) // 33ms per frame
    }
    
    // Verify game state is consistent
    assert(engine.player.isAlive)
    assert(engine.world.chunksLoaded > 0)
}
```

---

## 8. Build & Deployment Pipeline

### 8.1 Gradle Build Configuration

```kotlin
// build.gradle.kts
plugins {
    id("com.android.application")
    kotlin("android")
}

android {
    namespace = "com.example.pokemonengine"
    compileSdk = 34
    
    defaultConfig {
        applicationId = "com.example.pokemonengine"
        minSdk = 26
        targetSdk = 34
        versionCode = 1
        versionName = "1.0"
    }
    
    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_17
        targetCompatibility = JavaVersion.VERSION_17
    }
    
    kotlinOptions {
        jvmTarget = "17"
    }
    
    buildTypes {
        release {
            isMinifyEnabled = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
        }
    }
}

// ===== FlatBuffer Compilation =====
tasks.register("compileFlatBuffers") {
    doLast {
        val schemaDir = file("schemas")
        val outputDir = file("app/src/main/java")
        
        schemaDir.listFiles { f -> f.name.endsWith(".fbs") }?.forEach { schema ->
            val cmd = arrayOf(
                "flatc",
                "--kotlin",
                "--binary",
                "-o", outputDir.absolutePath,
                schema.absolutePath
            )
            Runtime.getRuntime().exec(cmd).waitFor()
        }
    }
}

tasks.getByName("preBuild").dependsOn("compileFlatBuffers")

dependencies {
    implementation("androidx.appcompat:appcompat:1.6.1")
    implementation("androidx.constraintlayout:constraintlayout:2.1.4")
    implementation("com.google.flatbuffers:flatbuffers-kotlin:24.0.0")
    
    testImplementation("junit:junit:4.13.2")
    testImplementation("org.mockito.kotlin:mockito-kotlin:5.0.0")
}
```

### 3.4 Integration Tests

```kotlin
// app/src/test/java/com/example/pokemonengine/integration/FullGameLoopTest.kt

import org.junit.Test
import kotlin.test.assertTrue

class FullGameLoopTest {
    
    @Test
    fun testGameEngineInitialization() {
        val engine = GameEngine()
        engine.init()
        
        assertTrue(engine.isInitialized)
        assertTrue(engine.player != null)
        assertTrue(engine.world.chunksLoaded > 0)
    }
    
    @Test
    fun testGameLoopUpdate() {
        val engine = GameEngine()
        engine.init()
        
        // Run 30 frames (1 second at 30 FPS)
        repeat(30) {
            engine.update(33) // 33ms per frame
        }
        
        assertTrue(engine.player.isAlive)
    }
    
    @Test
    fun testCombatRound() {
        val engine = GameEngine()
        engine.init()
        
        val playerTeam = listOf(
            createTestPokemon(4, 5)  // Charmander
        )
        val opponentTeam = listOf(
            createTestPokemon(1, 5)  // Bulbasaur
        )
        
        engine.combatSystem.startCombat(playerTeam, opponentTeam)
        
        // Player uses Ember
        val move = getMoveData(1)
        engine.combatSystem.executeMove(move)
        
        // Opponent should take damage
        assertTrue(opponentTeam[0].currentHP < opponentTeam[0].maxHP)
    }
}
```
