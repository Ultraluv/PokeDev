package com.ultraluv.pokedev

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.ultraluv.pokedev.battle.engine.action.Action
import com.ultraluv.pokedev.battle.engine.resolver.resolveUseMove
import com.ultraluv.pokedev.battle.engine.state.Stat
import com.ultraluv.pokedev.battle.engine.test.testBattleState
import com.ultraluv.pokedev.battle.rules.move.MoveId

import org.junit.Test
import org.junit.runner.RunWith
import org.junit.Assert.*


@RunWith(AndroidJUnit4::class)
class BattleTest {

    // Todo MoveId.TACKLE
    @Test
    fun test_1() {

        val state = testBattleState()

        val newState = resolveUseMove(
            state = state,
            userIndex = 0,
            action = Action.UseMove(MoveId.TACKLE)
        )

        val defender = newState.sides[1].active

        assertEquals(70, defender.currentHP)
    }

    // Todo MoveId.GROWL
    @Test
    fun test_2() {

        val state = testBattleState()

        val newState = resolveUseMove(
            state = state,
            userIndex = 0,
            action = Action.UseMove(MoveId.GROWL)
        )

        val defender = newState.sides[1].active
        val atkStage = defender.statStages[Stat.ATTACK] ?: 0

        assertEquals(-1, atkStage)
    }
}