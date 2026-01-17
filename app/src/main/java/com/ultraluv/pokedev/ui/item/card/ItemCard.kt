package com.ultraluv.pokedev.ui.item.card

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.ultraluv.pokedev.network.model.Item

@Composable
fun ItemCard(
    item: Item,
    displayName: String,
    onCLick: () -> Unit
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