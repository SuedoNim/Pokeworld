# Pokémon Gen 3 Engine - Architecture Specification

> **Final Technical Specification**
> **Focus:** Performance-first bare-metal Kotlin engine with zero-allocation frame loops, event-driven ECS, and streamed chunk-based world loading

---

## 📋 Table of Contents

1. [Core Engine Loop](./Engine.md)
2. [ECS & Component Architecture](./ECS.md)
3. [FlatBuffer Data Strategy](./Flatbuffer.md)
4. [World Streaming & Chunk Management](./World.md)
5. [Animation & State Machine Design](./Animation-And-FSM.md)
6. [Audio Strategy](./Audio.md)
7. [Testing Strategy](./Testing.md)
8. [Build & Deployment Pipeline](./Build-and-Deployment.md)
9. [Performance Profiling](./Performance-Profiling.md)
10. [Development Workflow](./Development-Workflow.md)

---

## Principles

| Principle | Implementation |
|-----------|-----------------|
| **Zero Allocation** | Primitive arrays, no objects in loops |
| **Event-Driven** | All state changes emit events |
| **State Machines** | Sprites, NPCs, combat all use FSM |
| **Streamed World** | 3×3 chunk window with pre-loading |
| **Auto-Frameskip** | Adaptive FPS, never < 15 logic FPS |
| **FlatBuffer Data** | Pre-compiled, read-only, zero-copy |
| **Single-Threaded Logic** | One game thread, no locks |
| **Tested Systems** | Per-system + integration tests |
