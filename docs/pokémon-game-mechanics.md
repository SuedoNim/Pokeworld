# Pokémon Game Mechanics

> **Comprehensive Mechanics for All Pokémon Games**
> **Focus:** Battle systems, Pokémon stats, evolution, and gameplay mechanics

---

## 📁 Table of Contents

1. [Battle System](#1-battle-system)
2. [Pokémon Stats and Growth](#2-pokémon-stats-and-growth)
3. [Type Effectiveness](#3-type-effectiveness)
4. [Evolution Mechanics](#4-evolution-mechanics)
5. [Experience and Leveling](#5-experience-and-leveling)
6. [Status Conditions](#6-status-conditions)
7. [Abilities](#7-abilities)
8. [Held Items](#8-held-items)
9. [Generation-Specific Mechanics](#9-generation-specific-mechanics)

---

---

## 1. Battle System

### Core Battle Mechanics
All Pokémon battles follow a **turn-based** system where players and opponents take turns selecting moves, items, or switching Pokémon. Below are the **core mechanics** shared across all generations.

---

### Turn Order
1. **Speed Calculation:**
   - Pokémon with higher **Speed** stats move first.
   - If Speed is equal, the game uses a **random number** to decide.
   - **Priority Moves:** Some moves (e.g., Quick Attack, Protect) have **priority** and will always go first, regardless of Speed.

2. **Move Execution:**
   - The faster Pokémon (or the one using a priority move) attacks first.
   - If both Pokémon use priority moves, the one with the **higher priority value** goes first.

---

### Damage Calculation
The **damage formula** is the foundation of Pokémon battles. While it has evolved slightly across generations, the core structure remains consistent:

#### Generation I-II Formula
```
Damage = floor( ( ( (Level * 2 / 5 + 2) * BasePower * Attack / Defense ) / 50 ) + 2 ) * TypeEffectiveness * STAB * Critical * Random(0.85-1.0)
```

#### Generation III-IX Formula
```
Damage = floor( floor( floor(2 * Level / 5 + 2) * BasePower * Attack / Defense ) / 50 + 2 ) * TypeEffectiveness * STAB * Critical * Random(0.85-1.0)
```

#### Components
| Component | Description | Example |
|-----------|-------------|---------|
| **Level** | The level of the attacking Pokémon. | Lv. 50 |
| **BasePower** | The base power of the move. | Flamethrower: 90 |
| **Attack** | The attacking Pokémon’s **Attack** (physical) or **Special Attack** (special) stat. | 100 |
| **Defense** | The defending Pokémon’s **Defense** (physical) or **Special Defense** (special) stat. | 80 |
| **TypeEffectiveness** | Multiplier based on type matchups. | Fire vs. Grass: 2x |
| **STAB** | Same-Type Attack Bonus (1.5x if move type matches Pokémon type). | Charizard using Flamethrower: 1.5x |
| **Critical** | Critical hit multiplier (2x by default). | 2x |
| **Random** | Random multiplier between 0.85 and 1.0. | 0.92 |

---

### Type Effectiveness
Type effectiveness determines how much damage a move will deal based on the **defending Pokémon’s type(s)**. Below is the **full type effectiveness chart** for all generations (including Fairy type in Gen VI+).

#### Type Effectiveness Chart

| Attacking \ Defending | Normal | Fire | Water | Electric | Grass | Ice | Fighting | Poison | Ground | Flying | Psychic | Bug | Rock | Ghost | Dragon | Dark | Steel | Fairy |
|------------------------|--------|------|-------|----------|-------|-----|----------|--------|--------|--------|---------|-----|------|-------|--------|------|-------|-------|
| **Normal**             | 1x     | 1x   | 1x    | 1x       | 1x    | 1x  | 1x       | 1x     | 1x     | 1x     | 1x      | 1x  | 0.5x | 0x    | 1x     | 1x   | 0.5x  | 1x    |
| **Fire**               | 1x     | 0.5x | 0.5x  | 1x       | 2x    | 2x  | 1x       | 1x     | 1x     | 1x     | 1x      | 2x  | 0.5x | 1x    | 0.5x  | 1x   | 2x    | 1x    |
| **Water**              | 1x     | 2x   | 0.5x  | 1x       | 0.5x  | 1x  | 1x       | 1x     | 2x     | 1x     | 1x      | 1x  | 2x   | 1x    | 0.5x  | 1x   | 1x    | 1x    |
| **Electric**           | 1x     | 1x   | 2x    | 0.5x     | 0.5x  | 1x  | 1x       | 1x     | 0x     | 2x     | 1x      | 1x  | 1x   | 1x    | 0.5x  | 1x   | 1x    | 1x    |
| **Grass**              | 1x     | 0.5x | 2x    | 1x       | 0.5x  | 1x  | 1x       | 0.5x  | 2x     | 0.5x   | 1x      | 0.5x| 2x   | 1x    | 0.5x  | 1x   | 0.5x  | 1x    |
| **Ice**                | 1x     | 0.5x | 1x    | 1x       | 2x    | 0.5x| 1x       | 1x     | 2x     | 2x     | 1x      | 1x  | 1x   | 1x    | 2x     | 1x   | 0.5x  | 1x    |
| **Fighting**           | 2x     | 1x   | 1x    | 1x       | 1x    | 2x  | 1x       | 0.5x  | 1x     | 0.5x   | 0.5x    | 0.5x| 2x   | 0x    | 1x     | 2x   | 2x    | 0.5x  |
| **Poison**             | 1x     | 1x   | 1x    | 1x       | 2x    | 1x  | 1x       | 0.5x  | 0.5x   | 1x     | 1x      | 1x  | 0.5x | 0.5x  | 1x     | 1x   | 0x    | 2x    |
| **Ground**             | 1x     | 2x   | 1x    | 2x       | 0.5x  | 1x  | 1x       | 2x     | 1x     | 0x     | 1x      | 0.5x| 2x   | 1x    | 1x     | 1x   | 2x    | 1x    |
| **Flying**             | 1x     | 1x   | 1x    | 0.5x     | 2x    | 1x  | 2x       | 1x     | 1x     | 1x     | 1x      | 2x  | 0.5x | 1x    | 1x     | 1x   | 0.5x  | 1x    |
| **Psychic**            | 1x     | 1x   | 1x    | 1x       | 1x    | 1x  | 2x       | 2x     | 1x     | 1x     | 0.5x    | 1x  | 1x   | 1x    | 1x     | 0x   | 0.5x  | 1x    |
| **Bug**                | 1x     | 0.5x | 1x    | 1x       | 2x    | 1x  | 0.5x     | 0.5x  | 1x     | 0.5x   | 2x      | 1x  | 1x   | 0.5x  | 1x     | 2x   | 0.5x  | 0.5x  |
| **Rock**               | 1x     | 2x   | 1x    | 1x       | 1x    | 2x  | 0.5x     | 1x     | 0.5x   | 2x     | 1x      | 2x  | 1x   | 1x    | 1x     | 1x   | 0.5x  | 1x    |
| **Ghost**              | 0x     | 1x   | 1x    | 1x       | 1x    | 1x  | 0x       | 1x     | 1x     | 1x     | 1x      | 1x  | 1x   | 2x    | 1x     | 0.5x | 1x    | 1x    |
| **Dragon**             | 1x     | 1x   | 1x    | 1x       | 1x    | 1x  | 1x       | 1x     | 1x     | 1x     | 1x      | 1x  | 1x   | 1x    | 2x     | 1x   | 0.5x  | 0x    |
| **Dark**               | 1x     | 1x   | 1x    | 1x       | 1x    | 1x  | 0.5x     | 1x     | 1x     | 1x     | 2x      | 1x  | 1x   | 2x    | 1x     | 0.5x | 1x    | 0.5x  |
| **Steel**              | 1x     | 0.5x | 0.5x  | 0.5x     | 1x    | 2x  | 1x       | 1x     | 1x     | 1x     | 1x      | 1x  | 2x   | 1x    | 1x     | 1x   | 0.5x  | 2x    |
| **Fairy**              | 1x     | 0.5x | 1x    | 1x       | 1x    | 1x  | 2x       | 0.5x  | 1x     | 1x     | 1x      | 1x  | 1x   | 1x    | 2x     | 2x   | 0.5x  | 1x    |

---

### Move Categories
Moves are categorized based on their **type** and **effect**:

| Category | Description | Example Moves |
|----------|-------------|--------------|
| **Physical** | Uses **Attack** vs. **Defense**. | Tackle, Slash, Earthquake |
| **Special** | Uses **Special Attack** vs. **Special Defense**. | Flamethrower, Psychic, Thunderbolt |
| **Status** | Inflicts a status condition (e.g., Sleep, Poison). | Thunder Wave, Toxic, Sleep Powder |
| **Healing** | Restores HP or cures status conditions. | Softboiled, Rest, Heal Bell |
| **Stat Boost** | Raises or lowers stats (e.g., Attack, Defense). | Swords Dance, Growl, Tail Whip |
| **One-Hit KO** | Instantly KOs the target if it hits. | Fissure, Guillotine, Horn Drill |
| **Multi-Hit** | Hits multiple times in one turn. | Double Slap, Fury Attack, Barrage |
| **Recoil** | Deals damage to the user as well. | Double-Edge, Take Down, Volt Tackle |

---

### Battle Mechanics by Generation

#### Generation I (Kanto)
- **No Special Split:** All special moves use the **Special** stat for both offense and defense.
- **Critical Hits:** 1/16 chance by default.
- **Status Moves:** Can miss if the user’s Speed is too low.

#### Generation II (Johto)
- **Special Split:** **Special Attack** and **Special Defense** are introduced.
- **Critical Hits:** Based on the user’s **Speed** stat.
- **Held Items:** Pokémon can hold items that affect battles (e.g., Leftovers, Focus Band).
- **Day/Night Cycle:** Affects wild Pokémon encounters and move accuracy (e.g., Solar Beam in sunlight).

#### Generation III (Hoenn)
- **Abilities:** Each Pokémon has a passive ability (e.g., Blaze, Torrent).
- **Double Battles:** 2v2 battles with positioning mechanics.
- **Physical/Special Split:** Moves are categorized as **Physical** or **Special** based on their type.

#### Generation IV (Sinnoh)
- **Online Battles:** Real-time battles with other players via Nintendo Wi-Fi Connection.
- **Pokétch:** Multifunctional watch with apps for battles and exploration.

#### Generation V (Unova)
- **Rotation Battles:** 3v3 battles where Pokémon can rotate positions.
- **Triple Battles:** 3v3 battles in a 3x3 grid.
- **Hidden Abilities:** Pokémon can have a hidden ability in addition to their regular abilities.

#### Generation VI (Kalos)
- **Mega Evolution:** Temporary powerful forms for Pokémon using Mega Stones.
- **Fairy Type:** New type with unique strengths and weaknesses.
- **3D Battles:** Fully 3D battle animations.

#### Generation VII (Alola)
- **Z-Moves:** Powerful one-time-use moves using Z-Crystals.
- **Totem Pokémon:** Enhanced Pokémon with unique moves and stats.
- **Regional Variants:** Alolan Forms of older Pokémon with different types and appearances.

#### Generation VIII (Galar)
- **Dynamaxing:** Temporary giant forms for Pokémon using Dynamax Bands.
- **Gigantamaxing:** Unique forms for certain Pokémon with G-Max Moves.
- **Wild Area:** Open-world area with dynamic weather and wild Pokémon encounters.

#### Generation IX (Paldea)
- **Terastallization:** Pokémon can Terastallize to change their type using Tera Crystals.
- **Non-Linear Progression:** Players can tackle three main storylines in any order.

---

---

## 2. Pokémon Stats and Growth

### Base Stats
Every Pokémon has **6 base stats** that determine its strength in battle:

| Stat | Description | Example (Bulbasaur) |
|------|-------------|---------------------|
| **HP** | Hit Points: Determines how much damage a Pokémon can take before fainting. | 45 |
| **Attack** | Determines the power of **physical moves**. | 49 |
| **Defense** | Reduces damage taken from **physical moves**. | 49 |
| **Special Attack** | Determines the power of **special moves** (Gen II+). | 65 |
| **Special Defense** | Reduces damage taken from **special moves** (Gen II+). | 65 |
| **Speed** | Determines turn order in battle. Higher Speed = moves first. | 45 |

### Stat Calculation
The **actual stats** of a Pokémon are calculated using its **base stats**, **IVs (Individual Values)**, **EVs (Effort Values)**, **level**, and **nature** (Gen III+).

#### Generation I-II Formula
```
HP = floor( ( (BaseHP + IVs) * Level / 50 ) + Level + 10 )
Other Stats = floor( ( (BaseStat + IVs) * Level / 50 ) + 5 ) * NatureModifier
```

#### Generation III-IX Formula
```
HP = floor( ( (BaseHP * 2 + IVs + EVs/4) * Level / 100 ) + Level + 10 )
Other Stats = floor( ( (BaseStat * 2 + IVs + EVs/4) * Level / 100 ) + 5 ) * NatureModifier
```

#### Components
| Component | Description | Range |
|-----------|-------------|-------|
| **Base Stat** | The Pokémon’s inherent stat value. | Varies by species |
| **IVs (Individual Values)** | Random values that determine a Pokémon’s potential. | 0-31 (Gen III+), 0-15 (Gen I-II) |
| **EVs (Effort Values)** | Gained by defeating Pokémon or using vitamins. | 0-252 per stat, 0-510 total (Gen III+), 0-65535 (Gen I-II) |
| **Level** | The Pokémon’s current level. | 1-100 |
| **Nature** | Affects stat growth (Gen III+). | 25 natures (e.g., Hardy, Lonely, Brave) |

---

### Natures (Gen III+)
Natures affect the growth of **two stats** (one increased by 10%, one decreased by 10%).

| Nature | Increased Stat | Decreased Stat |
|--------|----------------|----------------|
| Hardy | None | None |
| Lonely | Attack | Defense |
| Brave | Attack | Speed |
| Adamant | Attack | Sp. Atk |
| Naughty | Attack | Sp. Def |
| Bold | Defense | Attack |
| Docile | None | None |
| Relaxed | Defense | Speed |
| Impish | Defense | Sp. Atk |
| Lax | Defense | Sp. Def |
| Timid | Speed | Attack |
| Hasty | Speed | Defense |
| Serious | None | None |
| Jolly | Speed | Sp. Atk |
| Naive | Speed | Sp. Def |
| Modest | Sp. Atk | Attack |
| Mild | Sp. Atk | Defense |
| Quiet | Sp. Atk | Speed |
| Bashful | None | None |
| Rash | Sp. Atk | Sp. Def |
| Calm | Sp. Def | Attack |
| Gentle | Sp. Def | Defense |
| Sassy | Sp. Def | Speed |
| Careful | Sp. Def | Sp. Atk |
| Quirky | None | None |

---

### IVs (Individual Values)
IVs are **random values** assigned to each Pokémon that determine its potential. They range from **0-31** (Gen III+) or **0-15** (Gen I-II).

| Stat | IV Range (Gen III+) | IV Range (Gen I-II) |
|------|--------------------|---------------------|
| HP | 0-31 | 0-15 |
| Attack | 0-31 | 0-15 |
| Defense | 0-31 | 0-15 |
| Speed | 0-31 | 0-15 |
| Special Attack | 0-31 | N/A (Special stat) |
| Special Defense | 0-31 | N/A (Special stat) |

**IV Calculation (Gen I-II):**
- All stats (HP, Attack, Defense, Speed, Special) share the same **16-bit IV value**.
- The IVs are stored as a **single byte** (0-255), but only the **lower 4 bits** are used for each stat.

---

### EVs (Effort Values)
EVs are **hidden stats** gained by defeating Pokémon or using vitamins. They permanently increase a Pokémon’s stats.

| Stat | EV Range (Gen III+) | EV Range (Gen I-II) |
|------|--------------------|---------------------|
| HP | 0-252 | 0-65535 |
| Attack | 0-252 | 0-65535 |
| Defense | 0-252 | 0-65535 |
| Speed | 0-252 | 0-65535 |
| Special Attack | 0-252 | N/A (Special stat) |
| Special Defense | 0-252 | N/A (Special stat) |

**EV Gain:**
- Defeating a Pokémon grants **EVs** based on its **base stats**.
- **Vitamins** (e.g., Protein, Iron) can be used to **increase EVs** by 10 (Gen III+) or 256 (Gen I-II).
- **Berries** (Gen III+) can be used to **decrease EVs** by 10.

---

---

## 3. Type Effectiveness

Type effectiveness is a **multiplier** applied to damage based on the **defending Pokémon’s type(s)**. For example:
- **Fire-type moves** deal **2x damage** to **Grass-type Pokémon**.
- **Water-type moves** deal **0.5x damage** to **Grass-type Pokémon**.

### Dual-Type Pokémon
If a Pokémon has **two types**, the type effectiveness is calculated by **multiplying the effectiveness of both types**. For example:
- **Bulbasaur (Grass/Poison)** vs. **Fire-type move:**
  - Grass is **0.5x** resistant to Fire.
  - Poison is **1x** neutral to Fire.
  - **Total effectiveness:** 0.5x * 1x = **0.5x** (not very effective).

---

---

## 4. Evolution Mechanics

Pokémon can **evolve** into stronger forms under specific conditions. Below are the **evolution methods** across all generations.

### Evolution Methods

| Method | Description | Example Pokémon |
|--------|-------------|-----------------|
| **Level-Up** | Evolves at a specific level. | Pidgey → Pidgeotto (Lv. 18) |
| **Level-Up with Friendship** | Evolves at a specific level with high friendship. | Golbat → Crobat (Lv. 22 + Friendship) |
| **Level-Up with Time** | Evolves at a specific level during day/night. | Eevee → Espeon (Lv. 2 + Day + Friendship) |
| **Level-Up with Location** | Evolves at a specific level in a specific location. | Eevee → Leafeon (Lv. 2 + Near Moss Rock) |
| **Level-Up with Held Item** | Evolves at a specific level while holding an item. | Pikachu → Raichu (Thunder Stone) |
| **Stone Evolution** | Uses an evolution stone. | Vulpix → Ninetales (Fire Stone) |
| **Trade Evolution** | Evolves when traded. | Machoke → Machamp |
| **Trade with Held Item** | Evolves when traded while holding an item. | Poliwhirl → Politoed (King’s Rock) |
| **Happiness Evolution** | Evolves with high friendship. | Pichu → Pikachu (Friendship) |
| **Critical Hit Evolution** | Evolves after landing a critical hit. | Tyrogue → Hitmonlee (Attack > Defense) |
| **Know Move Evolution** | Evolves when it knows a specific move. | Piloswine → Mamoswine (Knows Ancient Power) |
| **Gender Evolution** | Evolves based on gender. | Burmy → Wormadam (Female) |
| **Form Evolution** | Evolves based on form. | Deoxys → Attack Form (Knows Attack moves) |

---

### Evolution Stones
| Stone | Evolves | Example Pokémon |
|-------|---------|-----------------|
| Fire Stone | Fire-type Pokémon | Vulpix → Ninetales |
| Water Stone | Water-type Pokémon | Staryu → Starmie |
| Thunder Stone | Electric-type Pokémon | Pikachu → Raichu |
| Leaf Stone | Grass-type Pokémon | Gloom → Vileplume |
| Moon Stone | Fairy-type Pokémon | Nidorina → Nidoqueen |
| Sun Stone | Grass-type Pokémon | Gloom → Bellossom |
| Shiny Stone | Various | Togetic → Togekiss |
| Dusk Stone | Various | Misdreavus → Mismagius |
| Dawn Stone | Various | Kirlia → Gallade |
| Ice Stone | Ice-type Pokémon | Eevee → Glaceon |

---

### Trade Evolution
Some Pokémon evolve **only when traded** to another game. This mechanic was introduced to encourage **trading between players**.

| Pokémon | Evolves Into | Method |
|---------|--------------|--------|
| Machoke | Machamp | Trade |
| Graveler | Golem | Trade |
| Haunter | Gengar | Trade |
| Magmar | Magmortar | Trade with Magmarizer (Gen IV+) |
| Electabuzz | Electivire | Trade with Electirizer (Gen IV+) |

---

---

## 5. Experience and Leveling

### Experience Gain
Pokémon gain **EXP (Experience Points)** by:
- **Defeating wild Pokémon** or trainers.
- **Using Rare Candies** or other EXP-boosting items.
- **Participating in battles** (even if they don’t land the final hit).

#### EXP Formula (Gen I-II)
```
EXP Gain = (BaseEXP * TrainerLevel) / 7
```
- **BaseEXP:** The base EXP yield of the defeated Pokémon.
- **TrainerLevel:** The level of the trainer (1 for wild Pokémon).

#### EXP Formula (Gen III+)
```
EXP Gain = (BaseEXP * TrainerLevel * EXP Share) / 7
```
- **EXP Share:** If the EXP Share is active, all party Pokémon gain EXP.

### Growth Rates
Pokémon have different **growth rates** that determine how quickly they gain levels. The growth rate affects the **EXP required to level up**.

| Growth Rate | Description | Example Pokémon |
|-------------|-------------|-----------------|
| **Fast** | Gains levels quickly. | Pidgey, Rattata |
| **Medium Fast** | Balanced growth rate. | Bulbasaur, Charmander |
| **Medium Slow** | Gains levels slowly. | Squirtle, Paras |
| **Slow** | Gains levels very slowly. | Gastly, Dratini |
| **Fluctuating** | EXP requirements vary wildly. | Eevee, Porygon |
| **Erratic** | EXP requirements vary erratically. | Dunsparce, Teddiursa |

---

### EXP Required to Level Up
The **EXP required** to level up depends on the Pokémon’s **growth rate** and **current level**. Below are the formulas for each growth rate:

#### Fast
```
EXP Required = (Level^3 * 0.8) - (Level^2 * 2) + (Level * 10)
```

#### Medium Fast
```
EXP Required = Level^3
```

#### Medium Slow
```
EXP Required = (Level^3 * 1.2) - (Level^2 * 3.6) + (Level * 30)
```

#### Slow
```
EXP Required = (Level^3 * 1.25) - (Level^2 * 5) + (Level * 40)
```

#### Fluctuating
```
EXP Required = (Level^3 * 1.2) - (Level^2 * 4) + (Level * 30) + (Random Fluctuation)
```

#### Erratic
```
EXP Required = (Level^3 * 1.5) - (Level^2 * 7) + (Level * 50) + (Random Fluctuation)
```

---

---

## 6. Status Conditions

Status conditions are **negative effects** that can be inflicted on Pokémon during battle. They can **reduce stats, prevent moves, or cause damage over time**.

### Status Condition Types

| Status | Description | Effect | Cure Method |
|--------|-------------|--------|-------------|
| **None** | No status condition. | - | - |
| **Sleep** | Pokémon cannot move for 1-3 turns. | Skips turn | Wakes up after 1-3 turns, or use Awakening |
| **Poison** | Pokémon loses 1/8 of max HP per turn. | HP loss | Use Antidote, or switch out |
| **Burn** | Pokémon loses 1/8 of max HP per turn, and Attack is halved. | HP loss, Attack ↓ | Use Burn Heal, or switch out |
| **Paralysis** | Pokémon may be unable to move (25% chance), and Speed is reduced to 75%. | Speed ↓, may skip turn | Use Paralyze Heal, or switch out |
| **Freeze** | Pokémon cannot move until thawed. | Skips turn | Use Ice Heal, or switch out |
| **Confusion** | Pokémon may hurt itself (50% chance). | Self-damage | Waits 1-4 turns, or switch out |

---

### Status Moves
| Move | Status Inflicted | Accuracy | Example Pokémon |
|------|------------------|----------|-----------------|
| Thunder Wave | Paralysis | 100% | Pikachu |
| Toxic | Bad Poison (Gen II+) | 90% | Grimer |
| Sleep Powder | Sleep | 75% | Oddish |
| Stun Spore | Paralysis | 75% | Bellsprout |
| Poison Powder | Poison | 75% | Bellsprout |
| Hypnosis | Sleep | 60% | Drowzee |
| Lovely Kiss | Sleep | 75% | Jynx |
| Glare | Paralysis | 100% | Arbok |
| Scorch | Burn | 30% | Houndour |
| Freeze | Freeze | 10% | Articuno |

---

### Volatile Status Conditions (Gen IV+)
Volatile status conditions are **temporary effects** that last for a limited time or until the battle ends.

| Status | Description | Effect | Duration |
|--------|-------------|--------|----------|
| **Flinch** | Pokémon flinches and cannot move. | Skips turn | 1 turn |
| **Confusion** | Pokémon may hurt itself. | Self-damage | 1-4 turns |
| **Attract** | Pokémon is infatuated and may skip its turn. | 50% chance to skip turn | Until battle ends or switch out |
| **Taunt** | Pokémon can only use damaging moves. | Blocks status moves | 3 turns |
| **Torment** | Pokémon cannot use the same move twice in a row. | Blocks repeated moves | Until battle ends or switch out |
| **Disable** | Pokémon cannot use its last used move. | Blocks last move | 4 turns |
| **Encore** | Pokémon must repeat its last used move. | Forces move repetition | 3 turns |
| **Perish Song** | Pokémon will faint in 3 turns. | Faints after 3 turns | 3 turns |

---

---

## 7. Abilities

Abilities are **passive effects** that activate during battle. Each Pokémon has **1-2 regular abilities** and **1 hidden ability** (Gen V+).

### Ability Categories

| Category | Description | Example Abilities |
|----------|-------------|-------------------|
| **Stat Boost** | Boosts a stat under certain conditions. | Blaze, Torrent, Overgrow |
| **Status Immunity** | Prevents a status condition. | Limber (Paralysis), Insomnia (Sleep) |
| **Weather** | Changes or extends weather effects. | Drought, Drizzle, Sand Stream |
| **Field Effect** | Affects the battlefield. | Intimidate, Pressure, Unnerve |
| **Healing** | Restores HP or status. | Natural Cure, Healer, Hydration |
| **Damage Modification** | Modifies damage taken or dealt. | Wonder Guard, Marvel Scale, Tangling Feet |
| **Move Effect** | Modifies or enhances moves. | Serene Grace, Skill Link, Sheer Force |

---

### Notable Abilities by Generation

#### Generation III (Hoenn)
| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| **Blaze** | Boosts Fire-type moves when HP is low. | Charmander |
| **Torrent** | Boosts Water-type moves when HP is low. | Squirtle |
| **Overgrow** | Boosts Grass-type moves when HP is low. | Bulbasaur |
| **Static** | May paralyze on contact. | Pikachu |
| **Intimidate** | Lowers the opponent’s Attack on entry. | Gyarados |
| **Pressure** | Opponent’s moves lose 1 extra PP. | Lugia |

#### Generation IV (Sinnoh)
| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| **Drought** | Summons sunny weather. | Groudon |
| **Drizzle** | Summons rain. | Kyogre |
| **Sand Stream** | Summons a sandstorm. | Tyranitar |
| **Snow Warning** | Summons hail. | Abomasnow |
| **Iron Fist** | Boosts punching moves. | Machamp |
| **Poison Heal** | Restores HP when poisoned. | Gliscor |

#### Generation V (Unova)
| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| **Teravolt** | Moves ignore abilities that prevent damage. | Zekrom |
| **Turboblaze** | Moves ignore abilities that prevent damage. | Reshiram |
| **Wonder Skin** | Status moves have a 50% chance to fail. | Jellicent |
| **Magic Bounce** | Reflects status moves back to the user. | Espeon |
| **Sap Sipper** | Boosts Attack when hit by a Grass-type move. | Bouffalant |

#### Generation VI (Kalos)
| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| **Fairy Aura** | Boosts Fairy-type moves. | Xerneas |
| **Dark Aura** | Boosts Dark-type moves. | Yveltal |
| **Aura Break** | Reverses Fairy Aura and Dark Aura. | Zoroark |
| **Stance Change** | Changes form based on moves used. | Aegislash |
| **Mega Launcher** | Boosts aura and pulse moves. | Clawitzer |

#### Generation VII (Alola)
| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| **Innards Out** | Deals damage equal to the damage taken when hit. | Guts (Mimikyu) |
| **Tough Claws** | Boosts contact moves. | Hawlucha |
| **Dancer** | Copies the last move used by an ally. | Oricorio |
| **Berserk** | Boosts Sp. Atk when HP drops below 50%. | Hakamo-o |
| **Comatose** | Always asleep but cannot be woken up. | Mimikyu |

#### Generation VIII (Galar)
| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| **Intrepid Sword** | Boosts Attack on entry. | Zacian |
| **Dauntless Shield** | Boosts Defense on entry. | Zamazenta |
| **Gorilla Tactics** | Boosts Attack but only allows one move. | Grimsnarl |
| **Libero** | Changes type to match the move being used. | Cinderace |
| **Propeller Tail** | Prevents stat reduction. | Barraskewda |

#### Generation IX (Paldea)
| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| **Orichalcum Pulse** | Boosts all stats in harsh sunlight. | Koraidon |
| **Hadron Engine** | Boosts all stats in electric terrain. | Miraidon |
| **Zero to Hero** | Transforms into Hero Form after taking damage. | Tatsugiri |
| **Protosynthesis** | Boosts stats in harsh sunlight. | Floragato |
| **Quark Drive** | Boosts stats in electric terrain. | Quaxly |

---

---

## 8. Held Items

Held items are **items that Pokémon can hold** to gain passive effects during battle. They were introduced in **Generation II** and have expanded significantly in later generations.

### Item Categories

| Category | Description | Example Items |
|----------|-------------|---------------|
| **Stat Boost** | Boosts a stat during battle. | Hard Stone, Muscle Band |
| **Recovery** | Restores HP or status. | Leftovers, Shell Bell, Black Sludge |
| **Type Boost** | Boosts moves of a specific type. | Mystic Water, Never-Melt Ice |
| **Damage Boost** | Boosts damage dealt. | Choice Band, Life Orb |
| **Accuracy Boost** | Boosts move accuracy. | Wide Lens, Zoom Lens |
| **Evasion Boost** | Boosts evasion. | Bright Powder, Lax Incense |
| **Status Immunity** | Prevents status conditions. | Lum Berry, Pecha Berry |
| **Mega Evolution** | Enables Mega Evolution. | Mega Stone (e.g., Charizardite X) |
| **Z-Move** | Enables Z-Moves. | Z-Crystal (e.g., Firium Z) |
| **Dynamax** | Enables Dynamaxing. | Dynamax Band |
| **Terastallization** | Enables Terastallization. | Tera Orb |

---

### Notable Held Items by Generation

#### Generation II (Johto)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Berry** | Restores 10 HP when HP is low. | Any |
| **Leftovers** | Restores 1/16 of max HP per turn. | Any |
| **Focus Band** | Prevents fainting from a critical hit (one-time use). | Any |
| **Lucky Egg** | Doubles EXP gained in battle. | Any |
| **Metal Powder** | Boosts Steel-type moves (Ditto only). | Ditto |

#### Generation III (Hoenn)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Choice Band** | Boosts Attack by 50%, but locks the Pokémon into one move. | Any |
| **Choice Specs** | Boosts Sp. Atk by 50%, but locks the Pokémon into one move. | Any |
| **Choice Scarf** | Boosts Speed by 50%, but locks the Pokémon into one move. | Any |
| **Soul Dew** | Boosts Sp. Atk and Sp. Def (Latios/Latias only). | Latios/Latias |
| **Deep Sea Tooth** | Boosts Sp. Atk (Clamperl only). | Clamperl |

#### Generation IV (Sinnoh)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Life Orb** | Boosts damage by 30%, but deals 10% recoil. | Any |
| **Expert Belt** | Boosts super-effective moves by 20%. | Any |
| **Metronome** | Boosts a move’s power after consecutive uses. | Any |
| **Razor Claw** | Boosts critical hit ratio. | Any |
| **Razor Fang** | May cause flinching. | Any |

#### Generation V (Unova)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Eviolite** | Boosts Defense and Sp. Def by 50% if the Pokémon is not fully evolved. | Any |
| **Assault Vest** | Boosts Sp. Def by 50%, but prevents the use of status moves. | Any |
| **Weakness Policy** | Boosts Attack and Sp. Atk by 2 stages if hit by a super-effective move. | Any |
| **Rocky Helmet** | Deals 1/6 of the attacker’s max HP as damage when hit by a contact move. | Any |
| **Grip Claw** | Extends the duration of multi-turn moves (e.g., Bind, Wrap). | Any |

#### Generation VI (Kalos)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Mega Stone** | Enables Mega Evolution. | Charizardite X, Mewtwonite Y |
| **Mega Ring** | Key item for Mega Evolution. | Player |
| **Keen Eye Glasses** | Boosts accuracy. | Any |
| **Pixie Plate** | Boosts Fairy-type moves. | Any |
| **Safety Goggles** | Prevents weather and powder move effects. | Any |

#### Generation VII (Alola)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Z-Crystal** | Enables Z-Moves. | Firium Z, Waterium Z |
| **Z-Ring** | Key item for Z-Moves. | Player |
| **Buginium Z** | Enables Bug-type Z-Moves. | Any |
| **Icium Z** | Enables Ice-type Z-Moves. | Any |
| **Adrenaline Orb** | Boosts Speed when HP drops below 50%. | Any |

#### Generation VIII (Galar)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Dynamax Band** | Enables Dynamaxing. | Player |
| **Gigantamax Factor** | Enables Gigantamaxing. | Certain Pokémon |
| **Throat Spray** | Boosts Sp. Atk after using a sound-based move. | Any |
| **Eject Pack** | Switches out if stats are lowered. | Any |
| **Room Service** | Restores HP after switching out. | Any |

#### Generation IX (Paldea)
| Item | Effect | Example Pokémon |
|------|--------|-----------------|
| **Tera Orb** | Enables Terastallization. | Player |
| **Tera Shard** | Used to change a Pokémon’s Tera Type. | Any |
| **Booster Energy** | Boosts the highest stat by 2 stages. | Any |
| **Clear Amulet** | Prevents stat reduction. | Any |
| **Mirror Herb** | Copies the opponent’s stat boosts. | Any |

---

---

## 9. Generation-Specific Mechanics

### Generation I (Kanto)
- **No Special Split:** All special moves use the **Special** stat for both offense and defense.
- **Critical Hits:** 1/16 chance by default.
- **Status Moves:** Can miss if the user’s Speed is too low.
- **Glitches:** MissingNo. glitch, Poké Doll glitch.

---

### Generation II (Johto)
- **Day/Night Cycle:** Affects wild Pokémon encounters, NPC schedules, and radio shows.
- **Pokémon Breeding:** Introduced in the Day Care.
- **Held Items:** Pokémon can hold items for passive effects.
- **Special Split:** **Special Attack** and **Special Defense** are introduced.
- **New Types:** Dark and Steel types are added.

---

### Generation III (Hoenn)
- **Double Battles:** 2v2 battles with positioning mechanics.
- **Pokémon Contests:** Side activity where Pokémon perform moves.
- **Abilities:** Each Pokémon has a passive ability.
- **Secret Bases:** Customizable player bases.
- **Physical/Special Split:** Moves are categorized as **Physical** or **Special** based on their type.

---

### Generation IV (Sinnoh)
- **Online Multiplayer:** Nintendo Wi-Fi Connection for battles and trades.
- **Pokétch:** Multifunctional watch with apps for battles and exploration.
- **Physical/Special Split:** Moves are now categorized as **Physical** or **Special** based on their type (e.g., Fire-type moves are Special).
- **New Evolution Methods:** Trade with held items (e.g., Poliwhirl → Politoed with King’s Rock).

---

### Generation V (Unova)
- **Seasons:** Affects wild Pokémon encounters and overworld sprites.
- **Rotation Battles:** 3v3 battles where Pokémon can rotate positions.
- **Triple Battles:** 3v3 battles in a 3x3 grid.
- **Hidden Abilities:** Pokémon can have a hidden ability in addition to their regular abilities.
- **No Old Pokémon Until Post-Game:** Only Unova-region Pokémon are available until the post-game.
- **C-Gear:** Wireless communication device for battles and trades.

---

### Generation VI (Kalos)
- **Mega Evolution:** Temporary powerful forms for Pokémon using Mega Stones and a Mega Ring.
- **Fairy Type:** New type with unique strengths and weaknesses.
- **3D Graphics:** Fully 3D battles and overworld.
- **Pokémon-Amie:** Interact with Pokémon to increase affection.
- **Super Training:** Train Pokémon’s EVs through mini-games.
- **Character Customization:** Players can customize their character’s appearance.

---

### Generation VII (Alola)
- **Island Trials:** Replace Gyms with trials and Totem Pokémon.
- **Z-Moves:** Powerful one-time-use moves using Z-Crystals.
- **Ultra Beasts:** Extraterrestrial Pokémon from Ultra Space.
- **Regional Variants:** Alolan Forms of older Pokémon with different types and appearances.
- **Pokémon Refresh:** Interact with Pokémon to increase affection and remove status conditions.
- **Rotom Pokédex:** Interactive Pokédex with Rotom.

---

### Generation VIII (Galar)
- **Dynamaxing:** Temporary giant forms for Pokémon using Dynamax Bands.
- **Gigantamaxing:** Unique forms for certain Pokémon with G-Max Moves.
- **Wild Area:** Open-world area with free exploration, dynamic weather, and wild Pokémon encounters.
- **Pokémon Camp:** Set up a camp to interact with Pokémon and cook curry.
- **No National Pokédex:** Only Galar-region Pokémon are available in Sword/Shield.
- **Poké Jobs:** Send Pokémon on jobs to earn rewards and experience.

---

### Generation IX (Paldea)
- **Non-Linear Progression:** Players can tackle three main storylines in any order:
  - **Victory Road:** Traditional Gym Leader challenges.
  - **Path of Legends:** Arceus-like missions.
  - **Starfall Street:** Team Star bases.
- **Terastallization:** Pokémon can Terastallize to change their type using Tera Crystals.
- **Open-World Design:** Fully open-world exploration with no level scaling.
- **Tera Raid Battles:** Co-op battles against Terastallized Pokémon.

---

**Download:** [Pokémon Game Mechanics](sandbox/pokemon-game-mechanics.md)