# 🏗️ Engine Architectural Specification Matrix

This document defines the real structural pipelines of the bare-metal engine, mapping out execution loops, spatial tracking frameworks, and data streaming operations.

---

## 🔄 1. The Paced 30 FPS Engine Loop Architecture

The core runtime uses a single background thread that handles logic tracking, asset processing, and canvas rendering. This design keeps engine cycles neatly separated from the main Android UI thread.

``` Layout
[ Android Lifecycle Activity ] ---> Instantiates SurfaceView
|
v
[ Dedicated Game Thread Loop (30 FPS) ]
|
+--------------------------------------+--------------------------------------+
|                                      |                                      |
v                                      v                                      v

    Poll & Parse Inputs             2. Update Logic & ECS Engine            3. Virtual Framebuffer Render Passes
    (Read Volatile Bitmasks)           (Process RLE Passability & Moves)       (Blit 240x160 RGB_565 Viewport Canvas)
    |                                      |                                      |
    +--------------------------------------+--------------------------------------+
    |
    v
    4. Integer-Locked Upscaling Pipeline
    (Nearest-Neighbor Blit onto Screen Surface)
    |
    v
    5. Precise Thread Interval Timing Sync
    (Calculate Nano System Sleeps / Yield Balance)
```

### Frame Cadence Logic
The engine locks frame updates to a maximum speed of **30 frames per second** to preserve battery health and prevent device overheating. The engine monitors execution intervals using nanosecond timers (`System.nanoTime()`). If processing finishes early, the engine surrenders its CPU time slice using precise thread sleep limits.

$$\text{Target Interval Duration} = \frac{1,000,000,000 \text{ Nanoseconds}}{30.0 \text{ FPS}} = 33,333,333.33 \text{ ns per Frame}$$

---

## 🗺️ 2. Spatial Data Streaming & Shard Window Management

To support expansive multi-region maps without overwhelming memory limits, the overworld is segmented into discrete **Nodes** (e.g., cities, routes, or individual dungeon floors) compiled as standalone FlatBuffer structures. Each node contains a matrix grid of **Chunks** measuring exactly $32 \times 32$ tiles.

---

Active 3x3 Shard Window Matrix Workspace

``` Layout
+------------------+------------------+------------------+
|  Chunk (X-1, Y-1)  |  Chunk (X, Y-1)  |  Chunk (X+1, Y-1)  |
+------------------+------------------+------------------+
|  Chunk (X-1, Y)    |   PLAYER (X, Y)  |  Chunk (X+1, Y)    |
+------------------+------------------+------------------+
|  Chunk (X-1, Y+1)  |  Chunk (X, Y+1)  |  Chunk (X+1, Y+1)  |
+------------------+------------------+------------------+
```
### Streaming Behavior
* **Dynamic Cache Adjustments:** The runtime tracks coordinates using a 3x3 chunk workspace matrix centered around the player's current tile location. As the player crosses chunk boundaries, the background thread pool automatically purges the furthest three chunks from memory and loads the next three upcoming sectors.
* **Portal Gateway Warping:** When the engine detects a player intersection with a warp gate tile, the loop completely drops the current 3x3 workspace. It instantly updates location indices to point to the new destination area, re-priming the map cache with the target area's entrance assets.

---

## 💾 3. Zero-Allocation ECS Data Storage Framework

To prevent random memory cleanups from stalling rendering frames, all classic object-oriented entity wrappers are banned. The engine implements a low-overhead **Entity-Component System (ECS)** using primitive data arrays mapped to a shared, index-aligned row template.

``` Data
Entity Allocation Array Layout Indexes (Capacity: 512 Slots)
Index Slot ID  |  Component Bitmask  |  Tile Coord X  |  Render Position Y  |  Sprite Atlas ID
---------------+---------------------+----------------+---------------------+-------------------
[Slot 0]       |  00000011 (Player)  |  15            |  240.00f            |  1
[Slot 1]       |  00000111 (NPC)     |  18            |  288.00f            |  4
[Slot 2]       |  00000101 (Trainer) |  12            |  192.00f            |  12
...            |  ...                |  ...           |  ...                |  ...
```

* **The Entity ID:** Entities are represented as simple integers that serve as an index address pointing to properties stored across multiple component arrays.
* **Component Structures:** Components are stored as raw, unboxed primitive arrays (e.g., `IntArray`, `FloatArray`, `ShortArray`). The engine reads these data rows sequentially using fast linear memory scans, maximizing cache performance and eliminating object allocations.