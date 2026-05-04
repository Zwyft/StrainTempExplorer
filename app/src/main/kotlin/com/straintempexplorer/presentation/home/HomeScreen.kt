package com.straintempexplorer.presentation.home

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.straintempexplorer.core.theme.DeepSpaceBlack
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.SurfaceCard
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlassCard
import com.straintempexplorer.core.ui.components.LoadingPulse
import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.presentation.home.components.RecentStrainCard
import com.straintempexplorer.presentation.straindetail.components.FloatingStrainViz

@Composable
fun HomeScreen(
    onStrainClick: (String) -> Unit,
    onScanClick: () -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsState()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(DeepSpaceBlack)
            .statusBarsPadding()
            .verticalScroll(rememberScrollState())
    ) {
        // Header
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(Modifier.weight(1f)) {
                Text(
                    text = "StrainTemp",
                    color = NeonGreenPrimary,
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Explorer",
                    color = TextSecondary,
                    fontSize = 14.sp
                )
            }

            // Scan CTA
            Box(
                modifier = Modifier
                    .clip(RoundedCornerShape(50))
                    .background(NeonGreenPrimary.copy(alpha = 0.15f))
                    .clickable { onScanClick() }
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                contentAlignment = Alignment.Center
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(Icons.Filled.QrCodeScanner, contentDescription = null, tint = NeonGreenPrimary, modifier = Modifier.size(18.dp))
                    Spacer(Modifier.width(6.dp))
                    Text("Scan", color = NeonGreenPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold)
                }
            }
        }

        if (state.isLoading) {
            LoadingPulse(
                color = NeonGreenPrimary,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 60.dp)
            )
        } else {
            // Recent strains
            Text(
                text = "STRAINS",
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(start = 20.dp, bottom = 10.dp)
            )

            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                contentPadding = PaddingValues(horizontal = 20.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(state.recentStrains) { strain ->
                    RecentStrainCard(
                        strain = strain,
                        onClick = { onStrainClick(strain.id) }
                    )
                }
            }

            Spacer(Modifier.height(28.dp))

            // Featured grid
            Text(
                text = "ALL STRAINS",
                color = TextSecondary,
                fontSize = 11.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp,
                modifier = Modifier.padding(start = 20.dp, bottom = 10.dp)
            )

            Column(
                verticalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.padding(horizontal = 16.dp)
            ) {
                state.featuredStrains.chunked(2).forEach { row ->
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        row.forEach { strain ->
                            val glowColor = try {
                                Color(android.graphics.Color.parseColor(strain.glowColorHex))
                            } catch (e: Exception) { NeonGreenPrimary }

                            GlassCard(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(16.dp))
                                    .clickable { onStrainClick(strain.id) },
                                glowColor = glowColor,
                                glowIntensity = 0.2f
                            ) {
                                Row(
                                    modifier = Modifier.padding(12.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    FloatingStrainViz(
                                        strain = strain,
                                        glowColor = glowColor,
                                        consumptionMode = ConsumptionMode.FLOWER,
                                        modifier = Modifier.size(52.dp)
                                    )
                                    Spacer(Modifier.width(8.dp))
                                    Column {
                                        Text(strain.name, color = TextPrimary, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, maxLines = 1)
                                        Text(strain.type.displayName(), color = glowColor, fontSize = 11.sp)
                                        Text("THC ${strain.thcPercent}%", color = TextSecondary, fontSize = 10.sp)
                                    }
                                }
                            }
                        }
                        if (row.size == 1) Spacer(Modifier.weight(1f))
                    }
                }
            }

            Spacer(Modifier.height(100.dp).navigationBarsPadding())
        }
    }
}
