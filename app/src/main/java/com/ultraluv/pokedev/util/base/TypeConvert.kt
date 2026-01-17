package com.ultraluv.pokedev.util.base

import android.content.Context
import androidx.compose.ui.graphics.Color
import com.ultraluv.pokedev.R

val typeMap = mapOf(
    "normal" to R.string.normal,
    "fire" to R.string.fire,
    "water" to R.string.water,
    "electric" to R.string.electric,
    "grass" to R.string.grass,
    "ice" to R.string.ice,
    "fighting" to R.string.fighting,
    "poison" to R.string.poison,
    "ground" to R.string.ground,
    "flying" to R.string.flying,
    "psychic" to R.string.psychic,
    "bug" to R.string.bug,
    "rock" to R.string.rock,
    "ghost" to R.string.ghost,
    "dragon" to R.string.dragon,
    "dark" to R.string.dark,
    "steel" to R.string.steel,
    "fairy" to R.string.fairy
)

val typeColorMap = mapOf(
    "normal" to Color(0xFFA8A77A),
    "fire" to Color(0xFFEE8130),
    "water" to Color(0xFF6390F0),
    "electric" to Color(0xFFF7D02C),
    "grass" to Color(0xFF7AC74C),
    "ice" to Color(0xFF96D9D6),
    "fighting" to Color(0xFFC22E28),
    "poison" to Color(0xFFA33EA1),
    "ground" to Color(0xFFE2BF65),
    "flying" to Color(0xFFA98FF3),
    "psychic" to Color(0xFFF95587),
    "bug" to Color(0xFFA6B91A),
    "rock" to Color(0xFFB6A136),
    "ghost" to Color(0xFF735797),
    "dragon" to Color(0xFF6F35FC),
    "dark" to Color(0xFF705746),
    "steel" to Color(0xFFB7B7CE),
    "fairy" to Color(0xFFD685AD)
)

fun getTypeLocaleName(context: Context, typeEn: String): String {
    val resId = typeMap[typeEn]
    return resId?.let { context.getString(it) } ?: typeEn
}

fun getTypeColor(typeEn: String): Color {
    return typeColorMap[typeEn] ?: Color.Gray
}