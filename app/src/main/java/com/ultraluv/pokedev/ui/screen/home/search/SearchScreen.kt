package com.ultraluv.pokedev.ui.screen.home.search

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.ultraluv.pokedev.ui.item.card.ItemCardContainer
import com.ultraluv.pokedev.ui.item.card.MoveCardContainer
import com.ultraluv.pokedev.ui.item.card.PokemonCardContainer
import com.ultraluv.pokedev.ui.item.search.SearchBar

@Composable
fun SearchScreen(
    onPokemonClick: (String) -> Unit,
    onItemClick: (String) -> Unit,
    onMoveClick: (String) -> Unit,
) {
    var idOrName: String? by rememberSaveable { mutableStateOf(null) }
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Column {
            SearchBar(
                "Input IdORName",
                onSearch = { it ->
                    idOrName = it
                },
                endPoint = {
                    // Todo filter
                    idOrName?.let { PokemonCardContainer(idOrName = it, onPokemonClick) }
                    idOrName?.let { ItemCardContainer(idOrName = it, onItemClick) }
                    idOrName?.let { MoveCardContainer(idOrName = it, onMoveClick) }
                }
            )
        }
    }
}