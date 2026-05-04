package com.straintempexplorer.core.ui.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.straintempexplorer.core.theme.NeonGreenPrimary

@Composable
fun LoadingPulse(
    modifier: Modifier = Modifier,
    color: Color = NeonGreenPrimary,
    size: Dp = 48.dp
) {
    val transition = rememberInfiniteTransition(label = "pulse")
    val scale by transition.animateFloat(
        initialValue = 0.4f, targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulse_scale"
    )
    val alpha by transition.animateFloat(
        initialValue = 1.0f, targetValue = 0.2f,
        animationSpec = infiniteRepeatable(tween(900), RepeatMode.Reverse),
        label = "pulse_alpha"
    )

    Box(modifier = modifier.size(size), contentAlignment = Alignment.Center) {
        Canvas(modifier = Modifier.size(size)) {
            val radius = (this.size.minDimension / 2f) * scale
            drawCircle(color = color.copy(alpha = alpha * 0.3f), radius = radius * 1.5f, center = Offset(this.size.width / 2, this.size.height / 2))
            drawCircle(color = color.copy(alpha = alpha), radius = radius * 0.5f, center = Offset(this.size.width / 2, this.size.height / 2))
        }
    }
}
