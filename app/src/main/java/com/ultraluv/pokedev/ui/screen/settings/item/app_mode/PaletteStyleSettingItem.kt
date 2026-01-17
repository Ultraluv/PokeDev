package com.ultraluv.pokedev.ui.screen.settings.item.app_mode

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.materialkolor.PaletteStyle
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

@Composable
fun PaletteStyleSettingItem(
    onToggle: (Boolean, Boolean) -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
){
    var expand by remember { mutableStateOf(true) }

    if(expand){
        PaletteStyleSettingItemRow(
            onSelected = {
                viewModel.setPaletteStyle(it)
            },
            onDismiss = {
                onToggle(false,true)
            }
        )
    }
}

@Composable
fun PaletteStyleSettingItemRow(
    onSelected: (PaletteStyle) -> Unit,
    onDismiss: () -> Unit,
    viewModel: SettingsViewModel = hiltViewModel()
){
    val themeConfig by viewModel.themeConfig.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 10.dp)
    ) {
        PaletteStyle.entries.forEach { option ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .clickable {
                        onSelected(option)
                        onDismiss()
                    },
                verticalAlignment = Alignment.CenterVertically
            ) {
                RadioButton(
                    selected = option == themeConfig.paletteStyle,
                    onClick = {
                        onSelected(option)
                        onDismiss()
                    }
                )
                Text(
                    text = option.name,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier
                        .fillMaxWidth()
                )
            }
        }
    }
}