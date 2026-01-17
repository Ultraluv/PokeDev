package com.ultraluv.pokedev.ui.screen.settings.config

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.ui.screen.settings.item.language.LanguageSettingItem
import com.ultraluv.pokedev.ui.screen.settings.item.page.PageSettingItem
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.AppModeSettingItem
import com.ultraluv.pokedev.util.language.ContextUtils.getCurrentLocaleString
import com.ultraluv.pokedev.viewmodel.SettingsViewModel
import kotlin.math.roundToInt
import androidx.compose.runtime.collectAsState
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.ui.theme.SeedColors

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel()
){
    val context = LocalContext.current

    var currentLocale by remember { mutableStateOf(context.getCurrentLocaleString()) }

    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column {
            // Todo AppModeSettingItem
            SettingItemList(
                setting = Setting.SetAppMode,
                subtitle =
                    if(viewModel.themeConfig.collectAsState().value.dynamicColor){
                        "[" + stringResource(viewModel.themeConfig.collectAsState().value.themeMode.name) + "]" +
                        "[" + stringResource(R.string.dynamic_color) + "]"
                    }else{
                        "[" + stringResource(viewModel.themeConfig.collectAsState().value.themeMode.name) + "]" +
                        "[" + viewModel.themeConfig.collectAsState().value.paletteStyle.name + "]" +
                        "[" + stringResource(SeedColors.fromOrder(viewModel.themeConfig.collectAsState().value.seedColor).nameRes) + "]"
                    }
            ) {
                AppModeSettingItem()
            }
            // Todo PageSettingItem
            SettingItemList(
                setting = Setting.SetPage,
                subtitle = Setting.SetPage.subtitle?.let { stringResource(it) },
            ) {
                PageSettingItem()
            }

            // Todo LanguageSettingItem
            // Todo EndPointExpand [Bug] (O.o) in LanguageSettingItem
            SettingItemList(
                setting = Setting.SetLanguage,
                subtitle = currentLocale,
            ) { onToggle ->
                LanguageSettingItem(
                    onToggle = { toggle, back ->
                        onToggle(toggle, back)
                        currentLocale = context.getCurrentLocaleString()
                    },
                )
            }

            SettingItemList(
                setting = Setting.SetColorSchemePreview,
                subtitle = null,
            ) {
                ColorSchemePreview()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NumSlider(
    label: String,
    value: Int,
    valueRange: ClosedFloatingPointRange<Float>,
    onChange: (Int) -> Unit
) {
    val sliderState = remember {
        SliderState(
            value = value.toFloat(),
            valueRange = valueRange,
            onValueChangeFinished = {},
        )
    }

    LaunchedEffect(value) {
        if (sliderState.value.roundToInt() != value) {
            sliderState.value = value.toFloat()
        }
    }

    val interactionSource = remember { MutableInteractionSource() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        val currentValue = sliderState.value.roundToInt()
        Text(text = "$label : $currentValue")
        Slider(
            state = sliderState,
            interactionSource = interactionSource,
            thumb = { sliderState ->
                SliderDefaults.Thumb(interactionSource = interactionSource)
            },
            track = {
                SliderDefaults.Track(
                    sliderState = sliderState,
                )
            },
        )

        LaunchedEffect(sliderState.value) {
            sliderState.onValueChangeFinished = {
                sliderState.value = currentValue.toFloat()
                onChange(currentValue)
            }
        }
    }
}