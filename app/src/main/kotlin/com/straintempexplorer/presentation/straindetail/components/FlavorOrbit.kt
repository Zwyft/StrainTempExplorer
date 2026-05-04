package com.straintempexplorer.presentation.straindetail.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.animateIntAsState
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.dp
import com.straintempexplorer.domain.model.FlavorNote
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun FlavorOrbit(
    flavors: List<FlavorNote>,
    modifier: Modifier = Modifier
) {
    if (flavors.isEmpty()) return

    val infiniteTransition = rememberInfiniteTransition(label = "orbit")
    val orbitAngleDeg by infiniteTransition.animateFloat(
        initialValue = 0f, targetValue = 360f,
        animationSpec = infiniteRepeatable(tween(22000, easing = LinearEasing)),
        label = "orbit_angle"
    )

    val density = LocalDensity.current

    Layout(
        modifier = modifier,
        content = {
            flavors.forEachIndexed { index, flavor ->
                val flavorAlpha by animateFloatAsState(
                    targetValue = (0.4f + flavor.intensity * 0.6f).coerceIn(0f, 1f),
                    animationSpec = tween(400),
                    label = "flavor_alpha_$index"
                )
                val flavorScale by animateFloatAsState(
                    targetValue = (0.7f + flavor.intensity * 0.3f).coerceIn(0f, 1f),
                    animationSpec = tween(400),
                    label = "flavor_scale_$index"
                )
                FlavorTag(
                    flavor = flavor,
                    modifier = Modifier
                        .alpha(flavorAlpha)
                        .scale(flavorScale)
                )
            }
        }
    ) { measurables, constraints ->
        val placeables = measurables.map { it.measure(constraints.copy(minWidth = 0, minHeight = 0)) }

        layout(constraints.maxWidth, constraints.maxHeight) {
            val cx = constraints.maxWidth / 2
            val cy = constraints.maxHeight / 2

            placeables.forEachIndexed { index, placeable ->
                val baseAngle = (360f / placeables.size) * index
                val angleDeg = baseAngle + orbitAngleDeg
                val angleRad = Math.toRadians(angleDeg.toDouble())

                val intensity = flavors.getOrNull(index)?.intensity ?: 0.5f
                val orbitRadiusDp = (100f + (1f - intensity) * 60f)
                val orbitRadiusPx = with(density) { orbitRadiusDp.dp.toPx() }

                val x = cx + (cos(angleRad) * orbitRadiusPx).roundToInt() - placeable.width / 2
                val y = cy + (sin(angleRad) * orbitRadiusPx).roundToInt() - placeable.height / 2

                placeable.placeRelative(x, y)
            }
        }
    }
}
