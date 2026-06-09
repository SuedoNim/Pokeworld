# 🛠️ System Technology Stack Specification

This document codifies the verified, low-overhead baseline platform dependencies, tooling compilation pipelines, and runtime constraints enforced for the Gen 3 Bare-Metal Pokémon Engine.

---

## 📦 1. Platform Tooling & Language Specification

| Component | Target Version | Enforcement Rule |
| :--- | :--- | :--- |
| **Language Layer** | Kotlin 2.1+ | Standard idiom constraints; strict type inference. |
| **Bytecode Target** | Java 17 | Enforced compilation target inside toolchains. |
| **Android Gradle Plugin** | 8.2+ | Modern configuration cache-compatible pipelines. |
| **Minimum SDK (Android)** | API 26 (Android 8.0) | Access to modernized high-performance native buffers. |
| **Target SDK (Android)** | API 34+ | Target verification lines for execution permissions. |

---

## ⚡ 2. Graphics, UI, & Core Native Rendering

To achieve perfect performance profiles free from garbage collection interruptions, high-level UI framework engines are completely banned inside core engine operations:
* **Jetpack Compose:** Globally banned within the loop. Frame allocations are too high for a bare-metal implementation.
* **Android XML View Framework:** Restricted to basic initialization scaffolding. Banned inside update frames.
* **Core Render Layer:** Native `android.view.SurfaceView` container hosting a dedicated low-level `Runnable` execution thread.
* **Canvas Operations:** Explicit use of hardware-accelerated `android.graphics.Canvas` blitting directly onto memory-aligned raw bitmap arrays config profiles (`Bitmap.Config.RGB_565`).

---

## 🗜️ 3. Serialization & Memory Optimization Tooling

Data storage pipelines prioritize zero-copy execution speeds and near-zero binary sizing profiles:
* **Google FlatBuffers (`flatc`)**: The mandatory compilation engine for all game assets, stat definitions, map matrices, and move pools.
* **Binary Processing Execution Layers**: The binary compiler transforms `.fbs` structural schemas down to pure layout implementations using pointer offset calculations. This approach completely replaces high-overhead formats like JSON, XML, or standard Protocol Buffers inside performance paths.

```ini
# Enforced flatc binary compilation command sequence
flatc --kotlin --binary -o app/src/main/java/com/game/engine/data/ schemas/world_map.fbs