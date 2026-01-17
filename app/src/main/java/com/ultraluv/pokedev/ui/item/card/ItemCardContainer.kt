package com.ultraluv.pokedev.ui.item.card

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.viewmodel.GetItemState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@Composable
fun ItemCardContainer(
    idOrName: String,
    onItemClick: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val itemMap by viewModel.stateItem.collectAsState()
    val itemState = itemMap[idOrName] ?: GetItemState.Idle

    LaunchedEffect(idOrName) {
        viewModel.getItem(idOrName)
    }

    if (itemState !is GetItemState.Success) return
    val item = itemState.item

    val itemLocaleName = remember(itemState) {
        itemState.item.names?.let { entries ->
            getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                entries.lastOrNull { it.language?.name == lang }?.name
            }
        } ?: itemState.item.name ?: ""
    }

    ItemCard(
        item = item,
        displayName = itemLocaleName,
        onCLick = {
            onItemClick(item.id.toString())
        }
    )
}