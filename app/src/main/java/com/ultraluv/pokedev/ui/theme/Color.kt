package com.ultraluv.pokedev.ui.theme

import android.content.Context
import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import com.materialkolor.rememberDynamicColorScheme
import com.materialkolor.PaletteStyle
import com.ultraluv.pokedev.R
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeConfig
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeMode
import com.ultraluv.pokedev.ui.screen.settings.item.app_mode.ThemeModes

val PrimaryLight = Color(0xFF00697B)
val OnPrimaryLight = Color(0xFFEFFBFF)
val PrimaryContainerLight = Color(0xFF2EDBFD)
val OnPrimaryContainerLight = Color(0xFF004956)
val InversePrimaryLight = Color(0xFF2EDBFD)
val SecondaryLight = Color(0xFF4C6369)
val OnSecondaryLight = Color(0xFFEFFBFF)
val SecondaryContainerLight = Color(0xFFCEE7EF)
val OnSecondaryContainerLight = Color(0xFF3E555C)
val TertiaryLight = Color(0xFF476183)
val OnTertiaryLight = Color(0xFFF8F8FF)
val TertiaryContainerLight = Color(0xFFBCD6FE)
val OnTertiaryContainerLight = Color(0xFF304A6B)
val BackgroundLight = Color(0xFFF6FAFB)
val OnBackgroundLight = Color(0xFF2B3437)
val SurfaceLight = Color(0xFFF6FAFB)
val OnSurfaceLight = Color(0xFF2B3437)
val SurfaceVariantLight = Color(0xFFDAE4E8)
val OnSurfaceVariantLight = Color(0xFF576164)
val SurfaceTintLight = Color(0xFF00697B)
val InverseSurfaceLight = Color(0xFF0A0F10)
val InverseOnSurfaceLight = Color(0xFF999E9F)
val ErrorLight = Color(0xFFA83836)
val OnErrorLight = Color(0xFFFFF7F6)
val ErrorContainerLight = Color(0xFFFA746F)
val OnErrorContainerLight = Color(0xFF6E0A12)
val OutlineLight = Color(0xFF727C7F)
val OutlineVariantLight = Color(0xFFAAB4B7)
val ScrimLight = Color(0xFF000000)
val SurfaceBrightLight = Color(0xFFF6FAFB)
val SurfaceContainerLight = Color(0xFFE8EFF2)
val SurfaceContainerHighLight = Color(0xFFE1E9EC)
val SurfaceContainerHighestLight = Color(0xFFDAE4E8)
val SurfaceContainerLowLight = Color(0xFFEFF4F7)
val SurfaceContainerLowestLight = Color(0xFFFFFFFF)
val SurfaceDimLight = Color(0xFFD2DCDF)

val PrimaryDark = Color(0xFF3DDEFF)
val OnPrimaryDark = Color(0xFF004B58)
val PrimaryContainerDark = Color(0xFF0BD0F2)
val OnPrimaryContainerDark = Color(0xFF00414D)
val InversePrimaryDark = Color(0xFF00687A)
val SecondaryDark = Color(0xFFB2CBD2)
val OnSecondaryDark = Color(0xFF2D444A)
val SecondaryContainerDark = Color(0xFF283F45)
val OnSecondaryContainerDark = Color(0xFFABC3CB)
val TertiaryDark = Color(0xFFD3E4FF)
val OnTertiaryDark = Color(0xFF395375)
val TertiaryContainerDark = Color(0xFFBCD6FE)
val OnTertiaryContainerDark = Color(0xFF304A6B)
val BackgroundDark = Color(0xFF0A0F10)
val OnBackgroundDark = Color(0xFFDDE7EB)
val SurfaceDark = Color(0xFF0A0F10)
val OnSurfaceDark = Color(0xFFDDE7EB)
val SurfaceVariantDark = Color(0xFF1E272A)
val OnSurfaceVariantDark = Color(0xFF8B9598)
val SurfaceTintDark = Color(0xFF3DDEFF)
val InverseSurfaceDark = Color(0xFFF6FAFB)
val InverseOnSurfaceDark = Color(0xFF515657)
val ErrorDark = Color(0xFFFA746F)
val OnErrorDark = Color(0xFF490006)
val ErrorContainerDark = Color(0xFF871F21)
val OnErrorContainerDark = Color(0xFFFF9993)
val OutlineDark = Color(0xFF6D777A)
val OutlineVariantDark = Color(0xFF40494C)
val ScrimDark = Color(0xFF000000)
val SurfaceBrightDark = Color(0xFF242E30)
val SurfaceContainerDark = Color(0xFF141B1D)
val SurfaceContainerHighDark = Color(0xFF192123)
val SurfaceContainerHighestDark = Color(0xFF1E272A)
val SurfaceContainerLowDark = Color(0xFF0E1416)
val SurfaceContainerLowestDark = Color(0xFF000000)
val SurfaceDimDark = Color(0xFF0A0F10)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryLight,
    onPrimary = OnPrimaryLight,
    primaryContainer = PrimaryContainerLight,
    onPrimaryContainer = OnPrimaryContainerLight,
    inversePrimary = InversePrimaryLight,
    secondary = SecondaryLight,
    onSecondary = OnSecondaryLight,
    secondaryContainer = SecondaryContainerLight,
    onSecondaryContainer = OnSecondaryContainerLight,
    tertiary = TertiaryLight,
    onTertiary = OnTertiaryLight,
    tertiaryContainer = TertiaryContainerLight,
    onTertiaryContainer = OnTertiaryContainerLight,
    background = BackgroundLight,
    onBackground = OnBackgroundLight,
    surface = SurfaceLight,
    onSurface = OnSurfaceLight,
    surfaceVariant = SurfaceVariantLight,
    onSurfaceVariant = OnSurfaceVariantLight,
    surfaceTint = SurfaceTintLight,
    inverseSurface = InverseSurfaceLight,
    inverseOnSurface = InverseOnSurfaceLight,
    error = ErrorLight,
    onError = OnErrorLight,
    errorContainer = ErrorContainerLight,
    onErrorContainer = OnErrorContainerLight,
    outline = OutlineLight,
    outlineVariant = OutlineVariantLight,
    scrim = ScrimLight,
    surfaceBright = SurfaceBrightLight,
    surfaceContainer = SurfaceContainerLight,
    surfaceContainerHigh = SurfaceContainerHighLight,
    surfaceContainerHighest = SurfaceContainerHighestLight,
    surfaceContainerLow = SurfaceContainerLowLight,
    surfaceContainerLowest = SurfaceContainerLowestLight,
    surfaceDim = SurfaceDimLight,
)

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryDark,
    onPrimary = OnPrimaryDark,
    primaryContainer = PrimaryContainerDark,
    onPrimaryContainer = OnPrimaryContainerDark,
    inversePrimary = InversePrimaryDark,
    secondary = SecondaryDark,
    onSecondary = OnSecondaryDark,
    secondaryContainer = SecondaryContainerDark,
    onSecondaryContainer = OnSecondaryContainerDark,
    tertiary = TertiaryDark,
    onTertiary = OnTertiaryDark,
    tertiaryContainer = TertiaryContainerDark,
    onTertiaryContainer = OnTertiaryContainerDark,
    background = BackgroundDark,
    onBackground = OnBackgroundDark,
    surface = SurfaceDark,
    onSurface = OnSurfaceDark,
    surfaceVariant = SurfaceVariantDark,
    onSurfaceVariant = OnSurfaceVariantDark,
    surfaceTint = SurfaceTintDark,
    inverseSurface = InverseSurfaceDark,
    inverseOnSurface = InverseOnSurfaceDark,
    error = ErrorDark,
    onError = OnErrorDark,
    errorContainer = ErrorContainerDark,
    onErrorContainer = OnErrorContainerDark,
    outline = OutlineDark,
    outlineVariant = OutlineVariantDark,
    scrim = ScrimDark,
    surfaceBright = SurfaceBrightDark,
    surfaceContainer = SurfaceContainerDark,
    surfaceContainerHigh = SurfaceContainerHighDark,
    surfaceContainerHighest = SurfaceContainerHighestDark,
    surfaceContainerLow = SurfaceContainerLowDark,
    surfaceContainerLowest = SurfaceContainerLowestDark,
    surfaceDim = SurfaceDimDark,
)

data class SeedColor(
    val color: Color,
    val nameRes: Int,
    val order: Int,
)

enum class SeedColors(val seedColor: SeedColor) {

    DEFAULT(
        SeedColor(
            color = Color(0xFF32DDFF),
            nameRes = R.string.seed_default_green,
            order = 0
        )
    ),

    BLUE(
        SeedColor(
            color = Color(0xFF3F51B5),
            nameRes = R.string.seed_blue,
            order = 1
        )
    ),

    PURPLE(
        SeedColor(
            color = Color(0xFF746BC1),
            nameRes = R.string.seed_purple,
            order = 2
        )
    ),

    PINK(
        SeedColor(
            color = Color(0xFFE91E63),
            nameRes = R.string.seed_pink,
            order = 3
        )
    ),

    RED(
        SeedColor(
            color = Color(0xFFF44336),
            nameRes = R.string.seed_red,
            order = 4
        )
    ),

    ORANGE(
        SeedColor(
            color = Color(0xFFFF9800),
            nameRes = R.string.seed_orange,
            order = 5
        )
    ),

    YELLOW(
        SeedColor(
            color = Color(0xFFFFC107),
            nameRes = R.string.seed_yellow,
            order = 6
        )
    ),

    GREEN(
        SeedColor(
            color = Color(0xFF4CAF50),
            nameRes = R.string.seed_green,
            order = 7
        )
    ),

    TEAL(
        SeedColor(
            color = Color(0xFF009688),
            nameRes = R.string.seed_teal,
            order = 8
        )
    ),

    CYAN(
        SeedColor(
            color = Color(0xFF00BCD4),
            nameRes = R.string.seed_cyan,
            order = 9
        )
    ),

    BROWN(
        SeedColor(
            color = Color(0xFF795548),
            nameRes = R.string.seed_brown,
            order = 10
        )
    ),

    GRAY(
        SeedColor(
            color = Color(0xFF9E9E9E),
            nameRes = R.string.seed_gray,
            order = 11
        )
    );

    companion object {
        fun fromOrder(order: Int?): SeedColor {
            return entries.firstOrNull { it.seedColor.order == order }?.seedColor ?: DEFAULT.seedColor
        }
    }
}

@Composable
fun resolveColorScheme(
    context: Context,
    config: ThemeConfig
): ColorScheme {

    val isSystemDarkTheme: Boolean = isSystemInDarkTheme()
    val versionEnable = Build.VERSION.SDK_INT >= Build.VERSION_CODES.S
    val seedColor = SeedColors.fromOrder(config.seedColor).color

    if (
        config.dynamicColor &&
        versionEnable &&
        config.themeMode == ThemeModes.SYSTEM.themeMode
    ) {
        return if (isSystemDarkTheme) {
            dynamicDarkColorScheme(context)
        } else {
            dynamicLightColorScheme(context)
        }
    }

    if (
        config.dynamicColor &&
        versionEnable &&
        config.themeMode == ThemeModes.LIGHT.themeMode
    ) {
        dynamicLightColorScheme(context)
    }

    if (
        config.dynamicColor &&
        versionEnable &&
        config.themeMode == ThemeModes.DARK.themeMode
    ) {
        dynamicDarkColorScheme(context)
    }

    if (
        !config.dynamicColor &&
        config.themeMode == ThemeModes.SYSTEM.themeMode
    ) {
        return rememberDynamicColorScheme(
            seedColor = seedColor,
            style = PaletteStyle.TonalSpot,
            isDark = isSystemDarkTheme
        )
    }

    if (
        !config.dynamicColor &&
        config.themeMode == ThemeModes.LIGHT.themeMode
    ) {
        return rememberDynamicColorScheme(
            seedColor = seedColor,
            style = PaletteStyle.TonalSpot,
            isDark = false
        )
    }

    if (
        !config.dynamicColor &&
        config.themeMode == ThemeModes.DARK.themeMode
    ) {
        return rememberDynamicColorScheme(
            seedColor = seedColor,
            style = PaletteStyle.TonalSpot,
            isDark = true
        )
    }

    if(
        config.themeMode == ThemeModes.SYSTEM.themeMode
    ){
        return if (isSystemDarkTheme) {
            DarkColorScheme
        } else {
            LightColorScheme
        }
    }

    if(
        config.themeMode == ThemeModes.DARK.themeMode
    ){
        return DarkColorScheme
    }

    if(
        config.themeMode == ThemeModes.LIGHT.themeMode
    ){
        return LightColorScheme
    }

    return LightColorScheme
}