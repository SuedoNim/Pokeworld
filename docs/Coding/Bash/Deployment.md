```bash
# Generate signed APK for release
./gradlew bundleRelease

# Output: app/build/outputs/bundle/release/app-release.aab

# Or unsigned APK for testing
./gradlew assembleRelease

# Output: app/build/outputs/apk/release/app-release-unsigned.apk

# Install on device
adb install -r app/build/outputs/apk/release/app-release.apk

# Run
adb shell am start -n com.example.pokemonengine/.MainActivity

# Logcat
adb logcat -s GameEngine
```
