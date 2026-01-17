package com.ultraluv.pokedev.ui.item.card

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.viewmodel.GetPokemonState
import com.ultraluv.pokedev.viewmodel.GetPokemonSpeciesState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@Composable
fun PokemonCardContainer(
    idOrName: String,
    onPokemonClick: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    LaunchedEffect(idOrName) {
        viewModel.getPokemon(idOrName)
    }

    val context = LocalContext.current

    val pokemonMap by viewModel.statePokemon.collectAsState()

    val pokemonState = pokemonMap[idOrName] ?: GetPokemonState.Idle

    if(pokemonState !is GetPokemonState.Success) return

    val pokemon = pokemonState.pokemon

    val pokemonSpeciesIdOrName = pokemon.species?.url?.extractIdFromUrl().toString()

    LaunchedEffect(pokemonSpeciesIdOrName) {
        viewModel.getPokemonSpecies(pokemonSpeciesIdOrName)
    }

    val pokemonSpeciesMap by viewModel.statePokemonSpecies.collectAsState()

    val pokemonSpeciesState = pokemonSpeciesMap[pokemonSpeciesIdOrName] ?: GetPokemonSpeciesState.Idle

    if(pokemonSpeciesState !is GetPokemonSpeciesState.Success) return

    val displayName = if(idOrName == pokemonSpeciesIdOrName) {
        pokemonSpeciesState.pokemonSpecies.names
            .let { name ->
                getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                    name?.lastOrNull { it.language?.name == lang }?.name
                }
            } ?: ""
    }else{
        pokemon.name?: ""
    }

    PokemonCard(
        pokemon,
        displayName,
        onCLick = {
            onPokemonClick(pokemon.id.toString())
        }
    )
}