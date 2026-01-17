package com.ultraluv.pokedev.battle.engine.effect

import com.ultraluv.pokedev.battle.engine.state.Stat

sealed interface Effect {

    data class Damage(
        val targetIndex: Int,
        val amount: Int
    ) : Effect

    data class StatStageChange(
        val targetIndex: Int,
        val stat: Stat,
        val delta: Int
    ) : Effect
}
