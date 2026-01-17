package com.ultraluv.pokedev.util.base

import android.content.Context
import androidx.compose.ui.graphics.Color
import com.ultraluv.pokedev.R

val DamageClassMap = mapOf(
    "special" to R.string.special,
    "status" to R.string.status,
    "physical" to R.string.physical,
)

val DamageClassColorMap = mapOf(
    "physical" to Color(0xFFE57373),
    "special" to Color(0xFF64B5F6),
    "status" to Color(0xFF81C784),
)

fun getDamageClassChineseName(context: Context, damageClassEn: String): String {
    val resId = DamageClassMap[damageClassEn]
    return resId?.let { context.getString(it) } ?: damageClassEn
}

fun getDamageClassColor(damageClassEn: String): Color {
    return DamageClassColorMap[damageClassEn] ?: Color.Gray
}

