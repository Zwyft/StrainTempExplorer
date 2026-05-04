package com.straintempexplorer.presentation.straindetail.components

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.DeepRedHot
import com.straintempexplorer.core.theme.NeonCyanPrimary
import com.straintempexplorer.core.theme.NeonOrangePrimary
import com.straintempexplorer.core.theme.NeonPurplePrimary
import com.straintempexplorer.core.theme.SurfaceCard
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.domain.model.ConsumptionMode

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun GlowingSlider(
    tempF: Int,
    onTempChange: (Int) -> Unit,
    glowColor: Color,
    minTemp: Int,
    maxTemp: Int,
    rangeLabel: String,
    consumptionMode: ConsumptionMode,
    modifier: Modifier = Modifier,
    hapticEnabled: Boolean = true
) {
    val haptic = LocalHapticFeedback.current
    var lastHapticStep by remember { mutableStateOf(tempF / 10) }

    val sliderValue = ((tempF - minTemp).toFloat() / (maxTemp - minTemp)).coerceIn(0f, 1f)

    val trackBrush = if (consumptionMode == ConsumptionMode.FLOWER) {
        Brush.horizontalGradient(listOf(NeonCyanPrimary, NeonPurplePrimary, NeonOrangePrimary))
    } else {
        Brush.horizontalGradient(listOf(NeonCyanPrimary, NeonPurplePrimary, NeonOrangePrimary, DeepRedHot))
    }

    Column(modifier = modifier.fillMaxWidth()) {
        Box(modifier = Modifier.fillMaxWidth()) {
            // Temperature label floating above thumb
            val thumbOffsetFraction by animateFloatAsState(
                targetValue = sliderValue,
                label = "thumb_offset"
            )
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth(thumbOffsetFraction.coerceIn(0.0f, 1.0f))
                ) {
                    Box(
                        modifier = Modifier
                            .align(Alignment.CenterEnd)
                            .clip(RoundedCornerShape(8.dp))
                            .background(glowColor.copy(alpha = 0.15f))
                            .padding(horizontal = 8.dp, vertical = 2.dp)
                    ) {
                        Text(
                            text = "$tempF°F  •  $rangeLabel",
                            color = glowColor,
                            fontSize = 11.sp,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }

        Slider(
            value = sliderValue,
            onValueChange = { rawValue ->
                val newTemp = (minTemp + rawValue * (maxTemp - minTemp)).toInt()
                val step = newTemp / 10
                if (hapticEnabled && step != lastHapticStep) {
                    haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
                    lastHapticStep = step
                }
                onTempChange(newTemp)
            },
            modifier = Modifier.fillMaxWidth(),
            colors = SliderDefaults.colors(
                thumbColor = glowColor,
                activeTrackColor = Color.Transparent,
                inactiveTrackColor = Color.Transparent
            ),
            thumb = {
                Box(
                    modifier = Modifier
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(SurfaceCard)
                        .then(
                            Modifier.background(
                                Brush.radialGradient(
                                    colors = listOf(glowColor.copy(alpha = 0.4f), Color.Transparent)
                                )
                            )
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(12.dp)
                            .clip(CircleShape)
                            .background(glowColor)
                    )
                }
            },
            track = { _ ->
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(6.dp)
                        .clip(RoundedCornerShape(3.dp))
                        .background(trackBrush)
                )
            }
        )

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 4.dp)
        ) {
            Text("$minTemp°F", color = TextSecondary, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterStart))
            Text("$maxTemp°F", color = TextSecondary, fontSize = 10.sp, modifier = Modifier.align(Alignment.CenterEnd))
        }
    }
}
