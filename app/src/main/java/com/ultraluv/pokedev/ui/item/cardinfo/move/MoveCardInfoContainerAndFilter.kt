package com.ultraluv.pokedev.ui.item.cardinfo.move

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.viewmodel.GetMoveState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MoveCardInfoContainerAndFilter(
    id: String,
    viewModel: PokemonViewModel = hiltViewModel(),
){
    val context = LocalContext.current

    val moveMap by viewModel.stateMove.collectAsState()
    val moveState = moveMap[id] ?: GetMoveState.Idle

    LaunchedEffect(id) {
        viewModel.getMove(id)
    }

    if (moveState !is GetMoveState.Success) return
    val move = moveState.move

    val moveLocaleName = remember(moveState) {
        moveState.move.names?.let { entries ->
            getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                entries.lastOrNull { it.language?.name == lang }?.name
            }
        } ?: moveState.move.name ?: ""
    }

    var showBottomSheet by remember { mutableStateOf(false) }

    // Card
    Column (
        modifier = Modifier
            .fillMaxSize()
    ){
        Card(
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp,
                pressedElevation = 8.dp
            ),
            onClick = {
                showBottomSheet = true
            },
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(all = 8.dp)
        ) {
            Box(
                modifier = Modifier
                    .aspectRatio(1f),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = moveLocaleName,
                    fontSize = 18.sp,
                    modifier = Modifier
                        .align(Alignment.Center)
                )
            }
        }
    }
    // Todo
    val sheetState = rememberModalBottomSheetState(
        skipPartiallyExpanded = false,
        // Todo Expanded
        // confirmValueChange = { newValue ->
        //     newValue != SheetValue.Expanded
        // }
    )

    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        val scrollState = rememberScrollState()

        if (showBottomSheet) {
            ModalBottomSheet(
                sheetState = sheetState,
                onDismissRequest = { showBottomSheet = false },
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .verticalScroll(scrollState)
                ) {
                    Text(text = "id:" + "${move.id}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "name:" + "${move.name}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "accuracy:" + "${move.accuracy}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "effectChance:" + "${move.effectChance}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "pp:" + "${move.pp}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "priority:" + "${move.priority}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "power:" + "${move.power}")
                    HorizontalDivider(thickness = 2.dp)

                    Text(text = "[generation]:")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "generation:" + "${move.generation}")
                    HorizontalDivider(thickness = 2.dp)

                    /*
                        specific-move	特定招式目标
                        selected-pokemon-me-first	选中宝可梦 我方优先
                        ally	我方单体
                        users-field	使用者一方的场地
                        user-or-ally	使用者或我方同伴
                        opponents-field	对手一方的场地
                        user	使用者自身
                        random-opponent	随机对手
                        all-other-pokemon	除自身外的所有宝可梦
                        selected-pokemon	选中的宝可梦
                        all-opponents	所有对手
                        entire-field	整个场地
                        user-and-allies	使用者及我方全体
                        all-pokemon	场上所有宝可梦
                        all-allies	我方全体
                        fainting-pokemon	濒死的宝可梦
                     */
                    Text(text = "[target]:")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "target:" + "${move.target}")
                    HorizontalDivider(thickness = 2.dp)

                    Text(text = "[type]:")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "type:" + "${move.type}")
                    HorizontalDivider(thickness = 2.dp)

                    Text(text = "[damageClass]:")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "damageClass:" + "${move.damageClass}")
                    HorizontalDivider(thickness = 2.dp)

                    Text(text = "[effectChanges]:") // id: 26
                    HorizontalDivider(thickness = 2.dp)
                    if (move.effectChanges.isNullOrEmpty()) {
                        Text(text = "effectChanges: none")
                    } else {
                        move.effectChanges.forEach { effectChange ->
                            val versionGroupName = effectChange.versionGroup?.name ?: "unknown"
                            Text(
                                text = "versionGroup: $versionGroupName"
                            )
                            if (effectChange.effectEntries.isNullOrEmpty()) {
                                Text(text = "  - no effect entries")
                            } else {
                                effectChange.effectEntries.forEach { effect ->
                                    val effectText = effect.effect ?: "unknown effect"
                                    val language = effect.language?.name ?: "unknown"
                                    Text(
                                        text = "  - [$language] $effectText"
                                    )
                                }
                            }
                            HorizontalDivider(thickness = 1.dp)
                        }
                    }
                    HorizontalDivider(thickness = 2.dp)

                    Text(text = "[statChanges]:") // id:349 + 28 -
                    HorizontalDivider(thickness = 2.dp)
                    if (move.statChanges.isNullOrEmpty()) {
                        Text(text = "statChanges: none")
                    } else {
                        move.statChanges.forEach { statChange ->
                            val statName = statChange.stat?.name ?: "unknown"
                            val change = statChange.change ?: 0

                            Text(
                                text = "statChanges: $statName ${if (change > 0) "+$change" else change.toString()}"
                            )
                        }
                    }
                    HorizontalDivider(thickness = 2.dp)

                    Text(text = "[meta]:")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "ailment:" + "${move.meta?.ailment}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "category:" + "${move.meta?.category}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "minHits:" + "${move.meta?.minHits}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "maxHits:" + "${move.meta?.maxHits}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "minTurns:" + "${move.meta?.minTurns}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "maxTurns:" + "${move.meta?.maxTurns}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "drain:" + "${move.meta?.drain}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "healing:" + "${move.meta?.healing}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "critRate:" + "${move.meta?.critRate}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "ailmentChance:" + "${move.meta?.ailmentChance}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "flinchChance:" + "${move.meta?.flinchChance}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "statChance:" + "${move.meta?.statChance}")
                    HorizontalDivider(thickness = 2.dp)

                    Text(text = "[learnedByPokemon]:")
                    HorizontalDivider(thickness = 2.dp)
                    if (move.learnedByPokemon.isNullOrEmpty()) {
                        Text(text = "learnedByPokemon: none")
                    } else {
                        move.learnedByPokemon.forEach { learnedByPokemon ->
                            val learnedByPokemonName = learnedByPokemon.name ?: "unknown"
                            val learnedByPokemonUrl = learnedByPokemon.url ?: "unknown"

                            Text(
                                text = "learnedByPokemon: $learnedByPokemonName $learnedByPokemonUrl"
                            )
                        }
                    }
                }
            }
        }
    }
}