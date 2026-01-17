package com.ultraluv.pokedev.util.language

import android.content.Context
import android.content.SharedPreferences
import androidx.core.content.edit

object LanguageManager {

    private const val PREF_NAME = "language_pref"
    private const val KEY_LANGUAGE = "app_language"

    private fun prefs(context: Context): SharedPreferences =
        context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)

    fun saveLanguage(context: Context, langTag: String) {
        prefs(context).edit { putString(KEY_LANGUAGE, langTag) }
    }

    fun getSavedLanguage(context: Context): String? =
        prefs(context).getString(KEY_LANGUAGE, "")
}