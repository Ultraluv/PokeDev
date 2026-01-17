package com.ultraluv.pokedev.util.base

import android.content.Context
import com.ultraluv.pokedev.R

data class GenerationNameI(
    val nameRes: Int,
    val url: String,
    val index: Int
)

val GenerationList = listOf(
    GenerationNameI(R.string.Generation_1, "https://pokeapi.co/api/v2/generation/1/", 1),
    GenerationNameI(R.string.Generation_2, "https://pokeapi.co/api/v2/generation/2/", 2),
    GenerationNameI(R.string.Generation_3, "https://pokeapi.co/api/v2/generation/3/", 3),
    GenerationNameI(R.string.Generation_4, "https://pokeapi.co/api/v2/generation/4/", 4),
    GenerationNameI(R.string.Generation_5, "https://pokeapi.co/api/v2/generation/5/", 5),
    GenerationNameI(R.string.Generation_6, "https://pokeapi.co/api/v2/generation/6/", 6),
    GenerationNameI(R.string.Generation_7, "https://pokeapi.co/api/v2/generation/7/", 7),
    GenerationNameI(R.string.Generation_8, "https://pokeapi.co/api/v2/generation/8/", 8),
    GenerationNameI(R.string.Generation_9, "https://pokeapi.co/api/v2/generation/9/", 9),
    GenerationNameI(R.string.Generation_10, "https://pokeapi.co/api/v2/generation/10/", 10),
    GenerationNameI(R.string.Generation_11, "https://pokeapi.co/api/v2/generation/11/", 11),
)

fun getGenerationLocaleName(context: Context, generationUrl: String): GenerationNameI {
    return GenerationList
        .firstOrNull { it.url == generationUrl }
        ?: GenerationNameI(R.string.Generation_9, generationUrl, 9)
}