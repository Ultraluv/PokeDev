package com.ultraluv.pokedev.battle.rules.move

import com.ultraluv.pokedev.battle.engine.effect.Effect
import com.ultraluv.pokedev.battle.engine.resolver.MoveContext
import com.ultraluv.pokedev.battle.engine.state.Stat
import com.ultraluv.pokedev.battle.rules.templates.DamageMoveTemplate
import com.ultraluv.pokedev.battle.rules.templates.StatChangeTemplate

data class MoveRule(
    val apply: (MoveContext) -> List<Effect>
)

val MoveRuleRegistry = mapOf(
    MoveId.TACKLE to MoveRule(DamageMoveTemplate),
    MoveId.GROWL to MoveRule(StatChangeTemplate(Stat.ATTACK, -1)),
    MoveId.SWORDS_DANCE to MoveRule(StatChangeTemplate(Stat.ATTACK, +2))
)
