```bash
# Run unit tests only
./gradlew test

# Run instrumentation tests on device
./gradlew connectedAndroidTest

# Run specific test class
./gradlew test --tests "com.example.pokemonengine.combat.DamageCalculationTest"

# Run with detailed output
./gradlew test --info
```
