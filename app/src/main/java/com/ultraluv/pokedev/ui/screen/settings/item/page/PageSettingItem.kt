package com.ultraluv.pokedev.ui.screen.settings.item.page

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.ui.screen.settings.config.NumSlider
import com.ultraluv.pokedev.ui.screen.settings.config.Setting
import com.ultraluv.pokedev.ui.screen.settings.config.SettingItemList
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

@Composable
fun PageSettingItem(
    viewModel: SettingsViewModel = hiltViewModel()
) {
    val pokemonPage by viewModel.pokemonPage.collectAsState()
    val berryPage by viewModel.berryPage.collectAsState()
    val itemPage by viewModel.itemPage.collectAsState()
    val movePage by viewModel.movePage.collectAsState()

    // Todo PokemonSettingItem
    SettingItemList(
        setting = Setting.SetPokemonPage,
        subtitle = stringResource(R.string.current_number_of_columns) + pokemonPage.toString(),
    ) {
        NumSlider(
            "Pokemon Page",
            pokemonPage,
            1f..5f,
            onChange = { viewModel.setPokemonPage(it) })
    }

    // Todo BerrySettingItem
    SettingItemList(
        setting = Setting.SetBerryPage,
        subtitle = stringResource(R.string.current_number_of_columns) + berryPage.toString(),
    ) {
        NumSlider(
            "Berry Page",
            berryPage,
            1f..5f,
            onChange = { viewModel.setBerryPage(it) })
    }

    // Todo ItemSettingItem
    SettingItemList(
        setting = Setting.SetItemPage,
        subtitle = stringResource(R.string.current_number_of_columns) + itemPage.toString(),
    ) {
        NumSlider(
            "Item Page",
            itemPage,
            1f..5f,
            onChange = { viewModel.setItemPage(it) })
    }

    // Todo MoveSettingItem
    SettingItemList(
        setting = Setting.SetMovePage,
        subtitle = stringResource(R.string.current_number_of_columns) + movePage.toString(),
    ) {
        NumSlider(
            "Move Page",
            movePage,
            1f..5f,
            onChange = { viewModel.setMovePage(it) })
    }
}