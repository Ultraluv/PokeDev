package com.ultraluv.pokedev.util.base

import android.content.Context
import com.ultraluv.pokedev.R

val LearnMethodMap = mapOf(
    "level-up" to R.string.level_up,
    "egg" to R.string.egg,
    "tutor" to R.string.tutor,
    "machine" to R.string.machine,
    "stadium-surfing-pikachu" to R.string.stadium_surfing_pikachu,
    "light-ball-egg" to R.string.light_ball_egg,
    "colosseum-purification" to R.string.colosseum_purification,
    "xd-shadow" to R.string.xd_shadow,
    "xd-purification" to R.string.xd_purification,
    "form-change" to R.string.form_change,
    "zygarde-cube" to R.string.zygarde_cube
)


fun getLearnMethodLocaleName(context: Context, learnMethodEn: String): String {
    val resId = LearnMethodMap[learnMethodEn]
    return resId?.let { context.getString(it) } ?: learnMethodEn
}