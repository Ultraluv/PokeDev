package com.ultraluv.pokedev.ui.item.cardinfo.item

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
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.ui.item.card.ImageBox
import com.ultraluv.pokedev.viewmodel.GetItemState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ItemCardInfoContainerAndFilter(
    id: String,
    viewModel: PokemonViewModel = hiltViewModel(),
){
    // BerryInfo ? Do Don't

    // ItemInfo
    val itemMap by viewModel.stateItem.collectAsState()
    val itemState = itemMap[id] ?: GetItemState.Idle

    LaunchedEffect(id) {
        viewModel.getItem(id)
    }

    if (itemState !is GetItemState.Success) return

    val itemInfo = itemState.item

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
                Box(
                    modifier = Modifier
                        .padding(all = 20.dp)
                        .align(Alignment.Center),
                    contentAlignment = Alignment.Center
                ) {
                    ImageBox(itemInfo)
                }
                Text(
                    text = "${itemInfo.id}",
                    fontSize = 18.sp,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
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
                    Text(text = "id:" + "${itemInfo.id}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "name:" + "${itemInfo.name}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "cost:" + "${itemInfo.cost}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "flingPower:" + "${itemInfo.flingPower}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "flingEffect:" + "${itemInfo.flingEffect}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "attributes:" + "${itemInfo.attributes}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "category:" + "${itemInfo.category}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "effectEntries:" + "${itemInfo.effectEntries}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "flavorTextEntries:" + "${itemInfo.flavorTextEntries}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "gameIndices:" + "${itemInfo.gameIndices}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "names:" + "${itemInfo.names}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "heldByPokemon:" + "${itemInfo.heldByPokemon}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "babyTriggerFor:" + "${itemInfo.babyTriggerFor}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "sprites:" + "${itemInfo.sprites}")
                    HorizontalDivider(thickness = 2.dp)
                    Text(text = "machines:" + "${itemInfo.machines}")
                    HorizontalDivider(thickness = 2.dp)
                }
            }
        }
    }
}