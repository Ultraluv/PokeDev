package com.ultraluv.pokedev.util.language

import android.app.Activity
import android.app.LocaleManager
import android.content.Context
import android.content.ContextWrapper
import android.content.res.Configuration
import android.os.Build
import android.os.LocaleList
import androidx.core.os.LocaleListCompat
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.util.base.LocaleConfigCompat
import com.ultraluv.pokedev.util.base.toList
import java.util.Locale

object ContextUtils {

    fun Context.applyAppLocale(): Context {
        val locales = LanguageManager.getSavedLanguage(this)

        val config = Configuration(resources.configuration)
        val localeList = LocaleList.forLanguageTags(locales)
        config.setLocales(localeList)

        return createConfigurationContext(config)
    }

    fun Context.getLanguages(): Map<String, String> {
        val supportedLocales = LocaleConfigCompat(this).supportedLocales

        val languages = mutableListOf("" to getString(R.string.system))

        supportedLocales?.toList()?.forEach { locale ->
            languages.add(
                locale.toLanguageTag() to locale.getDisplayName(locale)
                    .replaceFirstChar(Char::uppercase)
            )
        }

        val result = languages.let { tags ->
            listOf(tags.first()) + tags.drop(1).sortedBy { it.second }
        }.toMap()

        return result
    }

    fun Context.getCurrentLocaleString(): String {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val localeManager = getSystemService(LocaleManager::class.java)
            val systemLocales = localeManager.applicationLocales

            if (systemLocales.isEmpty) {
                return getString(R.string.system)
            }

            val locale = systemLocales[0]
            return locale.displayName
        }else{
            val locales = LanguageManager.getSavedLanguage(this)
            if (locales == "") {
                return getString(R.string.system)
            }
            return getDisplayName(locales)
        }
    }

    fun getDisplayName(
        lang: String?,
        useDefaultLocale: Boolean = false
    ): String {
        if (lang == null) {
            return ""
        }

        val locale = when (lang) {
            "" -> {
                LocaleListCompat.getAdjustedDefault()[0]
            }
            else -> {
                Locale.forLanguageTag(lang)
            }
        }
        return locale!!.getDisplayName(
            if (useDefaultLocale) {
                Locale.getDefault()
            } else {
                locale
            }
        ).replaceFirstChar { it.uppercase(locale) }
    }

    fun Context.findActivity(): Activity? = when (this) {
        is Activity -> this
        is ContextWrapper -> baseContext.findActivity()
        else -> null
    }
}