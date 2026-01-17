package com.ultraluv.pokedev.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

@Composable
fun PokeDevTheme(
    viewModel: SettingsViewModel = hiltViewModel(),
    content: @Composable () -> Unit
) {
    val context = LocalContext.current
    val config = viewModel.themeConfig.collectAsState().value
    val colorScheme = resolveColorScheme(context, config)

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}