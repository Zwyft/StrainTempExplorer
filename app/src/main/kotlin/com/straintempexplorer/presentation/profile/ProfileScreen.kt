package com.straintempexplorer.presentation.profile

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.straintempexplorer.core.theme.DeepSpaceBlack
import com.straintempexplorer.core.theme.GlassBorder
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.NeonOrangePrimary
import com.straintempexplorer.core.theme.SurfaceCard
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlassCard
import com.straintempexplorer.core.ui.components.GlowingButton

@Composable
fun ProfileScreen(viewModel: ProfileViewModel = hiltViewModel()) {
    val prefs by viewModel.prefs.collectAsState()
    var showClearDialog by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceBlack)
            .statusBarsPadding()
            .navigationBarsPadding()
            .verticalScroll(rememberScrollState())
            .padding(horizontal = 20.dp)
    ) {
        Text(
            text = "Profile",
            color = NeonGreenPrimary,
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(top = 20.dp, bottom = 24.dp)
        )

        // Settings section
        SettingsCard {
            SettingRow(
                label = "Use Celsius",
                description = "Display temperatures in °C"
            ) {
                Switch(
                    checked = prefs.useCelsius,
                    onCheckedChange = viewModel::toggleCelsius,
                    colors = switchColors()
                )
            }

            Spacer(Modifier.height(4.dp))

            SettingRow(
                label = "Haptic Feedback",
                description = "Vibrate on slider movement"
            ) {
                Switch(
                    checked = prefs.hapticFeedback,
                    onCheckedChange = viewModel::toggleHaptic,
                    colors = switchColors()
                )
            }
        }

        Spacer(Modifier.height(16.dp))

        SettingsCard {
            Text("Particle Intensity", color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text("Reduce for better performance on older devices", color = TextSecondary, fontSize = 12.sp)
            Spacer(Modifier.height(8.dp))
            Slider(
                value = prefs.particleIntensity,
                onValueChange = viewModel::setParticleIntensity,
                valueRange = 0.25f..1.0f,
                colors = SliderDefaults.colors(
                    thumbColor = NeonGreenPrimary,
                    activeTrackColor = NeonGreenPrimary,
                    inactiveTrackColor = GlassBorder
                )
            )
            Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Text("Low", color = TextSecondary, fontSize = 11.sp)
                Text("${(prefs.particleIntensity * 100).toInt()}%", color = NeonGreenPrimary, fontSize = 11.sp)
                Text("High", color = TextSecondary, fontSize = 11.sp)
            }
        }

        Spacer(Modifier.height(16.dp))

        GlowingButton(
            text = "Clear All Tasting Logs",
            onClick = { showClearDialog = true },
            color = NeonOrangePrimary,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(32.dp))

        Text(
            text = "StrainTempExplorer v1.0",
            color = TextSecondary,
            fontSize = 12.sp,
            modifier = Modifier.align(Alignment.CenterHorizontally)
        )

        Spacer(Modifier.height(20.dp))
    }

    if (showClearDialog) {
        AlertDialog(
            onDismissRequest = { showClearDialog = false },
            title = { Text("Clear All Logs?", color = TextPrimary) },
            text = { Text("This cannot be undone.", color = TextSecondary) },
            confirmButton = {
                TextButton(onClick = { viewModel.clearAllLogs(); showClearDialog = false }) {
                    Text("Clear", color = NeonOrangePrimary)
                }
            },
            dismissButton = {
                TextButton(onClick = { showClearDialog = false }) {
                    Text("Cancel", color = TextSecondary)
                }
            },
            containerColor = SurfaceCard
        )
    }
}

@Composable
private fun SettingsCard(content: @Composable () -> Unit) {
    GlassCard(
        modifier = Modifier.fillMaxWidth(),
        glowColor = NeonGreenPrimary,
        glowIntensity = 0.1f,
        cornerRadius = 16.dp
    ) {
        Column(modifier = Modifier.padding(16.dp)) {
            content()
        }
    }
}

@Composable
private fun SettingRow(
    label: String,
    description: String,
    control: @Composable () -> Unit
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(Modifier.weight(1f)) {
            Text(label, color = TextPrimary, fontSize = 14.sp, fontWeight = FontWeight.Medium)
            Text(description, color = TextSecondary, fontSize = 12.sp)
        }
        control()
    }
}

@Composable
private fun switchColors() = SwitchDefaults.colors(
    checkedThumbColor = NeonGreenPrimary,
    checkedTrackColor = NeonGreenPrimary.copy(alpha = 0.3f),
    uncheckedThumbColor = TextSecondary,
    uncheckedTrackColor = GlassBorder
)
