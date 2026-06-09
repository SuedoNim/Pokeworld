├── 📁 .vscode/
│   └── launch.json                # VS Code deployment task configurations
├── Justfile                       # Just orchestration task profiles
├── 📁 schemas/
│   ├── pokemon_data.fbs           # FlatBuffers combat database layout definitions
│   └── world_map.fbs              # FlatBuffers multi-region sharding map tables
├── 📁 app/
│   ├── build.gradle.kts           # Base Gradle configurations (locks Java 17 toolchain)
│   └── 📁 src/main/
│       ├── AndroidManifest.xml     # Application manifest config declarations
│       ├── 📁 assets/
│       │   ├── 📁 audio/          # Low-bitrate .ogg audio resource packs
│       │   └── 📁 maps/           # Precompiled binary RLE chunk blobs (.bin)
│       └── 📁 java/com/game/engine/
│           ├── MainActivity.kt    # Fullscreen initialization window manager
│           ├── 📁 combat/         # Turn calculators & deterministic formulas
│           ├── 📁 data/           # FlatBuffer offset decoding entry points
│           ├── 📁 input/          # Volatile input pipeline managers
│           ├── 📁 map/            # 3x3 multi-region chunk loading frameworks
│           ├── 📁 physics/        # Pure ECS array definitions & RLE checking
│           └── 📁 ui/             # 30 FPS Canvas upscaling surface frameworks
└── coding-style.md                # AI alignment configuration rule document