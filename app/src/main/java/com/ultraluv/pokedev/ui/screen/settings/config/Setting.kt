package com.ultraluv.pokedev.ui.screen.settings.config

import com.ultraluv.pokedev.R

sealed class Setting(
    val title: Int,
    val subtitle: Int?,
) {
    data object SetPage : Setting(
        title = R.string.set_page,
        subtitle = R.string.set_page_subtitle
    )

    data object SetPokemonPage : Setting(
        title = R.string.set_pokemon_page_title,
        subtitle = null
    )

    data object SetBerryPage : Setting(
        title = R.string.set_berry_page_title,
        subtitle = null
    )

    data object SetItemPage : Setting(
        title = R.string.set_item_page_title,
        subtitle = null
    )

    data object SetMovePage : Setting(
        title = R.string.set_move_page_title,
        subtitle = null
    )

    data object SetLanguage : Setting(
        title = R.string.language,
        subtitle = null
    )

    data object SetAppMode : Setting(
        title = R.string.app_mode,
        subtitle = null
    )

    data object SetThemeMode : Setting(
        title = R.string.theme_mode,
        subtitle = null
    )

    data object SetDynamicColor : Setting(
        title = R.string.dynamic_color,
        subtitle = null
    )

    data object SetPaletteStyle : Setting(
        title = R.string.palette_style,
        subtitle = null
    )

    data object SetSeedColor : Setting(
        title = R.string.seed_color,
        subtitle = null
    )

    data object SetColorSchemePreview : Setting(
        title = R.string.color_scheme_preview,
        subtitle = null
    )
}