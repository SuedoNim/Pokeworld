```bash
# Install debug APK
adb install -r app/build/outputs/apk/debug/app-debug.apk

# Install release APK
adb install -r app/build/outputs/apk/release/app-release.apk

# Uninstall
adb uninstall com.example.pokemonengine

# Clear app data
adb shell pm clear com.example.pokemonengine

# Run
adb shell am start -n \
  com.example.pokemonengine/.MainActivity
```
