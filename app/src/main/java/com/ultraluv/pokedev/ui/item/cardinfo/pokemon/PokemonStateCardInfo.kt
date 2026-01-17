package com.ultraluv.pokedev.ui.item.cardinfo.pokemon

import android.annotation.SuppressLint
import androidx.annotation.IntRange
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.LinearOutSlowInEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ProgressIndicatorDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.SliderState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.util.base.Natures
import kotlin.math.roundToInt

data class BaseState(
    @param:IntRange(from = 0, 255)
    val hp: Int,
    @param:IntRange(from = 0, 255)
    val attack: Int,
    @param:IntRange(from = 0, 255)
    val defense: Int,
    @param:IntRange(from = 0, 255)
    val specialAttack: Int,
    @param:IntRange(from = 0, to = 255)
    val specialDefense: Int,
    @param:IntRange(from = 0, 255)
    val speed: Int,
)

data class CalculatorResult(
    val int: Int,
    val float: Float
)

@SuppressLint("UnrememberedMutableState")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PokemonStateCardInfo(
    state: BaseState
) {
    var hpInt by remember { mutableIntStateOf(state.hp) }
    var attackInt by remember { mutableIntStateOf(state.attack) }
    var defenseInt by remember { mutableIntStateOf(state.defense) }
    var specialAttackInt by remember { mutableIntStateOf(state.specialAttack) }
    var specialDefenseInt by remember { mutableIntStateOf(state.specialDefense) }
    var speedInt by remember { mutableIntStateOf(state.speed) }

    var hpRatio by remember { mutableFloatStateOf(state.hp / 255f) }
    var attackRatio by remember { mutableFloatStateOf(state.attack / 255f) }
    var defenseRatio by remember { mutableFloatStateOf(state.defense / 255f) }
    var specialAttackRatio by remember { mutableFloatStateOf(state.specialAttack / 255f) }
    var specialDefenseRatio by remember { mutableFloatStateOf(state.specialDefense / 255f) }
    var speedRatio by remember { mutableFloatStateOf(state.speed / 255f) }

    var hpIv by remember { mutableIntStateOf(31) }
    var attackIv by remember { mutableIntStateOf(31) }
    var defenseIv by remember { mutableIntStateOf(31) }
    var specialAttackIv by remember { mutableIntStateOf(31) }
    var specialDefenseIv by remember { mutableIntStateOf(31) }
    var speedIv by remember { mutableIntStateOf(31) }

    var hpEv by remember { mutableIntStateOf(6) }
    var attackEv by remember { mutableIntStateOf(0) }
    var defenseEv by remember { mutableIntStateOf(0) }
    var specialAttackEv by remember { mutableIntStateOf(252) }
    var specialDefenseEv by remember { mutableIntStateOf(0) }
    var speedEv by remember { mutableIntStateOf(252) }

    var pokemonLv by remember { mutableIntStateOf(50) }

    var pokemonNature by remember { mutableIntStateOf(16) }


    var nature by remember { mutableStateOf(Natures.Timid) }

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
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            ),
        ) {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            ) {
                Column {
                    // Base State Todo
                    StateLinearProgressIndicator(stringResource(R.string.hp), hpInt, hpRatio)
                    StateLinearProgressIndicator(stringResource(R.string.attack), attackInt, attackRatio)
                    StateLinearProgressIndicator(stringResource(R.string.defense), defenseInt, defenseRatio)
                    StateLinearProgressIndicator(stringResource(R.string.special_attack), specialAttackInt, specialAttackRatio)
                    StateLinearProgressIndicator(stringResource(R.string.special_defense), specialDefenseInt, specialDefenseRatio)
                    StateLinearProgressIndicator(stringResource(R.string.speed), speedInt, speedRatio)
                }
            }
        }

        AnimatedVisibility(
            visible = show,
            modifier = Modifier.fillMaxSize()
        ) {
            Column {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentHeight()
                        .padding(8.dp)
                        .clickable { show = !show },
                    elevation = CardDefaults.cardElevation(4.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .wrapContentHeight()
                    ) {
                        Column {
                            // Nature Todo
                            BoldText(text = stringResource(R.string.nature))
                            NatureSlider(
                                label = stringResource(R.string.nature),
                                value = pokemonNature,
                                onChange = { pokemonNature = it }
                            )

                            // IV Todo
                            BoldText(stringResource(R.string.iv))
                            IvSlider(label = stringResource(R.string.hp), ivValue = hpIv, onIvChange = { hpIv = it })
                            IvSlider(
                                label = stringResource(R.string.attack),
                                ivValue = attackIv,
                                onIvChange = { attackIv = it })
                            IvSlider(
                                label = stringResource(R.string.defense),
                                ivValue = defenseIv,
                                onIvChange = { defenseIv = it })
                            IvSlider(
                                label = stringResource(R.string.special_attack),
                                ivValue = specialAttackIv,
                                onIvChange = { specialAttackIv = it })
                            IvSlider(
                                label = stringResource(R.string.special_defense),
                                ivValue = specialDefenseIv,
                                onIvChange = { specialDefenseIv = it })
                            IvSlider(
                                label = stringResource(R.string.speed),
                                ivValue = speedIv,
                                onIvChange = { speedIv = it })

                            // EV Todo
                            BoldText(stringResource(R.string.ev))
                            EvSlider(label = stringResource(R.string.hp), evValue = hpEv, onEvChange = { hpEv = it })
                            EvSlider(
                                label = stringResource(R.string.attack),
                                evValue = attackEv,
                                onEvChange = { attackEv = it })
                            EvSlider(
                                label = stringResource(R.string.defense),
                                evValue = defenseEv,
                                onEvChange = { defenseEv = it })
                            EvSlider(
                                label = stringResource(R.string.special_attack),
                                evValue = specialAttackEv,
                                onEvChange = { specialAttackEv = it })
                            EvSlider(
                                label = stringResource(R.string.special_defense),
                                evValue = specialDefenseEv,
                                onEvChange = { specialDefenseEv = it })
                            EvSlider(
                                label = stringResource(R.string.speed),
                                evValue = speedEv,
                                onEvChange = { speedEv = it })

                            // LV Todo
                            BoldText(stringResource(R.string.lv))
                            LvSlider(
                                label = stringResource(R.string.lv),
                                lvValue = pokemonLv,
                                onLvChange = { pokemonLv = it })

                            // Cal Todo
                            nature = Natures.fromIndex(pokemonNature) ?: Natures.Timid

                            hpStateCalculator(state.hp, hpIv, hpEv, pokemonLv).apply {
                                hpInt = this.int
                                hpRatio = this.float
                            }

                            otherStateCalculator(
                                state.attack,
                                attackIv,
                                attackEv,
                                pokemonLv,
                                nature.nature.attack
                            ).apply {
                                attackInt = this.int
                                attackRatio = this.float
                            }

                            otherStateCalculator(
                                state.defense,
                                defenseIv,
                                defenseEv,
                                pokemonLv,
                                nature.nature.defense
                            ).apply {
                                defenseInt = this.int
                                defenseRatio = this.float
                            }

                            otherStateCalculator(
                                state.specialAttack,
                                specialAttackIv,
                                specialAttackEv,
                                pokemonLv,
                                nature.nature.specialAttack
                            ).apply {
                                specialAttackInt = this.int
                                specialAttackRatio = this.float
                            }

                            otherStateCalculator(
                                state.specialDefense,
                                specialDefenseIv,
                                specialDefenseEv,
                                pokemonLv,
                                nature.nature.specialDefense
                            ).apply {
                                specialDefenseInt = this.int
                                specialDefenseRatio = this.float
                            }

                            otherStateCalculator(
                                state.speed,
                                speedIv,
                                speedEv,
                                pokemonLv,
                                nature.nature.speed
                            ).apply {
                                speedInt = this.int
                                speedRatio = this.float
                            }
                        }
                    }
                }
            }
        }
    }
}

private fun hpStateCalculator(
    baseStateHp: Int,
    hpIv: Int,
    hpEv: Int,
    pokemonLv: Int,
): CalculatorResult {
    val hpInt = ((2 * baseStateHp + hpIv + (hpEv / 4)) * pokemonLv / 100) + pokemonLv + 10
    val hpFloat = hpInt / 714f
    return CalculatorResult(hpInt, hpFloat)
}

private fun otherStateCalculator(
    baseStateOther: Int,
    otherIv: Int,
    otherEv: Int,
    pokemonLv: Int,
    nature: Float
): CalculatorResult {
    val otherInt =
        ((((2 * baseStateOther + otherIv + (otherEv / 4)) * pokemonLv / 100) + 5) * nature).toInt()
    val otherFloat = otherInt / 700f
    return CalculatorResult(otherInt, otherFloat)
}

@Composable
fun StateLinearProgressIndicator(
    label: String,
    value: Int,
    ratio: Float,
) {
    val animatable = remember { Animatable(0f) }

    LaunchedEffect(ratio) {
        animatable.animateTo(
            targetValue = ratio,
            animationSpec = tween(
                durationMillis = 800, // 动画时长
                easing = LinearOutSlowInEasing // 先快后慢的过渡
            )
        )
    }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(all = 4.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        FormatText(label, value)
        LinearProgressIndicator(
            progress = {
                animatable.value
            },
            color = ProgressIndicatorDefaults.linearColor,
            trackColor = ProgressIndicatorDefaults.linearTrackColor,
            strokeCap = ProgressIndicatorDefaults.LinearStrokeCap,

            modifier = Modifier
                .weight(1f)
                .padding(all = 8.dp)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NatureSlider(
    label: String,
    value: Int,
    onChange: (Int) -> Unit
) {
    val sliderState = remember {
        SliderState(
            value = value.toFloat(),
            valueRange = 0f..24f,
            onValueChangeFinished = {},
        )
    }
    val interactionSource = remember { MutableInteractionSource() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        val currentValue = sliderState.value.roundToInt().coerceIn(0, 24)
        NormalText(text = "$label: ${Natures.fromIndex(currentValue)?.label}")
        Slider(
            state = sliderState,
            interactionSource = interactionSource,
            thumb = { SliderDefaults.Thumb(interactionSource = interactionSource) },
            track = {
                SliderDefaults.Track(
                    sliderState = sliderState,
                )
            },
            modifier = Modifier
                .semantics { contentDescription = "$label Slider" }
        )

        LaunchedEffect(sliderState.value) {
            onChange(currentValue)
            sliderState.onValueChangeFinished = {
                sliderState.value = currentValue.toFloat()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun IvSlider(
    label: String,
    ivValue: Int,
    onIvChange: (Int) -> Unit
) {
    val sliderState = remember {
        SliderState(
            value = ivValue.toFloat(),
            valueRange = 0f..31f,
            onValueChangeFinished = {},
        )
    }
    val interactionSource = remember { MutableInteractionSource() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        val currentIv = sliderState.value.roundToInt().coerceIn(0, 31)
        NormalText(text = "$label: $currentIv")
        Slider(
            state = sliderState,
            interactionSource = interactionSource,
            thumb = { SliderDefaults.Thumb(interactionSource = interactionSource) },
            track = {
                SliderDefaults.Track(
                    sliderState = sliderState,
                )
            },
            modifier = Modifier
                .semantics { contentDescription = "$label Slider" }
        )

        LaunchedEffect(sliderState.value) {
            onIvChange(currentIv)
            sliderState.onValueChangeFinished = {
                sliderState.value = currentIv.toFloat()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EvSlider(
    label: String,
    evValue: Int,
    onEvChange: (Int) -> Unit
) {
    val sliderState = remember {
        SliderState(
            value = evValue.toFloat(),
            valueRange = 0f..252f,
            onValueChangeFinished = {},
        )
    }
    val interactionSource = remember { MutableInteractionSource() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        val currentEv = sliderState.value.roundToInt()
        NormalText(text = "$label: $currentEv")
        Slider(
            state = sliderState,
            interactionSource = interactionSource,
            thumb = { SliderDefaults.Thumb(interactionSource = interactionSource) },
            track = { SliderDefaults.Track(sliderState = sliderState) },
            modifier = Modifier.semantics { contentDescription = "$label Slider" }
        )

        LaunchedEffect(sliderState.value) {
            onEvChange(currentEv)
            sliderState.onValueChangeFinished = {
                sliderState.value = currentEv.toFloat()
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LvSlider(
    label: String,
    lvValue: Int,
    onLvChange: (Int) -> Unit
) {
    val sliderState = remember {
        SliderState(
            value = lvValue.toFloat(),
            valueRange = 1f..100f,
            onValueChangeFinished = {},
        )
    }
    val interactionSource = remember { MutableInteractionSource() }

    Column(modifier = Modifier.padding(horizontal = 16.dp)) {
        val currentLv = sliderState.value.roundToInt()
        NormalText(text = "$label: $currentLv")
        Slider(
            state = sliderState,
            interactionSource = interactionSource,
            thumb = { SliderDefaults.Thumb(interactionSource = interactionSource) },
            track = { SliderDefaults.Track(sliderState = sliderState) },
            modifier = Modifier.semantics { contentDescription = "$label Slider" }
        )

        LaunchedEffect(sliderState.value) {
            onLvChange(currentLv)
            sliderState.onValueChangeFinished = {
                sliderState.value = currentLv.toFloat()
            }
        }
    }
}

@Composable
fun BoldText(
    text: String,
){
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@Composable
fun NormalText(
    text: String,
){
    Text(
        text = text,
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 18.sp,
        modifier = Modifier
            .padding(horizontal = 8.dp, vertical = 4.dp)
    )
}

@SuppressLint("DefaultLocale")
@Composable
fun FormatText(
    label: String,
    value: Int,
){
    Text(
        text = "${String.format(stringResource(R.string.format_state_text),label)}:${String.format("%03d", value)}",
        color = MaterialTheme.colorScheme.onBackground,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        style = MaterialTheme.typography.bodyMedium.copy(
            fontFamily = FontFamily.Monospace,
        ),
        modifier = Modifier
            .padding(horizontal = 8.dp)
    )
}