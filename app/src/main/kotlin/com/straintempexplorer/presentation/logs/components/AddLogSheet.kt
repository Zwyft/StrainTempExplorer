package com.straintempexplorer.presentation.logs.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.outlined.StarBorder
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.straintempexplorer.core.theme.GlassBorder
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlowingButton
import com.straintempexplorer.domain.model.ConcentrateType
import com.straintempexplorer.domain.model.ConsumptionMode

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AddLogSheet(
    strainName: String,
    currentTemp: Int,
    consumptionMode: ConsumptionMode,
    concentrateType: ConcentrateType?,
    suggestedFlavors: List<String>,
    glowColor: Color,
    onSave: (flavors: List<String>, notes: String, rating: Int) -> Unit,
    onDismiss: () -> Unit
) {
    val selectedFlavors = remember { mutableStateListOf<String>() }
    var notes by remember { mutableStateOf("") }
    var rating by remember { mutableIntStateOf(3) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .navigationBarsPadding()
            .imePadding()
    ) {
        Text(
            text = "Log Experience",
            color = glowColor,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )
        Spacer(Modifier.height(4.dp))
        Text(
            text = "$strainName  •  $currentTemp°F  •  ${consumptionMode.name.lowercase().replaceFirstChar { it.uppercase() }}" +
                    (concentrateType?.let { "  •  ${it.displayName()}" } ?: ""),
            color = TextSecondary,
            fontSize = 12.sp
        )

        Spacer(Modifier.height(20.dp))

        // Star rating
        Text("Rating", color = TextSecondary, fontSize = 12.sp, letterSpacing = 1.sp)
        Spacer(Modifier.height(6.dp))
        Row {
            (1..5).forEach { star ->
                Icon(
                    imageVector = if (star <= rating) Icons.Filled.Star else Icons.Outlined.StarBorder,
                    contentDescription = null,
                    tint = if (star <= rating) glowColor else TextSecondary,
                    modifier = Modifier
                        .size(32.dp)
                        .clickable { rating = star }
                        .padding(2.dp)
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Flavor selection
        Text("Flavors Experienced", color = TextSecondary, fontSize = 12.sp, letterSpacing = 1.sp)
        Spacer(Modifier.height(8.dp))
        FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            suggestedFlavors.forEach { flavor ->
                val selected = flavor in selectedFlavors
                FilterChip(
                    selected = selected,
                    onClick = { if (selected) selectedFlavors.remove(flavor) else selectedFlavors.add(flavor) },
                    label = { Text(flavor, fontSize = 12.sp) },
                    colors = FilterChipDefaults.filterChipColors(
                        selectedContainerColor = glowColor.copy(alpha = 0.2f),
                        selectedLabelColor = glowColor,
                        containerColor = Color.Transparent,
                        labelColor = TextSecondary
                    ),
                    border = FilterChipDefaults.filterChipBorder(
                        enabled = true,
                        selected = selected,
                        selectedBorderColor = glowColor.copy(alpha = 0.6f),
                        borderColor = GlassBorder
                    )
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        // Notes
        Text("Notes", color = TextSecondary, fontSize = 12.sp, letterSpacing = 1.sp)
        Spacer(Modifier.height(6.dp))
        OutlinedTextField(
            value = notes,
            onValueChange = { notes = it },
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("How was it?", color = TextSecondary) },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = glowColor,
                unfocusedBorderColor = GlassBorder,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                cursorColor = glowColor
            ),
            minLines = 3
        )

        Spacer(Modifier.height(24.dp))

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            GlowingButton(
                text = "Cancel",
                onClick = onDismiss,
                color = TextSecondary,
                modifier = Modifier.weight(1f)
            )
            GlowingButton(
                text = "Save Log",
                onClick = { onSave(selectedFlavors.toList(), notes, rating) },
                color = glowColor,
                modifier = Modifier.weight(1f)
            )
        }

        Spacer(Modifier.height(16.dp))
    }
}
