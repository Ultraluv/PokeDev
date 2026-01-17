package com.ultraluv.pokedev.ui.item.cardinfo.pokemon

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.carousel.HorizontalMultiBrowseCarousel
import androidx.compose.material3.carousel.rememberCarouselState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.network.model.PokemonSpecies
import com.ultraluv.pokedev.ui.item.card.PokemonCardContainer
import com.ultraluv.pokedev.util.base.extractEvolutionChain
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.viewmodel.GetEvolutionChainState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonEvolutionChainCardInfo(
    pokemonSpecies: PokemonSpecies,
    onPokemonClick: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    var show by rememberSaveable { mutableStateOf(false) }

    val showScale by animateFloatAsState(
        targetValue = if (show) 1.02f else 1f, label = "showScale"
    )

    Column {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(8.dp)
                .graphicsLayer {
                    scaleX = showScale
                    scaleY = showScale
                }
                .clickable { show = !show },
            elevation = CardDefaults.cardElevation(4.dp),
        ) {
            Row {
                HeaderText(stringResource(R.string.evolution_chain))
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = show,
                    onCheckedChange = {
                        show = it
                    },
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                )
            }
        }

        val evolutionChainId = pokemonSpecies.evolutionChain?.url?.extractIdFromUrl().toString()

        LaunchedEffect(evolutionChainId) {
            viewModel.getEvolutionChain(evolutionChainId)
        }

        val evolutionChainMap by viewModel.stateEvolutionChain.collectAsState()

        val evolutionChainState = evolutionChainMap[evolutionChainId]

        if (evolutionChainState !is GetEvolutionChainState.Success) return

        val speciesList = evolutionChainState.evolutionChain.chain?.let { extractEvolutionChain(it) }


        AnimatedVisibility(
            visible = show,
            modifier = Modifier.fillMaxSize()
        ) {
            Column {
                HorizontalMultiBrowseCarousel(
                    state = rememberCarouselState { speciesList?.count() ?: 0 },
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight(),
                    preferredItemWidth = 186.dp,
                    itemSpacing = 8.dp,
                    contentPadding = PaddingValues(horizontal = 16.dp)
                ) { i ->
                    Box(
                        modifier = Modifier.clip(MaterialTheme.shapes.large)
                    ) {
                        speciesList?.get(i)?.url?.extractIdFromUrl().toString().let {
                            PokemonCardContainer(idOrName = it, onPokemonClick)
                        }
                    }
                }

                speciesList?.forEach { species ->
                    species.url?.extractIdFromUrl().toString().let {
                        PokemonCardContainer(idOrName = it, onPokemonClick)
                    }
                }
            }
        }
    }
}