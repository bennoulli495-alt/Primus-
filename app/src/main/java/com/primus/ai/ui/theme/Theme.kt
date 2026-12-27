package com.primus.ai.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val PrimusDarkColorScheme = darkColorScheme(
    primary = NeonCyan,
    onPrimary = SpaceBlack,
    primaryContainer = ElectricBlue,
    onPrimaryContainer = TextPrimary,
    secondary = ElectricBlue,
    onSecondary = SpaceBlack,
    secondaryContainer = SpaceNavy,
    onSecondaryContainer = TextPrimary,
    tertiary = BrightCyan,
    onTertiary = SpaceBlack,
    background = SpaceBlack,
    onBackground = TextPrimary,
    surface = SpaceDark,
    onSurface = TextPrimary,
    surfaceVariant = SpaceNavy,
    onSurfaceVariant = TextSecondary,
    outline = TextTertiary,
    outlineVariant = DeepBlue,
    error = ErrorRed,
    onError = TextPrimary,
    scrim = androidx.compose.ui.graphics.Color(0xCC000000)
)

@Composable
fun PrimusTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = PrimusDarkColorScheme,
        typography = PrimusTypography,
        content = content
    )
}
