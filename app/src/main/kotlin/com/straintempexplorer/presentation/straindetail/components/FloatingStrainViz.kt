package com.straintempexplorer.presentation.straindetail.components

import android.graphics.BlurMaskFilter
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.BlendMode
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.drawscope.withTransform
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.graphics.toArgb
import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.model.Strain
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun FloatingStrainViz(
    strain: Strain,
    glowColor: Color,
    consumptionMode: ConsumptionMode,
    modifier: Modifier = Modifier
) {
    val infiniteTransition = rememberInfiniteTransition(label = "strain_viz")

    val rotation by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(9000, easing = LinearEasing)),
        label = "rotation"
    )
    val pulse by infiniteTransition.animateFloat(
        initialValue = 0.95f, targetValue = 1.05f,
        animationSpec = infiniteRepeatable(tween(2200, easing = androidx.compose.animation.core.FastOutSlowInEasing, repeatMode = RepeatMode.Reverse)),
        label = "pulse"
    )

    val leafAlpha by animateFloatAsState(
        targetValue = if (consumptionMode == ConsumptionMode.FLOWER) 1f else 0f,
        animationSpec = tween(600),
        label = "leaf_alpha"
    )
    val crystalAlpha by animateFloatAsState(
        targetValue = if (consumptionMode == ConsumptionMode.CONCENTRATE) 1f else 0f,
        animationSpec = tween(600),
        label = "crystal_alpha"
    )

    val leafColor = try { Color(android.graphics.Color.parseColor(strain.leafColorHex)) } catch (e: Exception) { Color(0xFF39FF14) }
    val crystalColor = try { Color(android.graphics.Color.parseColor(strain.crystalColorHex)) } catch (e: Exception) { Color(0xFFF5A623) }

    Canvas(modifier = modifier.graphicsLayer { scaleX = pulse; scaleY = pulse }) {
        val rotRad = Math.toRadians(rotation.toDouble())
        val scaleX = cos(rotRad).toFloat()
        val cx = size.width / 2f
        val cy = size.height / 2f
        val r = minOf(size.width, size.height) * 0.32f

        if (leafAlpha > 0.01f) {
            drawViz(cx, cy, r, scaleX, leafAlpha, leafColor, glowColor, ::buildLeafPath)
        }
        if (crystalAlpha > 0.01f) {
            drawViz(cx, cy, r, scaleX, crystalAlpha, crystalColor, glowColor, ::buildCrystalPath)
        }
    }
}

private fun DrawScope.drawViz(
    cx: Float, cy: Float, r: Float, scaleX: Float, alpha: Float,
    shapeColor: Color, glowColor: Color,
    pathBuilder: (Float, Float, Float) -> Path
) {
    // Shadow
    drawIntoCanvas { canvas ->
        val shadowPaint = Paint().apply {
            asFrameworkPaint().apply {
                isAntiAlias = true
                color = android.graphics.Color.TRANSPARENT
                setShadowLayer(r * 0.3f, 0f, r * 0.15f,
                    android.graphics.Color.argb((80 * alpha).toInt(),
                        (glowColor.red * 255).toInt(),
                        (glowColor.green * 255).toInt(),
                        (glowColor.blue * 255).toInt()))
            }
        }
        canvas.save()
        canvas.scale(scaleX, 1f, cx, cy + r * 0.15f)
        canvas.drawPath(pathBuilder(cx, cy + r * 0.15f, r), shadowPaint)
        canvas.restore()
    }

    // Main shape
    withTransform({ scale(scaleX, 1f, Offset(cx, cy)) }) {
        drawPath(
            path = pathBuilder(cx, cy, r),
            brush = Brush.linearGradient(
                colors = listOf(shapeColor.copy(alpha = alpha), glowColor.copy(alpha = alpha * 0.7f)),
                start = Offset(cx - r, cy - r),
                end = Offset(cx + r, cy + r)
            )
        )
    }

    // Glow halo
    withTransform({ scale(scaleX * 1.15f, 1.15f, Offset(cx, cy)) }) {
        drawPath(
            path = pathBuilder(cx, cy, r),
            brush = Brush.radialGradient(
                colors = listOf(glowColor.copy(alpha = 0.35f * alpha), Color.Transparent),
                center = Offset(cx, cy),
                radius = r * 1.5f
            ),
            blendMode = BlendMode.Screen
        )
    }
}

private fun buildLeafPath(cx: Float, cy: Float, r: Float): Path {
    val path = Path()
    val fingers = 7
    for (i in 0 until fingers) {
        val baseAngle = (Math.PI * 2 * i / fingers - Math.PI / 2).toFloat()
        val tipAngle = baseAngle
        val tipR = r * (0.75f + 0.25f * (if (i == 0) 1f else 0.7f))
        val cpR = tipR * 0.6f
        val cpSpread = 0.3f

        val tipX = cx + cos(tipAngle) * tipR
        val tipY = cy + sin(tipAngle) * tipR

        val cp1X = cx + cos(tipAngle - cpSpread) * cpR
        val cp1Y = cy + sin(tipAngle - cpSpread) * cpR
        val cp2X = cx + cos(tipAngle + cpSpread) * cpR
        val cp2Y = cy + sin(tipAngle + cpSpread) * cpR

        if (i == 0) path.moveTo(cx, cy)
        path.cubicTo(cp1X, cp1Y, tipX - 2f, tipY - 2f, tipX, tipY)
        path.cubicTo(tipX + 2f, tipY + 2f, cp2X, cp2Y, cx, cy)
    }
    path.close()
    return path
}

private fun buildCrystalPath(cx: Float, cy: Float, r: Float): Path {
    val path = Path()
    val points = 8
    val innerR = r * 0.45f
    for (i in 0..points * 2) {
        val angle = (Math.PI * i / points - Math.PI / 2).toFloat()
        val radius = if (i % 2 == 0) r else innerR
        val jitter = if (i % 3 == 0) 0.9f else 1.0f
        val x = cx + cos(angle) * radius * jitter
        val y = cy + sin(angle) * radius * jitter
        if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
    }
    path.close()
    return path
}
