package com.ultraluv.pokedev.ui.item.cardinfo.pokemon

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.network.model.PokemonSpecies
import com.ultraluv.pokedev.network.model.PokemonVariety
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.viewmodel.GetAbilityState
import com.ultraluv.pokedev.viewmodel.GetVersionGroupState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

data class ShowGenerationAbility(
    val slot: Int,
    val name: String?,
    val url: String?,
    val isHidden: Boolean
)

@Composable
fun PokemonAbilityCardInfo(
    showPokemonInfo: Boolean,
    pokemonInfo: PokemonVariety,
    pokemonSpecies: PokemonSpecies,
    generationUrl: String,
    onShowBottomSheet: () -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val currentGeneration = generationUrl.extractIdFromUrl()
    val abilityMap by viewModel.stateAbility.collectAsState()

    val finalList = remember(pokemonInfo, currentGeneration) {
        val list = mutableListOf<ShowGenerationAbility>()
        pokemonInfo.abilities?.forEach { ability ->
            list.add(
                ShowGenerationAbility(
                    slot = ability.slot ?: return@forEach,
                    name = ability.ability?.name,
                    url = ability.ability?.url,
                    isHidden = ability.isHidden
                )
            )
        }
        pokemonInfo.pastAbilities?.forEach { pastAbility ->
            val pastGen = pastAbility.generation?.url?.extractIdFromUrl() ?: return@forEach
            currentGeneration?.let { currentGeneration ->
                if (currentGeneration <= pastGen) {
                    pastAbility.abilities?.forEach { ability ->
                        val slot = ability.slot ?: return@forEach
                        if (ability.ability != null) {
                            val index = list.indexOfFirst { it.slot == slot }
                            list[index] = ShowGenerationAbility(
                                slot,
                                ability.ability.name,
                                ability.ability.url,
                                ability.isHidden
                            )
                        } else {
                            list.removeAll { it.slot == slot }
                        }
                    }
                }
            }
        }
        list.sortedBy { it.slot }
    }

    if (finalList.isEmpty()) return

    val pokemonSpeciesFlavorText =
        pokemonSpecies.flavorTextEntries?.let { entries ->
            getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                entries.lastOrNull { it.language?.name == lang }?.flavorText
            }
        } ?: ""

    currentGeneration?.let { currentGeneration ->
        AbilityBottomSheet(
            context,
            currentGeneration = currentGeneration,
            showBottomSheet = showPokemonInfo,
            onShowBottomSheet = { onShowBottomSheet() },
            pokemonSpeciesFlavorText,
            finalList,
            abilityMap,
        )
    }

}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AbilityBottomSheet(
    context: Context,
    currentGeneration: Int,
    showBottomSheet: Boolean,
    onShowBottomSheet: ()-> Unit,
    pokemonSpeciesFlavorText: String,
    finalList: List<ShowGenerationAbility>,
    abilityMap: Map<String, GetAbilityState>,
    viewModel: PokemonViewModel = hiltViewModel(),
) {
    val versionGroupMap by viewModel.stateVersionGroup.collectAsState()

    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false,
    )

    Box(modifier = Modifier.fillMaxSize()) {
        if (showBottomSheet) {
            ModalBottomSheet(
                sheetState = sheetState,
                onDismissRequest = { onShowBottomSheet() },
            ) {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(all = 16.dp)
                ) {
                    item {
                        Text(pokemonSpeciesFlavorText)
                    }

                    items(finalList.size){index->
                        val item = finalList[index]
                        val abilityId = item.url?.extractIdFromUrl().toString()

                        LaunchedEffect(abilityId) {
                            viewModel.getAbility(abilityId)
                        }

                        val abilityState = abilityMap[abilityId] ?: GetAbilityState.Idle

                        if (abilityState !is GetAbilityState.Success) return@items

                        val abilityGeneration = remember(abilityState) {
                            abilityState.ability.generation?.url?.extractIdFromUrl().toString()
                        }

                        val abilityName = remember(abilityState) {
                            abilityState.ability.names?.let { entries ->
                                getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                    entries.lastOrNull { it.language?.name == lang }?.name
                                }
                            } ?: ""
                        }

                        var abilityEffectEntries = remember(abilityState) {
                            abilityState.ability.effectEntries?.let { entries ->
                                getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                    entries.lastOrNull { it.language?.name == lang }?.effect
                                }
                            } ?: ""
                        }

                        val abilityFlavorText = remember(abilityState) {
                            abilityState.ability.flavorTextEntries?.let { entries ->
                                getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                    entries.lastOrNull { it.language?.name == lang }?.flavorText
                                }
                            } ?: ""
                        }

                        var effectChangesCheck = false

                        // Todo effectChanges 修正
                        abilityState.ability.effectChanges?.forEach effectChanges@{ pastValue ->
                            val pastVgId =
                                pastValue.versionGroup?.url?.extractIdFromUrl().toString()

                            LaunchedEffect(pastVgId) {
                                viewModel.getVersionGroup(pastVgId)
                            }

                            val pastVgState = versionGroupMap[pastVgId]
                            if (pastVgState !is GetVersionGroupState.Success) return@effectChanges

                            val pastVgGen =
                                pastVgState.versionGroup.generation?.url?.extractIdFromUrl()

                            if (
                                !effectChangesCheck &&
                                pastVgGen != null &&
                                currentGeneration <= pastVgGen
                            ) {
                                effectChangesCheck = true
                                abilityEffectEntries = pastValue.effectEntries?.let { entries ->
                                    getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                        entries.lastOrNull { it.language?.name == lang }?.effect
                                    }
                                }.orEmpty()
                            }
                        }

                        val abilityIsHidden = if (item.isHidden)
                            stringResource(R.string.yes)
                        else
                            stringResource(R.string.no)

                        Box(
                            contentAlignment = Alignment.Center,
                            modifier = Modifier
                                .padding(vertical = 10.dp)
                        ) {
                            Column(modifier = Modifier.fillMaxSize()) {
                                HorizontalDivider(thickness = 2.dp)
                                Text(
                                    text = "[ id ]: $abilityId"
                                )
                                Text(
                                    text = "[ " + stringResource(R.string.ability) + " ]: " + abilityName
                                )
                                Text(
                                    text = "[ " + stringResource(R.string.is_hidden) + " ]: " + abilityIsHidden
                                )
                                Text(
                                    text = "[ " + stringResource(R.string.introduce_generation) + " ]: " + abilityGeneration
                                )
                                HorizontalDivider(thickness = 2.dp)
                                Text(
                                    text = "[ " + stringResource(R.string.effect_entries) + " ]: " + abilityEffectEntries
                                )
                                HorizontalDivider(thickness = 2.dp)
                                Text(
                                    text = "[ " + stringResource(R.string.falvor_text) + " ]: " + abilityFlavorText
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}