package com.straintempexplorer.core.ui.components

import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.graphics.BlurMaskFilter
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Paint
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.TextPrimary

@Composable
fun NeonText(
    text: String,
    modifier: Modifier = Modifier,
    color: Color = NeonGreenPrimary,
    fontSize: TextUnit = 16.sp,
    fontWeight: FontWeight = FontWeight.SemiBold,
    glowRadius: Dp = 8.dp,
    style: TextStyle = TextStyle.Default
) {
    Text(
        text = text,
        modifier = modifier.drawBehind {
            drawIntoCanvas { canvas ->
                val paint = Paint().apply {
                    asFrameworkPaint().apply {
                        isAntiAlias = true
                        this.color = android.graphics.Color.TRANSPARENT
                        setShadowLayer(
                            glowRadius.toPx(),
                            0f, 0f,
                            android.graphics.Color.argb(
                                180,
                                (color.red * 255).toInt(),
                                (color.green * 255).toInt(),
                                (color.blue * 255).toInt()
                            )
                        )
                    }
                }
            }
        },
        color = color,
        fontSize = fontSize,
        fontWeight = fontWeight,
        style = style
    )
}
