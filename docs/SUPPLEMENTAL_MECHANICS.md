# Pokémon Gen 3 - Supplemental Data & Battle Mechanics

> **Extended Reference Material**
> **Focus:** Movesets, detailed formulas, trainer AI, and item effects

---

## 📋 Table of Contents

1. [Gen 3 Starter Movesets](#1-gen-3-starter-movesets)
2. [Detailed Damage Formula](#2-detailed-damage-formula)
3. [Weather & Field Effects](#3-weather--field-effects)
4. [Trainer AI Decision Trees](#4-trainer-ai-decision-trees)
5. [Item Effects & Usage](#5-item-effects--usage)
6. [Ability Mechanical Details](#6-ability-mechanical-details)

---

## 1. Gen 3 Starter Movesets

### 1.1 Treecko (Grass-type)

| Level | Move | Type | Category | Power | Accuracy | Effect |
|-------|------|------|----------|-------|----------|--------|
| 1 | Pound | Normal | Physical | 40 | 100 | — |
| 1 | Leer | Normal | Status | — | 100 | Lowers opponent Defense by 1 |
| 5 | Absorb | Grass | Special | 20 | 100 | Heals user for 50% of damage dealt |
| 9 | Quick Attack | Normal | Physical | 40 | 100 | +1 Priority |
| 13 | Fury Cutter | Bug | Physical | 10 | 95 | Hits 2-5 times, power increases each hit |
| 17 | Leech Seed | Grass | Status | — | 90 | Opponent loses 1/8 HP each turn, user heals |
| 21 | Pursuit | Dark | Physical | 40 | 100 | 2x power if opponent is switching |
| 25 | Mega Drain | Grass | Special | 40 | 100 | Heals user for 50% of damage dealt |
| 29 | Dragon Breath | Dragon | Special | 60 | 100 | 30% chance to paralyze |
| 33 | Leaf Blade | Grass | Physical | 70 | 100 | High critical hit rate (1/8) |

**Evolution Line:**
- Treecko → Grovyle (Lv. 16)
- Grovyle → Sceptile (Lv. 36)

**Grovyle New Moves:** Speed Boost (Lv. 26), Agility (Lv. 30)
**Sceptile New Moves:** Synthesis (Lv. 39)

---

### 1.2 Torchic (Fire-type)

| Level | Move | Type | Category | Power | Accuracy | Effect |
|-------|------|------|----------|-------|----------|--------|
| 1 | Scratch | Normal | Physical | 40 | 100 | — |
| 1 | Growl | Normal | Status | — | 100 | Lowers opponent Attack by 1 |
| 7 | Ember | Fire | Special | 40 | 100 | 10% chance to burn |
| 13 | Peck | Flying | Physical | 35 | 100 | — |
| 19 | Double Kick | Fighting | Physical | 30 | 100 | Hits twice |
| 25 | Fury Attack | Normal | Physical | 15 | 85 | Hits 2-5 times |
| 31 | Slash | Normal | Physical | 70 | 100 | High critical hit rate |
| 37 | Brave Bird | Flying | Physical | 120 | 100 | User takes 1/3 recoil damage |

**Evolution Line:**
- Torchic → Combusken (Lv. 16)
- Combusken → Blaziken (Lv. 36)

**Combusken New Moves:** Focus Energy (Lv. 20), Sky Uppercut (Lv. 37)
**Blaziken New Moves:** Bulk Up (Lv. 36)

---

### 1.3 Mudkip (Water-type)

| Level | Move | Type | Category | Power | Accuracy | Effect |
|-------|------|------|----------|-------|----------|--------|
| 1 | Tackle | Normal | Physical | 40 | 100 | — |
| 1 | Growl | Normal | Status | — | 100 | Lowers opponent Attack by 1 |
| 7 | Water Gun | Water | Special | 40 | 100 | — |
| 13 | Bite | Dark | Physical | 60 | 100 | 30% chance to flinch |
| 19 | Protect | Normal | Status | — | 100 | Blocks damage this turn |
| 25 | Mud Shot | Ground | Special | 55 | 95 | Lowers opponent Speed by 1 |
| 31 | Earthquake | Ground | Physical | 100 | 100 | Hits all adjacent Pokémon |
| 37 | Hydro Pump | Water | Special | 120 | 80 | — |

**Evolution Line:**
- Mudkip → Marshtomp (Lv. 16)
- Marshtomp → Swampert (Lv. 36)

**Marshtomp New Moves:** Mud Bomb (Lv. 20)
**Swampert New Moves:** Waterfall (Lv. 39), Counter (Lv. 36)

---

## 2. Detailed Damage Formula

### 2.1 Physical Move Damage (Gen III+)

```
Base Damage = floor( floor( floor(2 × Level / 5 + 2) × BasePower × Attack / Defense ) / 50 + 2 )

Final Damage = Base Damage × TypeEffectiveness × STAB × CriticalHit × Random(0.85–1.0) × Modifier

Where:
- TypeEffectiveness = 0.25, 0.5, 1.0, 2.0, or 4.0 (depending on type matchups)
- STAB = 1.5 (if move type matches Pokémon type), 1.0 (otherwise)
- CriticalHit = 2.0 (if critical), 1.0 (otherwise)
- Modifier = Ability effects, item effects, weather, terrain, etc.
```

### 2.2 Special Move Damage (Gen III+)

```
Base Damage = floor( floor( floor(2 × Level / 5 + 2) × BasePower × SpAtk / SpDef ) / 50 + 2 )

Final Damage = Base Damage × TypeEffectiveness × STAB × CriticalHit × Random(0.85–1.0) × Modifier
```

### 2.3 Status Move Accuracy

```
Move Accuracy = BaseAccuracy × Modifier

Where Modifier = AttackerAccuracy / DefenderEvasion

Default Accuracy = 100
Default Evasion = 100

Accuracy Stage Modifiers:
+6: 400%
+5: 350%
+4: 300%
+3: 250%
+2: 200%
+1: 150%
0:  100% (neutral)
-1:  67% (rounds down)
-2:  50%
-3:  40%
-4:  33%
-5:  29%
-6:  25%
```

### 2.4 Example Calculation

**Scenario:** Charmander (Lv. 5) uses **Ember** (Fire, 40 power, Special) against Bulbasaur (Grass/Poison)

```
Attack Stats:
- Charmander: Sp. Atk = 50 (base 60, no EV/IV yet)
- Bulbasaur: Sp. Def = 49 (base 65, no EV/IV yet)

Base Damage = floor( floor( floor(2 × 5 / 5 + 2) × 40 × 50 / 49 ) / 50 + 2 )
            = floor( floor( floor(4) × 40 × 50 / 49 ) / 50 + 2 )
            = floor( floor(4 × 40 × 50 / 49) / 50 + 2 )
            = floor( floor(162.24) / 50 + 2 )
            = floor( 162 / 50 + 2 )
            = floor( 3.24 + 2 )
            = floor(5.24)
            = 5

Type Effectiveness:
- Fire vs Grass = 2.0x (super-effective)
- Fire vs Poison = 1.0x (normal)
- Combined = 2.0x

STAB:
- Charmander is Fire-type, move is Fire-type
- STAB = 1.5x

Critical Hit:
- 1/16 chance (6.25%)
- Let's assume no critical hit = 1.0x

Random Multiplier:
- Assume 0.92x

Final Damage = 5 × 2.0 × 1.5 × 1.0 × 0.92
            = 5 × 2.76
            = 13.8
            ≈ 13 damage (rounded down)

Bulbasaur's remaining HP:
- Base HP at Lv. 5 = 21
- After 13 damage = 8 HP remaining
```

---

## 3. Weather & Field Effects

### 3.1 Weather Effects

| Weather | Duration | Effects |
|---------|----------|---------|
| **Sunny Day** | 5 turns | Fire moves +50%, Water moves -50%, solarbeam instant, solar power ability +50% |
| **Rain** | 5 turns | Water moves +50%, Fire moves -50%, Thunder 100% accuracy, rain dish heals 1/8 |
| **Sandstorm** | 5 turns | Damages all Pokémon except Rock/Ground/Steel for 1/8 HP, Rock moves +50%, sandstream triggers |
| **Hail** | 5 turns | Damages all Pokémon except Ice for 1/8 HP, Ice moves +50%, blizzard 100% accuracy |
| **Trick Room** | 5 turns | Reverses Speed order (lowest Speed acts first) |

### 3.2 Ability Weather Triggers

| Ability | Triggers | Duration |
|---------|----------|----------|
| **Drought** | Summons Sunny Day | 8 turns (infinite if user in battle) |
| **Drizzle** | Summons Rain | 8 turns (infinite if user in battle) |
| **Sand Stream** | Summons Sandstorm | 8 turns (infinite if user in battle) |
| **Snow Warning** | Summons Hail | 8 turns (infinite if user in battle) |

### 3.3 Terrain Effects (Introduced Gen VI+, not in Gen III)

> **Note:** Terrain effects are Gen VI+ only. Gen III has weather only.

---

## 4. Trainer AI Decision Trees

### 4.1 Gym Leader AI (Example: Brawly - Fighting-type)

```
BRAWLY_TEAM = [
  Makuhita (Lv. 16),
  Meditite (Lv. 16)
]

BRAWLY_AI_DECISION_TREE:
  IF (player_pokemon.current_HP < player_pokemon.max_HP * 0.3):
    // Player is weak
    opponent_move = PRIORITY_MOVE() // Use priority moves (Mach Punch)
  ELSE IF (opponent_pokemon.current_HP < opponent_pokemon.max_HP * 0.5):
    // Opponent is weak, use status move
    opponent_move = STATUS_MOVE() // Leer, Swagger
  ELSE IF (player_pokemon.type RESISTS opponent_pokemon_type):
    // Switch Pokémon
    IF available_switch_pokemon:
      SWITCH_TO(best_counter_pokemon)
  ELSE:
    // Default: use STAB move
    opponent_move = STAB_MOVE()

SWITCH_THRESHOLD: 60% HP remaining
ITEM_USAGE: Full Restore if HP < 50%
```

### 4.2 Rival Battle AI (Example: Brendan - Variable type team)

```
BRENDAN_DECISION_TREE (scales with battle index):
  IF (battle_index < 3):
    // Early game: simple moves
    opponent_move = random_move_from_level_learnset()
  ELSE IF (battle_index == 3):
    // Mid-game: type-aware
    opponent_move = BEST_MOVE_FOR_TYPE_MATCHUP()
  ELSE:
    // Late game: optimized
    opponent_move = OPTIMAL_MOVE(
      damage_calculation,
      type_effectiveness,
      status_condition,
      ability_synergy
    )

ITEM_USAGE:
  - Full Restore if HP < 50%
  - Full Heal if status condition
  - X-Attack before using physical moves
```

### 4.3 Wild Pokémon Behavior

```
WILD_POKEMON_BEHAVIOR:
  1. FIRST_TURN:
     - 70% chance: use random attacking move
     - 20% chance: use status move
     - 10% chance: switch (if can switch)
  
  2. IF (current_HP < max_HP * 0.33):
     - 50% chance: use move
     - 50% chance: ATTEMPT_FLEE()
  
  3. IF (paralyzed or asleep):
     - 25% chance: cannot move (skip turn)
     - 75% chance: move normally
  
  4. STATUS_EFFECTS:
     - Burn: reduce attack power by 50%
     - Poison: no attack power reduction
     - Paralysis: 25% chance to skip turn
     - Sleep: 100% skip turn until woken
```

---

## 5. Item Effects & Usage

### 5.1 Healing Items

| Item | Effect | Type | Cost |
|------|--------|------|------|
| **Potion** | Restores 20 HP | HP Healing | ¥200 |
| **Super Potion** | Restores 50 HP | HP Healing | ¥700 |
| **Hyper Potion** | Restores 200 HP | HP Healing | ¥1,500 |
| **Max Potion** | Restores all HP | HP Healing | ¥2,500 |
| **Full Restore** | Restores all HP, cures status | HP Healing + Status | ¥3,000 |
| **Full Heal** | Cures all status conditions | Status Cure | ¥600 |
| **Antidote** | Cures poison | Status Cure | ¥200 |
| **Burn Heal** | Cures burn | Status Cure | ¥300 |
| **Ice Heal** | Cures freeze | Status Cure | ¥250 |
| **Awakening** | Cures sleep | Status Cure | ¥250 |
| **Paralyze Heal** | Cures paralysis | Status Cure | ¥200 |
| **Full Restore** | Restores all HP & status | Status Cure | ¥3,000 |
| **Ether** | Restores 10 PP to one move | PP Restoration | ¥1,200 |
| **Max Ether** | Restores all PP to one move | PP Restoration | ¥2,000 |
| **Elixir** | Restores 10 PP to all moves | PP Restoration | ¥3,000 |
| **Max Elixir** | Restores all PP to all moves | PP Restoration | ¥4,500 |

### 5.2 Stat-Boosting Items

| Item | Effect | Stat Boosted | Cost |
|------|--------|--------------|------|
| **Protein** | +10 Attack EV | Attack | ¥9,800 |
| **Iron** | +10 Defense EV | Defense | ¥9,800 |
| **Calcium** | +10 Sp. Atk EV | Special Attack | ¥9,800 |
| **Zinc** | +10 Sp. Def EV | Special Defense | ¥9,800 |
| **Carbos** | +10 Speed EV | Speed | ¥9,800 |
| **HP Up** | +10 HP EV | HP | ¥9,800 |
| **X Attack** | +1 Attack (5 turns) | Attack | ¥500 |
| **X Defense** | +1 Defense (5 turns) | Defense | ¥550 |
| **X Sp. Atk** | +1 Sp. Atk (5 turns) | Special Attack | ¥350 |
| **X Sp. Def** | +1 Sp. Def (5 turns) | Special Defense | ¥350 |
| **X Speed** | +1 Speed (5 turns) | Speed | ¥350 |
| **X Accuracy** | +1 Accuracy (5 turns) | Accuracy | ¥300 |

### 5.3 Held Item Effects (Battle)

| Item | Effect | Category |
|------|--------|----------|
| **Leftovers** | Heals 1/8 max HP per turn | Recovery |
| **Assault Vest** | +50% Sp. Def, blocks status moves | Defense |
| **Choice Band** | +50% Attack, locks into one move | Offense |
| **Choice Specs** | +50% Sp. Atk, locks into one move | Offense |
| **Choice Scarf** | +50% Speed, locks into one move | Speed |
| **Life Orb** | +30% damage, takes 10% recoil | Offense |
| **Focus Band** | Prevents KO once (30% chance) | Survival |
| **Eviolite** | +50% Defense & Sp. Def (unevolved only) | Defense |
| **Weakness Policy** | +2 Atk/Sp. Atk if hit by super-effective move | Conditional |
| **Muscle Band** | +10% physical move damage | Offense |
| **Wise Glasses** | +10% special move damage | Offense |

---

## 6. Ability Mechanical Details

### 6.1 Stat-Boosting Abilities

```kotlin
// Example: Blaze ability
const val BLAZE_THRESHOLD = 0.33 // 1/3 HP

fun applyBlazeBoost(pokemon: Pokemon, moveDamage: Int): Int {
    if (pokemon.currentHP / pokemon.maxHP < BLAZE_THRESHOLD && 
        pokemon.attackType == TYPE_FIRE) {
        return (moveDamage * 1.5).toInt() // 50% boost
    }
    return moveDamage
}

// Database entry:
// Blaze: "When this Pokémon is below 1/3 HP, Fire-type moves deal 50% more damage."
```

### 6.2 Field Effect Abilities

```kotlin
// Example: Intimidate ability (lowers opponent Attack on entry)
const val INTIMIDATE_ATTACK_REDUCTION = -1 // One stage

fun onIntimidateEntry(opponentPokemon: Pokemon) {
    opponentPokemon.attackStage += INTIMIDATE_ATTACK_REDUCTION
    EventManager.emit(StatChangedEvent(
        pokemonId = opponentPokemon.id,
        stat = "Attack",
        stage = INTIMIDATE_ATTACK_REDUCTION,
        source = "Intimidate"
    ))
}

// Database entry:
// Intimidate: "When this Pokémon enters battle, lowers the opponent's Attack stat by 1 stage."
```

### 6.3 Weather-Dependent Abilities

```kotlin
// Example: Drought ability (summons sun)
fun onDroughtEntry(weather: WeatherState) {
    weather.current = WEATHER_SUNNY_DAY
    weather.turnsRemaining = 999 // Effectively infinite
    EventManager.emit(WeatherChangedEvent(WEATHER_SUNNY_DAY))
}

// Effect while in battle:
fun applyDroughtModifier(move: Move, weather: WeatherState): Float {
    if (weather.current == WEATHER_SUNNY_DAY) {
        return when (move.type) {
            TYPE_FIRE -> 1.5f   // +50% power
            TYPE_WATER -> 0.5f  // -50% power
            else -> 1.0f
        }
    }
    return 1.0f
}
```

### 6.4 Ability Interaction Table

| Ability | Triggers | Effect | Conflict |
|---------|----------|--------|----------|
| **Blaze** | HP < 1/3 | Fire moves +50% | None |
| **Torrent** | HP < 1/3 | Water moves +50% | None |
| **Overgrow** | HP < 1/3 | Grass moves +50% | None |
| **Intimidate** | On entry | Opponent Atk -1 | Mold Breaker |
| **Static** | On hit (physical) | 30% paralyze opponent | None |
| **Drought** | On entry | Summons sun | Cloud Nine, Air Lock |
| **Drizzle** | On entry | Summons rain | Cloud Nine, Air Lock |
| **Sand Stream** | On entry | Summons sandstorm | Cloud Nine, Air Lock |
| **Pressure** | Always | Opponent moves lose 2 PP | None |
| **Mold Breaker** | Always | Ignores opponent abilities | None |

---

## Summary: Data Expansion

This supplemental document covers:

✅ **Movesets** - Complete level-up moves for Gen 3 starters
✅ **Damage Formulas** - Detailed calculations with examples
✅ **Weather Effects** - How weather modifies battle mechanics
✅ **Trainer AI** - Decision trees for Gym Leaders, Rivals, Wild Pokémon
✅ **Item Effects** - Healing, stat-boosting, and held item mechanics
✅ **Ability Details** - Mechanical explanations with code examples

**Next Steps:**
1. Expand movesets to all 135 Gen III Pokémon
2. Create encounter tables for each route/dungeon
3. Detail Gym Leader team compositions and strategies
4. Document breeding mechanics and egg moves

