# Core Engine Loop

## 1 Auto-Frameskip Canvas Loop

The engine uses a **canvas-based game loop** with **automatic frame-skipping** to maintain consistency across variable-performance devices.

See Kotlin Guidance for [Core Engine Loop](../Coding/Kotlin/Core-Engine-Loop.md)

**Frameskip Behavior:**

- Normal frames: Update logic + render
- Skipped frames: Update logic only (no render) to catch up
- Never drops below ~15 FPS effective logic updates

### Frame Cadence Logic

The engine locks frame updates to a maximum speed of **30 frames per second** to preserve battery health and prevent device overheating. The engine monitors execution intervals using nanosecond timers (`System.nanoTime()`). If processing finishes early, the engine surrenders its CPU time slice using precise thread sleep limits.

$$\text{Target Interval Duration} = \frac{1,000,000,000 \text{ Nanoseconds}}{30.0 \text{ FPS}} = 33,333,333.33 \text{ ns per Frame}$$

## 2 Thread Architecture

``` Diagram
┌─────────────────────────────────────────┐
│   Android Main Thread (UI/Lifecycle)    │
└──────────────┬──────────────────────────┘
               │ Instantiates
               ↓
┌─────────────────────────────────────────┐
│      Dedicated Game Thread (30 FPS)     │
├─────────────────────────────────────────┤
│  Input Polling (Volatile Reads)         │
│  ↓                                      │
│  ECS Update (Logic Layer)               │
│  ↓                                      │
│  Chunk Streaming (Background)           │
│  ↓                                      │
│  Canvas Render (Hardware Accelerated)   │
│  ↓                                      │
│  Frame Rate Lock (Sleep/Skip)           │
└─────────────────────────────────────────┘
```

**Thread Safety:**

- Input state: Volatile bitmask (lock-free read)
- Entity data: Single-threaded access (no locks)
- Event queue: Lock-free append only
- Chunk loading: Background thread with atomic CAS updates
