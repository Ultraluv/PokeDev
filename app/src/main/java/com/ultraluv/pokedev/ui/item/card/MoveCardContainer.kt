package com.ultraluv.pokedev.ui.item.card

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalContext
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.viewmodel.GetMoveState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@Composable
fun MoveCardContainer(
    idOrName: String,
    onMoveClick: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val moveMap by viewModel.stateMove.collectAsState()
    val moveState = moveMap[idOrName] ?: GetMoveState.Idle

    LaunchedEffect(idOrName) {
        viewModel.getMove(idOrName)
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

    MoveCard(
        move = move,
        displayName = moveLocaleName,
        onCLick = {
            onMoveClick(move.id.toString())
        }
    )
}