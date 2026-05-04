package com.straintempexplorer.presentation.home.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlassCard
import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.presentation.straindetail.components.FloatingStrainViz
import com.straintempexplorer.domain.model.ConsumptionMode

@Composable
fun RecentStrainCard(
    strain: Strain,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val glowColor = try {
        Color(android.graphics.Color.parseColor(strain.glowColorHex))
    } catch (e: Exception) { NeonGreenPrimary }

    GlassCard(
        modifier = modifier
            .width(160.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable { onClick() },
        glowColor = glowColor,
        glowIntensity = 0.3f
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Box(
                modifier = Modifier
                    .size(100.dp)
                    .align(Alignment.CenterHorizontally)
            ) {
                FloatingStrainViz(
                    strain = strain,
                    glowColor = glowColor,
                    consumptionMode = ConsumptionMode.FLOWER,
                    modifier = Modifier.size(100.dp)
                )
            }
            Spacer(Modifier.height(8.dp))
            Text(
                text = strain.name,
                color = TextPrimary,
                fontSize = 13.sp,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(
                    text = strain.type.displayName(),
                    color = glowColor,
                    fontSize = 11.sp
                )
                Spacer(Modifier.weight(1f))
                Text(
                    text = "${strain.thcPercent}%",
                    color = TextSecondary,
                    fontSize = 11.sp
                )
            }
        }
    }
}
