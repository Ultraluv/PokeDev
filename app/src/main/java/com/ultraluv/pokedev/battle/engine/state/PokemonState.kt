package com.ultraluv.pokedev.battle.engine.state

data class PokemonState(
    val name: String,

    val level: Int,

    val maxHP: Int,
    val currentHP: Int,

    val attack: Int,
    val defense: Int,
    val spAttack: Int,
    val spDefense: Int,
    val speed: Int,

    val statStages: MutableMap<Stat, Int>,

    val moves: List<MoveState>
)
