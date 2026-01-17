package com.ultraluv.pokedev.battle.engine.state

import com.ultraluv.pokedev.battle.rules.move.MoveId

data class MoveState(
    val id: MoveId,
    var currentPP: Int
)