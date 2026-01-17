package com.ultraluv.pokedev.ui.item.cardinfo.pokemon

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shadow
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ultraluv.pokedev.network.model.PokemonVariety
import com.ultraluv.pokedev.util.base.extractIdFromUrl
import com.ultraluv.pokedev.util.base.getTypeLocaleName
import com.ultraluv.pokedev.util.base.getTypeColor

@Composable
fun PokemonTypeCardInfo(
    pokemonInfo: PokemonVariety,
    generationUrl: String,
) {
    val context = LocalContext.current
    data class ShowGenerationType(
        var slot: Int,
        var name: String?,
        var url: String?,
    )

    val showGenerationTypes = mutableListOf<ShowGenerationType>()

    val currentGeneration = generationUrl.extractIdFromUrl()

    val pastTypes = pokemonInfo.pastTypes

    if (pastTypes.isNullOrEmpty()) {
        (pokemonInfo.types ?: emptyList()).forEach { type ->
            val slot = type.slot ?: return@forEach
            val name = type.type?.name
            val url = type.type?.url

            showGenerationTypes.add(
                ShowGenerationType(
                    slot,
                    name,
                    url,
                )
            )
        }
    } else {
        pastTypes.forEach { pastType ->
            val pastGeneration =
                pastType.generation?.url?.extractIdFromUrl() ?: return@forEach
            currentGeneration?.let { currentGeneration->
                if (currentGeneration <= pastGeneration) {
                    pastType.types?.forEach { type ->
                        if (type.type != null) {
                            type.slot?.let { slot ->
                                showGenerationTypes.add(
                                    ShowGenerationType(
                                        slot,
                                        type.type.name,
                                        type.type.url,
                                    )
                                )
                            }
                        }
                    }
                } else {
                    (pokemonInfo.types ?: emptyList()).forEach { type ->
                        val slot = type.slot ?: return@forEach
                        val name = type.type?.name
                        val url = type.type?.url

                        showGenerationTypes.add(
                            ShowGenerationType(
                                slot,
                                name,
                                url,
                            )
                        )
                    }
                }
            }
        }
    }

    Row(
        modifier = Modifier.padding(8.dp),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        showGenerationTypes.forEach { type ->
            type.name?.let { typeName ->
                Card(
                    shape = RoundedCornerShape(8.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = getTypeColor(
                            typeName
                        )
                    ),
                    elevation = CardDefaults.cardElevation(
                        defaultElevation = 6.dp
                    ),
                    modifier = Modifier
                        .wrapContentWidth()
                        .height(40.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .padding(
                                horizontal = 12.dp,
                                vertical = 8.dp
                            )
                    ) {
                        Text(
                            text = getTypeLocaleName(context,typeName),
                            color = Color.White,
                            fontSize = 16.sp,
                            fontWeight = FontWeight.Bold,
                            fontFamily = FontFamily.Monospace,
                            style = TextStyle(
                                shadow = Shadow(
                                    color = Color.Black.copy(alpha = 0.4f),
                                    offset = Offset(
                                        2f,
                                        2f
                                    ),
                                    blurRadius = 4f
                                )
                            )
                        )
                    }
                }
            }
        }
    }
}