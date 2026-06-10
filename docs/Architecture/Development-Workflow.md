# Development Workflow

## 1 Justfile Tasks

```just
# Justfile (orchestration)

default:
    @just --list

# Build
build:
    ./gradlew assembleDebug

build-release:
    ./gradlew assembleRelease

# Testing
test:
    ./gradlew test

test-instrumented:
    ./gradlew connectedAndroidTest

test-all: test test-instrumented

# FlatBuffers
compile-flatbuffers:
    ./gradlew compileFlatBuffers

# Deployment
install:
    adb install -r app/build/outputs/apk/debug/app-debug.apk

run:
    adb shell am start -n com.example.pokemonengine/.MainActivity

logcat:
    adb logcat -s GameEngine

# Clean
clean:
    ./gradlew clean
    rm -rf app/src/main/java/game/data/*.kt

# Development
dev: clean compile-flatbuffers build install run logcat
```

### 6.2 Git Workflow

```bash
# Clone repository
git clone <repo-url>
cd pokemon-gen3-engine

# Create feature branch
git checkout -b feature/npc-ai

# Make changes
vim app/src/main/java/com/example/pokemonengine/npc/NPCSystem.kt

# Test changes
./gradlew test

# Commit
git add .
git commit -m "feat: improve NPC AI decision tree"

# Push
git push origin feature/npc-ai

# Create pull request on GitHub
```

### 6.3 Continuous Integration (GitHub Actions)

```yaml
# .github/workflows/android-build.yml

name: Android Build & Test

on: [push, pull_request]

jobs:
  build:
    runs-on: ubuntu-latest
    
    steps:
      - uses: actions/checkout@v3
      
      - name: Setup JDK
        uses: actions/setup-java@v3
        with:
          java-version: '17'
      
      - name: Install flatc
        run: |
          sudo apt-get update
          sudo apt-get install -y flatbuffers-compiler
      
      - name: Build
        run: ./gradlew assembleDebug
      
      - name: Test
        run: ./gradlew test
      
      - name: Upload APK
        uses: actions/upload-artifact@v3
        with:
          name: app-debug.apk
          path: app/build/outputs/apk/debug/app-debug.apk
```

---

## Summary: Build Pipeline Checklist

- ✅ FlatBuffer schemas pre-compiled to binary + Kotlin classes
- ✅ Assets compressed and packaged in APK
- ✅ Unit + integration test coverage
- ✅ FPS counter and frame profiler
- ✅ Automated builds with GitHub Actions
- ✅ Legal compliance for IP protection
- ✅ Development workflow with Justfile
