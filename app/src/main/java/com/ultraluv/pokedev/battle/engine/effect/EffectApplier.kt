package com.ultraluv.pokedev.battle.engine.effect

import com.ultraluv.pokedev.battle.engine.state.BattleState

fun applyEffect(
    state: BattleState,
    effect: Effect
): BattleState {

    val newSides = state.sides.toMutableList()

    when (effect) {
        is Effect.Damage -> {
            val pokemon = newSides[effect.targetIndex].active
            val newHP = (pokemon.currentHP - effect.amount).coerceAtLeast(0)
            newSides[effect.targetIndex] =
                newSides[effect.targetIndex].copy(
                    active = pokemon.copy(currentHP = newHP)
                )
        }

        is Effect.StatStageChange -> {
            val pokemon = newSides[effect.targetIndex].active
            val stages = pokemon.statStages.toMutableMap()
            stages[effect.stat] =
                (stages.getOrDefault(effect.stat, 0) + effect.delta)
                    .coerceIn(-6, 6)

            newSides[effect.targetIndex] =
                newSides[effect.targetIndex].copy(
                    active = pokemon.copy(statStages = stages)
                )
        }
    }

    return state.copy(sides = newSides)
}
