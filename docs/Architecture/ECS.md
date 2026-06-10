# ECS & Component Architecture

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

## 1 Entity-Component System (Data-Oriented)

See Kotlin Guidance for [Entity Component Systems](../Coding/Kotlin/Entity-Component-System.md)

## 2 Event System

Every state change generates **immutable events** for auditing and replaying.

See Kotlin Guidance for [Event System](../Coding/Kotlin/Event-System.md)

## 3 Component Update Pattern

See Kotlin Guidance for [Component Update Pattern](../Coding/Kotlin/Component-Update-Pattern.md)
