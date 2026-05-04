package com.straintempexplorer.core.ui.components

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.DeepSpaceBlack
import com.straintempexplorer.core.theme.NeonGreenPrimary

@Composable
fun GlowingButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    color: Color = NeonGreenPrimary,
    enabled: Boolean = true
) {
    val shape = RoundedCornerShape(50)
    Button(
        onClick = onClick,
        enabled = enabled,
        shape = shape,
        colors = ButtonDefaults.buttonColors(
            containerColor = color.copy(alpha = 0.15f),
            contentColor = color,
            disabledContainerColor = color.copy(alpha = 0.05f),
            disabledContentColor = color.copy(alpha = 0.4f)
        ),
        contentPadding = PaddingValues(horizontal = 28.dp, vertical = 0.dp),
        modifier = modifier
            .height(48.dp)
            .border(width = 1.5.dp, color = color.copy(alpha = if (enabled) 0.8f else 0.3f), shape = shape)
            .graphicsLayer {
                shadowElevation = if (enabled) 16f else 0f
                spotShadowColor = color.copy(alpha = 0.6f).hashCode().toLong().let { color }.hashCode().toLong().toInt().let { color }
            }
    ) {
        Text(
            text = text,
            fontWeight = FontWeight.SemiBold,
            fontSize = 15.sp
        )
    }
}
