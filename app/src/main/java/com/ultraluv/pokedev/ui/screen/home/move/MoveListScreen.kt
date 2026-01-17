package com.ultraluv.pokedev.ui.screen.home.move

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
import com.ultraluv.pokedev.ui.item.card.MoveCardContainer
import com.ultraluv.pokedev.ui.item.cardplaceholder.CardPlaceholder
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.viewmodel.PokemonViewModel
import com.ultraluv.pokedev.viewmodel.SettingsViewModel

@Composable
fun MoveListScreen(
    onMoveClick: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel(),
    viewModelSetting: SettingsViewModel = hiltViewModel(),
) {
    val pagingMove = viewModel.movePagingFlowNamed.collectAsLazyPagingItems()

    // setting movePage
    val movePage by viewModelSetting.movePage.collectAsState()

    LazyVerticalGrid(
        columns = GridCells.Fixed(movePage),
        state = rememberLazyGridState(),
        modifier = Modifier
            .fillMaxSize(),
        contentPadding = PaddingValues(all = 8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        items(
            count = pagingMove.itemCount,
            key = { index -> pagingMove[index]?.url?.extractIdFromUrl() ?: index }
        ) { index ->
            val item = pagingMove[index]
            if (item == null) {
                CardPlaceholder()
            } else {
                MoveCardContainer(idOrName = item.url?.extractIdFromUrl().toString(), onMoveClick)
            }
        }

        pagingMove.apply {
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