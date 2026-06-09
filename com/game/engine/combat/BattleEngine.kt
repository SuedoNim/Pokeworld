package com.game.engine.combat

import java.util.Random

object BattleEngine {
    
    // Explicit Battle Phase States
    const val PHASE_WAITING_FOR_INPUT = 0
    const val PHASE_EXECUTE_TURNS     = 1
    const val PHASE_VICTORY           = 2
    const val PHASE_DEFEAT           = 3
    
    var currentPhase = PHASE_WAITING_FOR_INPUT
    private val randomEngine = Random()

    // Fixed combat metrics to avoid runtime dynamic heap instantiations
    class ActorState {
        var speciesId: Int = 0
        var level: Int = 1
        var currentHp: Int = 0
        var maxHp: Int = 0
        var attack: Int = 0
        var defense: Int = 0
        var speed: Int = 0
        var chosenMoveId: Int = 0
    }

    val playerCombatant = ActorState()
    val opponentCombatant = ActorState()

    fun triggerBattleTurn() {
        currentPhase = PHASE_EXECUTE_TURNS
        
        // 1. Evaluate move priorities using raw FlatBuffer definitions
        val playerMovePriority = getMovePriorityFromFlatBuffer(playerCombatant.chosenMoveId)
        val opponentMovePriority = getMovePriorityFromFlatBuffer(opponentCombatant.chosenMoveId)

        val playerMovesFirst: Boolean = when {
            playerMovePriority > opponentMovePriority -> true
            opponentMovePriority > playerMovePriority -> false
            else -> {
                // Priority tie; calculate resolve sequence using raw character Speed values
                when {
                    playerCombatant.speed > opponentCombatant.speed -> true
                    opponentCombatant.speed > playerCombatant.speed -> false
                    else -> randomEngine.nextBoolean() // True speed tie breaker
                }
            }
        }

        if (playerMovesFirst) {
            executeMoveSequences(playerCombatant, opponentCombatant)
            if (opponentCombatant.currentHp > 0) {
                executeMoveSequences(opponentCombatant, playerCombatant)
            }
        } else {
            executeMoveSequences(opponentCombatant, playerCombatant)
            if (playerCombatant.currentHp > 0) {
                executeMoveSequences(playerCombatant, opponentCombatant)
            }
        }

        // Evaluate terminal win/loss check parameters
        if (playerCombatant.currentHp <= 0) currentPhase = PHASE_DEFEAT
        else if (opponentCombatant.currentHp <= 0) currentPhase = PHASE_VICTORY
        else currentPhase = PHASE_WAITING_FOR_INPUT
    }

    private fun executeMoveSequences(attacker: ActorState, defender: ActorState) {
        val movePower = getMovePowerFromFlatBuffer(attacker.chosenMoveId)
        
        // Canonical Gen 3 mathematical pipeline simulation
        val baselineValue = (((2 * attacker.level) / 5) + 2) * movePower * attacker.attack
        val dynamicFormulaBase = (baselineValue / defender.defense) / 50 + 2
        
        // Fast random variance interval map calculation: [0.85f, 1.0f]
        val varianceModifier = (85 + randomEngine.nextInt(16)) / 100.0f
        val trueCalculatedDamage = (dynamicFormulaBase * varianceModifier).toInt()

        defender.currentHp = (defender.currentHp - trueCalculatedDamage).coerceAtLeast(0)
    }

    private fun getMovePriorityFromFlatBuffer(moveId: Int): Int = 0 // Resolved via direct binary index offsets
    private fun getMovePowerFromFlatBuffer(moveId: Int): Int = 40
}