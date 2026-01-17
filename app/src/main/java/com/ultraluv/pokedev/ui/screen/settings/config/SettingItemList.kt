package com.ultraluv.pokedev.ui.screen.settings.config

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.vectorResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.ui.screen.settings.base.AddBaseSettingItem
import com.ultraluv.pokedev.ui.screen.settings.base.EnableExpand
import com.ultraluv.pokedev.ui.screen.settings.base.EndPointExpand
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

@Composable
fun SettingItemList(
    setting: Setting,
    subtitle: String? = null,
    viewModel: SettingsViewModel = hiltViewModel(),
    endPoint: @Composable (onToggle: (Boolean, Boolean) -> Unit) -> Unit
){
    when(setting){
        Setting.SetPage -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.column_width_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandBottomSheet,
                reverse = false,
            )
        }
        Setting.SetPokemonPage -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.pokemon_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = false,
            )
        }
        Setting.SetBerryPage -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.berry_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = false,
            )
        }
        Setting.SetItemPage -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.item_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = false,
            )
        }
        Setting.SetMovePage -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.move_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = false,
            )
        }
        Setting.SetLanguage -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.language_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandNew,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandNone,
                reverse = false,
            )
        }
        Setting.SetAppMode -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = viewModel.themeConfig.collectAsState().value.themeMode.icon),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandBottomSheet,
                reverse = false,
            )
        }
        Setting.SetThemeMode -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = viewModel.themeConfig.collectAsState().value.themeMode.icon),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = false,
            )
        }
        Setting.SetDynamicColor -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.dynamic_colors),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandSwitch,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = true,
            )
        }
        Setting.SetPaletteStyle -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.palette_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = false,
            )
        }
        Setting.SetSeedColor -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.format_color_fill_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandColumn,
                reverse = false,
            )
        }

        Setting.SetColorSchemePreview -> {
            AddBaseSettingItem(
                imageVector = ImageVector.vectorResource(id = R.drawable.format_color_fill_24dp),
                setting = setting,
                subtitle = subtitle,
                enableExpand = EnableExpand.EnableExpandCircle,
                endPoint = endPoint,
                endPointExpand = EndPointExpand.EndPointExpandBottomSheet,
                reverse = false,
            )
        }
    }
}