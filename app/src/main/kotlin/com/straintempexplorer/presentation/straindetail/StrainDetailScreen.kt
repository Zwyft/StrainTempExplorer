package com.straintempexplorer.presentation.straindetail

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.straintempexplorer.core.theme.DeepSpaceBlack
import com.straintempexplorer.core.theme.GlassBorder
import com.straintempexplorer.core.theme.SpaceMidnight
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlowingButton
import com.straintempexplorer.core.ui.components.LoadingPulse
import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.model.StrainType
import com.straintempexplorer.presentation.logs.components.AddLogSheet
import com.straintempexplorer.presentation.straindetail.components.ConsumptionModeToggle
import com.straintempexplorer.presentation.straindetail.components.ConcentrateTypePicker
import com.straintempexplorer.presentation.straindetail.components.FlavorOrbit
import com.straintempexplorer.presentation.straindetail.components.FloatingStrainViz
import com.straintempexplorer.presentation.straindetail.components.GlowingSlider
import com.straintempexplorer.presentation.straindetail.components.ParticleCanvas
import com.straintempexplorer.presentation.straindetail.components.TempDescriptionCard

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StrainDetailScreen(
    strainId: String,
    onBack: () -> Unit,
    viewModel: StrainDetailViewModel = hiltViewModel()
) {
    LaunchedEffect(strainId) { viewModel.loadStrain(strainId) }

    val state by viewModel.uiState.collectAsState()
    val glowColor by animateColorAsState(
        targetValue = state.glowColor,
        animationSpec = tween(400),
        label = "glow_color"
    )

    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(DeepSpaceBlack, SpaceMidnight, DeepSpaceBlack)
                )
            )
    ) {
        // Particle layer
        ParticleCanvas(
            glowColor = glowColor,
            intensity = 0.8f,
            modifier = Modifier.fillMaxSize()
        )

        if (state.isLoading) {
            LoadingPulse(
                color = glowColor,
                modifier = Modifier.align(Alignment.Center)
            )
        } else if (state.strain != null) {
            val strain = state.strain!!
            val crystalColor = try {
                Color(android.graphics.Color.parseColor(strain.crystalColorHex))
            } catch (e: Exception) { Color(0xFFF5A623) }

            val ranges = if (state.consumptionMode == ConsumptionMode.FLOWER) strain.flowerTempRanges else strain.concentrateTempRanges
            val activeRange = ranges.firstOrNull { state.currentTempF in it.minTemp..it.maxTemp }
                ?: ranges.minByOrNull { Math.abs(state.currentTempF - (it.minTemp + it.maxTemp) / 2) }

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .verticalScroll(rememberScrollState())
            ) {
                // Top bar
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 8.dp, vertical = 4.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = TextSecondary)
                    }
                    Spacer(Modifier.weight(1f))
                    // Strain type badge
                    val badgeColor = try {
                        Color(android.graphics.Color.parseColor(strain.type.badgeColorHex()))
                    } catch (e: Exception) { Color.Gray }
                    Box(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .background(badgeColor.copy(alpha = 0.2f))
                            .padding(horizontal = 10.dp, vertical = 4.dp)
                    ) {
                        Text(strain.type.displayName(), color = badgeColor, fontSize = 12.sp, fontWeight = FontWeight.SemiBold)
                    }
                    Spacer(Modifier.size(12.dp))
                    Text(
                        text = "THC ${strain.thcPercent}%",
                        color = TextSecondary,
                        fontSize = 12.sp
                    )
                    Spacer(Modifier.size(16.dp))
                }

                // Strain name
                Text(
                    text = strain.name,
                    color = TextPrimary,
                    fontSize = 28.sp,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )
                Text(
                    text = strain.description,
                    color = TextSecondary,
                    fontSize = 13.sp,
                    lineHeight = 18.sp,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
                )

                Spacer(Modifier.height(12.dp))

                // Mode toggle
                ConsumptionModeToggle(
                    mode = state.consumptionMode,
                    onModeChange = viewModel::onModeChange,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = 20.dp)
                )

                // Concentrate type picker
                ConcentrateTypePicker(
                    visible = state.consumptionMode == ConsumptionMode.CONCENTRATE,
                    selectedType = state.selectedConcentrateType,
                    crystalColor = crystalColor,
                    onTypeSelected = viewModel::onConcentrateTypeSelected,
                    modifier = Modifier.padding(horizontal = 20.dp, vertical = 8.dp)
                )

                Spacer(Modifier.height(8.dp))

                // Floating visualization + orbiting flavor tags
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(340.dp),
                    contentAlignment = Alignment.Center
                ) {
                    FlavorOrbit(
                        flavors = state.activeFlavors.take(6),
                        modifier = Modifier.fillMaxSize()
                    )
                    FloatingStrainViz(
                        strain = strain,
                        glowColor = glowColor,
                        consumptionMode = state.consumptionMode,
                        modifier = Modifier.size(160.dp)
                    )
                }

                Spacer(Modifier.height(8.dp))

                // Temperature slider
                Column(modifier = Modifier.padding(horizontal = 20.dp)) {
                    Text(
                        text = "TEMPERATURE",
                        color = TextSecondary,
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Medium,
                        letterSpacing = 1.5.sp
                    )
                    Spacer(Modifier.height(8.dp))
                    GlowingSlider(
                        tempF = state.currentTempF,
                        onTempChange = viewModel::onTempChange,
                        glowColor = glowColor,
                        minTemp = state.sliderMinTemp,
                        maxTemp = state.sliderMaxTemp,
                        rangeLabel = state.activeRangeLabel,
                        consumptionMode = state.consumptionMode
                    )
                }

                Spacer(Modifier.height(16.dp))

                // Description card
                TempDescriptionCard(
                    range = activeRange,
                    glowColor = glowColor,
                    modifier = Modifier.padding(horizontal = 20.dp)
                )

                Spacer(Modifier.height(24.dp))

                // Log button
                GlowingButton(
                    text = "+ Log Experience",
                    onClick = viewModel::showLogSheet,
                    color = glowColor,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(horizontal = 20.dp)
                )

                Spacer(Modifier.height(32.dp))
            }
        }
    }

    if (state.showLogSheet) {
        ModalBottomSheet(
            onDismissRequest = viewModel::hideLogSheet,
            sheetState = sheetState,
            containerColor = com.straintempexplorer.core.theme.SurfaceCard
        ) {
            AddLogSheet(
                strainName = state.strain?.name ?: "",
                currentTemp = state.currentTempF,
                consumptionMode = state.consumptionMode,
                concentrateType = state.selectedConcentrateType,
                suggestedFlavors = state.activeFlavors.map { it.name },
                glowColor = glowColor,
                onSave = { flavors, notes, rating -> viewModel.saveLog(flavors, notes, rating) },
                onDismiss = viewModel::hideLogSheet
            )
        }
    }
}
