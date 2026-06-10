```kotlin
class AudioManager {
    private val mediaPlayer = MediaPlayer()
    private val soundPool = SoundPool.Builder()
        .setMaxStreams(4)
        .build()
    
    // Music tracks (streaming from assets)
    fun playRegionMusic(regionId: Int) {
        mediaPlayer.apply {
            setDataSource(AssetFileDescriptor("audio/route_${regionId}.ogg"))
            setLooping(true)
            setVolume(0.7f, 0.7f)
            start()
        }
    }
    
    // Sound effects (loaded into memory)
    private val sfxMap = mutableMapOf<Int, Int>()
    
    fun loadSFX() {
        sfxMap[SFX_POKEMON_CRY] = soundPool.load(context, R.raw.sfx_pokemon_cry, 1)
        sfxMap[SFX_MOVE_EXECUTE] = soundPool.load(context, R.raw.sfx_move, 1)
        sfxMap[SFX_LEVEL_UP] = soundPool.load(context, R.raw.sfx_levelup, 1)
    }
    
    fun playSFX(sfxId: Int) {
        soundPool.play(sfxMap[sfxId] ?: return, 1.0f, 1.0f, 1, 0, 1.0f)
    }
}
```
