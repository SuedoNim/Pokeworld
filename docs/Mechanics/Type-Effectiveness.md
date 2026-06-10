# Type Effectiveness

## Compact Lookup Table

| Type | Strong vs | Weak to | Resists | Immune to |
|------|-----------|---------|---------|-----------|
| **Normal** | — | Rock, Ghost, Steel | — | Ghost |
| **Fire** | Grass, Ice, Bug, Steel | Water, Ground, Rock | Fire, Grass, Ice, Bug, Steel, Fairy | — |
| **Water** | Fire, Ground, Rock | Electric, Grass | Fire, Water, Ice, Steel | — |
| **Electric** | Water, Flying | Ground | Electric, Flying, Steel | — |
| **Grass** | Water, Ground, Rock | Fire, Ice, Poison, Flying, Bug | Water, Electric, Grass, Ground | — |
| **Ice** | Grass, Ground, Flying, Dragon | Fire, Fighting, Rock, Steel | Ice | — |
| **Fighting** | Normal, Ice, Rock, Dark, Steel | Flying, Psychic, Fairy | Bug, Rock, Dark | — |
| **Poison** | Grass, Fairy | Ground, Psychic | Grass, Fighting, Poison, Bug, Fairy | — |
| **Ground** | Fire, Electric, Poison, Rock, Steel | Water, Grass, Ice | Poison, Rock | Electric |
| **Flying** | Grass, Fighting, Bug | Electric, Ice, Rock | Grass, Fighting, Bug | Ground |
| **Psychic** | Fighting, Poison | Bug, Ghost, Dark | Fighting, Psychic | — |
| **Bug** | Grass, Psychic, Dark | Fire, Flying, Rock | Grass, Fighting, Ground | — |
| **Rock** | Fire, Ice, Flying, Bug | Water, Grass, Fighting, Ground, Steel | Normal, Fire, Poison, Flying | — |
| **Ghost** | Psychic, Ghost | Ghost, Dark | Poison, Bug | Normal, Fighting |
| **Dragon** | Dragon | Ice, Dragon, Fairy | Fire, Water, Electric, Grass | — |
| **Dark** | Psychic, Ghost | Fighting, Bug, Fairy | Ghost, Dark | Psychic |
| **Steel** | Ice, Rock, Fairy | Fire, Fighting, Ground | Normal, Grass, Ice, Flying, Psychic, Bug, Rock, Dragon, Steel, Fairy | Poison |
| **Fairy** | Fighting, Dark, Dragon | Poison, Steel | Fighting, Bug, Dark | Dragon |

**Legend:**

- **Strong vs:** Deals 2x damage
- **Weak to:** Takes 2x damage
- **Resists:** Takes 0.5x damage
- **Immune to:** Takes 0x damage (unaffected)

**Dual-Type Calculation:** Multiply both types' effectiveness values

- Example: Bulbasaur (Grass/Poison) vs Fire move:
  - Grass: 0.5x (weak to Fire)
  - Poison: 1x (normal)
  - **Total: 0.5x × 1x = 0.5x**
