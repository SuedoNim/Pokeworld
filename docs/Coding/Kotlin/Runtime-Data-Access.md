```kotlin
class PokemonDatabase {
    private lateinit var buffer: ByteBuffer
    
    fun loadFromAssets(context: Context) {
        val data = context.assets.open("pokemon_data.bin").readBytes()
        buffer = ByteBuffer.wrap(data).order(ByteOrder.LITTLE_ENDIAN)
    }
    
    // Direct pointer-based access (no object allocation)
    fun getSpecies(dexId: Int): PokemonSpecies {
        val rootTableOffset = buffer.getInt(0)
        val tableOffset = rootTableOffset + (dexId * SPECIES_RECORD_SIZE)
        return PokemonSpecies().init(tableOffset, buffer) // Wraps buffer, no copy
    }
    
    fun getHP(dexId: Int): Int {
        val offset = getSpecies(dexId).hpOffset()
        return buffer.get(offset).toInt() and 0xFF
    }
}
```
