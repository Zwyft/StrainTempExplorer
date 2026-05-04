package com.straintempexplorer.presentation.straindetail.components

import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.IntSize
import kotlinx.coroutines.isActive
import kotlin.math.PI
import kotlin.math.sin
import kotlin.random.Random
import androidx.compose.ui.unit.toSize
import androidx.compose.runtime.withFrameNanos

private data class Particle(
    var x: Float, var y: Float,
    var vx: Float, var vy: Float,
    var radius: Float,
    var life: Float,
    var maxLifeSeconds: Float,
    var baseAlpha: Float
)

private fun spawnParticle(width: Float, height: Float): Particle {
    val edge = Random.nextInt(4)
    val (x, y) = when (edge) {
        0 -> Random.nextFloat() * width to 0f
        1 -> width to Random.nextFloat() * height
        2 -> Random.nextFloat() * width to height
        else -> 0f to Random.nextFloat() * height
    }
    return Particle(
        x = x, y = y,
        vx = (Random.nextFloat() - 0.5f) * 0.8f,
        vy = -Random.nextFloat() * 1.5f - 0.3f,
        radius = Random.nextFloat() * 4f + 2f,
        life = Random.nextFloat(),
        maxLifeSeconds = Random.nextFloat() * 4f + 3f,
        baseAlpha = Random.nextFloat() * 0.5f + 0.2f
    )
}

@Composable
fun ParticleCanvas(
    glowColor: Color,
    intensity: Float,
    modifier: Modifier = Modifier
) {
    val particleCount = (intensity * 50).toInt().coerceIn(10, 50)
    val particles = remember { mutableStateListOf<Particle>() }
    var canvasWidth = 1f
    var canvasHeight = 1f

    LaunchedEffect(particleCount) {
        particles.clear()
        repeat(particleCount) { particles.add(spawnParticle(canvasWidth, canvasHeight)) }

        var lastNanos = 0L
        while (isActive) {
            withFrameNanos { frameNanos ->
                val dt = if (lastNanos == 0L) 0.016f else ((frameNanos - lastNanos) / 1_000_000_000f).coerceAtMost(0.05f)
                lastNanos = frameNanos
                particles.forEachIndexed { i, p ->
                    p.x += p.vx * dt * 60f
                    p.y += p.vy * dt * 60f
                    p.life -= dt / p.maxLifeSeconds
                    if (p.life <= 0f) {
                        particles[i] = spawnParticle(canvasWidth, canvasHeight)
                    }
                }
            }
        }
    }

    Canvas(modifier = modifier) {
        canvasWidth = size.width
        canvasHeight = size.height

        particles.forEach { p ->
            val lifeFraction = p.life.coerceIn(0f, 1f)
            val alpha = sin(lifeFraction * PI.toFloat()) * p.baseAlpha
            if (alpha > 0.01f) {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(glowColor.copy(alpha = alpha), Color.Transparent),
                        center = Offset(p.x, p.y),
                        radius = p.radius * 4f
                    ),
                    radius = p.radius * 4f,
                    center = Offset(p.x, p.y)
                )
            }
        }
    }
}
