package com.ultraluv.pokedev.util.base

import android.app.LocaleManager
import android.content.Context
import android.os.Build
import com.ultraluv.pokedev.util.language.LanguageManager

fun getPreferredLanguages(context: Context): List<String> {
    val savedLanguage = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
        val localeManager = context.getSystemService(LocaleManager::class.java)
        val locales = localeManager.applicationLocales
        if (!locales.isEmpty) locales[0].toLanguageTag() else null
    } else {
        LanguageManager
            .getSavedLanguage(context)
            ?.takeIf { it.isNotBlank() }
    }

//    Log.e("TAG", "getPreferredLanguages: $savedLanguage")

    val fallback = listOf("zh-Hans", "zh-Hant", "en", "ja-Hrkt")

    return buildList {
        if (savedLanguage != null) {
            if(savedLanguage.contains("en")){
                add("en")
            }else if(savedLanguage.contains("ja")){
                add("ja-Hrkt")
            }
        }
        addAll(fallback)
    }.distinct()
}