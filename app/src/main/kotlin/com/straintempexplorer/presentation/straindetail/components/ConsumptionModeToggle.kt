package com.straintempexplorer.presentation.straindetail.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.GlassBorder
import com.straintempexplorer.core.theme.GlassWhite
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.NeonOrangePrimary
import com.straintempexplorer.core.theme.SurfaceCard
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.domain.model.ConsumptionMode

@Composable
fun ConsumptionModeToggle(
    mode: ConsumptionMode,
    onModeChange: (ConsumptionMode) -> Unit,
    modifier: Modifier = Modifier
) {
    val pillShape = RoundedCornerShape(50)

    Row(
        modifier = modifier
            .clip(pillShape)
            .background(GlassWhite)
            .border(1.dp, GlassBorder, pillShape)
    ) {
        ModeSegment(
            label = "🌿  Flower",
            selected = mode == ConsumptionMode.FLOWER,
            activeColor = NeonGreenPrimary,
            onClick = { onModeChange(ConsumptionMode.FLOWER) }
        )
        ModeSegment(
            label = "💎  Concentrate",
            selected = mode == ConsumptionMode.CONCENTRATE,
            activeColor = NeonOrangePrimary,
            onClick = { onModeChange(ConsumptionMode.CONCENTRATE) }
        )
    }
}

@Composable
private fun ModeSegment(
    label: String,
    selected: Boolean,
    activeColor: Color,
    onClick: () -> Unit
) {
    val bgColor by animateColorAsState(
        targetValue = if (selected) activeColor.copy(alpha = 0.2f) else Color.Transparent,
        animationSpec = tween(200),
        label = "seg_bg"
    )
    val textColor by animateColorAsState(
        targetValue = if (selected) activeColor else TextSecondary,
        animationSpec = tween(200),
        label = "seg_text"
    )
    val borderColor by animateColorAsState(
        targetValue = if (selected) activeColor.copy(alpha = 0.6f) else Color.Transparent,
        animationSpec = tween(200),
        label = "seg_border"
    )

    Text(
        text = label,
        color = textColor,
        fontSize = 13.sp,
        fontWeight = if (selected) FontWeight.SemiBold else FontWeight.Normal,
        modifier = Modifier
            .clip(RoundedCornerShape(50))
            .background(bgColor)
            .border(1.dp, borderColor, RoundedCornerShape(50))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 10.dp)
    )
}
