package com.example.ui.theme

import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp

private val AlphaDarkColorScheme = darkColorScheme(
    primary = AlphaLime,
    onPrimary = AlphaInk,
    secondary = AlphaPurple,
    onSecondary = AlphaInk,
    tertiary = SpendFood,
    onTertiary = AlphaInk,
    background = AlphaDarkBg,
    onBackground = AlphaWhite,
    surface = AlphaDarkSurface,
    onSurface = AlphaWhite,
    surfaceVariant = AlphaDarkSurfaceHigh,
    onSurfaceVariant = AlphaSilver,
    outline = AlphaDarkBorder,
    error = AlphaDanger,
    onError = AlphaInk
)

private val AlphaLightColorScheme = lightColorScheme(
    primary = AlphaLime,
    onPrimary = AlphaInk,
    secondary = AlphaPurple,
    onSecondary = AlphaInk,
    tertiary = SpendFood,
    onTertiary = AlphaInk,
    background = AlphaLightBg,
    onBackground = AlphaInk,
    surface = AlphaLightSurface,
    onSurface = AlphaInk,
    surfaceVariant = AlphaLightSurfaceAlt,
    onSurfaceVariant = AlphaInkMuted,
    outline = AlphaInk.copy(alpha = 0.14f),
    error = AlphaDanger,
    onError = AlphaWhite
)

val AlphaShapes = Shapes(
    small = RoundedCornerShape(12.dp),
    medium = RoundedCornerShape(20.dp),
    large = RoundedCornerShape(26.dp),
    extraLarge = RoundedCornerShape(32.dp)
)

@Composable
fun AlphaBankingTheme(
    darkTheme: Boolean = true,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) AlphaDarkColorScheme else AlphaLightColorScheme
    MaterialTheme(
        colorScheme = colorScheme,
        typography = AlphaTypography,
        shapes = AlphaShapes,
        content = content
    )
}
