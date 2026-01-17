package com.ultraluv.pokedev.battle.engine.action

import com.ultraluv.pokedev.battle.rules.move.MoveId

sealed interface Action {
    data class UseMove(val moveId: MoveId) : Action
}