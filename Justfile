# Project-level automation profile for Gen 3 Bare-Metal Engine Core
default: list

list:
    @just --list

compile-flatbuffers:
    @echo "Compiling schemas down to FlatBuffers binaries..."
    flatc --kotlin --binary -o app/src/main/java/com/game/engine/data/ schemas/world_map.fbs data/maps/*.json
    @echo "Compilation completed successfully."

build-apk: compile-flatbuffers
    @echo "Executing background Gradle compilation pipeline..."
    ./gradlew assembleDebug

deploy: build-apk
    @echo "Flashing target application context down to active Android device..."
    ./gradlew installDebug
    adb shell am start -n com.game.engine/.MainActivity