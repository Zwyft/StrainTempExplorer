package com.straintempexplorer.core.ui.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.straintempexplorer.core.theme.GlassBorder
import com.straintempexplorer.core.theme.GlassWhite
import com.straintempexplorer.core.theme.GlassWhiteStrong
import com.straintempexplorer.core.ui.util.smoothTween300

@Composable
fun GlassCard(
    modifier: Modifier = Modifier,
    glowColor: Color = Color.Transparent,
    glowIntensity: Float = 0f,
    cornerRadius: Dp = 20.dp,
    content: @Composable BoxScope.() -> Unit
) {
    val animatedGlow by animateFloatAsState(
        targetValue = glowIntensity,
        animationSpec = smoothTween300,
        label = "glass_glow"
    )
    val shape = RoundedCornerShape(cornerRadius)

    Box(
        modifier = modifier
            .clip(shape)
            .background(
                Brush.linearGradient(
                    colors = listOf(GlassWhiteStrong, GlassWhite),
                    start = Offset(0f, 0f),
                    end = Offset(Float.POSITIVE_INFINITY, Float.POSITIVE_INFINITY)
                )
            )
            .border(
                width = 1.dp,
                brush = Brush.linearGradient(
                    colors = listOf(
                        glowColor.copy(alpha = (0.6f * animatedGlow + 0.2f).coerceIn(0f, 1f)),
                        GlassBorder,
                        glowColor.copy(alpha = (0.1f * animatedGlow).coerceIn(0f, 1f))
                    )
                ),
                shape = shape
            ),
        content = content
    )
}
