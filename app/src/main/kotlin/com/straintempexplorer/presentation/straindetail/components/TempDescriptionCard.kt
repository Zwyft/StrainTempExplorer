package com.straintempexplorer.presentation.straindetail.components

import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlassCard
import com.straintempexplorer.domain.model.TemperatureRange

@Composable
fun TempDescriptionCard(
    range: TemperatureRange?,
    glowColor: Color,
    modifier: Modifier = Modifier
) {
    GlassCard(
        modifier = modifier.fillMaxWidth(),
        glowColor = glowColor,
        glowIntensity = 0.6f,
        cornerRadius = 16.dp
    ) {
        AnimatedContent(
            targetState = range,
            transitionSpec = {
                (fadeIn() + slideInVertically { it / 3 }) togetherWith (fadeOut() + slideOutVertically { -it / 3 })
            },
            label = "range_card"
        ) { currentRange ->
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = currentRange?.label ?: "Searching…",
                    color = glowColor,
                    fontSize = 13.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 1.sp
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = currentRange?.description ?: "",
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 19.sp
                )
                if (currentRange != null) {
                    Spacer(Modifier.height(4.dp))
                    Text(
                        text = "${currentRange.minTemp}°F – ${currentRange.maxTemp}°F",
                        color = glowColor.copy(alpha = 0.6f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }
    }
}
