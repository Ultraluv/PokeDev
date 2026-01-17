package com.ultraluv.pokedev.ui.item.cardinfo.pokemon

import android.content.Context
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.palette.graphics.Palette
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.allowHardware
import coil3.svg.SvgDecoder
import coil3.toBitmap
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.network.model.PokemonSpecies
import com.ultraluv.pokedev.network.model.PokemonVariety
import com.ultraluv.pokedev.util.base.GenerationNameI
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.util.base.getGenerationLocaleName
import com.ultraluv.pokedev.util.base.getPreferredLanguages
import com.ultraluv.pokedev.viewmodel.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonCardInfoContainerAndFilter(
    idOrName: String,
    onPokemonClick: (String) -> Unit,
    onMoveToggle: (String) -> Unit,
    viewModel: PokemonViewModel = hiltViewModel()
) {
    LaunchedEffect(idOrName) {
        viewModel.getPokemon(idOrName)
    }

    val context = LocalContext.current

    // Color
    val defaultBg = MaterialTheme.colorScheme.background
    var bgColor by remember { mutableStateOf(defaultBg) }
    val textColor = if (bgColor.luminance() > 0.5f) Color.Black else Color.White
    val shadowColor = if (bgColor.luminance() < 0.5f) Color.Black else Color.White

    // State
    val pokemonMap by viewModel.statePokemon.collectAsState()
    val generationsState by viewModel.stateGenerations.collectAsState()

    val pokemonState = pokemonMap[idOrName] ?: GetPokemonState.Idle

    if (pokemonState !is GetPokemonState.Success) return

    var pokemonInfo by remember { mutableStateOf(PokemonVariety()) }

    pokemonInfo = pokemonState.pokemon

    val pokemonSpeciesIdOrName = pokemonInfo.species?.url?.extractIdFromUrl().toString()

    LaunchedEffect(pokemonSpeciesIdOrName) {
        viewModel.getPokemonSpecies(pokemonSpeciesIdOrName)
    }

    val pokemonSpeciesMap by viewModel.statePokemonSpecies.collectAsState()

    val pokemonSpeciesState =
        pokemonSpeciesMap[pokemonSpeciesIdOrName] ?: GetPokemonSpeciesState.Idle

    if (pokemonSpeciesState !is GetPokemonSpeciesState.Success) return

    var pokemonSpecies by remember { mutableStateOf(PokemonSpecies()) }

    pokemonSpecies = pokemonSpeciesState.pokemonSpecies

    val displayName = if (idOrName == pokemonSpeciesIdOrName) {
        pokemonSpeciesState.pokemonSpecies.names
            .let { name ->
                getPreferredLanguages(context).firstNotNullOfOrNull { lang ->
                    name?.lastOrNull { it.language?.name == lang }?.name
                }
            } ?: ""
    } else {
        pokemonInfo.name ?: ""
    }

    val startGeneration = remember(pokemonSpeciesState) {
        extractStartGeneration(pokemonSpeciesState) ?: 0
    }

    LaunchedEffect(Unit) {
        viewModel.getGenerations()
    }

    // All Generations List
    val generations = when (generationsState) {
        is GetGenerationsState.Success -> {
            (generationsState as GetGenerationsState.Success).generation
                .map {
                    getGenerationLocaleName(context, it.url)
                }
        }
        else -> emptyList()
    }

    // Show Expanded
    var showPokemonInfo by rememberSaveable { mutableStateOf(false) }
    var expanded by remember { mutableStateOf(false) }
    var selectedGeneration by remember { mutableStateOf(generations.lastOrNull() ?: GenerationNameI(R.string.Generation_9, "https://pokeapi.co/api/v2/generation/9/", 9)) }

    val showPokemonInfoScale by animateFloatAsState(
        targetValue = if (showPokemonInfo) 1.02f else 1f, label = "showPokemonInfoScale"
    )

    // Base Stat Value
    val hp = pokemonInfo.stats?.firstOrNull { it.stat?.name == "hp" }?.baseStat ?: 0
    val attack = pokemonInfo.stats?.firstOrNull { it.stat?.name == "attack" }?.baseStat ?: 0
    val defense = pokemonInfo.stats?.firstOrNull { it.stat?.name == "defense" }?.baseStat ?: 0
    val specialAttack =
        pokemonInfo.stats?.firstOrNull { it.stat?.name == "special-attack" }?.baseStat ?: 0
    val specialDefense =
        pokemonInfo.stats?.firstOrNull { it.stat?.name == "special-defense" }?.baseStat ?: 0
    val speed = pokemonInfo.stats?.firstOrNull { it.stat?.name == "speed" }?.baseStat ?: 0

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize(),
    ) {
        val colRootScrollState = rememberScrollState()
        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(colRootScrollState)
        ) {
            // TopPokemonCard
            TopPokemonCard(
                context = context,
                pokemonInfo = pokemonInfo,
                displayName = displayName,
                textColor = textColor,
                shadowColor = shadowColor,
                bgColor = bgColor,
                onBgColorChange = { bgColor = it },
                onToggleInfo = {
                    showPokemonInfo = !showPokemonInfo
                },
                showPokemonInfoScale = showPokemonInfoScale,
                generations = generations,
                startGeneration = startGeneration,
                expanded = expanded,
                onExpandedChange = { expanded = it },
                selectedGeneration = selectedGeneration,
                onGenerationSelected = {
                    selectedGeneration = it
                }
            )

            // PokemonAbilityCardInfo
            PokemonAbilityCardInfo(
                showPokemonInfo,
                pokemonInfo,
                pokemonSpecies,
                selectedGeneration.url,
                onShowBottomSheet = {
                    showPokemonInfo = !showPokemonInfo
                },
            )

            // State 能力值
            PokemonStateCardInfo(
                BaseState(
                    hp = hp,
                    attack = attack,
                    defense = defense,
                    specialAttack = specialAttack,
                    specialDefense = specialDefense,
                    speed = speed,
                )
            )

            // Move 技能组 Todo
            PokemonMoveCardInfo(
                pokemonInfo,
                bgColor,
                selectedGeneration.url,
                onMoveToggle = { onMoveToggle(it) }
            )

            // EvolutionChain 进化链
            PokemonEvolutionChainCardInfo(
                pokemonSpecies,
                onPokemonClick,
            )

            // Varieties 形态组
            PokemonVarietiesCardInfo(
                pokemonSpecies,
                onPokemonClick,
            )
        }
    }
}

@Composable
fun ModeDialog(
    context: Context,
    title: String,
    selected: GenerationNameI,
    selectList: List<GenerationNameI>,
    onSelected: (GenerationNameI) -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
            ) {
                selectList.forEach { option ->
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                onSelected(option)
                                onDismiss()
                            },
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        RadioButton(
                            selected = option == selected,
                            onClick = {
                                onSelected(option)
                                onDismiss()
                            }
                        )
                        Text(
                            text = context.getString(option.nameRes),
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .fillMaxWidth()
                        )
                    }
                }
            }
        },
        confirmButton = {},
    )
}

@Composable
private fun TopPokemonCard(
    context: Context,
    pokemonInfo: PokemonVariety,
    displayName: String,
    textColor: Color,
    shadowColor: Color,
    bgColor: Color,
    onBgColorChange: (Color) -> Unit,
    onToggleInfo: () -> Unit,
    showPokemonInfoScale: Float,
    generations: List<GenerationNameI>,
    startGeneration: Int,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    selectedGeneration: GenerationNameI,
    onGenerationSelected: (GenerationNameI) -> Unit
) {
    val haptic = LocalHapticFeedback.current

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(200.dp)
            .padding(8.dp)
            .graphicsLayer {
                scaleX = showPokemonInfoScale
                scaleY = showPokemonInfoScale
            }
            .clickable {
                haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
                onToggleInfo()
            },
        elevation = CardDefaults.cardElevation(4.dp),
        colors = CardDefaults.cardColors(bgColor)
    ) {
        Row {
            PokemonImageBox(
                pokemonInfo = pokemonInfo,
                onBgColorChange = onBgColorChange
            )
            PokemonInfoBox(
                context = context,
                pokemonInfo = pokemonInfo,
                displayName = displayName,
                textColor = textColor,
                shadowColor = shadowColor,
                generations = generations,
                startGeneration = startGeneration,
                expanded = expanded,
                onExpandedChange = onExpandedChange,
                selectedGeneration = selectedGeneration,
                onGenerationSelected = onGenerationSelected,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun PokemonImageBox(
    pokemonInfo: PokemonVariety,
    onBgColorChange: (Color) -> Unit
) {
    val chooseModel = if (pokemonInfo.sprites?.other?.dreamWorld?.frontDefault != null) {
        ImageRequest.Builder(LocalContext.current)
            .data(pokemonInfo.sprites.other.dreamWorld.frontDefault)
            .decoderFactory(SvgDecoder.Factory())
            .build()
    } else {
        ImageRequest.Builder(LocalContext.current)
            .data(pokemonInfo.sprites?.other?.officialArtwork?.frontDefault)
            .allowHardware(false)
            .build()
    }

    Box(
        modifier = Modifier.aspectRatio(1f),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = chooseModel,
            contentDescription = pokemonInfo.name,
            modifier = Modifier.padding(4.dp),
            contentScale = ContentScale.Fit,
            onSuccess = { success ->
                success.result.image.toBitmap().let { bitmap ->
                    // Todo Test
                    val palette = Palette.from(bitmap).generate()
                    val swatches = palette.swatches
                    val filtered = swatches
                        .filter { it.hsl[2] > 0.2f }
                        .sortedByDescending { it.population }
                    val dominantColor = filtered.firstOrNull()?.rgb
                        ?: palette.getDominantColor(Color.Gray.toArgb())

                    onBgColorChange(Color(dominantColor))
                }
            }
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun PokemonInfoBox(
    context: Context,
    pokemonInfo: PokemonVariety,
    displayName: String,
    textColor: Color,
    shadowColor: Color,
    generations: List<GenerationNameI>,
    startGeneration: Int,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
    selectedGeneration: GenerationNameI,
    onGenerationSelected: (GenerationNameI) -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier,
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            pokemonInfo.id?.let {
                ShadowedText(
                    text = "No:$it",
                    color = textColor,
                    shadowColor = shadowColor,
                    fontSize = 24.sp
                )
            }
            ShadowedText(
                text = displayName,
                color = textColor,
                shadowColor = shadowColor,
                fontSize = 30.sp
            )

            val haptic = LocalHapticFeedback.current

            Card(
                modifier = Modifier
                    .wrapContentWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                ),
                elevation = CardDefaults.cardElevation(4.dp),
                onClick = {
                    haptic.performHapticFeedback(HapticFeedbackType.SegmentTick)
                    onExpandedChange(true)
                },
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = context.getString(selectedGeneration.nameRes), style = MaterialTheme.typography.bodyLarge)
                }
            }

            if (expanded) {
                ModeDialog(
                    context = context,
                    title = stringResource(R.string.select_generation),
                    selected = selectedGeneration,
                    selectList = generations.drop(startGeneration),
                    onSelected = { onGenerationSelected(it) },
                    onDismiss = { onExpandedChange(false) }
                )
            }

            PokemonTypeCardInfo(
                pokemonInfo,
                selectedGeneration.url
            )
        }
    }
}

@Composable
private fun ShadowedText(
    text: String,
    color: Color,
    shadowColor: Color,
    fontSize: TextUnit
) {
    Text(
        text = text,
        color = color,
        fontSize = fontSize,
        fontWeight = FontWeight.Bold,
        fontFamily = FontFamily.Monospace,
        style = TextStyle(
            shadow = Shadow(
                color = shadowColor.copy(alpha = 0.8f),
                offset = Offset(2f, 2f),
                blurRadius = 4f
            )
        ),
        modifier = Modifier.padding(horizontal = 8.dp)
    )
}

private fun extractStartGeneration(state: GetPokemonSpeciesState): Int? {
    return if (state !is GetPokemonSpeciesState.Success) null
    else state.pokemonSpecies.generation?.url
        ?.extractIdFromUrl()?.minus(1)
}