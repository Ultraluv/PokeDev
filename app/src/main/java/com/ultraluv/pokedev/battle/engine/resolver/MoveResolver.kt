package com.ultraluv.pokedev.battle.engine.resolver

import com.ultraluv.pokedev.battle.engine.action.Action
import com.ultraluv.pokedev.battle.engine.effect.applyEffect
import com.ultraluv.pokedev.battle.engine.state.BattleState
import com.ultraluv.pokedev.battle.rules.move.MoveRuleRegistry
import kotlin.collections.fold

fun resolveUseMove(
    state: BattleState,
    userIndex: Int,
    action: Action.UseMove
): BattleState {

    val rule = MoveRuleRegistry[action.moveId] ?: return state

    val ctx = MoveContext(
        userIndex = userIndex,
        targetIndex = 1 - userIndex,
        damage = 30 // 暂时写死
    )

    val effects = rule.apply(ctx)

    return effects.fold(state) { state, effect ->
        applyEffect(state, effect)
    }
}
