# World Streaming & Chunk Management

## 1 Chunk Hierarchy

To support expansive multi-region maps without overwhelming memory limits, the overworld is segmented into discrete **Nodes** (e.g., cities, routes, or individual dungeon floors) compiled as standalone FlatBuffer structures. Each node contains a matrix grid of **Chunks** measuring exactly $32 \times 32$ tiles.

```Diagram
Region (e.g., "Route 101")
├── Chunk(0,0) ┌─────────────┐
├── Chunk(1,0) │ 32×32 tiles │
├── Chunk(0,1) │ Terrain data│
└── Chunk(1,1) │ Collision   │
               └─────────────┘

3×3 Chunk Window (96×96 tiles visible)
┌─────────────────────┐
│ C(0,0) C(1,0) C(2,0)│
│ C(0,1) C(1,1) C(2,1)│ ← Player at center
│ C(0,2) C(1,2) C(2,2)│
└─────────────────────┘
```

### Streaming Behavior

* **Dynamic Cache Adjustments:** The runtime tracks coordinates using a 3x3 chunk workspace matrix centered around the player's current tile location. As the player crosses chunk boundaries, the background thread pool automatically purges the furthest three chunks from memory and loads the next three upcoming sectors.
* **Portal Gateway Warping:** When the engine detects a player intersection with a warp gate tile, the loop completely drops the current 3x3 workspace. It instantly updates location indices to point to the new destination area, re-priming the map cache with the target area's entrance assets.

## 2 Chunk Data Format

See Kotlin Guidance for [Chunk Data Format](../Coding/Kotlin/Chunk-Data-Format.md)

## 3 Region Streaming Strategy

See Kotlin Guidance for [Region Streaming Strategy](../Coding/Kotlin/Region-Streaming-Strategy.md)
