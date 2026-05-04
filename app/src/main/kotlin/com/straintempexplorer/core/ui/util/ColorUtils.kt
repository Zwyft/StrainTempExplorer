package com.straintempexplorer.core.ui.util

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.lerp
import com.straintempexplorer.core.theme.DeepRedHot
import com.straintempexplorer.core.theme.NeonCyanPrimary
import com.straintempexplorer.core.theme.NeonOrangePrimary
import com.straintempexplorer.core.theme.NeonPurplePrimary
import com.straintempexplorer.domain.model.ConsumptionMode

fun tempToGlowColor(tempF: Int, mode: ConsumptionMode): Color = when (mode) {
    ConsumptionMode.FLOWER -> {
        val t = ((tempF - 300f) / 150f).coerceIn(0f, 1f)
        when {
            t <= 0.5f -> lerp(NeonCyanPrimary, NeonPurplePrimary, t * 2f)
            else      -> lerp(NeonPurplePrimary, NeonOrangePrimary, (t - 0.5f) * 2f)
        }
    }
    ConsumptionMode.CONCENTRATE -> {
        val t = ((tempF - 315f) / 385f).coerceIn(0f, 1f)
        when {
            t <= 0.33f -> lerp(NeonCyanPrimary, NeonPurplePrimary, t * 3f)
            t <= 0.66f -> lerp(NeonPurplePrimary, NeonOrangePrimary, (t - 0.33f) * 3f)
            else       -> lerp(NeonOrangePrimary, DeepRedHot, (t - 0.66f) * 3f)
        }
    }
}

fun sliderMinTemp(mode: ConsumptionMode): Int = if (mode == ConsumptionMode.FLOWER) 300 else 315
fun sliderMaxTemp(mode: ConsumptionMode): Int = if (mode == ConsumptionMode.FLOWER) 450 else 700
fun defaultTemp(mode: ConsumptionMode): Int   = if (mode == ConsumptionMode.FLOWER) 375 else 450
