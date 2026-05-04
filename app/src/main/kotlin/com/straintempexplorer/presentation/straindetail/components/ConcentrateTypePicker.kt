package com.straintempexplorer.presentation.straindetail.components

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.expandVertically
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.shrinkVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.GlassWhite
import com.straintempexplorer.core.theme.NeonOrangePrimary
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.domain.model.ConcentrateType
import com.straintempexplorer.domain.model.ConsumptionMode

@Composable
fun ConcentrateTypePicker(
    visible: Boolean,
    selectedType: ConcentrateType?,
    crystalColor: Color,
    onTypeSelected: (ConcentrateType) -> Unit,
    modifier: Modifier = Modifier
) {
    AnimatedVisibility(
        visible = visible,
        enter = fadeIn() + expandVertically(),
        exit = fadeOut() + shrinkVertically(),
        modifier = modifier
    ) {
        LazyRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            contentPadding = PaddingValues(horizontal = 0.dp)
        ) {
            items(ConcentrateType.values()) { type ->
                val isSelected = type == selectedType
                val accentColor = if (isSelected) crystalColor else NeonOrangePrimary.copy(alpha = 0.4f)

                Text(
                    text = type.displayName(),
                    color = if (isSelected) crystalColor else TextSecondary,
                    fontSize = 12.sp,
                    fontWeight = if (isSelected) FontWeight.SemiBold else FontWeight.Normal,
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .background(if (isSelected) crystalColor.copy(alpha = 0.15f) else GlassWhite)
                        .border(0.5.dp, accentColor, RoundedCornerShape(20.dp))
                        .clickable { onTypeSelected(type) }
                        .padding(horizontal = 12.dp, vertical = 6.dp)
                )
            }
        }
    }
}
