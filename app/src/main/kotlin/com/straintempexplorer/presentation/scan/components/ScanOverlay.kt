package com.straintempexplorer.presentation.scan.components

import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.unit.dp
import com.straintempexplorer.core.theme.NeonGreenPrimary

@Composable
fun ScanOverlay(modifier: Modifier = Modifier) {
    val infiniteTransition = rememberInfiniteTransition(label = "scan_overlay")
    val cornerAlpha by infiniteTransition.animateFloat(
        initialValue = 0.4f, targetValue = 1.0f,
        animationSpec = infiniteRepeatable(tween(800), RepeatMode.Reverse),
        label = "corner_alpha"
    )
    val scanLineY by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 1f,
        animationSpec = infiniteRepeatable(tween(2000), RepeatMode.Reverse),
        label = "scan_line"
    )

    Canvas(modifier = modifier.fillMaxSize()) {
        val boxSize = minOf(size.width, size.height) * 0.65f
        val left = (size.width - boxSize) / 2f
        val top = (size.height - boxSize) / 2f
        val boxRect = androidx.compose.ui.geometry.Rect(left, top, left + boxSize, top + boxSize)

        // Dark scrim
        drawRect(Color.Black.copy(alpha = 0.6f))

        // Clear viewfinder
        drawPath(
            path = Path().apply { addRoundRect(RoundRect(boxRect, CornerRadius(24f, 24f))) },
            color = Color.Black,
            blendMode = BlendMode.Clear
        )

        // Corner brackets
        val cornerLen = boxSize * 0.12f
        val strokeWidth = 3.dp.toPx()
        val corners = listOf(
            Offset(left, top) to Pair(1f, 1f),
            Offset(left + boxSize, top) to Pair(-1f, 1f),
            Offset(left, top + boxSize) to Pair(1f, -1f),
            Offset(left + boxSize, top + boxSize) to Pair(-1f, -1f)
        )
        corners.forEach { (corner, dir) ->
            drawLine(
                color = NeonGreenPrimary.copy(alpha = cornerAlpha),
                start = corner,
                end = corner + Offset(dir.first * cornerLen, 0f),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
            drawLine(
                color = NeonGreenPrimary.copy(alpha = cornerAlpha),
                start = corner,
                end = corner + Offset(0f, dir.second * cornerLen),
                strokeWidth = strokeWidth,
                cap = StrokeCap.Round
            )
        }

        // Scan line
        val lineY = top + scanLineY * boxSize
        drawLine(
            color = NeonGreenPrimary.copy(alpha = 0.7f),
            start = Offset(left + 4.dp.toPx(), lineY),
            end = Offset(left + boxSize - 4.dp.toPx(), lineY),
            strokeWidth = 1.5.dp.toPx()
        )
    }
}
