package com.ultraluv.pokedev.battle.rules.templates

import com.ultraluv.pokedev.battle.engine.effect.Effect
import com.ultraluv.pokedev.battle.engine.resolver.MoveContext
import com.ultraluv.pokedev.battle.engine.state.Stat

fun StatChangeTemplate(
    stat: Stat,
    delta: Int
): (MoveContext) -> List<Effect> = { ctx ->
    listOf(
        Effect.StatStageChange(
            targetIndex = ctx.targetIndex,
            stat = stat,
            delta = delta
        )
    )
}
