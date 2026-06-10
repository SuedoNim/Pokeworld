# Build & Deployment Pipeline

> **Development Pipeline**
> **Focus:** FlatBuffer compilation, testing infrastructure, and Android APK deployment

---

## 📋 Table of Contents

1. [Build Pipeline Setup](#1-build-pipeline-setup)
2. [Deployment & Distribution](#5-deployment--distribution)
3. [Development Workflow](#6-development-workflow)

---

## 1 Build Pipeline Setup

### 1.1 Project Structure

```Diagram
pokémon-gen3-engine/
├── app/
│   ├── build.gradle.kts
│   ├── src/
│   │   ├── main/
│   │   │   ├── AndroidManifest.xml
│   │   │   ├── assets/
│   │   │   │   ├── audio/
│   │   │   │   │   ├── route_101.ogg
│   │   │   │   │   ├── battle_gym.ogg
│   │   │   │   │   └── ...
│   │   │   │   ├── data/
│   │   │   │   │   ├── pokemon_species.bin (pre-compiled FlatBuffer)
│   │   │   │   │   ├── moves.bin
│   │   │   │   │   ├── type_effectiveness.bin
│   │   │   │   │   └── ...
│   │   │   │   └── maps/
│   │   │   │       ├── route_101_chunk_0_0.bin (compressed RLE)
│   │   │   │       ├── route_101_chunk_0_1.bin
│   │   │   │       └── ...
│   │   │   └── java/com/example/pokemonengine/
│   │   │       ├── MainActivity.kt
│   │   │       ├── engine/
│   │   │       │   ├── GameEngine.kt
│   │   │       │   ├── ecs/
│   │   │       │   │   ├── EntityManager.kt
│   │   │       │   │   ├── ECSSystem.kt
│   │   │       │   │   └── ...
│   │   │       │   ├── render/
│   │   │       │   ├── physics/
│   │   │       │   ├── world/
│   │   │       │   └── combat/
│   │   │       └── data/
│   │   │           ├── PokemonDatabase.kt
│   │   │           ├── MoveDatabase.kt
│   │   │           └── ... (FlatBuffer generated classes)
│   │   └── test/
│   │       ├── java/com/example/pokemonengine/
│   │       │   ├── ecs/
│   │       │   │   ├── EntityManagerTest.kt
│   │       │   │   ├── NPCMovementTest.kt
│   │       │   │   └── ...
│   │       │   ├── combat/
│   │       │   │   ├── DamageCalculationTest.kt
│   │       │   │   ├── TypeEffectivenessTest.kt
│   │       │   │   └── ...
│   │       │   └── integration/
│   │       │       ├── FullGameLoopTest.kt
│   │       │       └── CombatRoundTest.kt
│   │       └── resources/
│   │           └── logback-test.xml
│   └── proguard-rules.pro
├── schemas/
│   ├── pokemon_data.fbs
│   ├── moves.fbs
│   ├── type_effectiveness.fbs
│   └── ...
├── build.gradle.kts (root)
├── settings.gradle.kts
├── Justfile (orchestration tasks)
└── README.md
```

See Kotlin Guidance for [Build Configuration](../Coding/Kotlin/Build-Configuration.md)

## 2 Deployment

See Bash Guidance for [Deployment](../Coding/Bash/Deployment.md)

**Distribution:** Personal use only (Gen 3 Pokémon is protected IP by Nintendo/Game Freak)

## 3 Sign APK

See Bash Guidance for [Sign APK](../Coding/Bash/Sign-apk.md)

## 4 Deploy to Device

See Bash Guidance for [Deploy to Device](../Coding/Bash/Deploy-to-device.md)

## 5 Legal & Distribution

**⚠️ Important Legal Notice:**

This is a **fan-made clone** of Pokémon Generation III (Ruby/Sapphire/Emerald). 

- **Pokémon** is a protected trademark of Nintendo and Game Freak
- **This project is for personal, non-commercial use only**
- Distributing this APK publicly would violate intellectual property law
- The code is yours to learn from, but the Pokémon assets and gameplay are protected

**Safe Distribution Methods:**

1. ✅ Personal device only (ADB install)
2. ✅ Private GitHub repository (source code, not compiled APK)
3. ❌ Google Play Store (violates IP)
4. ❌ APK Mirror or similar (violates IP)
5. ❌ Commercial distribution (violates IP)

---
