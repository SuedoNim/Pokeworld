# Pokémon Game Layout (Bitmap Format)

> **Visual Representation of Game Screens and UI Elements**
> **Focus:** Pixel-based layouts for title screens, overworld, battles, menus, and other key interfaces.

---

## 📁 Table of Contents

1. [Title Screen Layouts](#1-title-screen-layouts)
2. [Overworld Layouts](#2-overworld-layouts)
3. [Battle Screen Layouts](#3-battle-screen-layouts)
4. [Menu Layouts](#4-menu-layouts)
5. [Pokémon Center Layouts](#5-pokémon-center-layouts)
6. [Shop Layouts](#6-shop-layouts)
7. [Pokédex Layouts](#7-pokédex-layouts)
8. [Save Screen Layouts](#8-save-screen-layouts)

---

---

## 1. Title Screen Layouts

### Generation I (Kanto) - Pokémon Red/Blue/Green/Yellow
```plaintext
+-------------------------------------+
|                                     |
|  +-----------------------------+   |
|  |                             |   |
|  |      POKéMON RED VERSION      |   |
|  |                             |   |
|  |                             |   |
|  |   +---------------------+   |   |
|  |   |                     |   |   |
|  |   |   [PIKACHU SPRITES]   |   |   |
|  |   |                     |   |   |
|  |   +---------------------+   |   |
|  |                             |   |
|  |          [NEW GAME]           |   |
|  |          [CONTINUE]           |   |
|  |          [OPTIONS]            |   |
|  |                             |   |
|  +-----------------------------+   |
|                                     |
|    ©1996-2026 Nintendo, Game Freak   |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Background:** Black (`#000000`)
- **Text:** White (`#FFFFFF`)
- **Pikachu Sprites:** Yellow (`#FFD700`) and Red (`#FF0000`)
- **Border:** Gray (`#808080`)

---

### Generation II (Johto) - Pokémon Gold/Silver/Crystal
```plaintext
+-------------------------------------+
|                                     |
|  +-----------------------------+   |
|  |                             |   |
|  |     POKéMON GOLD VERSION      |   |
|  |                             |   |
|  |   +---------------------+   |   |
|  |   |                     |   |   |
|  |   |   [HO-OH SPRITES]    |   |   |
|  |   |                     |   |   |
|  |   +---------------------+   |   |
|  |                             |   |
|  |          [NEW GAME]           |   |
|  |          [CONTINUE]           |   |
|  |          [OPTIONS]            |   |
|  |          [MYSTERY GIFT]       |   |
|  +-----------------------------+   |
|                                     |
|    ©1999-2026 Nintendo, Game Freak   |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Background:** Black (`#000000`)
- **Text:** Gold (`#FFD700`)
- **Ho-Oh Sprites:** Multi-colored (Rainbow gradient)
- **Border:** Dark Gray (`#404040`)

---

### Generation III (Hoenn) - Pokémon Ruby/Sapphire/Emerald
```plaintext
+-------------------------------------+
|                                     |
|  +-----------------------------+   |
|  |                             |   |
|  |     POKéMON RUBY VERSION      |   |
|  |                             |   |
|  |   +---------------------+   |   |
|  |   |                     |   |   |
|  |   |   [GROUDON SPRITES]  |   |   |
|  |   |                     |   |   |
|  |   +---------------------+   |   |
|  |                             |   |
|  |          [NEW GAME]           |   |
|  |          [CONTINUE]           |   |
|  |          [OPTIONS]            |   |
|  |          [MYSTERY GIFT]       |   |
|  +-----------------------------+   |
|                                     |
|    ©2002-2026 Nintendo, Game Freak   |
+-------------------------------------+
```

**Bitmap Representation (240x160 pixels, 32,768 colors):**
- **Background:** Dark Blue (`#000080`)
- **Text:** Red (`#FF0000`)
- **Groudon Sprites:** Red and Black (`#FF0000`, `#000000`)
- **Border:** Silver (`#C0C0C0`)

---

### Generation IV (Sinnoh) - Pokémon Diamond/Pearl/Platinum
```plaintext
+-------------------------------------+
|                                     |
|  +-----------------------------+   |
|  |                             |   |
|  |    POKéMON DIAMOND VERSION     |   |
|  |                             |   |
|  |   +---------------------+   |   |
|  |   |                     |   |   |
|  |   |   [DIALGA SPRITES]   |   |   |
|  |   |                     |   |   |
|  |   +---------------------+   |   |
|  |                             |   |
|  |          [NEW GAME]           |   |
|  |          [CONTINUE]           |   |
|  |          [OPTIONS]            |   |
|  |          [MYSTERY GIFT]       |   |
|  +-----------------------------+   |
|                                     |
|    ©2006-2026 Nintendo, Game Freak   |
+-------------------------------------+
```

**Bitmap Representation (256x192 pixels, 262,144 colors):**
- **Background:** Black (`#000000`)
- **Text:** Blue (`#0000FF`)
- **Dialga Sprites:** Steel Blue and Silver (`#4682B4`, `#C0C0C0`)
- **Border:** Gold (`#FFD700`)

---

### Generation V (Unova) - Pokémon Black/White
```plaintext
+-------------------------------------+
|                                     |
|  +-----------------------------+   |
|  |                             |   |
|  |     POKéMON BLACK VERSION      |   |
|  |                             |   |
|  |   +---------------------+   |   |
|  |   |                     |   |   |
|  |   |   [ZEKROM SPRITES]   |   |   |
|  |   |                     |   |   |
|  |   +---------------------+   |   |
|  |                             |   |
|  |          [NEW GAME]           |   |
|  |          [CONTINUE]           |   |
|  |          [OPTIONS]            |   |
|  |          [MYSTERY GIFT]       |   |
|  +-----------------------------+   |
|                                     |
|    ©2010-2026 Nintendo, Game Freak   |
+-------------------------------------+
```

**Bitmap Representation (256x192 pixels, 262,144 colors):**
- **Background:** Black (`#000000`)
- **Text:** White (`#FFFFFF`)
- **Zekrom Sprites:** Black and Electric Blue (`#000000`, `#00BFFF`)
- **Border:** Dark Gray (`#404040`)

---

---

## 2. Overworld Layouts

### Generation I (Kanto) - Pallet Town
```plaintext
+-------------------------------------+
|  +-----------------------------+   |
|  |   [PLAYER SPRITES]           |   |
|  |                             |   |
|  +-----------------------------+   |
|                                     |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|  [GRASS TILE] [PLAYER]  [GRASS TILE]  |
|  [GRASS TILE] [OAK]     [GRASS TILE]  |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|                                     |
|  Name: RED                        |
|  Money: ¥100                       |
|  Pokémon: BULBASAUR Lv.5            |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Grass Tile:** Green (`#008000`)
- **Player Sprite:** Red (`#FF0000`)
- **Professor Oak Sprite:** Brown (`#8B4513`)
- **House:** Brown (`#8B4513`) with Red Roof (`#FF0000`)
- **HUD Background:** White (`#FFFFFF`)
- **HUD Text:** Black (`#000000`)

---

### Generation II (Johto) - New Bark Town
```plaintext
+-------------------------------------+
|  +-----------------------------+   |
|  |   [PLAYER SPRITES]           |   |
|  |                             |   |
|  +-----------------------------+   |
|                                     |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|  [GRASS TILE] [PLAYER]  [GRASS TILE]  |
|  [GRASS TILE] [ELM]     [GRASS TILE]  |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|                                     |
|  Name: ETHAN                       |
|  Money: ¥300                       |
|  Pokémon: CYPLAQUIL Lv.5            |
|  Time: DAY                         |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Grass Tile:** Light Green (`#90EE90`)
- **Player Sprite:** Red (`#FF0000`)
- **Professor Elm Sprite:** Brown (`#8B4513`)
- **House:** Brown (`#8B4513`) with Blue Roof (`#0000FF`)
- **HUD Background:** White (`#FFFFFF`)
- **HUD Text:** Black (`#000000`)

---

### Generation III (Hoenn) - Littleroot Town
```plaintext
+-------------------------------------+
|  +-----------------------------+   |
|  |   [PLAYER SPRITES]           |   |
|  |                             |   |
|  +-----------------------------+   |
|                                     |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|  [GRASS TILE] [PLAYER]  [GRASS TILE]  |
|  [GRASS TILE] [BIRCH]   [GRASS TILE]  |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|                                     |
|  Name: BRENDAN                     |
|  Money: ¥1000                      |
|  Pokémon: TREECKO Lv.5              |
+-------------------------------------+
```

**Bitmap Representation (240x160 pixels, 32,768 colors):**
- **Grass Tile:** Bright Green (`#00FF00`)
- **Player Sprite:** Red (`#FF0000`)
- **Professor Birch Sprite:** Brown (`#8B4513`)
- **House:** Brown (`#8B4513`) with Green Roof (`#008000`)
- **HUD Background:** Light Blue (`#ADD8E6`)
- **HUD Text:** Black (`#000000`)

---

### Generation IV (Sinnoh) - Twinleaf Town
```plaintext
+-------------------------------------+
|  +-----------------------------+   |
|  |   [PLAYER SPRITES]           |   |
|  |   [RIVAL SPRITES]            |   |
|  |                             |   |
|  +-----------------------------+   |
|                                     |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|  [GRASS TILE] [PLAYER]  [GRASS TILE]  |
|  [GRASS TILE] [RIVAL]   [GRASS TILE]  |
|  [GRASS TILE] [GRASS TILE] [HOUSE]   |
|                                     |
|  Name: LUCAS                       |
|  Money: ¥500                       |
|  Pokémon: TURTWIG Lv.5              |
|  Pokétch: DOWSING MACHINE          |
+-------------------------------------+
```

**Bitmap Representation (256x192 pixels, 262,144 colors):**
- **Grass Tile:** Light Green (`#90EE90`)
- **Player Sprite:** Red (`#FF0000`)
- **Rival Sprite:** Blue (`#0000FF`)
- **House:** Brown (`#8B4513`) with Orange Roof (`#FFA500`)
- **HUD Background:** White (`#FFFFFF`)
- **HUD Text:** Black (`#000000`)

---

---

## 3. Battle Screen Layouts

### Generation I (Kanto) - Wild Battle
```plaintext
+-------------------------------------+
|  [WILD PIKACHU] Lv.5                |
|  HP: [======      ] 45/45           |
|                                     |
|  [BULBASAUR] Lv.5                   |
|  HP: [==========  ] 50/50           |
|                                     |
|  What will BULBASAUR do?             |
|  1. TACKLE    PP 35/35               |
|  2. GROWL     PP 40/40               |
|  3. (None)                          |
|  4. (None)                          |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Background:** Black (`#000000`)
- **Wild Pokémon Sprite:** Yellow (`#FFD700`)
- **Player Pokémon Sprite:** Green (`#008000`)
- **HP Bars:** Green (`#00FF00`) for full HP, Yellow (`#FFFF00`) for medium HP, Red (`#FF0000`) for low HP
- **Text:** White (`#FFFFFF`)
- **Menu Background:** Dark Gray (`#808080`)

---

### Generation II (Johto) - Trainer Battle
```plaintext
+-------------------------------------+
|  [TRAINER NAME] sent out PIKACHU!   |
|  [PIKACHU] Lv.10                     |
|  HP: [==========  ] 50/50           |
|                                     |
|  [CYNDAQUIL] Lv.10                   |
|  HP: [==========  ] 50/50           |
|                                     |
|  What will CYNDAQUIL do?             |
|  1. TACKLE    PP 35/35               |
|  2. LEER      PP 30/30               |
|  3. (None)                          |
|  4. (None)                          |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Background:** Black (`#000000`)
- **Trainer Pokémon Sprite:** Yellow (`#FFD700`)
- **Player Pokémon Sprite:** Orange (`#FFA500`)
- **HP Bars:** Green (`#00FF00`), Yellow (`#FFFF00`), Red (`#FF0000`)
- **Text:** White (`#FFFFFF`)
- **Menu Background:** Dark Blue (`#000080`)

---

### Generation III (Hoenn) - Double Battle
```plaintext
+-------------------------------------+
|  [WILD ZIGZAGOON] Lv.5               |
|  HP: [======      ] 30/30           |
|  [WILD POOCHYENA] Lv.5               |
|  HP: [======      ] 30/30           |
|                                     |
|  [TREECKO] Lv.5    [TORCHIC] Lv.5    |
|  HP: [==========  ] 40/40           |
|  HP: [==========  ] 40/40           |
|                                     |
|  What will TREECKO do?               |
|  1. POUND     PP 35/35               |
|  2. LEER      PP 30/30               |
|  3. (None)                          |
|  4. (None)                          |
+-------------------------------------+
```

**Bitmap Representation (240x160 pixels, 32,768 colors):**
- **Background:** Dark Blue (`#000080`)
- **Wild Pokémon Sprites:** Brown (`#8B4513`), Gray (`#808080`)
- **Player Pokémon Sprites:** Green (`#008000`), Orange (`#FFA500`)
- **HP Bars:** Green (`#00FF00`), Yellow (`#FFFF00`), Red (`#FF0000`)
- **Text:** White (`#FFFFFF`)
- **Menu Background:** Light Blue (`#ADD8E6`)

---

---

## 4. Menu Layouts

### Generation I (Kanto) - Main Menu
```plaintext
+-------------------------------------+
| POKéMON                              |
| BAG                                  |
| POKéDEX                              |
| PLAYER                               |
| SAVE                                 |
| OPTION                               |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Background:** White (`#FFFFFF`)
- **Text:** Black (`#000000`)
- **Selected Option:** Red (`#FF0000`) background

---

### Generation II (Johto) - Main Menu
```plaintext
+-------------------------------------+
| POKéMON                              |
| ITEM                                 |
| POKéDEX                              |
| POKéGEAR                             |
| PLAYER                               |
| SAVE                                 |
| OPTION                               |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Background:** Light Blue (`#ADD8E6`)
- **Text:** Black (`#000000`)
- **Selected Option:** Yellow (`#FFD700`) background

---

### Generation III (Hoenn) - Main Menu
```plaintext
+-------------------------------------+
| POKéMON                              |
| ITEM                                 |
| POKéDEX                              |
| POKéNAV                              |
| PLAYER                               |
| SAVE                                 |
| OPTION                               |
+-------------------------------------+
```

**Bitmap Representation (240x160 pixels, 32,768 colors):**
- **Background:** Dark Blue (`#000080`)
- **Text:** White (`#FFFFFF`)
- **Selected Option:** Orange (`#FFA500`) background

---

---

## 5. Pokémon Center Layouts

### Generation I (Kanto) - Pokémon Center
```plaintext
+-------------------------------------+
|  [NURSE JOY]                        |
|  "Welcome to the Pokémon Center!"   |
|                                     |
|  [HEALING MACHINE]                  |
|  [PC] [MART]                        |
|                                     |
|  +-----------------------------+   |
|  |   [PLAYER SPRITES]           |   |
|  +-----------------------------+   |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Background:** White (`#FFFFFF`)
- **Nurse Joy Sprite:** Pink (`#FFC0CB`)
- **Healing Machine:** Red (`#FF0000`) and White (`#FFFFFF`)
- **PC:** Blue (`#0000FF`)
- **Mart:** Green (`#008000`)
- **Player Sprite:** Red (`#FF0000`)

---

### Generation II (Johto) - Pokémon Center
```plaintext
+-------------------------------------+
|  [NURSE JOY]                        |
|  "Welcome to the Pokémon Center!"   |
|                                     |
|  [HEALING MACHINE]                  |
|  [PC] [MART] [DAY CARE]             |
|                                     |
|  +-----------------------------+   |
|  |   [PLAYER SPRITES]           |   |
|  +-----------------------------+   |
|  Time: DAY                         |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Background:** Light Blue (`#ADD8E6`)
- **Nurse Joy Sprite:** Pink (`#FFC0CB`)
- **Healing Machine:** Red (`#FF0000`) and White (`#FFFFFF`)
- **PC:** Blue (`#0000FF`)
- **Mart:** Green (`#008000`)
- **Day Care:** Yellow (`#FFD700`)
- **Player Sprite:** Red (`#FF0000`)
- **Time Display:** Black (`#000000`) text on White (`#FFFFFF`) background

---

---

## 6. Shop Layouts

### Generation I (Kanto) - Poké Ball Shop
```plaintext
+-------------------------------------+
|  [SHOPKEEPER]                       |
|  "Hello! What can I do for you?"    |
|                                     |
|  POKé BALL    ¥200                  |
|  GREAT BALL   ¥600                  |
|  ULTRA BALL   ¥1200                 |
|  MASTER BALL  ¥0 (Special)          |
|                                     |
|  Your Money: ¥1500                  |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Background:** White (`#FFFFFF`)
- **Shopkeeper Sprite:** Brown (`#8B4513`)
- **Text:** Black (`#000000`)
- **Item List:** Black (`#000000`) text on White (`#FFFFFF`) background
- **Money Display:** Black (`#000000`) text on White (`#FFFFFF`) background

---

### Generation II (Johto) - Item Shop
```plaintext
+-------------------------------------+
|  [SHOPKEEPER]                       |
|  "Hello! What can I do for you?"    |
|                                     |
|  POTION       ¥300                  |
|  SUPER POTION ¥700                  |
|  HYPER POTION ¥1200                 |
|  FULL RESTORE ¥3000                 |
|                                     |
|  Your Money: ¥2000                  |
|  Time: DAY                          |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Background:** Light Blue (`#ADD8E6`)
- **Shopkeeper Sprite:** Brown (`#8B4513`)
- **Text:** Black (`#000000`)
- **Item List:** Black (`#000000`) text on White (`#FFFFFF`) background
- **Money Display:** Black (`#000000`) text on White (`#FFFFFF`) background
- **Time Display:** Black (`#000000`) text on White (`#FFFFFF`) background

---

---

## 7. Pokédex Layouts

### Generation I (Kanto) - Bulbasaur Entry
```plaintext
+-------------------------------------+
|  BULBASAUR #001                     |
|  [FRONT SPRITES] [BACK SPRITES]      |
|                                     |
|  Type: GRASS/POISON                 |
|  HP: 45  ATK: 49  DEF: 49            |
|  SPD: 45  SPC: 65                   |
|                                     |
|  A strange seed was planted on its   |
|  back at birth. The seed slowly      |
|  grows larger as it grows.           |
|                                     |
|  Moves: TACKLE, GROWL, LEECH SEED    |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Background:** White (`#FFFFFF`)
- **Bulbasaur Sprites:** Green (`#008000`) and Blue (`#0000FF`)
- **Text:** Black (`#000000`)
- **Stats:** Black (`#000000`) text on White (`#FFFFFF`) background
- **Description:** Black (`#000000`) text on White (`#FFFFFF`) background

---

### Generation II (Johto) - Cyndaquil Entry
```plaintext
+-------------------------------------+
|  CYPLAQUIL #155                     |
|  [FRONT SPRITES] [BACK SPRITES]      |
|                                     |
|  Type: FIRE                         |
|  HP: 39  ATK: 52  DEF: 43            |
|  SPD: 65  SP.ATK: 60  SP.DEF: 50    |
|                                     |
|  It has a flame sac on its back.    |
|  If it is angry, the flame spouts   |
|  out and burns its opponents.       |
|                                     |
|  Moves: TACKLE, LEER, SMOKESCREEN    |
|  Time: DAY                          |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Background:** Light Blue (`#ADD8E6`)
- **Cyndaquil Sprites:** Orange (`#FFA500`) and Yellow (`#FFD700`)
- **Text:** Black (`#000000`)
- **Stats:** Black (`#000000`) text on White (`#FFFFFF`) background
- **Description:** Black (`#000000`) text on White (`#FFFFFF`) background
- **Time Display:** Black (`#000000`) text on White (`#FFFFFF`) background

---

---

## 8. Save Screen Layouts

### Generation I (Kanto) - Save Screen
```plaintext
+-------------------------------------+
|  SAVE THE GAME?                      |
|                                     |
|  Slot 1: RED                         |
|  Time: 02:30                         |
|  Location: Pallet Town               |
|                                     |
|  YES     NO                          |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 4 colors):**
- **Background:** White (`#FFFFFF`)
- **Text:** Black (`#000000`)
- **Selected Option:** Red (`#FF0000`) background

---

### Generation II (Johto) - Save Screen
```plaintext
+-------------------------------------+
|  SAVE THE GAME?                      |
|                                     |
|  Slot 1: ETHAN                       |
|  Time: 03:45                         |
|  Location: New Bark Town             |
|  Time of Day: DAY                    |
|                                     |
|  YES     NO                          |
+-------------------------------------+
```

**Bitmap Representation (160x144 pixels, 56 colors):**
- **Background:** Light Blue (`#ADD8E6`)
- **Text:** Black (`#000000`)
- **Selected Option:** Yellow (`#FFD700`) background
- **Time of Day Display:** Black (`#000000`) text on White (`#FFFFFF`) background

---

**Download:** [Pokémon Game Layout (Bitmap Format)](sandbox/pokemon-game-layout-bitmap.md)