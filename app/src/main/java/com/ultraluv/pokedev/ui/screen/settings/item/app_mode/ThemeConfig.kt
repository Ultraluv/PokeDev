package com.ultraluv.pokedev.ui.screen.settings.item.app_mode

import com.materialkolor.PaletteStyle
import com.ultraluv.pokedev.R

data class ThemeMode(
    val key: String,
    val icon: Int,
    val name: Int,
)

enum class ThemeModes(val themeMode: ThemeMode) {
    DARK(
        ThemeMode(
            key = "DARK",
            icon = R.drawable.dark_mode_24dp,
            name = R.string.theme_mode_dark,
        )
    ),

    LIGHT(
        ThemeMode(
            key = "LIGHT",
            icon = R.drawable.light_mode_24dp,
            name = R.string.theme_mode_light,
        )
    ),

    SYSTEM(
        ThemeMode(
            key = "SYSTEM",
            icon = R.drawable.system_mode_24dp,
            name = R.string.theme_mode_system,
        )
    );

    companion object {
        fun fromKey(key: String?): ThemeMode {
            return entries.firstOrNull { it.themeMode.key == key }?.themeMode ?: SYSTEM.themeMode
        }
    }
}

//sealed class ThemeMode(
//    val key: String,
//    val icon: Int,
//    val name: Int,
//) {
//    data object DARK : ThemeMode(
//        key = "DARK",
//        icon = R.drawable.dark_mode_24dp,
//        name = R.string.theme_mode_dark,
//    )
//
//    data object LIGHT : ThemeMode(
//        key = "LIGHT",
//        icon = R.drawable.light_mode_24dp,
//        name = R.string.theme_mode_light,
//    )
//
//    data object SYSTEM : ThemeMode(
//        key = "SYSTEM",
//        icon = R.drawable.system_mode_24dp,
//        name = R.string.theme_mode_system,
//    )
//
//    companion object {
//        val all = listOf(DARK, LIGHT, SYSTEM)
//        fun fromKey(key: String?): ThemeMode =
//            all.firstOrNull { it.key == key } ?: SYSTEM
//    }
//}

data class ThemeConfig(
    val themeMode: ThemeMode = ThemeModes.DARK.themeMode,
    val dynamicColor: Boolean = true,
    val paletteStyle: PaletteStyle = PaletteStyle.TonalSpot,
    val seedColor: Int? = 0,
)