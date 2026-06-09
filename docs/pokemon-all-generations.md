# Pokémon - All Generations

> **Comprehensive Pokémon Data for All Pokémon Games**
> **Focus:** Base stats, types, abilities, evolutions, and movesets for every Pokémon

---

## 📁 Table of Contents

1. [Pokémon Data Structure](#1-pokémon-data-structure)
2. [Pokémon List by Generation](#2-pokémon-list-by-generation)
3. [Pokémon Types](#3-pokémon-types)
4. [Pokémon Abilities](#4-pokémon-abilities)
5. [Pokémon Evolution Methods](#5-pokémon-evolution-methods)
6. [Pokémon Stats](#6-pokémon-stats)
7. [Regional Variants](#7-regional-variants)
8. [Mega Evolutions](#8-mega-evolutions)
9. [Gigantamax Forms](#9-gigantamax-forms)
10. [Legendary and Mythical Pokémon](#10-legendary-and-mythical-pokémon)

---

---

## 1. Pokémon Data Structure

Each Pokémon is defined by a **data structure** that includes its **base stats, types, abilities, evolution methods, and movesets**.

### Generation I-II (28-48 bytes per Pokémon)
   Offset | Size (Bytes) | Description | Example (Bulbasaur) |
 |--------|--------------|-------------|---------------------|
 | 0x00 | 1 | Base HP | 45 |
 | 0x01 | 1 | Base Attack | 49 |
 | 0x02 | 1 | Base Defense | 49 |
 | 0x03 | 1 | Base Speed | 45 |
 | 0x04 | 1 | Base Special | 65 |
 | 0x05 | 1 | Type 1 | Grass (0x01) |
 | 0x06 | 1 | Type 2 | Poison (0x04) |
 | 0x07 | 1 | Catch Rate | 45 |
 | 0x08 | 1 | Base EXP | 64 |
 | 0x09 | 2 | Growth Rate | Medium Slow (0x12) |
 | 0x0B | 1 | TM/HM Compatibility | Bitfield |
 | 0x0C | 2 | Front Sprite Pointer | 0x8000 |
 | 0x0E | 2 | Back Sprite Pointer | 0x8020 |
 | 0x10 | 1 | Cry ID | 0x01 |

### Generation III-IX (80-160 bytes per Pokémon)
 | Offset | Size (Bytes) | Description | Example (Treecko) |
 |--------|--------------|-------------|-------------------|
 | 0x00 | 2 | National Pokédex Number | 252 |
 | 0x02 | 1 | Base HP | 40 |
 | 0x03 | 1 | Base Attack | 45 |
 | 0x04 | 1 | Base Defense | 35 |
 | 0x05 | 1 | Base Speed | 70 |
 | 0x06 | 1 | Base Special Attack | 65 |
 | 0x07 | 1 | Base Special Defense | 55 |
 | 0x08 | 1 | Type 1 | Grass (0x01) |
 | 0x09 | 1 | Type 2 | None (0x00) |
 | 0x0A | 1 | Catch Rate | 45 |
 | 0x0B | 1 | Base EXP | 62 |
 | 0x0C | 1 | Growth Rate | Medium Slow (0x05) |
 | 0x0D | 1 | Egg Group 1 | Field (0x05) |
 | 0x0E | 1 | Egg Group 2 | Monster (0x01) |
 | 0x0F | 1 | Gender Ratio | 50% Male/Female (0x20) |
 | 0x10 | 1 | Hatch Steps | 20 (0x14) |
 | 0x11 | 1 | Friendship Base | 50 (0x32) |
 | 0x12 | 1 | Ability 1 | Overgrow (0x01) |
 | 0x13 | 1 | Ability 2 | None (0x00) |
 | 0x14 | 1 | Hidden Ability | None (0x00) |
 | 0x15 | 1 | Color (Shiny) | 0 (Not Shiny) |
 | 0x16 | 1 | Form | 0 (Default) |
 | 0x17 | 1 | Mega Evolution Flag | 0 (No Mega Evolution) |
 | 0x18 | 1 | Gigantamax Flag | 0 (No Gigantamax) |
 | 0x19 | 1 | Tera Type | Grass (0x01) |

---

---

## 2. Pokémon List by Generation

### Generation I (Kanto)

#### Starter Pokémon
 | Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Spc) | Evolution Line | Notes |
 |---------|------|----------------------------------|----------------|-------|
 | Bulbasaur | Grass/Poison | 45/49/49/45/65 | Bulbasaur → Ivysaur → Venusaur | First starter Pokémon. |
 | Charmander | Fire | 39/52/43/65/50 | Charmander → Charmeleon → Charizard | Fire-type starter. |
 | Squirtle | Water | 44/48/65/43/50 | Squirtle → Wartortle → Blastoise | Water-type starter. |

#### Legendary Pokémon
 | Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Spc) | Location | Notes |
 |---------|------|----------------------------------|----------|-------|
 | Articuno | Ice/Flying | 90/85/100/85/125 | Seafoam Islands | Freeze-type legendary. |
 | Zapdos | Electric/Flying | 90/90/85/100/125 | Power Plant | Electric-type legendary. |
 | Moltres | Fire/Flying | 90/100/90/90/125 | Victory Road | Fire-type legendary. |
 | Mewtwo | Psychic | 106/110/90/130/154 | Cerulean Cave | Psychic-type legendary, clone of Mew. |
 | Mew | Psychic | 100/100/100/100/100 | Event | Mythical Pokémon, ancestor of all Pokémon. |

---

### Generation II (Johto)

#### Starter Pokémon
 | Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
 |---------|------|--------------------------------------------|----------------|-------|
 | Chikorita | Grass | 45/49/65/45/49/65 | Chikorita → Bayleef → Meganium | First Grass-type starter. |
 | Cyndaquil | Fire | 39/52/43/65/60/50 | Cyndaquil → Quilava → Typhlosion | Fire-type starter. |
 | Totodile | Water | 50/65/64/43/44/48 | Totodile → Croconaw → Feraligatr | Water-type starter. |

#### Legendary Pokémon
 | Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
 |---------|------|--------------------------------------------|----------|-------|
 | Raikou | Electric | 90/85/75/115/115/100 | Roaming | Thunder legendary. |
 | Entei | Fire | 115/115/85/100/90/75 | Roaming | Volcano legendary. |
 | Suicune | Water | 100/75/115/85/90/115 | Roaming | Aurora legendary. |
 | Lugia | Psychic/Flying | 106/90/130/110/90/154 | Whirl Islands | Guardian of the Sea, trio master. |
 | Ho-Oh | Fire/Flying | 106/130/90/90/110/154 | Tin Tower | Guardian of the Skies, trio master. |
 | Celebi | Psychic/Grass | 100/100/100/100/100/100 | Ilex Forest (Event) | Time Travel Pokémon, Mythical. |

---

### Generation III (Hoenn)

#### Starter Pokémon
 | Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
 |---------|------|--------------------------------------------|----------------|-------|
 | Treecko | Grass | 40/45/35/70/65/55 | Treecko → Grovyle → Sceptile | Wood Gecko Pokémon. |
 | Torchic | Fire | 45/60/40/50/70/50 | Torchic → Combusken → Blaziken | Chick Pokémon. |
 | Mudkip | Water | 50/70/50/40/50/50 | Mudkip → Marshtomp → Swampert | Mud Fish Pokémon. |

#### Legendary Pokémon
 | Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
 |---------|------|--------------------------------------------|----------|-------|
 | Regirock | Rock | 80/100/200/50/50/100 | Desert Ruins | Rock Golem Pokémon, sealed away. |
 | Regice | Ice | 80/50/100/50/100/200 | Island Cave | Iceberg Pokémon, sealed away. |
 | Registeel | Steel | 80/75/150/50/75/150 | Ancient Tomb | Iron Pokémon, sealed away. |
 | Latias | Dragon/Psychic | 80/80/90/110/110/130 | Southern Island | Eon Pokémon, roams Hoenn. |
 | Latios | Dragon/Psychic | 80/90/80/110/130/110 | Southern Island | Eon Pokémon, roams Hoenn. |
 | Kyogre | Water | 100/100/90/90/150/140 | Cave of Origin | Sea Basin Pokémon, weather trio. |
 | Groudon | Ground | 100/150/140/90/100/90 | Cave of Origin | Continent Pokémon, weather trio. |
 | Rayquaza | Dragon/Flying | 105/150/90/95/150/90 | Sky Pillar | Sky High Pokémon, weather trio master. |

---

## 3. Pokémon Types

Pokémon can have **one or two types**, which determine their **strengths, weaknesses, and resistances**.

### Type List
 | Type | Strong Against | Weak Against | Resistant To | Immune To |
 |------|-----------------|---------------|--------------|-----------|
 | **Normal** | - | Rock, Ghost, Steel | - | Ghost |
 | **Fire** | Grass, Ice, Bug, Steel | Water, Ground, Rock | Fire, Grass, Ice, Bug, Steel, Fairy | - |
 | **Water** | Fire, Ground, Rock | Electric, Grass | Fire, Water, Ice, Steel | - |
 | **Electric** | Water, Flying | Ground | Electric, Flying, Steel | - |
 | **Grass** | Water, Ground, Rock | Fire, Ice, Poison, Flying, Bug | Water, Electric, Grass, Ground | - |
 | **Ice** | Grass, Ground, Flying, Dragon | Fire, Fighting, Rock, Steel | Ice | - |
 | **Fighting** | Normal, Ice, Rock, Dark, Steel | Flying, Psychic, Fairy | Bug, Rock, Dark | - |
 | **Poison** | Grass, Fairy | Ground, Psychic | Grass, Fighting, Poison, Bug, Fairy | Steel |
 | **Ground** | Fire, Electric, Poison, Rock, Steel | Water, Grass, Ice | Poison, Rock | Electric |
 | **Flying** | Grass, Fighting, Bug | Electric, Ice, Rock | Grass, Fighting, Bug | Ground |
 | **Psychic** | Fighting, Poison | Bug, Ghost, Dark | Fighting, Psychic | - |
 | **Bug** | Grass, Psychic, Dark | Fire, Flying, Rock | Grass, Fighting, Ground | - |
 | **Rock** | Fire, Ice, Flying, Bug | Water, Grass, Fighting, Ground, Steel | Normal, Fire, Poison, Flying | - |
 | **Ghost** | Psychic, Ghost | Ghost, Dark | Normal, Fighting, Poison, Bug | Normal, Fighting |
 | **Dragon** | Dragon | Ice, Dragon, Fairy | Fire, Water, Electric, Grass | - |
 | **Dark** | Psychic, Ghost | Fighting, Bug, Fairy | Ghost, Dark | Psychic |
 | **Steel** | Ice, Rock, Fairy | Fire, Fighting, Ground | Normal, Grass, Ice, Flying, Psychic, Bug, Rock, Dragon, Steel, Fairy | Poison |
 | **Fairy** | Fighting, Dark, Dragon | Poison, Steel | Fighting, Bug, Dark | Dragon |

---

## 4. Pokémon Abilities

Abilities are **passive effects** that activate during battle.

### Stat Boost Abilities
 | Ability | Description | Example Pokémon |
 |---------|-------------|-----------------|
 | Blaze | Boosts Fire-type moves when HP is low. | Charmander, Charmeleon, Charizard |
 | Torrent | Boosts Water-type moves when HP is low. | Squirtle, Wartortle, Blastoise |
 | Overgrow | Boosts Grass-type moves when HP is low. | Bulbasaur, Ivysaur, Venusaur |

### Status Immunity Abilities
 | Ability | Description | Example Pokémon |
 |---------|-------------|-----------------|
 | Limber | Prevents Paralysis. | Mr. Mime, Jynx |
 | Insomnia | Prevents Sleep. | Drowzee, Hypno |
 | Immunity | Prevents Poison. | Snorlax, Zigzagoon |

### Weather Abilities
 | Ability | Description | Example Pokémon |
 |---------|-------------|-----------------|
 | Drought | Summons sunny weather. | Groudon, Torkoal |
 | Drizzle | Summons rain. | Kyogre, Pelipper |
 | Sand Stream | Summons a sandstorm. | Tyranitar, Hippowdon |

---

## 5. Pokémon Evolution Methods

Pokémon can evolve through various methods.

### Level-Up Evolution
 | Method | Description | Example Pokémon |
 |--------|-------------|-----------------|
 | Level-Up | Evolves at a specific level. | Pidgey → Pidgeotto (Lv. 18) |
 | Level-Up with Friendship | Evolves at a specific level with high friendship. | Golbat → Crobat (Lv. 22 + Friendship) |

### Stone Evolution
 | Stone | Evolves | Example Pokémon |
 |-------|---------|-----------------|
 | Fire Stone | Fire-type Pokémon | Vulpix → Ninetales |
 | Water Stone | Water-type Pokémon | Staryu → Starmie |

### Trade Evolution
 | Method | Description | Example Pokémon |
 |--------|-------------|-----------------|
 | Trade | Evolves when traded. | Machoke → Machamp |
 | Trade with Held Item | Evolves when traded while holding an item. | Poliwhirl → Politoed (King’s Rock) |

---

## 6. Pokémon Stats

Pokémon have **6 base stats** that determine their strength in battle.

### Base Stat Ranges
 | Stat | Minimum | Maximum | Example Pokémon (Max) |
 |------|---------|---------|----------------------|
 | HP | 1 (Shedinja) | 255 (Blissey) | Blissey |
 | Attack | 5 (Shuckle) | 190 (Rampardos, Kartana) | Rampardos, Kartana |
 | Defense | 5 (Shuckle) | 230 (Shuckle, Steelix) | Shuckle, Steelix |
 | Speed | 5 (Shuckle) | 200 (Regieleki, Deoxys) | Regieleki, Deoxys |
 | Special Attack | 10 (Shuckle) | 194 (Deoxys) | Deoxys |
 | Special Defense | 10 (Shuckle) | 230 (Shuckle, Blissey) | Shuckle, Blissey |

---

## 7. Regional Variants

### Alolan Variants (Generation VII)
 | Pokémon | Type (Original) | Type (Alolan) | Differences |
 |---------|------------------|---------------|-------------|
 | Rattata | Normal | Dark/Normal | Dark-type, evolves at night. |
 | Raticate | Normal | Dark/Normal | Dark-type, higher Speed. |
 | Raichu | Electric | Electric/Psychic | Psychic-type, rides tail like a surfboard. |

### Galarian Variants (Generation VIII)
 | Pokémon | Type (Original) | Type (Galarian) | Differences |
 |---------|------------------|----------------|-------------|
 | Meowth | Normal | Steel | Steel-type, higher Defense. |
 | Ponyt | Normal | Psychic | Psychic-type, evolves into Rapidash. |

### Hisuian Variants (Legends: Arceus)
 | Pokémon | Type (Original) | Type (Hisuian) | Differences |
 |---------|------------------|----------------|-------------|
 | Growlithe | Fire | Fire/Rock | Rock-type, higher Defense. |
 | Arcanine | Fire | Fire/Rock | Rock-type, higher Defense. |

### Paldean Variants (Generation IX)
 | Pokémon | Type (Original) | Type (Paldean) | Differences |
 |---------|------------------|----------------|-------------|
 | Wooper | Water/Ground | Poison/Ground | Poison-type, evolves into Clodsire. |

---

## 8. Mega Evolutions

Mega Evolutions are **temporary powerful forms** that Pokémon can take during battle.
 | Pokémon | Mega Evolution | Type | Base Stat Changes | Ability | Notes |
 |---------|-----------------|------|-------------------|---------|-------|
 | Venusaur | Mega Venusaur | Grass/Poison | +30 HP, +20 Atk, +40 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Thick Fat | Gains Thick Fat ability. |
 | Charizard | Mega Charizard X | Fire/Dragon | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Tough Claws | Gains Dragon type, Tough Claws ability. |

---

## 9. Gigantamax Forms

Gigantamax Forms are **unique forms** that certain Pokémon can take when they **Gigantamax** during battle.
 | Pokémon | Gigantamax Form | Type | G-Max Move | Effect |
 |---------|------------------|------|------------|--------|
 | Charizard | Gigantamax Charizard | Fire/Flying | G-Max Wildfire | Deals damage for 4 turns. |
 | Pikachu | Gigantamax Pikachu | Electric | G-Max Volt Crash | Paralyzes all opponents. |

---
## 10. Legendary and Mythical Pokémon

### Generation I (Kanto)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Articuno | Ice/Flying | Legendary | Freeze-type legendary, roams Kanto. |
 | Mewtwo | Psychic | Legendary | Psychic-type legendary, clone of Mew. |

### Generation II (Johto)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Raikou | Electric | Legendary | Thunder legendary, roams Johto. |
 | Celebi | Psychic/Grass | Mythical | Time Travel Pokémon, event-only. |

### Generation III (Hoenn)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Kyogre | Water | Legendary | Sea Basin Pokémon, weather trio. |
 | Rayquaza | Dragon/Flying | Legendary | Sky High Pokémon, weather trio master. |

### Generation IV (Sinnoh)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Dialga | Steel/Dragon | Legendary | Temporal Pokémon, time controller. |
 | Arceus | Normal | Mythical | Alpha Pokémon, event-only, Multitype. |

### Generation V (Unova)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Reshiram | Dragon/Fire | Legendary | Vast White Pokémon, Tao Trio. |
 | Zekrom | Dragon/Electric | Legendary | Vast Black Pokémon, Tao Trio. |

### Generation VI (Kalos)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Xerneas | Fairy | Legendary | Life Pokémon, Aura Trio. |
 | Yveltal | Dark/Flying | Legendary | Destruction Pokémon, Aura Trio. |

### Generation VII (Alola)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Solgaleo | Psychic/Steel | Legendary | Sunne Pokémon, Ultra Beast hunter. |
 | Lunala | Psychic/Ghost | Legendary | Moone Pokémon, Ultra Beast hunter. |

### Generation VIII (Galar)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Zacian | Fairy/Steel | Legendary | Warrior Pokémon, Hero of Many Battles. |
 | Zamazenta | Fighting/Steel | Legendary | Warrior Pokémon, Hero of Many Battles. |

### Generation IX (Paldea)
 | Pokémon | Type | Category | Notes |
 |---------|------|----------|-------|
 | Koraidon | Fighting/Dragon | Legendary | Ancient Pokémon, Ride Pokémon. |
 | Miraidon | Electric/Dragon | Legendary | Ancient Pokémon, Ride Pokémon. |
