package com.ultraluv.pokedev.ui.item.card

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.FilterQuality
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.allowHardware
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.network.model.Item

@Composable
fun BerryCard(
    item: Item,
    displayName: String,
    onCLick: ()->Unit
) {
    Card(
        onClick = {
            onCLick()
        },
        elevation = CardDefaults.cardElevation(
            defaultElevation = 4.dp,
            pressedElevation = 8.dp
        ),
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
                ImageBox(item)
            }
            Text(
                text = displayName,
                fontSize = 18.sp,
                modifier = Modifier
                    .align(Alignment.BottomCenter)
            )
        }
    }
}

@Composable
fun ImageBox(
    itemInfo: Item,
) {
    val model = if (itemInfo.sprites?.default == null) {
        ImageRequest.Builder(LocalContext.current)
            .data(R.drawable.no_image)
            .allowHardware(false)
            .build()
    } else {
        ImageRequest.Builder(LocalContext.current)
            .data(itemInfo.sprites.default)
            .allowHardware(false)
            .build()
    }

    Box(
        modifier = Modifier.aspectRatio(1f),
        contentAlignment = Alignment.Center
    ) {
        AsyncImage(
            model = model,
            contentDescription = itemInfo.name,
            modifier = Modifier
                .fillMaxSize()
                .padding(4.dp),
            contentScale = ContentScale.Fit,
            filterQuality = FilterQuality.None // 像素化处理
        )
    }
}