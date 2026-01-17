package com.ultraluv.pokedev.battle.rules.templates

import com.ultraluv.pokedev.battle.engine.effect.Effect
import com.ultraluv.pokedev.battle.engine.resolver.MoveContext

val DamageMoveTemplate: (MoveContext) -> List<Effect> = { ctx ->
    listOf(
        Effect.Damage(
            targetIndex = ctx.targetIndex,
            amount = ctx.damage
        )
    )
}
