package com.straintempexplorer.core.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val DarkColors = darkColorScheme(
    primary           = NeonGreenPrimary,
    onPrimary         = DeepSpaceBlack,
    primaryContainer  = NeonGreenDim,
    secondary         = NeonPurplePrimary,
    onSecondary       = DeepSpaceBlack,
    tertiary          = NeonOrangePrimary,
    onTertiary        = DeepSpaceBlack,
    background        = DeepSpaceBlack,
    onBackground      = TextPrimary,
    surface           = SurfaceDark,
    onSurface         = TextPrimary,
    surfaceVariant    = SurfaceCard,
    onSurfaceVariant  = TextSecondary,
    outline           = GlassBorder,
    error             = NeonOrangePrimary,
    onError           = DeepSpaceBlack
)

@Composable
fun AppTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = DarkColors,
        typography  = AppTypography,
        shapes      = AppShapes,
        content     = content
    )
}
