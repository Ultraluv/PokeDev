package com.ultraluv.pokedev.util.base

fun String.extractIdFromUrl(): Int? {
    return this.trimEnd('/')
        .substringAfterLast('/')
        .toIntOrNull()
}