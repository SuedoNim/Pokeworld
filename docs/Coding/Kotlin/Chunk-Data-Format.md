```kotlin
// Chunk stored as compressed binary in local database (SQLite or Room)
// Format: RLE-encoded terrain + collision mask

class ChunkData {
    val terrainRLE: ByteArray      // Run-length encoded tiles
    val collisionMask: ByteArray    // Walkability grid
    val spriteIndices: ShortArray   // References to asset atlas
    val npcSpawns: List<NPCSpawn>   // NPC positions & types
    val itemSpawns: List<ItemSpawn> // Item positions & types
}

// Decompression on load:
fun decompressChunk(compressedData: ByteArray): ChunkData {
    val terrainRLE = compressedData.slice(0 until 512) // 32×32 RLE
    val collision = compressedData.slice(512 until 1024)
    val spriteIdx = compressedData.slice(1024 until 2048).toShortArray()
    return ChunkData(terrainRLE, collision, spriteIdx, ...)
}
```
