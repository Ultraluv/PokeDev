package com.ultraluv.pokedev.ui.item.cardinfo.pokemon

import android.content.Context
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.network.model.Move
import com.ultraluv.pokedev.network.model.PokemonMoveVersion
import com.ultraluv.pokedev.network.model.PokemonVariety
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.util.base.getDamageClassChineseName
import com.ultraluv.pokedev.util.base.getDamageClassColor
import com.ultraluv.pokedev.util.base.getLearnMethodLocaleName
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.util.base.getTypeColor
import com.ultraluv.pokedev.util.base.getTypeLocaleName
import com.ultraluv.pokedev.util.base.getVersionLocaleName
import com.ultraluv.pokedev.viewmodel.GetMoveState
import com.ultraluv.pokedev.viewmodel.GetVersionGroupState
import com.ultraluv.pokedev.viewmodel.PokemonViewModel

@OptIn(ExperimentalStdlibApi::class)
@Composable
fun PokemonMoveCardInfo(
    pokemonInfo: PokemonVariety,
    bgColor: Color,
    generationUrl: String,
    onMoveToggle: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    val context = LocalContext.current
    val textColor = if (bgColor.luminance() > 0.5f) Color.Black else Color.White
    val shadowColor = if (bgColor.luminance() < 0.5f) Color.Black else Color.White

    val moveInfoMap by viewModel.stateMove.collectAsState()
    val versionGroupMap by viewModel.stateVersionGroup.collectAsState()

    var showMoves by rememberSaveable { mutableStateOf(false) }

    val showMovesScale by animateFloatAsState(
        targetValue = if (showMoves) 1.02f else 1f, label = "showMovesScale"
    )

    val expandedMove = remember { mutableStateMapOf<String, Boolean>() }

    Column(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Card(
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
                .padding(8.dp)
                .graphicsLayer {
                    scaleX = showMovesScale
                    scaleY = showMovesScale
                }
                .clickable { showMoves = !showMoves },
            elevation = CardDefaults.cardElevation(4.dp),
        ) {
            Row {
                HeaderText(stringResource(R.string.move_group))
                Spacer(modifier = Modifier.weight(1f))
                Switch(
                    checked = showMoves,
                    onCheckedChange = {
                        showMoves = it
                    },
                    modifier = Modifier
                        .padding(horizontal = 10.dp)
                )
            }
        }

        // Moves List
        Column {
            AnimatedVisibility(
                visible = showMoves,
                modifier = Modifier.fillMaxSize()
            ) {
                Column(verticalArrangement = Arrangement.spacedBy(2.dp)) {
                    pokemonInfo.moves.orEmpty().forEach pokemonInfo@{ move ->
                        if (!move.versionGroupDetails.isNullOrEmpty()) {
                            // Todo move
                            val moveId = move.move?.url?.extractIdFromUrl().toString()

                            LaunchedEffect(moveId) {
                                viewModel.getMove(moveId)
                            }

                            // Todo Info
                            var moveInfo = Move()

                            // Todo expanded
                            val expanded = expandedMove[moveId] ?: false
                            val scale by animateFloatAsState(
                                targetValue = if (expanded) 0.95f else 1f,
                                label = "cardScale"
                            )

                            // Todo move text
                            var movePower = moveInfo.power ?: 0
                            var moveAccuracy = moveInfo.accuracy ?: 0
                            var movePP = moveInfo.pp ?: 0
                            var moveEffectChance = moveInfo.effectChance ?: 0

                            var learnMethodText: String? = ""

                            // Todo currentGen
                            val currentGen = generationUrl.extractIdFromUrl()

                            // Todo Check
                            var check = false // fuck check (O.o)

                            // Todo versionGroup
                            move.versionGroupDetails.forEach versionGroup@{ vgDetail ->
                                // Todo State
                                val moveState = moveInfoMap[moveId]
                                if (moveState !is GetMoveState.Success) return@versionGroup
                                moveInfo = moveState.move

                                val vgId = vgDetail.versionGroup?.url?.extractIdFromUrl().toString()

                                LaunchedEffect(vgId) {
                                    viewModel.getVersionGroup(vgId)
                                }

                                val vgState = versionGroupMap[vgId]
                                if (vgState !is GetVersionGroupState.Success) return@versionGroup

                                val vgGen = vgState.versionGroup.generation?.url?.extractIdFromUrl()
                                if (vgGen != currentGen) return@versionGroup

                                check = true

                                // Todo 拼接 learnMethodText
                                learnMethodText += buildInfoText(context, vgDetail)

                                var pastValuesChangeCheck = false

                                // Todo pastValues 修正
                                moveInfo.pastValues?.forEach pastValues@{ pastValue ->

                                    val pastVgId =
                                        pastValue.versionGroup?.url?.extractIdFromUrl().toString()

                                    LaunchedEffect(pastVgId) {
                                        viewModel.getVersionGroup(pastVgId)
                                    }

                                    val pastVgState = versionGroupMap[pastVgId]
                                    if (pastVgState !is GetVersionGroupState.Success) return@pastValues

                                    val pastVgGen =
                                        pastVgState.versionGroup.generation?.url?.extractIdFromUrl()

                                    if (
                                        !pastValuesChangeCheck &&
                                        pastVgGen != null &&
                                        currentGen != null &&
                                        currentGen <= pastVgGen
                                    ) {
                                        pastValuesChangeCheck = true
                                        pastValue.power?.let { movePower = it }
                                        pastValue.accuracy?.let { moveAccuracy = it }
                                        pastValue.pp?.let { movePP = it }
                                        pastValue.effectChance?.let { moveEffectChance = it }
                                        // Todo effect_entries
                                        // Todo type
                                    }
                                }
                            }

                            // Todo move text
                            val moveName =
                                moveInfo.names?.let { entries ->
                                    getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                        entries.lastOrNull { it.language?.name == lang }?.name
                                    }
                                }.orEmpty()

                            var moveEffectEntries =
                                moveInfo.effectEntries?.let { entries ->
                                    getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                        entries.lastOrNull { it.language?.name == lang }?.effect
                                    }
                                }.orEmpty()

                            val moveFlavorText =
                                moveInfo.flavorTextEntries?.let { entries ->
                                    getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                        entries.lastOrNull { it.language?.name == lang }?.flavorText
                                    }
                                }.orEmpty()

                            var effectChangesCheck = false

                            // Todo effectChanges 修正
                            moveInfo.effectChanges?.forEach effectChanges@{ pastValue ->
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
                                    currentGen != null &&
                                    currentGen <= pastVgGen
                                ) {
                                    effectChangesCheck = true
                                    moveEffectEntries = pastValue.effectEntries?.let { entries ->
                                        getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                                            entries.lastOrNull { it.language?.name == lang }?.effect
                                        }
                                    }.orEmpty()
                                }
                            }

                            if(check){
                                // TODO ... Card
                                MoveCard(
                                    context = context,
                                    moveId = moveId,
                                    moveName = moveName,
                                    damageClass = moveInfo.damageClass?.name.orEmpty(),
                                    typeClass = moveInfo.type?.name.orEmpty(),
                                    bgColor = bgColor,
                                    textColor = textColor,
                                    shadowColor = shadowColor,
                                    expanded = expanded,
                                    scale = scale,
                                    onExpand = { expandedMove[moveId] = !expanded },
                                    // Todo <
                                    movePower = movePower,
                                    moveAccuracy = moveAccuracy,
                                    movePP = movePP,
                                    moveEffectChance = moveEffectChance,
                                    // Todo >
                                    movePriority = moveInfo.priority ?: 0,
                                    moveEffectEntries = moveEffectEntries,
                                    moveFlavorText = moveFlavorText,
                                    learnMethodText = learnMethodText.orEmpty(),
                                    onMoveToggle = { onMoveToggle(moveId) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun HeaderText(text: String) {
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .padding(8.dp)
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(horizontal = 12.dp, vertical = 6.dp)
    )
}

@Composable
private fun MoveCard(
    context: Context,
    moveId: String,
    moveName: String,
    damageClass: String,
    typeClass: String,
    bgColor: Color,
    textColor: Color,
    shadowColor: Color,
    expanded: Boolean,
    scale: Float,
    onExpand: () -> Unit,
    movePower: Int,
    moveAccuracy: Int,
    movePP: Int,
    moveEffectChance: Any,
    movePriority: Int,
    moveEffectEntries: String,
    moveFlavorText: String,
    learnMethodText: String,
    onMoveToggle: () -> Unit,
) {
    Card(
        colors = CardDefaults.cardColors(bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
            .graphicsLayer { scaleX = scale; scaleY = scale }
            .clickable { onExpand() }
    ) {
        Row(modifier = Modifier.padding(2.dp), verticalAlignment = Alignment.CenterVertically) {
            ShadowedText("No:$moveId $moveName", textColor, shadowColor)
            Spacer(modifier = Modifier.weight(1f))
            InfoCard(
                getDamageClassChineseName(context, damageClass),
                getDamageClassColor(damageClass)
            )
            InfoCard(getTypeLocaleName(context, typeClass), getTypeColor(typeClass))
        }

        AnimatedVisibility(
            visible = expanded,
            modifier = Modifier.fillMaxSize()
        ) {
            Column(Modifier.fillMaxSize()) {
                ShadowedText(
                    context.getString(
                        R.string.move_detail,
                        movePower.toString(),
                        moveAccuracy.toString(),
                        movePP.toString(),
                        moveEffectChance.toString(),
                        movePriority.toString()
                    ),
                    textColor,
                    shadowColor
                )
                ShadowedText(stringResource(R.string.move_effect_entries, moveEffectEntries), textColor, shadowColor)
                ShadowedText(stringResource(R.string.move_flavor_text, moveFlavorText), textColor, shadowColor)
                ShadowedText(learnMethodText, textColor, shadowColor)
                IconButton(
                    onClick = { onMoveToggle() },
                    modifier = Modifier.align(Alignment.End)
                ) {
                    Icon(
                        imageVector = ImageVector.vectorResource(id = R.drawable.expand_circle_right_24dp),
                        contentDescription = null,
                        modifier = Modifier.size(40.dp),
                        tint = textColor
                    )
                }
            }
        }
    }
}

@Composable
private fun ShadowedText(text: String, color: Color, shadowColor: Color) {
    Text(
        text = text,
        color = color,
        fontSize = 16.sp,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        style = TextStyle(
            shadow = Shadow(
                color = shadowColor.copy(alpha = 0.8f),
                offset = Offset(2f, 2f),
                blurRadius = 4f
            )
        ),
        modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
    )
}

@Composable
private fun InfoCard(text: String, bgColor: Color) {
    Card(
        shape = RoundedCornerShape(8.dp),
        colors = CardDefaults.cardColors(containerColor = bgColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
        modifier = Modifier
            .wrapContentWidth()
            .padding(2.dp)
            .height(40.dp)
    ) {
        Box(Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Text(
                text = text,
                color = Color.White,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                fontFamily = FontFamily.Monospace,
                style = TextStyle(
                    shadow = Shadow(
                        color = Color.Black.copy(alpha = 0.4f),
                        offset = Offset(2f, 2f),
                        blurRadius = 4f
                    )
                )
            )
        }
    }
}

private fun buildInfoText(context: Context, detail: PokemonMoveVersion): String {
    val learnMethod = detail.moveLearnMethod?.name?.let { getLearnMethodLocaleName(context, it) }
    val level = detail.levelLearnedAt
    val version = detail.versionGroup?.name?.let { getVersionLocaleName(context, it) } ?: ""

    return if (level == 0) {
        if (learnMethod == context.getString(R.string.learn_method))
            context.getString(
                R.string.version_lv_I_method,
                version,
                learnMethod
            ) else context.getString(R.string.version_method, version, learnMethod)
    } else {
        context.getString(R.string.version_lv_method, version, level, learnMethod)
    }
}