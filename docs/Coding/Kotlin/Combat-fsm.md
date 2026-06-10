```kotlin
const val COMBAT_STATE_START = 0
const val COMBAT_STATE_PLAYER_TURN = 1
const val COMBAT_STATE_PLAYER_MOVE_SELECTING = 2
const val COMBAT_STATE_PLAYER_MOVE_EXECUTING = 3
const val COMBAT_STATE_OPPONENT_TURN = 4
const val COMBAT_STATE_OPPONENT_MOVE_EXECUTING = 5
const val COMBAT_STATE_POKEMON_FAINTED = 6
const val COMBAT_STATE_COMBAT_ENDED = 7

class CombatSystem {
    var currentState = COMBAT_STATE_START
    var playerTeam: List<Pokemon> = emptyList()
    var opponentTeam: List<Pokemon> = emptyList()
    
    fun update(elapsedMs: Int, inputState: InputState) {
        when (currentState) {
            COMBAT_STATE_PLAYER_TURN -> {
                currentState = COMBAT_STATE_PLAYER_MOVE_SELECTING
                EventManager.emit(PlayerTurnStartedEvent())
            }
            COMBAT_STATE_PLAYER_MOVE_SELECTING -> {
                if (inputState.selectedMove != null) {
                    executeMove(inputState.selectedMove)
                    currentState = COMBAT_STATE_PLAYER_MOVE_EXECUTING
                }
            }
            COMBAT_STATE_PLAYER_MOVE_EXECUTING -> {
                if (isAnimationComplete()) {
                    currentState = COMBAT_STATE_OPPONENT_TURN
                }
            }
            // ... more states
        }
    }
    
    private fun executeMove(move: Move) {
        val damage = calculateDamage(playerTeam.active, opponentTeam.active, move)
        EventManager.emit(MoveExecutedEvent(
            attackerId = playerTeam.activeId,
            defenderId = opponentTeam.activeId,
            moveId = move.id,
            damageDealt = damage,
            effectiveness = getTypeEffectiveness(move.type, opponentTeam.active.type1)
        ))
    }
}
```
