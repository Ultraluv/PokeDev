package com.ultraluv.pokedev.battle.engine.test

import com.ultraluv.pokedev.battle.engine.state.BattleState
import com.ultraluv.pokedev.battle.engine.state.MoveState
import com.ultraluv.pokedev.battle.engine.state.PokemonState
import com.ultraluv.pokedev.battle.engine.state.SideState
import com.ultraluv.pokedev.battle.rules.move.MoveId

fun testPokemon(
    name: String,
    hp: Int,
    attack: Int
): PokemonState =
    PokemonState(
        name = name,
        level = 50,
        maxHP = hp,
        currentHP = hp,

        attack = attack,
        defense = 50,
        spAttack = 50,
        spDefense = 50,
        speed = 50,

        statStages = mutableMapOf(),
        moves = listOf(
            MoveState(MoveId.TACKLE, currentPP = 35),
            MoveState(MoveId.GROWL, currentPP = 40)
        )
    )

fun testBattleState(): BattleState =
    BattleState(
        turn = 1,
        rngSeed = 12345L,
        sides = listOf(
            SideState(active = testPokemon("Pikachu", 100, 55)),
            SideState(active = testPokemon("Bulbasaur", 100, 49))
        )
    )