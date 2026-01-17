package com.ultraluv.pokedev.ui.screen.box

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun BoxScreen() {
    Box(
        modifier = Modifier
            .fillMaxSize()
    ) {
        Text("Hello BoxScreen!")
    }
}