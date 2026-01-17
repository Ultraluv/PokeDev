package com.ultraluv.pokedev.ui.screen.home.berry

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.rememberLazyGridState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.paging.compose.collectAsLazyPagingItems
import com.ultraluv.pokedev.ui.item.card.BerryCardContainer
import com.ultraluv.pokedev.ui.item.cardplaceholder.CardPlaceholder
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.viewmodel.PokemonViewModel
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

@Composable
fun BerryListScreen(
    onBerryClick: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel(),
    viewModelSetting: SettingsViewModel = hiltViewModel(),
) {
    val pagingBerry = viewModel.berryPagingFlowNamed.collectAsLazyPagingItems()

    // setting berryPage
    val berryPage by viewModelSetting.berryPage.collectAsState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(berryPage),
        state = rememberLazyGridState(),
        modifier = Modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(all = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(
            count = pagingBerry.itemCount,
            key = { index -> pagingBerry[index]?.url?.extractIdFromUrl() ?: index }
        ) { index ->
            val item = pagingBerry[index]
            if (item == null) {
                CardPlaceholder()
            } else {
                BerryCardContainer(idOrName = item.url?.extractIdFromUrl().toString(), onBerryClick)
            }
        }

        pagingBerry.apply {
            when {
                loadState.append is androidx.paging.LoadState.Loading -> {
                    items(10) {
                    }
                }

                loadState.refresh is androidx.paging.LoadState.Loading -> {
                    items(20) {
                    }
                }
            }
        }
    }
}