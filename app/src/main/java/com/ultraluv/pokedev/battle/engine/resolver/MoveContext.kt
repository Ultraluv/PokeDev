package com.ultraluv.pokedev.battle.engine.resolver

data class MoveContext(
    val userIndex: Int,
    val targetIndex: Int,
    val damage: Int
)