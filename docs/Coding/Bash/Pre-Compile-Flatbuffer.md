# Flatbuffer Pre-Compilation Script

## 1 Pre-Compilation Build Script


```bash
#!/bin/bash
# build-flatbuffers.sh

set -e

SCHEMA_DIR="./schemas"
OUTPUT_DIR="./app/src/main/java"
ASSETS_OUTPUT_DIR="./app/src/main/assets/data"

echo "Compiling FlatBuffer schemas..."

# Ensure output directories exist
mkdir -p "$OUTPUT_DIR"
mkdir -p "$ASSETS_OUTPUT_DIR"

# Compile each schema
for schema in "$SCHEMA_DIR"/*.fbs; do
    echo "Compiling $(basename "$schema")..."
    
    # Generate Kotlin classes
    flatc --kotlin \
          --binary \
          -o "$OUTPUT_DIR" \
          "$schema"
done

echo "FlatBuffer compilation complete!"
echo "Generated classes in: $OUTPUT_DIR"
```

## 2 Gradle Integration

```bash
# Run before building APK
./gradlew compileFlatBuffers

# Then build
./gradlew assembleDebug
```
