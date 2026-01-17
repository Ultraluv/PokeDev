package com.ultraluv.pokedev.ui.screen.settings.item.app_mode

import androidx.compose.foundation.layout.Column
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.ui.screen.settings.config.Setting
import com.ultraluv.pokedev.ui.screen.settings.config.SettingItemList
import com.ultraluv.pokedev.ui.theme.SeedColors
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

@Composable
fun AppModeSettingItem(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val config = viewModel.themeConfig.collectAsState().value

    SettingItemList(
        setting = Setting.SetThemeMode,
        subtitle = stringResource(config.themeMode.name)
    ) { onToggle ->
        ThemeModeSettingItem(
            onToggle = { toggle, back ->
                onToggle(toggle, back)
            },
        )
    }
    SettingItemList(
        setting = Setting.SetDynamicColor,
        subtitle = config.dynamicColor.toString()
    ) {
        Column {
            SettingItemList(
                setting = Setting.SetPaletteStyle,
                subtitle = config.paletteStyle.name
            ) { onToggle ->
                PaletteStyleSettingItem(
                    onToggle = { toggle, back ->
                        onToggle(toggle, back)
                    },
                )
            }
            SettingItemList(
                setting = Setting.SetSeedColor,
                subtitle = stringResource(SeedColors.fromOrder(config.seedColor).nameRes)
            ) { onToggle ->
                SeedColorSettingItem(
                    onToggle = { toggle, back ->
                        onToggle(toggle, back)
                    },
                )
            }
        }
    }
}