package com.ultraluv.pokedev.ui.item.card

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.palette.graphics.Palette
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.allowHardware
import coil3.svg.SvgDecoder
import coil3.toBitmap
import com.ultraluv.pokedev.network.model.PokemonVariety

@Composable
fun PokemonCard(
    pokemon: PokemonVariety,
    displayName: String,
    onCLick: () -> Unit
) {
    val defaultBg = MaterialTheme.colorScheme.background
    var bgColor by remember { mutableStateOf(defaultBg) }
    val textColor = if (bgColor.luminance() > 0.5f) Color.Black else Color.White
    val showdownColor = if (bgColor.luminance() < 0.5f) Color.Black else Color.White

    Card(
        modifier = Modifier.padding(8.dp),
        elevation = CardDefaults.cardElevation(4.dp),
        onClick = {
            onCLick()
        }
    ) {
        Box(
            modifier = Modifier
                .background(bgColor)
                .aspectRatio(1f),
            contentAlignment = Alignment.Center
        ) {
            Box(
                modifier = Modifier
                    .padding(all = 20.dp)
                    .align(Alignment.Center),
                contentAlignment = Alignment.Center
            ) {
                val chooseModel =
                    if (pokemon.sprites?.other?.dreamWorld?.frontDefault != null) {
                        ImageRequest.Builder(LocalContext.current)
                            .data(
                                data = pokemon.sprites.other.dreamWorld.frontDefault
                            )
                            .decoderFactory(SvgDecoder.Factory())
                            .build()
                    } else {
                        ImageRequest.Builder(LocalContext.current)
                            .data(data = pokemon.sprites?.other?.officialArtwork?.frontDefault)
                            .allowHardware(false)
                            .build()
                    }

                AsyncImage(
                    model = chooseModel,
                    contentDescription = pokemon.name,
                    modifier = Modifier
                        .fillMaxSize() // Todo
                        .padding(4.dp),
                    contentScale = ContentScale.Fit,
                    onSuccess = { success ->
                        val result = success.result.image.toBitmap()
                        result.let { bitmap ->

                            // Todo Palette
//                            val palette = Palette.from(bitmap).generate()
//                            val dominant = palette.getDominantColor(Color.Transparent.toArgb())
//                            bgColor = Color(dominant)

                            // Todo Test
                            val palette = Palette.from(bitmap).generate()
                            val swatches = palette.swatches
                            val filtered = swatches
                                .filter { it.hsl[2] > 0.1f }
                                .sortedByDescending { it.population }
                            val dominantColor = filtered.firstOrNull()?.rgb
                                ?: palette.getDominantColor(Color.Gray.toArgb())

                            bgColor = Color(dominantColor)
                        }
                    }
                )
            }
            Text(
                text = displayName,
                color = textColor,
                fontSize = 18.sp,
                style = TextStyle(
                    shadow = Shadow(
                        color = showdownColor.copy(alpha = 0.8f),
                        offset = Offset(2f, 2f),
                        blurRadius = 4f
                    )
                ),
                modifier = Modifier
                    .padding(horizontal = 8.dp)
                    .align(Alignment.BottomCenter)
            )
        }
    }
}