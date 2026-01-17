package com.ultraluv.pokedev.datastore

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.materialkolor.PaletteStyle
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeConfig
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeMode
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeModes
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class SettingsRepository @Inject constructor(
    private val context: Context
) {
    companion object {
        // Todo Paging
        private val POKEMON_PAGE = intPreferencesKey("pokemon_page")
        private val BERRY_PAGE = intPreferencesKey("berry_page")
        private val ITEM_PAGE = intPreferencesKey("item_page")
        private val MOVE_PAGE = intPreferencesKey("move_page")

        // ToDo ThemeMode
        private val THEME_MODE = stringPreferencesKey("theme_mode")
        private val DYNAMIC_COLOR = booleanPreferencesKey("dynamic_color")
        private val PALETTE_STYLE = stringPreferencesKey("palette_style")
        private val SEED_COLOR = intPreferencesKey("seed_color")

    }

    // ToDo Paging
    val pokemonPageFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        (prefs[POKEMON_PAGE] ?: 2).coerceAtLeast(1)
    }
    suspend fun setPokemonPage(value: Int) {
        context.dataStore.edit { it[POKEMON_PAGE] = value }
    }

    val berryPageFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        (prefs[BERRY_PAGE] ?: 2).coerceAtLeast(1)
    }
    suspend fun setBerryPage(value: Int) {
        context.dataStore.edit { it[BERRY_PAGE] = value }
    }

    val itemPageFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        (prefs[ITEM_PAGE] ?: 2).coerceAtLeast(1)
    }
    suspend fun setItemPage(value: Int) {
        context.dataStore.edit { it[ITEM_PAGE] = value }
    }

    val movePageFlow: Flow<Int> = context.dataStore.data.map { prefs ->
        (prefs[MOVE_PAGE] ?: 2).coerceAtLeast(1)
    }
    suspend fun setMovePage(value: Int) {
        context.dataStore.edit { it[MOVE_PAGE] = value }
    }

    // ToDo ThemeMode
    val themeConfigFlow: Flow<ThemeConfig> =
        context.dataStore.data.map { prefs ->
            ThemeConfig(
                themeMode = ThemeModes.fromKey(
                    prefs[THEME_MODE] ?: ThemeModes.SYSTEM.themeMode.key
                ),
                dynamicColor = prefs[DYNAMIC_COLOR] ?: true,
                paletteStyle = PaletteStyle.valueOf(
                    prefs[PALETTE_STYLE]
                        ?: PaletteStyle.TonalSpot.name
                ),
                seedColor = prefs[SEED_COLOR]
            )
        }

    suspend fun updateThemeMode(mode: ThemeMode) {
        context.dataStore.edit {
            it[THEME_MODE] = mode.key
        }
    }

    suspend fun updateDynamicColor(enabled: Boolean) {
        context.dataStore.edit {
            it[DYNAMIC_COLOR] = enabled
        }
    }

    suspend fun updatePaletteStyle(style: PaletteStyle) {
        context.dataStore.edit {
            it[PALETTE_STYLE] = style.name
        }
    }

    suspend fun updateSeedColor(seedColorOrder: Int?) {
        context.dataStore.edit {
            if (seedColorOrder == null) {
                it.remove(SEED_COLOR)
            } else {
                it[SEED_COLOR] = seedColorOrder
            }
        }
    }
}