package com.ultraluv.pokedev.battle.engine.state

data class BattleState(
    val turn: Int,
    val sides: List<SideState>,
    val rngSeed: Long
)