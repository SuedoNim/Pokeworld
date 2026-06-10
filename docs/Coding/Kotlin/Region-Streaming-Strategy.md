```kotlin
class WorldLoader {
    private val loadedRegions = mutableMapOf<Int, RegionData>()
    private val loadedChunks = mutableMapOf<Long, ChunkData>() // Max 9 chunks
    
    fun updateChunkStreaming(playerPos: Vec2i) {
        val playerRegion = worldMap.getRegionAt(playerPos)
        
        // ===== Load Region (if not loaded) =====
        if (!loadedRegions.containsKey(playerRegion.id)) {
            loadRegionAsync(playerRegion.id) { regionData ->
                loadedRegions[playerRegion.id] = regionData
            }
        }
        
        // ===== Determine 3×3 Chunk Window =====
        val centerChunkX = playerPos.x / 32
        val centerChunkY = playerPos.y / 32
        val visibleChunks = mutableSetOf<Long>()
        
        for (dx in -1..1) {
            for (dy in -1..1) {
                val chunkX = centerChunkX + dx
                val chunkY = centerChunkY + dy
                val chunkKey = (chunkX.toLong() shl 32) or (chunkY.toLong() and 0xFFFFFFFFL)
                visibleChunks.add(chunkKey)
                
                // ===== Pre-load chunks before visible =====
                if (!loadedChunks.containsKey(chunkKey)) {
                    loadChunkAsync(playerRegion.id, chunkX, chunkY) { chunkData ->
                        loadedChunks[chunkKey] = chunkData
                    }
                }
            }
        }
        
        // ===== Unload chunks outside window =====
        val toUnload = loadedChunks.keys.filter { !visibleChunks.contains(it) }
        toUnload.forEach { loadedChunks.remove(it) }
    }
    
    // Cross-fade transition when entering new region
    fun transitionRegion(oldRegion: Int, newRegion: Int, duration: Long = 500) {
        val fadeDuration = 250L
        animateCanvasAlpha(alpha = 1.0f, targetAlpha = 0.0f, duration = fadeDuration) {
            // Swap regions
            loadedRegions.remove(oldRegion)
            worldMap.setCurrentRegion(newRegion)
        }
        animateCanvasAlpha(alpha = 0.0f, targetAlpha = 1.0f, duration = fadeDuration)
    }
}
```
