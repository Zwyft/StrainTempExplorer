package com.straintempexplorer.presentation.straindetail.components

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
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
import com.straintempexplorer.core.theme.GlassWhite
import com.straintempexplorer.core.theme.GlassBorder
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.domain.model.FlavorNote

@Composable
fun FlavorTag(
    flavor: FlavorNote,
    modifier: Modifier = Modifier
) {
    val dotColor = try {
        Color(android.graphics.Color.parseColor(flavor.colorHex))
    } catch (e: Exception) {
        Color.White
    }

    Row(
        modifier = modifier
            .clip(RoundedCornerShape(20.dp))
            .background(GlassWhite)
            .border(0.5.dp, dotColor.copy(alpha = 0.4f * flavor.intensity + 0.1f), RoundedCornerShape(20.dp))
            .padding(horizontal = 10.dp, vertical = 5.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(6.dp)
                .clip(CircleShape)
                .background(dotColor.copy(alpha = flavor.intensity.coerceIn(0.3f, 1.0f)))
        )
        Spacer(Modifier.width(5.dp))
        Text(
            text = flavor.name,
            color = TextPrimary.copy(alpha = (0.5f + flavor.intensity * 0.5f).coerceIn(0f, 1f)),
            fontSize = 11.sp,
            fontWeight = FontWeight.Medium
        )
    }
}
