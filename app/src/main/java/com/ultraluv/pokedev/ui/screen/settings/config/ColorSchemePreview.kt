package com.ultraluv.pokedev.ui.screen.settings.config

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp

@Composable
fun ColorSchemePreview() {
    val colors = MaterialTheme.colorScheme

    val colorList = listOf(
        "primary" to colors.primary,
        "onPrimary" to colors.onPrimary,
        "primaryContainer" to colors.primaryContainer,
        "onPrimaryContainer" to colors.onPrimaryContainer,
        "secondary" to colors.secondary,
        "onSecondary" to colors.onSecondary,
        "secondaryContainer" to colors.secondaryContainer,
        "onSecondaryContainer" to colors.onSecondaryContainer,
        "tertiary" to colors.tertiary,
        "onTertiary" to colors.onTertiary,
        "tertiaryContainer" to colors.tertiaryContainer,
        "onTertiaryContainer" to colors.onTertiaryContainer,
        "background" to colors.background,
        "onBackground" to colors.onBackground,
        "surface" to colors.surface,
        "onSurface" to colors.onSurface,
        "surfaceVariant" to colors.surfaceVariant,
        "onSurfaceVariant" to colors.onSurfaceVariant,
        "surfaceTint" to colors.surfaceTint,
        "error" to colors.error,
        "onError" to colors.onError,
        "errorContainer" to colors.errorContainer,
        "onErrorContainer" to colors.onErrorContainer,
        "outline" to colors.outline,
        "outlineVariant" to colors.outlineVariant,
        "inverseSurface" to colors.inverseSurface,
        "inverseOnSurface" to colors.inverseOnSurface,
        "inversePrimary" to colors.inversePrimary,
        "scrim" to colors.scrim
    )

    colorList.forEach { (name, color) ->
        ColorItem(name, color)
    }
}

@Composable
fun ColorItem(name: String, color: Color) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(60.dp)
            .background(color)
            .padding(8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMedium,
            color = if (color.luminance() > 0.5f) Color.Black else Color.White
        )
    }
}