```bash
# Build time (Gradle task)
$ flatc --kotlin --binary -o app/src/main/java/ schemas/pokemon_data.fbs

# Output: Kotlin classes for type-safe access
# app/src/main/java/game/data/PokemonSpecies.kt
# app/src/main/java/game/data/Move.kt
# app/src/main/java/game/data/TypeEffectiveness.kt

# Assets packaged as pre-compiled binaries:
# app/src/main/assets/pokemon_data.bin
# app/src/main/assets/moves.bin
# app/src/main/assets/type_chart.bin
```
