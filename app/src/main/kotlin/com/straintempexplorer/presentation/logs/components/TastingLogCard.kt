package com.straintempexplorer.presentation.logs.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.NeonOrangePrimary
import com.straintempexplorer.core.theme.NeonPurplePrimary
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlassCard
import com.straintempexplorer.core.ui.util.tempToGlowColor
import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.model.TastingLog
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun TastingLogCard(
    log: TastingLog,
    modifier: Modifier = Modifier
) {
    val glowColor = tempToGlowColor(log.temperatureF, log.consumptionMode)
    val dateStr = SimpleDateFormat("MMM d, yyyy  h:mm a", Locale.getDefault())
        .format(Date(log.timestampMs))

    GlassCard(
        modifier = modifier.fillMaxWidth(),
        glowColor = glowColor,
        glowIntensity = 0.3f
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Column(Modifier.weight(1f)) {
                    Text(log.strainName, color = glowColor, fontSize = 16.sp, fontWeight = FontWeight.Bold)
                    Text(dateStr, color = TextSecondary, fontSize = 11.sp)
                }
                Column(horizontalAlignment = Alignment.End) {
                    Row {
                        repeat(log.rating) {
                            Icon(Icons.Filled.Star, null, tint = glowColor, modifier = Modifier.size(14.dp))
                        }
                    }
                    Spacer(Modifier.height(2.dp))
                    Text(
                        text = "${log.temperatureF}°F",
                        color = glowColor,
                        fontSize = 13.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                }
            }

            Spacer(Modifier.height(6.dp))

            Row(verticalAlignment = Alignment.CenterVertically) {
                Text(
                    text = log.consumptionMode.name.lowercase().replaceFirstChar { it.uppercase() },
                    color = if (log.consumptionMode == ConsumptionMode.CONCENTRATE) NeonOrangePrimary else NeonGreenPrimary,
                    fontSize = 11.sp,
                    fontWeight = FontWeight.Medium
                )
                log.concentrateType?.let { type ->
                    Text("  •  ${type.displayName()}", color = TextSecondary, fontSize = 11.sp)
                }
            }

            if (log.selectedFlavors.isNotEmpty()) {
                Spacer(Modifier.height(8.dp))
                FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                    log.selectedFlavors.forEach { flavor ->
                        Text(
                            text = flavor,
                            color = glowColor.copy(alpha = 0.8f),
                            fontSize = 11.sp,
                            modifier = Modifier.padding(0.dp)
                        )
                    }
                }
            }

            if (log.notes.isNotBlank()) {
                Spacer(Modifier.height(8.dp))
                Text(log.notes, color = TextSecondary, fontSize = 13.sp, lineHeight = 18.sp)
            }
        }
    }
}
