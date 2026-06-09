# Pokémon - All Generations

> **Comprehensive Pokémon Data for All Generations**
> **Focus:** Base stats, types, abilities, evolutions, and movesets for every Pokémon

---

## 📁 Table of Contents

1. [Pokémon Data Structure](#1-pokémon-data-structure)
2. [Pokémon List by Generation](#2-pokémon-list-by-generation)
   - [Generation I (Kanto)](#generation-i-kanto)
   - [Generation II (Johto)](#generation-ii-johto)
   - [Generation III (Hoenn)](#generation-iii-hoenn)
   - [Generation IV (Sinnoh)](#generation-iv-sinnoh)
   - [Generation V (Unova)](#generation-v-unova)
   - [Generation VI (Kalos)](#generation-vi-kalos)
   - [Generation VII (Alola)](#generation-vii-alola)
   - [Generation VIII (Galar)](#generation-viii-galar)
   - [Generation IX (Paldea)](#generation-ix-paldea)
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

Each Pokémon is defined by a **data structure** that includes its **base stats, types, abilities, evolution methods, and movesets**. Below is the **Pokémon data structure** for each generation:

---

### Generation I-II (28-48 bytes per Pokémon)

| Offset | Size (Bytes) | Description | Example (Bulbasaur) |
|--------|--------------|-------------|---------------------|
| `0x00` | 1 | Base HP | 45 |
| `0x01` | 1 | Base Attack | 49 |
| `0x02` | 1 | Base Defense | 49 |
| `0x03` | 1 | Base Speed | 45 |
| `0x04` | 1 | Base Special | 65 |
| `0x05` | 1 | Type 1 | Grass (0x01) |
| `0x06` | 1 | Type 2 | Poison (0x04) |
| `0x07` | 1 | Catch Rate | 45 |
| `0x08` | 1 | Base EXP | 64 |
| `0x09` | 2 | Growth Rate | Medium Slow (0x12) |
| `0x0B` | 1 | TM/HM Compatibility | Bitfield |
| `0x0C` | 2 | Front Sprite Pointer | 0x8000 |
| `0x0E` | 2 | Back Sprite Pointer | 0x8020 |
| `0x10` | 1 | Cry ID | 0x01 |

---

### Generation III-IX (80-160 bytes per Pokémon)

| Offset | Size (Bytes) | Description | Example (Treecko) |
|--------|--------------|-------------|-------------------|
| `0x00` | 2 | National Pokédex Number | 252 |
| `0x02` | 1 | Base HP | 40 |
| `0x03` | 1 | Base Attack | 45 |
| `0x04` | 1 | Base Defense | 35 |
| `0x05` | 1 | Base Speed | 70 |
| `0x06` | 1 | Base Special Attack | 65 |
| `0x07` | 1 | Base Special Defense | 55 |
| `0x08` | 1 | Type 1 | Grass (0x01) |
| `0x09` | 1 | Type 2 | None (0x00) |
| `0x0A` | 1 | Catch Rate | 45 |
| `0x0B` | 1 | Base EXP | 62 |
| `0x0C` | 1 | Growth Rate | Medium Slow (0x05) |
| `0x0D` | 1 | Egg Group 1 | Field (0x05) |
| `0x0E` | 1 | Egg Group 2 | Monster (0x01) |
| `0x0F` | 1 | Gender Ratio | 50% Male/Female (0x20) |
| `0x10` | 1 | Hatch Steps | 20 (0x14) |
| `0x11` | 1 | Friendship Base | 50 (0x32) |
| `0x12` | 1 | Ability 1 | Overgrow (0x01) |
| `0x13` | 1 | Ability 2 | None (0x00) |
| `0x14` | 1 | Hidden Ability | None (0x00) |
| `0x15` | 1 | Color (Shiny) | 0 (Not Shiny) |
| `0x16` | 1 | Form | 0 (Default) |
| `0x17` | 1 | Mega Evolution Flag | 0 (No Mega Evolution) |
| `0x18` | 1 | Gigantamax Flag | 0 (No Gigantamax) |
| `0x19` | 1 | Tera Type | Grass (0x01) |

---

---

## 2. Pokémon List by Generation

---

### Generation I (Kanto)

Generation I introduced **151 Pokémon**, the original roster of the Pokémon franchise. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Spc) | Evolution Line | Notes |
|---------|------|----------------------------------|----------------|-------|
| Bulbasaur | Grass/Poison | 45/49/49/45/65 | Bulbasaur → Ivysaur → Venusaur | First starter Pokémon. |
| Charmander | Fire | 39/52/43/65/50 | Charmander → Charmeleon → Charizard | Fire-type starter. |
| Squirtle | Water | 44/48/65/43/50 | Squirtle → Wartortle → Blastoise | Water-type starter. |

---

#### Legendary Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Spc) | Location | Notes |
|---------|------|----------------------------------|----------|-------|
| Articuno | Ice/Flying | 90/85/100/85/125 | Seafoam Islands | Freeze-type legendary. |
| Zapdos | Electric/Flying | 90/90/85/100/125 | Power Plant | Electric-type legendary. |
| Moltres | Fire/Flying | 90/100/90/90/125 | Victory Road | Fire-type legendary. |
| Mewtwo | Psychic | 106/110/90/130/154 | Cerulean Cave | Psychic-type legendary, clone of Mew. |
| Mew | Psychic | 100/100/100/100/100 | Event | Mythical Pokémon, ancestor of all Pokémon. |

---

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Spc) | Evolution Line | Notes |
|---------|------|----------------------------------|----------------|-------|
| Pikachu | Electric | 35/55/40/90/50 | Pikachu → Raichu | Electric Mouse Pokémon, mascot of the franchise. |
| Eevee | Normal | 55/55/50/55/65 | Eevee → Vaporeon/Flareon/Jolteon | Evolution Pokémon with 8 possible evolutions. |
| Snorlax | Normal | 160/110/65/30/65 | Munchlax → Snorlax | Sleeping Pokémon, blocks routes. |
| Gengar | Ghost/Poison | 60/65/60/110/130 | Gastly → Haunter → Gengar | Shadow Pokémon, evolves via trade. |
| Dragonite | Dragon/Flying | 91/134/95/80/100 | Dratini → Dragonair → Dragonite | Pseudo-Legendary, final evolution of Dratini. |
| Gyarados | Water/Flying | 95/125/79/81/100 | Magikarp → Gyarados | Atrocious Pokémon, evolves from Magikarp at Lv. 20. |
| Alakazam | Psychic | 55/50/45/120/135 | Abra → Kadabra → Alakazam | Psi Pokémon, evolves via trade. |
| Machamp | Fighting | 90/130/80/55/65 | Machop → Machoke → Machamp | Superpower Pokémon, evolves via trade. |
| Golem | Rock/Ground | 80/120/130/45/55 | Geodude → Graveler → Golem | Megaton Pokémon, evolves via trade. |
| Exeggutor | Grass/Psychic | 95/95/85/55/125 | Exeggcute → Exeggutor | Coconut Pokémon, evolves with Leaf Stone. |

---

---

### Generation II (Johto)

Generation II introduced **100 new Pokémon**, bringing the total to **251**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Chikorita | Grass | 45/49/65/45/49/65 | Chikorita → Bayleef → Meganium | First Grass-type starter. |
| Cyndaquil | Fire | 39/52/43/65/60/50 | Cyndaquil → Quilava → Typhlosion | Fire-type starter. |
| Totodile | Water | 50/65/64/43/44/48 | Totodile → Croconaw → Feraligatr | Water-type starter. |

---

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

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Marill | Water/Fairy | 70/20/50/40/20/50 | Marill → Azumarill | Aquamouse Pokémon, pre-evolution of Azumarill. |
| Togepi | Fairy | 35/20/65/20/40/65 | Togepi → Togetic | Spike Ball Pokémon, baby Pokémon. |
| Tyrogue | Fighting | 35/35/35/35/35/35 | Tyrogue → Hitmonlee/Hitmonchan/Hitmontop | Scuffle Pokémon, evolves based on stats. |
| Scizor | Bug/Steel | 70/130/100/65/55/80 | Scyther → Scizor | Pincer Pokémon, evolves with Metal Coat. |
| Steelix | Steel/Ground | 75/85/200/30/55/65 | Onix → Steelix | Iron Snake Pokémon, evolves with Metal Coat. |
| Crobat | Poison/Flying | 85/90/80/130/70/80 | Zubat → Golbat → Crobat | Bat Pokémon, evolves with high friendship. |
| Espeon | Psychic | 65/65/60/110/130/95 | Eevee → Espeon | Sun Pokémon, evolves with high friendship during the day. |
| Umbreon | Dark | 95/65/110/60/60/110 | Eevee → Umbreon | Moonlight Pokémon, evolves with high friendship at night. |
| Kingdra | Water/Dragon | 75/95/95/85/95/95 | Horsea → Seadra → Kingdra | Dragon Pokémon, evolves with Dragon Scale. |
| Blissey | Normal | 255/10/10/55/75/135 | Chansey → Blissey | Happiness Pokémon, evolves with high friendship. |
| Houndoom | Dark/Fire | 75/90/50/95/110/80 | Houndour → Houndoom | Dark Pokémon, evolves at Lv. 24. |

---

---

### Generation III (Hoenn)

Generation III introduced **135 new Pokémon**, bringing the total to **386**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Treecko | Grass | 40/45/35/70/65/55 | Treecko → Grovyle → Sceptile | Wood Gecko Pokémon. |
| Torchic | Fire | 45/60/40/50/70/50 | Torchic → Combusken → Blaziken | Chick Pokémon. |
| Mudkip | Water | 50/70/50/40/50/50 | Mudkip → Marshtomp → Swampert | Mud Fish Pokémon. |

---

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
| Jirachi | Steel/Psychic | 100/100/100/100/100/100 | Forbidden Forest (Event) | Wish Pokémon, Mythical. |
| Deoxys | Psychic | 50/150/50/150/150/50 | Birth Island (Event) | DNA Pokémon, Mythical, multiple forms. |

---

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Wailord | Water | 170/90/45/60/90/45 | Wailmer → Wailord | Float Whale Pokémon, largest Pokémon by height. |
| Gardevoir | Psychic/Fairy | 68/85/65/80/125/115 | Ralts → Kirlia → Gardevoir | Embrace Pokémon, Mega Evolution available. |
| Sableye | Dark/Ghost | 50/75/75/50/65/65 | Sableye | Darkness Pokémon, no weaknesses in Gen III. |
| Aggron | Steel/Rock | 70/110/180/50/60/60 | Aron → Lairon → Aggron | Iron Armor Pokémon, Mega Evolution available. |
| Flygon | Ground/Dragon | 80/100/80/100/80/80 | Trapinch → Vibrava → Flygon | Mystic Pokémon, first Dragon/Ground-type. |
| Breloom | Grass/Fighting | 60/130/80/70/60/60 | Shroomish → Breloom | Mushroom Pokémon, Spore + Focus Punch combo. |
| Slaking | Normal | 150/160/100/100/95/65 | Slakoth → Vigoroth → Slaking | Lazy Pokémon, Truant ability. |
| Absol | Dark | 65/130/60/75/75/60 | Absol | Disaster Pokémon, warns of disasters. |
| Milotic | Water | 95/60/79/81/100/125 | Feebas → Milotic | Tender Pokémon, evolves with high Beauty condition. |
| Metagross | Steel/Psychic | 80/135/130/70/95/90 | Beldum → Metang → Metagross | Iron Leg Pokémon, pseudo-Legendary, Mega Evolution available. |

---

---

### Generation IV (Sinnoh)

Generation IV introduced **107 new Pokémon**, bringing the total to **493**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Turtwig | Grass | 55/68/64/31/45/55 | Turtwig → Grotle → Torterra | Tiny Leaf Pokémon. |
| Chimchar | Fire | 44/58/44/61/58/44 | Chimchar → Monferno → Infernape | Chimp Pokémon. |
| Piplup | Water | 53/51/53/40/61/56 | Piplup → Prinplup → Empoleon | Penguin Pokémon. |

---

#### Legendary Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
|---------|------|--------------------------------------------|----------|-------|
| Uxie | Psychic | 70/70/130/95/70/130 | Acuity Lakefront | Knowledge Pokémon, lake guardian. |
| Mesprit | Psychic | 80/105/105/80/105/105 | Verity Lakefront | Emotion Pokémon, lake guardian. |
| Azelf | Psychic | 75/125/70/115/125/70 | Valor Lakefront | Willpower Pokémon, lake guardian. |
| Dialga | Steel/Dragon | 100/120/120/90/150/100 | Spear Pillar | Temporal Pokémon, time controller. |
| Palkia | Water/Dragon | 90/120/100/100/150/120 | Spear Pillar | Spatial Pokémon, space controller. |
| Giratina | Ghost/Dragon | 150/100/120/90/100/120 | Distortion World | Renegade Pokémon, dimension controller. |
| Heatran | Fire/Steel | 91/90/106/77/130/106 | Stark Mountain | Flame Pokémon, unique Fire/Steel type. |
| Regigigas | Normal | 110/160/110/100/80/110 | Snowpoint Temple | Colossal Pokémon, Slow Start ability. |
| Cresselia | Psychic | 120/70/120/85/75/130 | Fullmoon Island (Event) | Lunar Pokémon, Mythical. |
| Phione | Water | 80/80/80/80/80/80 | Seabreacher Path (Event) | Sea Guardian Pokémon, Mythical. |
| Manaphy | Water | 100/100/100/100/100/100 | Pokémon Ranger (Event) | Seafaring Pokémon, Mythical. |
| Darkrai | Dark | 70/90/90/125/135/90 | Newmoon Island (Event) | Pitch-Black Pokémon, Mythical. |
| Shaymin | Grass | 100/100/100/100/100/100 | Flower Paradise (Event) | Gratitude Pokémon, Mythical, Sky Forme. |
| Arceus | Normal | 120/120/120/120/120/120 | Hall of Origin (Event) | Alpha Pokémon, Mythical, Multitype. |

---

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Lucario | Fighting/Steel | 70/110/70/90/115/70 | Riolu → Lucario | Aura Pokémon, evolves with high friendship during the day. |
| Garchomp | Dragon/Ground | 108/130/95/102/80/85 | Gible → Gabite → Garchomp | Mach Pokémon, pseudo-Legendary, Mega Evolution available. |
| Staraptor | Normal/Flying | 85/120/70/100/50/60 | Starly → Staravia → Staraptor | Predator Pokémon, final evolution of Starly. |
| Infernape | Fire/Fighting | 76/104/71/108/104/71 | Chimchar → Monferno → Infernape | Blaze Pokémon, final evolution of Chimchar. |
| Empoleon | Water/Steel | 84/86/100/60/111/101 | Piplup → Prinplup → Empoleon | Emperor Pokémon, final evolution of Piplup. |
| Roserade | Grass/Poison | 60/70/55/90/125/105 | Budew → Roselia → Roserade | Bouquet Pokémon, evolves with Shiny Stone. |
| Weavile | Dark/Ice | 70/120/65/125/45/85 | Sneasel → Weavile | Sharp Claw Pokémon, evolves with Razor Claw at night. |
| Mamoswine | Ice/Ground | 110/130/80/80/70/60 | Swinub → Piloswine → Mamoswine | Twin Tusk Pokémon, evolves with Ancient Power. |
| Gallade | Psychic/Fighting | 68/125/65/80/65/115 | Ralts → Kirlia → Gallade | Blade Pokémon, evolves with Dawn Stone. |
| Froslass | Ice/Ghost | 70/80/70/110/80/70 | Snorunt → Froslass | Snow Land Pokémon, evolves with Dawn Stone. |
| Dusknoir | Ghost | 45/100/135/45/65/135 | Dusclops → Dusknoir | Gripper Pokémon, evolves with Dusk Stone. |
| Toxicroak | Poison/Fighting | 83/106/65/85/86/65 | Croagunk → Toxicroak | Toxic Mouth Pokémon, evolves at Lv. 37. |

---

---

### Generation V (Unova)

Generation V introduced **156 new Pokémon**, bringing the total to **649**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Snivy | Grass | 45/45/55/63/45/55 | Snivy → Servine → Serperior | Vine Pokémon. |
| Tepig | Fire | 65/63/45/45/45/45 | Tepig → Pignite → Emboar | Fire Pig Pokémon. |
| Oshawott | Water | 55/55/45/45/63/45 | Oshawott → Dewott → Samurott | Sea Otter Pokémon. |

---

#### Legendary Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
|---------|------|--------------------------------------------|----------|-------|
| Cobalion | Steel/Fighting | 91/90/129/108/90/72 | Mistralton Cave | Iron Will Pokémon, Swords of Justice. |
| Terrakion | Rock/Fighting | 91/129/90/108/72/90 | Victory Road | Caerulean Pokémon, Swords of Justice. |
| Virizion | Grass/Fighting | 91/90/72/108/90/129 | Pinwheel Forest | Verdant Pokémon, Swords of Justice. |
| Tornadus | Flying | 79/115/70/111/125/80 | Mistralton Cave | Cyclone Pokémon, Forces of Nature. |
| Thundurus | Electric/Flying | 79/115/70/111/125/80 | Mistralton Cave | Bolt Strike Pokémon, Forces of Nature. |
| Landorus | Ground/Flying | 89/125/80/101/115/80 | Mistralton Cave | Abundance Pokémon, Forces of Nature. |
| Reshiram | Dragon/Fire | 100/120/100/90/150/120 | N’s Castle | Vast White Pokémon, Tao Trio. |
| Zekrom | Dragon/Electric | 100/150/120/90/120/100 | N’s Castle | Vast Black Pokémon, Tao Trio. |
| Kyurem | Dragon/Ice | 125/130/90/95/130/90 | Giant Chasm | Boundary Pokémon, Tao Trio master. |
| Genesect | Bug/Steel | 71/120/95/99/120/95 | Giant Chasm (Event) | Paleozoic Pokémon, Mythical, Drive forms. |
| Meloetta | Normal/Psychic | 100/77/77/90/128/128 | Café Sonata (Event) | Melody Pokémon, Mythical, Pirouette Forme. |

---

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Zoroark | Dark | 60/105/60/105/120/60 | Zorua → Zoroark | Illusion Fox Pokémon, evolves at Lv. 30. |
| Haxorus | Dragon | 76/147/90/97/60/70 | Axew → Fraxure → Haxorus | Axe Jaw Pokémon, pseudo-Legendary. |
| Chandelure | Ghost/Fire | 60/55/90/80/145/90 | Litwick → Lampent → Chandelure | Luring Pokémon, evolves with Dusk Stone. |
| Volcarona | Bug/Fire | 85/60/65/100/135/105 | Larvesta → Volcarona | Sun Pokémon, evolves at Lv. 59. |
| Serperior | Grass | 75/75/95/113/75/95 | Snivy → Servine → Serperior | Regal Pokémon, final evolution of Snivy. |
| Emboar | Fire/Fighting | 110/123/65/65/100/65 | Tepig → Pignite → Emboar | Mega Fire Pig Pokémon, final evolution of Tepig. |
| Samurott | Water | 95/100/85/70/108/70 | Oshawott → Dewott → Samurott | Shell Armor Pokémon, final evolution of Oshawott. |
| Reuniclus | Psychic | 110/65/75/30/125/85 | Solosis → Duosion → Reuniclus | Cell Pokémon, evolves at Lv. 50. |
| Vanilluxe | Ice | 71/95/85/59/110/95 | Vanillite → Vanillish → Vanilluxe | Snowstorm Pokémon, evolves at Lv. 47. |
| Escavalier | Bug/Steel | 70/135/105/20/60/105 | Karrablast → Escavalier | Cavalry Pokémon, evolves via trade with Shelmet. |
| Accelgor | Bug | 80/70/40/145/100/60 | Shelmet → Accelgor | Shell Out Pokémon, evolves via trade with Karrablast. |

---

---

### Generation VI (Kalos)

Generation VI introduced **72 new Pokémon**, bringing the total to **721**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Chespin | Grass | 56/61/65/38/45/47 | Chespin → Quilladin → Chesnaught | Spiny Nut Pokémon. |
| Fennekin | Fire | 40/45/40/60/62/63 | Fennekin → Braixen → Delphox | Fox Pokémon. |
| Froakie | Water | 41/56/40/71/62/48 | Froakie → Frogadier → Greninja | Frog Pokémon. |

---

#### Legendary Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
|---------|------|--------------------------------------------|----------|-------|
| Xerneas | Fairy | 126/131/95/99/131/98 | Team Flare Secret HQ | Life Pokémon, Aura Trio. |
| Yveltal | Dark/Flying | 126/131/95/99/131/98 | Team Flare Secret HQ | Destruction Pokémon, Aura Trio. |
| Zygarde | Dragon/Ground | 108/100/121/95/81/95 | Terminus Cave | Order Pokémon, Aura Trio master. |
| Diancie | Rock/Fairy | 50/100/150/50/100/150 | Diamond Domain (Event) | Jewel Pokémon, Mythical, Mega Evolution available. |
| Hoopa | Psychic/Ghost | 80/110/60/70/150/130 | Hoopa’s Lair (Event) | Mischief Pokémon, Mythical, Hoopa Unbound. |
| Volcanion | Fire/Water | 80/110/120/70/130/90 | Steam Chamber (Event) | Steam Pokémon, Mythical. |

---

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Greninja | Water/Dark | 72/95/67/122/103/71 | Froakie → Frogadier → Greninja | Ninja Pokémon, final evolution of Froakie, Ash-Greninja form. |
| Talonflame | Fire/Flying | 66/81/71/126/74/69 | Fletchling → Fletchinder → Talonflame | Scorching Pokémon, evolves at Lv. 35. |
| Goodra | Dragon | 90/100/70/80/110/150 | Goomy → Sliggoo → Goodra | Dragon Pokémon, evolves at Lv. 50 in rain. |
| Hawlucha | Fighting/Flying | 78/92/75/118/74/63 | Hawlucha | Wrestling Pokémon, no evolution. |
| Aegislash | Steel/Ghost | 60/50/150/50/150/150 | Honedge → Doublade → Aegislash | Sword Pokémon, evolves with Dusk Stone. |
| Sylveon | Fairy | 95/65/65/60/110/130 | Eevee → Sylveon | Intertwining Pokémon, evolves with high friendship and knowing a Fairy-type move. |
| Trevenant | Ghost/Grass | 85/110/76/56/65/82 | Phantump → Trevenant | Elder Tree Pokémon, evolves at Lv. 47. |
| Noivern | Flying/Dragon | 85/70/80/123/97/80 | Noibat → Noivern | Sound Wave Pokémon, evolves at Lv. 48. |
| Klefki | Steel/Fairy | 57/80/91/75/80/87 | Klefki | Key Ring Pokémon, no evolution. |
| Tyrantrum | Rock/Dragon | 82/113/119/71/69/59 | Tyrunt → Tyrantrum | Despot Pokémon, evolves at Lv. 39 during the day. |
| Aurorus | Rock/Ice | 123/77/72/58/99/92 | Amaura → Aurorus | Tundra Pokémon, evolves at Lv. 39 at night. |

---

---

### Generation VII (Alola)

Generation VII introduced **81 new Pokémon**, bringing the total to **802**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Rowlet | Grass/Flying | 68/55/55/42/50/50 | Rowlet → Dartrix → Decidueye | Grass Quill Pokémon. |
| Litten | Fire | 45/65/40/70/60/40 | Litten → Torracat → Incineroar | Fire Cat Pokémon. |
| Popplio | Water | 50/54/54/40/66/56 | Popplio → Brionne → Primarina | Sea Lion Pokémon. |

---

#### Legendary Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
|---------|------|--------------------------------------------|----------|-------|
| Solgaleo | Psychic/Steel | 137/137/107/97/113/89 | Altars of the Sunne | Sunne Pokémon, Ultra Beast hunter. |
| Lunala | Psychic/Ghost | 137/113/89/97/137/107 | Altars of the Moone | Moone Pokémon, Ultra Beast hunter. |
| Necrozma | Psychic | 97/107/101/79/127/89 | Ten Carat Hill | Prism Pokémon, Ultra Beast, Fusion forms. |
| Tapu Koko | Electric/Fairy | 70/115/85/130/95/75 | Ruins of Conflict | Guardian Deity Pokémon, Island Guardian. |
| Tapu Lele | Psychic/Fairy | 70/85/75/95/130/115 | Ruins of Life | Guardian Deity Pokémon, Island Guardian. |
| Tapu Bulu | Grass/Fairy | 70/130/115/75/85/95 | Ruins of Abundance | Guardian Deity Pokémon, Island Guardian. |
| Tapu Fini | Water/Fairy | 70/75/115/85/95/130 | Ruins of Hope | Guardian Deity Pokémon, Island Guardian. |
| Magearna | Steel/Fairy | 80/95/115/65/130/115 | Aether Paradise (Event) | Artificial Pokémon, Mythical. |
| Marshadow | Fighting/Ghost | 90/125/80/95/90/90 | Mt. Lanakila (Event) | Glutton Pokémon, Mythical. |
| Zeraora | Electric | 88/112/75/143/102/80 | Aether Paradise (Event) | Thunderclap Pokémon, Mythical. |

---

#### Ultra Beasts

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | UB Name | Notes |
|---------|------|--------------------------------------------|---------|-------|
| Nihilego | Rock/Poison | 109/53/47/103/127/131 | UB-01 Symbiont | Parasite Pokémon, first Ultra Beast. |
| Buzzwole | Bug/Fighting | 107/139/136/79/53/53 | UB-02 Beauty | Swollen Pokémon, beefcake Ultra Beast. |
| Pheromosa | Bug/Fighting | 71/137/37/151/137/37 | UB-02 Beauty | Visceral Pokémon, speedster Ultra Beast. |
| Xurkitree | Electric | 83/89/71/99/173/71 | UB-03 Lighting | Glowing Pokémon, electric Ultra Beast. |
| Celesteela | Steel/Flying | 97/101/103/61/107/101 | UB-04 Blaster | Launch Pokémon, defensive Ultra Beast. |
| Kartana | Grass/Steel | 59/181/131/109/59/31 | UB-04 Blaster | Drawn Sword Pokémon, offensive Ultra Beast. |
| Guzzlord | Dark/Dragon | 220/101/53/43/97/53 | UB-04 Blaster | Junkivore Pokémon, tank Ultra Beast. |
| Poipole | Poison | 67/73/67/73/73/67 | UB-05 Glutton | Poison Pin Pokémon, evolves into Naganadel. |
| Naganadel | Poison/Dragon | 73/73/73/121/127/73 | UB-05 Glutton | Poison Pin Pokémon, final evolution of Poipole. |
| Stakataka | Rock/Steel | 61/131/211/13/53/101 | UB-Assembly | Rampart Pokémon, defensive Ultra Beast. |
| Blacephalon | Fire/Ghost | 53/127/107/107/151/79 | UB-Burst | Fireworks Pokémon, explosive Ultra Beast. |

---

#### Regional Variants (Alolan Forms)

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Alolan Rattata | Dark/Normal | 30/56/35/72/25/35 | Rattata → Raticate | Evolves at Lv. 20 at night. |
| Alolan Raticate | Dark/Normal | 75/71/70/77/25/80 | Rattata → Raticate | Dark/Normal-type, Alolan Rattata evolution. |
| Alolan Raichu | Electric/Psychic | 60/85/50/110/95/85 | Pikachu → Raichu | Evolves with Thunder Stone, rides tail like a surfboard. |
| Alolan Sandshrew | Ice/Steel | 50/75/90/40/25/65 | Sandshrew → Sandslash | Evolves with Ice Stone. |
| Alolan Sandslash | Ice/Steel | 75/100/120/65/25/85 | Sandshrew → Sandslash | Ice/Steel-type, Alolan Sandshrew evolution. |
| Alolan Vulpix | Ice | 38/41/40/65/55/65 | Vulpix → Ninetales | Evolves with Ice Stone. |
| Alolan Ninetales | Ice/Fairy | 73/76/75/109/81/100 | Vulpix → Ninetales | Ice/Fairy-type, Alolan Vulpix evolution. |
| Alolan Diglett | Ground/Steel | 10/55/30/90/35/45 | Diglett → Dugtrio | Evolves at Lv. 26. |
| Alolan Dugtrio | Ground/Steel | 35/100/60/110/50/70 | Diglett → Dugtrio | Ground/Steel-type, Alolan Diglett evolution. |
| Alolan Meowth | Dark | 40/35/35/90/50/40 | Meowth → Persian | Evolves with high friendship. |
| Alolan Persian | Dark | 65/60/60/115/75/65 | Meowth → Persian | Dark-type, Alolan Meowth evolution. |
| Alolan Geodude | Rock/Electric | 40/80/100/20/30/30 | Geodude → Graveler → Golem | Evolves at Lv. 25, then with trade. |
| Alolan Graveler | Rock/Electric | 55/95/115/35/45/45 | Geodude → Graveler → Golem | Rock/Electric-type, Alolan Geodude evolution. |
| Alolan Golem | Rock/Electric | 80/120/130/45/55/65 | Geodude → Graveler → Golem | Rock/Electric-type, Alolan Graveler evolution. |
| Alolan Grimer | Poison/Dark | 80/80/50/40/40/50 | Grimer → Muk | Evolves at Lv. 38. |
| Alolan Muk | Poison/Dark | 105/105/75/50/65/100 | Grimer → Muk | Poison/Dark-type, Alolan Grimer evolution. |
| Alolan Exeggutor | Grass/Dragon | 95/105/85/45/125/75 | Exeggcute → Exeggutor | Evolves with Leaf Stone, tallest Pokémon. |
| Alolan Marowak | Fire/Ghost | 60/80/110/45/50/80 | Cubone → Marowak | Evolves at Lv. 28, Fire/Ghost-type. |

---

---

### Generation VIII (Galar)

Generation VIII introduced **89 new Pokémon**, bringing the total to **898**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Grookey | Grass | 50/65/50/32/40/40 | Grookey → Thwackey → Rillaboom | Chimp Pokémon. |
| Scorbunny | Fire | 50/71/40/40/50/40 | Scorbunny → Raboot → Cinderace | Rabbit Pokémon. |
| Sobble | Water | 50/40/40/71/50/40 | Sobble → Drizzile → Inteleon | Water Lizard Pokémon. |

---

#### Legendary Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
|---------|------|--------------------------------------------|----------|-------|
| Zacian | Fairy/Steel | 92/130/115/138/80/115 | Slumbering Weald | Warrior Pokémon, Hero of Many Battles. |
| Zamazenta | Fighting/Steel | 92/130/115/138/80/115 | Slumbering Weald | Warrior Pokémon, Hero of Many Battles. |
| Eternatus | Poison/Dragon | 140/85/95/130/140/95 | Energy Plant | Gigantic Pokémon, Eternamax Form. |
| Kubfu | Fighting | 60/90/60/55/30/50 | Isle of Armor | Wushu Pokémon, evolves into Urshifu. |
| Urshifu (Single Strike) | Fighting/Dark | 100/130/100/97/63/60 | Kubfu → Urshifu | Wushu Pokémon, evolves with Single Strike Scroll. |
| Urshifu (Rapid Strike) | Fighting/Water | 100/130/100/97/63/60 | Kubfu → Urshifu | Wushu Pokémon, evolves with Rapid Strike Scroll. |
| Regieleki | Electric | 80/100/50/200/100/50 | Max Lair | Electron Pokémon, Legendary. |
| Regidrago | Dragon | 200/100/50/80/100/50 | Max Lair | Dragon Pokémon, Legendary. |
| Glastrier | Ice | 100/145/130/30/65/110 | Crown Tundra | Chilling Pokémon, Legendary. |
| Spectrier | Ghost | 100/145/80/130/65/110 | Crown Tundra | Frightening Pokémon, Legendary. |
| Calyrex | Psychic/Grass | 100/80/80/80/80/80 | Crown Tundra | Wreath Pokémon, Legendary, Rider forms. |

---

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Corviknight | Flying/Steel | 98/87/105/67/53/85 | Rookidee → Corvisquire → Corviknight | Raven Pokémon, evolves at Lv. 38. |
| Drednaw | Water/Rock | 90/115/90/74/48/68 | Chewtle → Drednaw | Bite Pokémon, evolves at Lv. 22. |
| Toxtricity | Electric/Poison | 75/98/70/75/114/70 | Toxel → Toxtricity | Punk Pokémon, evolves at Lv. 30, Low Key/Amped Forms. |
| Orbeetle | Bug/Psychic | 60/45/110/90/80/120 | Blipbug → Dottler → Orbeetle | Seven Spot Pokémon, evolves at Lv. 30. |
| Hatterene | Psychic/Fairy | 57/90/95/29/136/103 | Hatenna → Hattrem → Hatterene | Silent Pokémon, evolves at Lv. 42. |
| Grimmsnarl | Dark/Fairy | 95/120/65/60/95/75 | Morgrem → Grimmsnarl | Bully Pokémon, evolves at Lv. 42. |
| Dragapult | Dragon/Ghost | 88/120/75/142/100/75 | Dreepy → Drakloak → Dragapult | Stealth Pokémon, evolves at Lv. 60. |
| Alcremie | Fairy | 65/60/75/64/110/121 | Milcery → Alcremie | Cream Pokémon, evolves with Sweet, multiple forms. |
| Cinderace | Fire | 80/116/75/119/65/75 | Scorbunny → Raboot → Cinderace | Rabbit Pokémon, final evolution of Scorbunny, Libero ability. |
| Rillaboom | Grass | 100/125/90/85/60/70 | Grookey → Thwackey → Rillaboom | Drum Beating Pokémon, final evolution of Grookey, Grassy Surge ability. |
| Inteleon | Water | 70/85/65/120/125/65 | Sobble → Drizzile → Inteleon | Sniper Pokémon, final evolution of Sobble, Snipe Shot ability. |
| Falinks | Fighting | 65/100/100/75/70/60 | Falinks | Formation Pokémon, No. 1 Pokémon, Battle Bond ability. |
| Duraludon | Steel/Dragon | 70/95/115/85/120/50 | Duraludon | Alloy Pokémon, no evolution, Stalwart ability. |

---

---

### Generation IX (Paldea)

Generation IX introduced **103 new Pokémon**, bringing the total to **1008**. Below is a **categorized list** of notable Pokémon:

---

#### Starter Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Sprigatito | Grass | 40/35/45/65/55/45 | Sprigatito → Floragato → Meowscarada | Grass Cat Pokémon. |
| Fuecoco | Fire | 50/45/40/35/65/45 | Fuecoco → Crocalor → Skeledirge | Fire Croc Pokémon. |
| Quaxly | Water | 45/45/55/50/65/45 | Quaxly → Quaxwell → Quaquaval | Duck Pokémon. |

---

#### Legendary Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Location | Notes |
|---------|------|--------------------------------------------|----------|-------|
| Koraidon | Fighting/Dragon | 100/135/115/85/85/100 | Area Zero | Ancient Pokémon, Ride Pokémon. |
| Miraidon | Electric/Dragon | 100/85/100/135/135/85 | Area Zero | Ancient Pokémon, Ride Pokémon. |

---

#### Notable Pokémon

| Pokémon | Type | Base Stats (HP/Atk/Def/Spd/Sp.Atk/Sp.Def) | Evolution Line | Notes |
|---------|------|--------------------------------------------|----------------|-------|
| Meowscarada | Grass/Dark | 76/110/70/123/81/70 | Sprigatito → Floragato → Meowscarada | Magician Pokémon, final evolution of Sprigatito, Overgrow ability. |
| Skeledirge | Fire/Ghost | 104/75/100/66/110/75 | Fuecoco → Crocalor → Skeledirge | Torch Song Pokémon, final evolution of Fuecoco, Unaware ability. |
| Quaquaval | Water/Fighting | 85/85/75/85/105/75 | Quaxly → Quaxwell → Quaquaval | Dancer Pokémon, final evolution of Quaxly, Moxie ability. |
| Lechonk | Normal | 54/45/40/35/35/55 | Lechonk | Hog Pokémon, no evolution. |
| Oinkologne | Normal | 110/90/70/68/60/95 | Lechonk → Oinkologne | Hog Pokémon, evolves at Lv. 18, Gluttony/Thick Fat ability. |
| Tarpaud | Water | 56/45/44/32/50/52 | Tarpaud | Tadpole Pokémon, evolves into Cloyster at Lv. 30. |
| Cloyster | Water | 70/65/110/70/85/100 | Tarpaud → Cloyster | Bivalve Pokémon, evolves from Tarpaud. |
| Nymble | Bug | 47/57/75/41/35/55 | Nymble → Lokix | Ladybug Pokémon, evolves at Lv. 24. |
| Lokix | Bug/Dark | 71/102/78/65/55/52 | Nymble → Lokix | Beetle Pokémon, evolves from Nymble. |
| Pallafin | Water | 100/70/72/60/53/62 | Finizen → Pallafin | Dolphin Pokémon, evolves at Lv. 38, Zero to Hero ability. |
| Tandacombat | Fighting | 80/120/80/60/50/70 | Tandacombat | Pandaren Pokémon, no evolution, Anger Point ability. |
| Klawf | Rock | 70/100/115/75/35/55 | Klawf | Crab Pokémon, no evolution, Anger Shell ability. |
| Capsakid | Grass | 50/50/60/30/65/40 | Capsakid → Scovillain | Capsicum Pokémon, evolves at Lv. 16. |
| Scovillain | Grass/Fire | 65/108/65/75/85/65 | Capsakid → Scovillain | Capsicum Pokémon, evolves from Capsakid. |
| Greavard | Ghost | 60/60/60/35/75/55 | Greavard → Houndstone | Ghost Dog Pokémon, evolves at Lv. 30. |
| Houndstone | Ghost | 72/101/100/68/50/75 | Greavard → Houndstone | Ghost Dog Pokémon, evolves from Greavard, Fluffy ability. |
| Flamigo | Flying/Fighting | 80/115/75/90/55/70 | Flamigo | Flamingo Pokémon, no evolution, Scrappy/Intimidate ability. |
| Cetoddle | Ice | 108/68/45/40/30/55 | Cetoddle → Cetitan | Whale Pokémon, evolves at Lv. 50 with Ice Stone. |
| Cetitan | Ice | 170/113/65/61/45/55 | Cetoddle → Cetitan | Whale Pokémon, evolves from Cetoddle, Slush Rush ability. |
| Tinkatink | Fairy/Steel | 50/45/65/58/40/64 | Tinkatink → Tinkatuff → Tinkaton | Fairy Hammer Pokémon, evolves at Lv. 24. |
| Tinkatuff | Fairy/Steel | 65/55/82/78/50/82 | Tinkatink → Tinkatuff → Tinkaton | Fairy Hammer Pokémon, evolves at Lv. 38. |
| Tinkaton | Fairy/Steel | 85/75/115/94/70/95 | Tinkatink → Tinkatuff → Tinkaton | Fairy Hammer Pokémon, final evolution of Tinkatink, Pickpocket ability. |

---

---

## 3. Pokémon Types

Pokémon can have **one or two types**, which determine their **strengths, weaknesses, and resistances**. Below is a **list of all Pokémon types** and their **type effectiveness**:

---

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

---

## 4. Pokémon Abilities

Abilities are **passive effects** that activate during battle. Each Pokémon has **1-2 regular abilities** and **1 hidden ability** (Gen V+). Below is a **list of notable abilities** by category:

---

### Stat Boost Abilities

| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| Blaze | Boosts Fire-type moves when HP is low. | Charmander, Charmeleon, Charizard |
| Torrent | Boosts Water-type moves when HP is low. | Squirtle, Wartortle, Blastoise |
| Overgrow | Boosts Grass-type moves when HP is low. | Bulbasaur, Ivysaur, Venusaur |
| Swarm | Boosts Bug-type moves when HP is low. | Caterpie, Metapod, Butterfree |
| Keen Eye | Prevents accuracy from being lowered. | Spearow, Fearow |
| Hyper Cutter | Prevents Attack from being lowered. | Krabby, Kingler |
| Sand Veil | Raises Evasion in a sandstorm. | Sandshrew, Sandslash |
| Static | May paralyze on contact. | Pikachu, Raichu |
| Cute Charm | May infatuate on contact. | Clefairy, Jigglypuff |
| Plus | Boosts Sp. Atk if another Pokémon has Minus. | Pichu, Plusle |
| Minus | Boosts Sp. Atk if another Pokémon has Plus. | Pichu, Minun |

---

### Status Immunity Abilities

| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| Limber | Prevents Paralysis. | Mr. Mime, Jynx |
| Insomnia | Prevents Sleep. | Drowzee, Hypno |
| Immunity | Prevents Poison. | Snorlax, Zigzagoon |
| Own Tempo | Prevents Confusion. | Spoink, Grumpig |
| Clear Body | Prevents stat reduction. | Beldum, Metang |
| White Smoke | Prevents stat reduction. | Koffing, Weezing |
| Marvel Scale | Boosts Defense if statused. | Dratini, Dragonair |

---

### Weather Abilities

| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| Drought | Summons sunny weather. | Groudon, Torkoal |
| Drizzle | Summons rain. | Kyogre, Pelipper |
| Sand Stream | Summons a sandstorm. | Tyranitar, Hippowdon |
| Snow Warning | Summons hail. | Abomasnow, Froslass |
| Cloud Nine | Negates weather effects. | Golduck, Castform |
| Air Lock | Negates weather effects. | Altaria, Castform |

---

### Field Effect Abilities

| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| Intimidate | Lowers the opponent’s Attack on entry. | Gyarados, Staraptor |
| Pressure | Opponent’s moves lose 1 extra PP. | Lugia, Ho-Oh |
| Unnerve | Prevents the opponent from eating Berries. | Duskull, Dusclops |
| Trace | Copies the opponent’s Ability. | Porygon, Porygon2 |
| Color Change | Changes the user’s type to match the move used on it. | Kecleon |
| Flower Gift | Boosts Attack and Sp. Def in sunny weather. | Shaymin |

---

### Healing Abilities

| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| Natural Cure | Cures status conditions when switched out. | Clefairy, Blissey |
| Healer | May cure an ally’s status condition. | Audino, Clefable |
| Hydration | Cures status conditions in rain. | Vaporeon, Kingdra |
| Shed Skin | May cure status conditions. | Dratini, Dragonair |
| Regenerator | Heals 33% of max HP when switched out. | Tangrowth, Amoonguss |

---

### Damage Modification Abilities

| Ability | Description | Example Pokémon |
|---------|-------------|-----------------|
| Wonder Guard | Only damaged by super-effective moves. | Shedinja |
| Lightning Rod | Draws Electric-type moves and boosts Sp. Atk. | Pikachu, Raichu |
| Storm Drain | Draws Water-type moves and boosts Sp. Atk. | Gastrodon, Shellos |
| Sap Sipper | Draws Grass-type moves and boosts Attack. | Miltank, Bouffalant |
| Flash Fire | Powers up Fire-type moves if hit by one. | Vulpix, Ninetales |
| Motor Drive | Boosts Speed if hit by an Electric-type move. | Electrike, Manectric |
| Volt Absorb | Heals HP if hit by an Electric-type move. | Jolteon, Pikachu |
| Water Absorb | Heals HP if hit by a Water-type move. | Vaporeon, Quagsire |

---

---

## 5. Pokémon Evolution Methods

Pokémon can evolve through various methods, including **leveling up, using items, trading, and more**. Below is a **list of evolution methods** and their descriptions:

---

### Level-Up Evolution

| Method | Description | Example Pokémon |
|--------|-------------|-----------------|
| **Level-Up** | Evolves at a specific level. | Pidgey → Pidgeotto (Lv. 18) |
| **Level-Up with Friendship** | Evolves at a specific level with high friendship. | Golbat → Crobat (Lv. 22 + Friendship) |
| **Level-Up with Time** | Evolves at a specific level during day/night. | Eevee → Espeon (Lv. 2 + Day + Friendship) |
| **Level-Up with Location** | Evolves at a specific level in a specific location. | Eevee → Leafeon (Lv. 2 + Near Moss Rock) |
| **Level-Up with Held Item** | Evolves at a specific level while holding an item. | Pikachu → Raichu (Thunder Stone) |

---

### Stone Evolution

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

| Method | Description | Example Pokémon |
|--------|-------------|-----------------|
| **Trade** | Evolves when traded. | Machoke → Machamp |
| **Trade with Held Item** | Evolves when traded while holding an item. | Poliwhirl → Politoed (King’s Rock) |

---

### Other Evolution Methods

| Method | Description | Example Pokémon |
|--------|-------------|-----------------|
| **Happiness Evolution** | Evolves with high friendship. | Pichu → Pikachu |
| **Critical Hit Evolution** | Evolves after landing a critical hit. | Tyrogue → Hitmonlee (Attack > Defense) |
| **Know Move Evolution** | Evolves when it knows a specific move. | Piloswine → Mamoswine (Knows Ancient Power) |
| **Gender Evolution** | Evolves based on gender. | Burmy → Wormadam (Female) |
| **Form Evolution** | Evolves based on form. | Deoxys → Attack Form (Knows Attack moves) |

---

---

## 6. Pokémon Stats

Pokémon have **6 base stats** that determine their strength in battle. Below is a **list of base stats** for notable Pokémon:

---

### Base Stat Ranges

| Stat | Minimum | Maximum | Example Pokémon (Max) |
|------|---------|---------|----------------------|
| **HP** | 1 (Shedinja) | 255 (Blissey) | Blissey |
| **Attack** | 5 (Shuckle) | 190 (Rampardos, Kartana) | Rampardos, Kartana |
| **Defense** | 5 (Shuckle) | 230 (Shuckle, Steelix) | Shuckle, Steelix |
| **Speed** | 5 (Shuckle) | 200 (Regieleki, Deoxys) | Regieleki, Deoxys |
| **Special Attack** | 10 (Shuckle) | 194 (Deoxys) | Deoxys |
| **Special Defense** | 10 (Shuckle) | 230 (Shuckle, Blissey) | Shuckle, Blissey |

---

### Base Stat Total (BST) Ranges

| BST Range | Classification | Example Pokémon |
|------------|----------------|-----------------|
| 150-250 | Low BST | Magikarp (200), Dunsparce (420) |
| 251-400 | Medium BST | Pidgey (251), Eevee (325) |
| 401-500 | High BST | Charizard (534), Gyarados (540) |
| 501-600 | Very High BST | Dragonite (600), Tyranitar (600) |
| 601-700 | Legendary BST | Lugia (680), Ho-Oh (680) |
| 701+ | Mythical BST | Arceus (720), Mega Rayquaza (780) |

---

---

## 7. Regional Variants

Regional Variants are **Pokémon with different types, appearances, and abilities** depending on the region they are found in. Below is a **list of regional variants** by generation:

---

### Alolan Variants (Generation VII)

| Pokémon | Type (Original) | Type (Alolan) | Differences |
|---------|------------------|---------------|-------------|
| Rattata | Normal | Dark/Normal | Dark-type, evolves at night. |
| Raticate | Normal | Dark/Normal | Dark-type, higher Speed. |
| Raichu | Electric | Electric/Psychic | Psychic-type, rides tail like a surfboard. |
| Sandshrew | Ground | Ice/Steel | Ice/Steel-type, evolves with Ice Stone. |
| Sandslash | Ground | Ice/Steel | Ice/Steel-type, higher Defense. |
| Vulpix | Fire | Ice | Ice-type, evolves with Ice Stone. |
| Ninetales | Fire | Ice/Fairy | Ice/Fairy-type, higher Sp. Atk. |
| Diglett | Ground | Ground/Steel | Steel-type, higher Defense. |
| Dugtrio | Ground | Ground/Steel | Steel-type, higher Defense. |
| Meowth | Normal | Dark | Dark-type, higher Speed. |
| Persian | Normal | Dark | Dark-type, higher Speed. |
| Geodude | Rock/Ground | Rock/Electric | Electric-type, higher Sp. Def. |
| Graveler | Rock/Ground | Rock/Electric | Electric-type, higher Sp. Def. |
| Golem | Rock/Ground | Rock/Electric | Electric-type, higher Sp. Def. |
| Grimer | Poison | Poison/Dark | Dark-type, higher Attack. |
| Muk | Poison | Poison/Dark | Dark-type, higher Attack. |
| Exeggutor | Grass/Psychic | Grass/Dragon | Dragon-type, taller sprite. |
| Marowak | Ground | Fire/Ghost | Fire/Ghost-type, higher Attack. |

---

### Galarian Variants (Generation VIII)

| Pokémon | Type (Original) | Type (Galarian) | Differences |
|---------|------------------|-----------------|-------------|
| Meowth | Normal | Steel | Steel-type, higher Defense. |
| Ponyt | Normal | Psychic | Psychic-type, evolves into Rapidash. |
| Rapidash | Normal | Psychic | Psychic-type, higher Sp. Atk. |
| Slowpoke | Water/Psychic | Psychic | Psychic-type, evolves into Slowbro/Slowking. |
| Slowbro | Water/Psychic | Poison/Psychic | Poison-type, higher Sp. Atk. |
| Slowking | Water/Psychic | Poison/Psychic | Poison-type, higher Sp. Atk. |
| Farfetch’d | Normal/Flying | Fighting | Fighting-type, evolves into Sirfetch’d. |
| Weezing | Poison | Poison/Fairy | Fairy-type, higher Sp. Def. |
| Mr. Mime | Psychic/Fairy | Ice/Psychic | Ice-type, evolves into Mr. Rime. |
| Corsola | Water | Ghost | Ghost-type, lower Defense. |
| Zigzagoon | Normal | Dark/Normal | Dark-type, higher Attack. |
| Linoone | Normal | Dark/Normal | Dark-type, higher Attack. |
| Darumaka | Fire | Ice | Ice-type, higher Speed. |
| Darmanitan | Fire | Ice | Ice-type, higher Speed. |
| Yamask | Ghost | Ground/Ghost | Ground-type, evolves into Runerigus. |
| Stunfisk | Ground/Electric | Ground/Steel | Steel-type, higher Defense. |

---

### Hisuian Variants (Legends: Arceus)

| Pokémon | Type (Original) | Type (Hisuian) | Differences |
|---------|------------------|----------------|-------------|
| Growlithe | Fire | Fire/Rock | Rock-type, higher Defense. |
| Arcanine | Fire | Fire/Rock | Rock-type, higher Defense. |
| Voltorb | Electric | Electric/Grass | Grass-type, higher Sp. Def. |
| Electrode | Electric | Electric/Grass | Grass-type, higher Sp. Def. |
| Tyrogue | Fighting | Fighting/Rock | Rock-type, higher Defense. |
| Hitmonlee | Fighting | Fighting/Rock | Rock-type, higher Defense. |
| Hitmonchan | Fighting | Fighting/Rock | Rock-type, higher Defense. |
| Hitmontop | Fighting | Fighting/Rock | Rock-type, higher Defense. |
| Zorua | Dark | Normal/Ghost | Normal/Ghost-type, higher Sp. Atk. |
| Zoroark | Dark | Normal/Ghost | Normal/Ghost-type, higher Sp. Atk. |
| Braviary | Normal/Flying | Psychic/Flying | Psychic-type, higher Sp. Atk. |
| Sliggoo | Dragon | Steel/Dragon | Steel-type, higher Defense. |
| Goodra | Dragon | Steel/Dragon | Steel-type, higher Defense. |
| Avalugg | Ice | Ice/Rock | Rock-type, higher Defense. |
| Decidueye | Grass/Ghost | Grass/Fighting | Fighting-type, higher Attack. |

---

### Paldean Variants (Generation IX)

| Pokémon | Type (Original) | Type (Paldean) | Differences |
|---------|------------------|----------------|-------------|
| Wooper | Water/Ground | Poison/Ground | Poison-type, evolves into Clodsire. |
| Tauros | Normal | Fire/Fighting | Fire/Fighting-type, higher Attack. |
| Tauros | Normal | Water/Fighting | Water/Fighting-type, higher Attack. |
| Tauros | Normal | Fire | Fire-type, higher Attack. |

---

---

## 8. Mega Evolutions

Mega Evolutions are **temporary powerful forms** that Pokémon can take during battle using **Mega Stones** and a **Mega Ring** (Gen VI) or **Mega Bracelet** (Gen VII). Below is a **list of Mega Evolutions** by generation:

---

### Generation VI (Kalos)

| Pokémon | Mega Evolution | Type | Base Stat Changes | Ability | Notes |
|---------|-----------------|------|-------------------|---------|-------|
| Venusaur | Mega Venusaur | Grass/Poison | +30 HP, +20 Atk, +40 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Thick Fat | Gains Thick Fat ability. |
| Charizard | Mega Charizard X | Fire/Dragon | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Tough Claws | Gains Dragon type, Tough Claws ability. |
| Charizard | Mega Charizard Y | Fire/Flying | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Drought | Gains Drought ability. |
| Blastoise | Mega Blastoise | Water | +30 HP, +20 Atk, +40 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Mega Launcher | Gains Mega Launcher ability. |
| Alakazam | Mega Alakazam | Psychic | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Trace | Gains Trace ability. |
| Gengar | Mega Gengar | Ghost/Poison | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Shadow Tag | Gains Shadow Tag ability. |
| Kangaskhan | Mega Kangaskhan | Normal | +30 HP, +40 Atk, +40 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Parental Bond | Gains Parental Bond ability. |
| Pinsir | Mega Pinsir | Bug/Flying | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Aerilate | Gains Flying type, Aerilate ability. |
| Gyarados | Mega Gyarados | Water/Dark | +30 HP, +20 Atk, +40 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Mold Breaker | Gains Dark type, Mold Breaker ability. |
| Aerodactyl | Mega Aerodactyl | Rock/Flying | +30 HP, +20 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Tough Claws | Gains Tough Claws ability. |
| Mewtwo | Mega Mewtwo X | Psychic/Fighting | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Steadfast | Gains Fighting type, Steadfast ability. |
| Mewtwo | Mega Mewtwo Y | Psychic | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Insomnia | Gains Insomnia ability. |
| Ampharos | Mega Ampharos | Electric/Dragon | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Mold Breaker | Gains Dragon type, Mold Breaker ability. |
| Scizor | Mega Scizor | Bug/Steel | +30 HP, +40 Atk, +40 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Technician | Gains Technician ability. |
| Heracross | Mega Heracross | Bug/Fighting | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Skill Link | Gains Skill Link ability. |
| Houndoom | Mega Houndoom | Dark/Fire | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Solar Power | Gains Solar Power ability. |
| Tyranitar | Mega Tyranitar | Rock/Dark | +30 HP, +40 Atk, +40 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Sand Stream | Gains Sand Stream ability. |
| Blaziken | Mega Blaziken | Fire/Fighting | +30 HP, +40 Atk, +20 Def, +40 Sp. Atk, +20 Sp. Def, -10 Spd | Speed Boost | Gains Speed Boost ability. |
| Gardevoir | Mega Gardevoir | Psychic/Fairy | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Pixilate | Gains Fairy type, Pixilate ability. |
| Aggron | Mega Aggron | Steel | +30 HP, +40 Atk, +40 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Filter | Gains Filter ability. |
| Medicham | Mega Medicham | Fighting/Psychic | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Pure Power | Gains Pure Power ability. |
| Manectric | Mega Manectric | Electric | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Intimidate | Gains Intimidate ability. |
| Sharpedo | Mega Sharpedo | Water/Dark | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Strong Jaw | Gains Strong Jaw ability. |
| Camerupt | Mega Camerupt | Fire/Ground | +30 HP, +20 Atk, +40 Def, +40 Sp. Atk, +20 Sp. Def, -10 Spd | Sheer Force | Gains Sheer Force ability. |
| Altaria | Mega Altaria | Dragon/Fairy | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Pixilate | Gains Dragon type, Pixilate ability. |
| Banette | Mega Banette | Ghost | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Prankster | Gains Prankster ability. |
| Absol | Mega Absol | Dark | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Magic Bounce | Gains Magic Bounce ability. |
| Glalie | Mega Glalie | Ice | +30 HP, +20 Atk, +40 Def, +40 Sp. Atk, +20 Sp. Def, -10 Spd | Refrigerate | Gains Refrigerate ability. |
| Salamence | Mega Salamence | Dragon/Flying | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Aerilate | Gains Aerilate ability. |
| Metagross | Mega Metagross | Steel/Psychic | +30 HP, +40 Atk, +40 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Tough Claws | Gains Tough Claws ability. |
| Latios | Mega Latios | Dragon/Psychic | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Levitate | Gains Levitate ability. |
| Latias | Mega Latias | Dragon/Psychic | +30 HP, +20 Atk, +40 Def, +40 Sp. Atk, +20 Sp. Def, -10 Spd | Levitate | Gains Levitate ability. |
| Rayquaza | Mega Rayquaza | Dragon/Flying | +30 HP, +40 Atk, +20 Def, +40 Sp. Atk, +20 Sp. Def, -10 Spd | Delta Stream | Gains Delta Stream ability, no Mega Stone required. |
| Sceptile | Mega Sceptile | Grass/Dragon | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | Lightning Rod | Gains Dragon type, Lightning Rod ability. |
| Swampert | Mega Swampert | Water/Ground | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Swift Swim | Gains Swift Swim ability. |
| Sableye | Mega Sableye | Dark/Ghost | +30 HP, +20 Atk, +40 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Magic Bounce | Gains Magic Bounce ability. |
| Slowbro | Mega Slowbro | Water/Psychic | +30 HP, +20 Atk, +40 Def, +40 Sp. Atk, +20 Sp. Def, -10 Spd | Shell Armor | Gains Shell Armor ability. |
| Steelix | Mega Steelix | Steel/Ground | +30 HP, +40 Atk, +40 Def, +20 Sp. Atk, +20 Sp. Def, -10 Spd | Sand Force | Gains Sand Force ability. |
| Pidgeot | Mega Pidgeot | Normal/Flying | +30 HP, +20 Atk, +20 Def, +40 Sp. Atk, +40 Sp. Def, -10 Spd | No Guard | Gains No Guard ability. |
| Beedrill | Mega Beedrill | Bug/Poison | +30 HP, +40 Atk, +20 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Adaptability | Gains Adaptability ability. |
| Audino | Mega Audino | Normal/Fairy | +30 HP, +20 Atk, +40 Def, +20 Sp. Atk, +40 Sp. Def, -10 Spd | Healer | Gains Fairy type, Healer ability. |
| Loe | Mega Loe | - | - | - | - |

---

### Generation VII (Alola)

| Pokémon | Mega Evolution | Type | Base Stat Changes | Ability | Notes |
|---------|-----------------|------|-------------------|---------|-------|

*No new Mega Evolutions were introduced in Generation VII.*

---

---

## 9. Gigantamax Forms

Gigantamax Forms are **unique forms** that certain Pokémon can take when they **Gigantamax** during battle. Below is a **list of Gigantamax Pokémon** and their **G-Max Moves**:

---

### Generation VIII (Galar)

| Pokémon | Gigantamax Form | Type | G-Max Move | Effect |
|---------|------------------|------|------------|--------|
| Charizard | Gigantamax Charizard | Fire/Flying | G-Max Wildfire | Deals damage for 4 turns. |
| Butterfree | Gigantamax Butterfree | Bug/Flying | G-Max Befuddle | Confuses all opponents. |
| Pikachu | Gigantamax Pikachu | Electric | G-Max Volt Crash | Paralyzes all opponents. |
| Meowth | Gigantamax Meowth | Normal | G-Max Gold Rush | Deals damage and scatters coins. |
| Machamp | Gigantamax Machamp | Fighting | G-Max Chi Strike | Removes the effects of Light Screen and Reflect. |
| Gengar | Gigantamax Gengar | Ghost/Poison | G-Max Terror | Prevents opponents from switching out. |
| Kingler | Gigantamax Kingler | Water | G-Max Hydrosnipe | Bypasses substitutes. |
| Lapras | Gigantamax Lapras | Water/Ice | G-Max Foam Burst | Lowers all opponents’ Speed by 1 stage. |
| Eevee | Gigantamax Eevee | Normal | G-Max Final Smash | Confuses all opponents. |
| Snorlax | Gigantamax Snorlax | Normal | G-Max Replenish | Restores Berries for all allies. |
| Garbodor | Gigantamax Garbodor | Poison | G-Max Malodor | Poisons all opponents. |
| Melmetal | Gigantamax Melmetal | Steel | G-Max Meltdown | - |
| Rillaboom | Gigantamax Rillaboom | Grass | G-Max Drum Solo | - |
| Cinderace | Gigantamax Cinderace | Fire | G-Max Fireball | - |
| Inteleon | Gigantamax Inteleon | Water | G-Max Hydrosnipe | - |
| Corviknight | Gigantamax Corviknight | Flying/Steel | G-Max Wind Rage | Removes the effects of Tailwind. |
| Orbeetle | Gigantamax Orbeetle | Bug/Psychic | G-Max Gravitas | Causes gravity for 5 turns. |
| Drednaw | Gigantamax Drednaw | Water/Rock | G-Max Stonesurge | Causes Stealth Rock to appear on the opponent’s side. |
| Coalossal | Gigantamax Coalossal | Rock/Fire | G-Max Volcalith | Causes a sandstorm for 4 turns. |
| Flapple | Gigantamax Flapple | Grass/Dragon | G-Max Tartness | Lowers all opponents’ Evasion by 1 stage. |
| Appletun | Gigantamax Appletun | Grass/Dragon | G-Max Sweetness | Heals all allies by 25% of their max HP. |
| Sandaconda | Gigantamax Sandaconda | Ground | G-Max Sandsear | Causes a sandstorm for 4 turns. |
| Toxtricity | Gigantamax Toxtricity | Electric/Poison | G-Max Stun Shock | Paralyzes all opponents. |
| Centiskorch | Gigantamax Centiskorch | Bug/Fire | G-Max Wildfire | Deals damage for 4 turns. |
| Hatterene | Gigantamax Hatterene | Psychic/Fairy | G-Max Smite | Confuses all opponents. |
| Grimmsnarl | Gigantamax Grimmsnarl | Dark/Fairy | G-Max Snooze | Causes all opponents to fall asleep. |
| Alcremie | Gigantamax Alcremie | Fairy | G-Max Final Smash | Confuses all opponents. |
| Copperajah | Gigantamax Copperajah | Steel | G-Max Steelsurge | Causes spikes to appear on the opponent’s side. |
| Duraludon | Gigantamax Duraludon | Steel/Dragon | G-Max Depletion | Lowers all opponents’ Sp. Atk and Sp. Def by 1 stage. |
| Urshifu (Single Strike) | Gigantamax Urshifu | Fighting/Dark | G-Max One Blow | Breaks through Protect and Detect. |
| Urshifu (Rapid Strike) | Gigantamax Urshifu | Fighting/Water | G-Max Rapid Flow | Raises all allies’ Speed by 1 stage. |

---

---

## 10. Legendary and Mythical Pokémon

Legendary and Mythical Pokémon are **rare and powerful Pokémon** that often play a **central role** in the games’ storylines. Below is a **list of Legendary and Mythical Pokémon** by generation:

---

### Generation I (Kanto)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Articuno | Ice/Flying | Legendary | Freeze-type legendary, roams Kanto. |
| Zapdos | Electric/Flying | Legendary | Electric-type legendary, roams Kanto. |
| Moltres | Fire/Flying | Legendary | Fire-type legendary, roams Kanto. |
| Mewtwo | Psychic | Legendary | Psychic-type legendary, clone of Mew. |
| Mew | Psychic | Mythical | Ancestor of all Pokémon, event-only. |

---

### Generation II (Johto)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Raikou | Electric | Legendary | Thunder legendary, roams Johto. |
| Entei | Fire | Legendary | Volcano legendary, roams Johto. |
| Suicune | Water | Legendary | Aurora legendary, roams Johto. |
| Lugia | Psychic/Flying | Legendary | Guardian of the Sea, trio master. |
| Ho-Oh | Fire/Flying | Legendary | Guardian of the Skies, trio master. |
| Celebi | Psychic/Grass | Mythical | Time Travel Pokémon, event-only. |

---

### Generation III (Hoenn)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Regirock | Rock | Legendary | Rock Golem Pokémon, sealed away. |
| Regice | Ice | Legendary | Iceberg Pokémon, sealed away. |
| Registeel | Steel | Legendary | Iron Pokémon, sealed away. |
| Latias | Dragon/Psychic | Legendary | Eon Pokémon, roams Hoenn. |
| Latios | Dragon/Psychic | Legendary | Eon Pokémon, roams Hoenn. |
| Kyogre | Water | Legendary | Sea Basin Pokémon, weather trio. |
| Groudon | Ground | Legendary | Continent Pokémon, weather trio. |
| Rayquaza | Dragon/Flying | Legendary | Sky High Pokémon, weather trio master. |
| Jirachi | Steel/Psychic | Mythical | Wish Pokémon, event-only. |
| Deoxys | Psychic | Mythical | DNA Pokémon, event-only, multiple forms. |

---

### Generation IV (Sinnoh)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Uxie | Psychic | Legendary | Knowledge Pokémon, lake guardian. |
| Mesprit | Psychic | Legendary | Emotion Pokémon, lake guardian. |
| Azelf | Psychic | Legendary | Willpower Pokémon, lake guardian. |
| Dialga | Steel/Dragon | Legendary | Temporal Pokémon, time controller. |
| Palkia | Water/Dragon | Legendary | Spatial Pokémon, space controller. |
| Giratina | Ghost/Dragon | Legendary | Renegade Pokémon, dimension controller. |
| Heatran | Fire/Steel | Legendary | Flame Pokémon, unique Fire/Steel type. |
| Regigigas | Normal | Legendary | Colossal Pokémon, Slow Start ability. |
| Cresselia | Psychic | Legendary | Lunar Pokémon, event-only. |
| Phione | Water | Mythical | Sea Guardian Pokémon, event-only. |
| Manaphy | Water | Mythical | Seafaring Pokémon, event-only. |
| Darkrai | Dark | Mythical | Pitch-Black Pokémon, event-only. |
| Shaymin | Grass | Mythical | Gratitude Pokémon, event-only, Sky Forme. |
| Arceus | Normal | Mythical | Alpha Pokémon, event-only, Multitype. |

---

### Generation V (Unova)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Cobalion | Steel/Fighting | Legendary | Iron Will Pokémon, Swords of Justice. |
| Terrakion | Rock/Fighting | Legendary | Caerulean Pokémon, Swords of Justice. |
| Virizion | Grass/Fighting | Legendary | Verdant Pokémon, Swords of Justice. |
| Tornadus | Flying | Legendary | Cyclone Pokémon, Forces of Nature. |
| Thundurus | Electric/Flying | Legendary | Bolt Strike Pokémon, Forces of Nature. |
| Landorus | Ground/Flying | Legendary | Abundance Pokémon, Forces of Nature. |
| Reshiram | Dragon/Fire | Legendary | Vast White Pokémon, Tao Trio. |
| Zekrom | Dragon/Electric | Legendary | Vast Black Pokémon, Tao Trio. |
| Kyurem | Dragon/Ice | Legendary | Boundary Pokémon, Tao Trio master. |
| Genesect | Bug/Steel | Mythical | Paleozoic Pokémon, event-only, Drive forms. |
| Meloetta | Normal/Psychic | Mythical | Melody Pokémon, event-only, Pirouette Forme. |

---

### Generation VI (Kalos)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Xerneas | Fairy | Legendary | Life Pokémon, Aura Trio. |
| Yveltal | Dark/Flying | Legendary | Destruction Pokémon, Aura Trio. |
| Zygarde | Dragon/Ground | Legendary | Order Pokémon, Aura Trio master. |
| Diancie | Rock/Fairy | Mythical | Jewel Pokémon, event-only, Mega Evolution available. |
| Hoopa | Psychic/Ghost | Mythical | Mischief Pokémon, event-only, Hoopa Unbound. |
| Volcanion | Fire/Water | Mythical | Steam Pokémon, event-only. |

---

### Generation VII (Alola)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Solgaleo | Psychic/Steel | Legendary | Sunne Pokémon, Ultra Beast hunter. |
| Lunala | Psychic/Ghost | Legendary | Moone Pokémon, Ultra Beast hunter. |
| Necrozma | Psychic | Legendary | Prism Pokémon, Ultra Beast, Fusion forms. |
| Tapu Koko | Electric/Fairy | Legendary | Guardian Deity Pokémon, Island Guardian. |
| Tapu Lele | Psychic/Fairy | Legendary | Guardian Deity Pokémon, Island Guardian. |
| Tapu Bulu | Grass/Fairy | Legendary | Guardian Deity Pokémon, Island Guardian. |
| Tapu Fini | Water/Fairy | Legendary | Guardian Deity Pokémon, Island Guardian. |
| Magearna | Steel/Fairy | Mythical | Artificial Pokémon, event-only. |
| Marshadow | Fighting/Ghost | Mythical | Glutton Pokémon, event-only. |
| Zeraora | Electric | Mythical | Thunderclap Pokémon, event-only. |

---

### Generation VIII (Galar)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Zacian | Fairy/Steel | Legendary | Warrior Pokémon, Hero of Many Battles. |
| Zamazenta | Fighting/Steel | Legendary | Warrior Pokémon, Hero of Many Battles. |
| Eternatus | Poison/Dragon | Legendary | Gigantic Pokémon, Eternamax Form. |
| Kubfu | Fighting | Legendary | Wushu Pokémon, evolves into Urshifu. |
| Urshifu (Single Strike) | Fighting/Dark | Legendary | Wushu Pokémon, evolves with Single Strike Scroll. |
| Urshifu (Rapid Strike) | Fighting/Water | Legendary | Wushu Pokémon, evolves with Rapid Strike Scroll. |
| Regieleki | Electric | Legendary | Electron Pokémon, Legendary. |
| Regidrago | Dragon | Legendary | Dragon Pokémon, Legendary. |
| Glastrier | Ice | Legendary | Chilling Pokémon, Legendary. |
| Spectrier | Ghost | Legendary | Frightening Pokémon, Legendary. |
| Calyrex | Psychic/Grass | Legendary | Wreath Pokémon, Legendary, Rider forms. |

---

### Generation IX (Paldea)

| Pokémon | Type | Category | Notes |
|---------|------|----------|-------|
| Koraidon | Fighting/Dragon | Legendary | Ancient Pokémon, Ride Pokémon. |
| Miraidon | Electric/Dragon | Legendary | Ancient Pokémon, Ride Pokémon. |

---

**Download:** [Pokémon (All Generations)](sandbox/pokemon-all-generations.md)