package com.ultraluv.pokedev.ui.screen.settings.config

import android.util.Log
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

fun isRememberSetting(setting: Setting): Boolean{
    return when(setting){
        Setting.SetAppMode -> false
        Setting.SetBerryPage -> false
        Setting.SetDynamicColor -> true // Todo
        Setting.SetItemPage -> false
        Setting.SetLanguage -> false
        Setting.SetMovePage -> false
        Setting.SetPage -> false
        Setting.SetPaletteStyle -> false
        Setting.SetPokemonPage -> false
        Setting.SetSeedColor -> false
        Setting.SetThemeMode -> false
        Setting.SetColorSchemePreview -> false
    }
}

@Composable
fun getRememberSettingValue(
    setting: Setting,
    viewModel: SettingsViewModel = hiltViewModel()
): Boolean{
    return when(setting){
        Setting.SetAppMode -> false
        Setting.SetBerryPage -> false
        Setting.SetDynamicColor -> {
            viewModel.themeConfig.collectAsState().value.dynamicColor
        }
        Setting.SetItemPage -> false
        Setting.SetLanguage -> false
        Setting.SetMovePage -> false
        Setting.SetPage -> false
        Setting.SetPaletteStyle -> false
        Setting.SetPokemonPage -> false
        Setting.SetSeedColor -> false
        Setting.SetThemeMode -> false
        Setting.SetColorSchemePreview -> false
    }
}

@Composable
fun SetRememberSettingValue(
    setting: Setting,
    value: Boolean,
    viewModel: SettingsViewModel = hiltViewModel()
){
    when(setting){
        Setting.SetAppMode -> {}
        Setting.SetBerryPage -> {}
        Setting.SetDynamicColor -> {
            Log.e("SetDynamicColor", value.toString())
            viewModel.setDynamicColor(value)
        }
        Setting.SetItemPage -> {}
        Setting.SetLanguage -> {}
        Setting.SetMovePage -> {}
        Setting.SetPage -> {}
        Setting.SetPaletteStyle -> {}
        Setting.SetPokemonPage -> {}
        Setting.SetSeedColor -> {}
        Setting.SetThemeMode -> {}
        Setting.SetColorSchemePreview -> {}
    }
}