package com.ultraluv.pokedev.ui.item.card

import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.viewmodel.GetBerryState
import com.ultraluv.pokedev.viewmodel.GetItemState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@Composable
fun BerryCardContainer(
    idOrName: String,
    onBerryClick: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val berryMap by viewModel.stateBerry.collectAsState()
    val berryState = berryMap[idOrName] ?: GetBerryState.Idle

    LaunchedEffect(idOrName) {
        viewModel.getBerry(idOrName)
    }

    if (berryState !is GetBerryState.Success) return

    val berry = berryState.berry
    val itemNum = berry.item?.url?.extractIdFromUrl().toString()

    val itemMap by viewModel.stateItem.collectAsState()
    val itemState = itemMap[itemNum] ?: GetItemState.Idle

    LaunchedEffect(itemNum) {
        viewModel.getItem(itemNum)
    }

    if (itemState !is GetItemState.Success) return
    val item = itemState.item

    val berryLocaleName = remember(itemState) {
        itemState.item.names?.let { entries ->
            getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                entries.lastOrNull { it.language?.name == lang }?.name
            }
        } ?: ""
    }

    BerryCard(
        item = item,
        displayName = berryLocaleName,
        onCLick = {
            onBerryClick(item.id.toString())
        }
    )

    // Todo
}