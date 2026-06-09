# 📜 Coding Style Guidelines - Bare-Metal Pokémon Engine

This document defines the strict constraints for AI developer agents modifying this repository. Any generation of feature sets, expansions, or system modifications must maintain complete compliance with these requirements.

---

## 🛠️ 1. Core Tech-Stack
- **Language Layer:** Pure Kotlin 2.1+ compiled down to target Java 17+ bytecode parameters.
- **UI & Graphics:** Bare-metal Android custom `SurfaceView` loop utilizing hardware-accelerated rendering pipelines. **Jetpack Compose and standard XML View configurations are explicitly forbidden inside runtime loops.**
- **Serialization Architecture:** Google FlatBuffers binary formats for zero-copy operational execution profiles. No JSON parsing or Protocol Buffer packing is permitted inside execution paths.

---

## 🎨 2. Graphical Enforcements (Gen 3 Reality Profiles)
- **Virtual Resolution Boundary Matrix:** All internal buffer layout draws are hard-confined to an explicit baseline grid of exactly **240x160 virtual pixels**.
- **Upscaling Rendering Transformation Rules:** Modern rendering passes must blit the internal canvas buffer up to modern target viewports using `isAntiAlias = false` and `isFilterBitmap = false`. This ensures clean, pixel-perfect scaling for classic retro game layouts without adding blur or distortion.
- **Pacing Engine Loops:** The logic and drawing systems run inside a unified update cycle restricted to a static execution cadence of **exactly 30 frames per second**.

---

## 💾 3. Performance & Allocation Zeroing Rules
- **Heap Allocation Zeroing:** Zero object instantiation patterns are permitted inside the processing thread loop (`run()`, `update()`, `render()`). Reusable vector instances, `Paint` structures, and `Rect` boxes must be preallocated inside the component layer header nodes during system initialization phases.
- **Zero-Copy Serialization Lookups:** Data extraction parameters targeting map chunks, canonical stat tables, and movesets must resolve properties purely via calculated offset pointer addresses on raw FlatBuffer blocks. Do not unpack array metrics onto temporary heap object instances.
- **Spatial Partitioning Standards:** Routes, internal floor plans, cities, and cavern layers must utilize the unified sharded configuration matrices parsed using the thread-safe `MapStreamer` lifecycle managers.