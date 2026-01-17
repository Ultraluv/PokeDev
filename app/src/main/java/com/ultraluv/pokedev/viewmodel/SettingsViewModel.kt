package com.ultraluv.pokedev.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.materialkolor.PaletteStyle
import com.ultraluv.pokedev.datastore.SettingsRepository
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeConfig
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeMode
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val repo: SettingsRepository
) : ViewModel() {

    // Todo Page
    val pokemonPage = repo.pokemonPageFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, 2)

    fun setPokemonPage(value: Int) = viewModelScope.launch {
        repo.setPokemonPage(value)
    }

    val berryPage = repo.berryPageFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, 2)

    fun setBerryPage(value: Int) = viewModelScope.launch {
        repo.setBerryPage(value)
    }

    val itemPage = repo.itemPageFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, 2)

    fun setItemPage(value: Int) = viewModelScope.launch {
        repo.setItemPage(value)
    }

    val movePage = repo.movePageFlow
        .stateIn(viewModelScope, SharingStarted.Lazily, 2)

    fun setMovePage(value: Int) = viewModelScope.launch {
        repo.setMovePage(value)
    }

    // ToDo ThemeMode
    val themeConfig = repo.themeConfigFlow
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.Lazily,
                initialValue = ThemeConfig()
            )

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch {
            repo.updateThemeMode(mode)
        }
    }

    fun setDynamicColor(enabled: Boolean) {
        viewModelScope.launch {
            repo.updateDynamicColor(enabled)
        }
    }

    fun setPaletteStyle(style: PaletteStyle) {
        viewModelScope.launch {
            repo.updatePaletteStyle(style)
        }
    }

    fun setSeedColor(color: Int?) {
        viewModelScope.launch {
            repo.updateSeedColor(color)
        }
    }
}