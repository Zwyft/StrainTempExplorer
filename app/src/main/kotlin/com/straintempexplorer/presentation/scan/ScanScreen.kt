package com.straintempexplorer.presentation.scan

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Keyboard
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
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import com.google.accompanist.permissions.ExperimentalPermissionsApi
import com.google.accompanist.permissions.isGranted
import com.google.accompanist.permissions.rememberPermissionState
import com.straintempexplorer.core.theme.DeepSpaceBlack
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.SurfaceCard
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlowingButton
import com.straintempexplorer.core.ui.components.LoadingPulse
import com.straintempexplorer.presentation.scan.components.CameraPreviewView
import com.straintempexplorer.presentation.scan.components.ManualInputSheet
import com.straintempexplorer.presentation.scan.components.ScanOverlay

@OptIn(ExperimentalPermissionsApi::class, ExperimentalMaterial3Api::class)
@Composable
fun ScanScreen(
    onStrainFound: (String) -> Unit,
    onBack: () -> Unit,
    viewModel: ScanViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val cameraPermission = rememberPermissionState(android.Manifest.permission.CAMERA)
    var showManualSheet by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)

    LaunchedEffect(uiState) {
        if (uiState is ScanUiState.Found) {
            onStrainFound((uiState as ScanUiState.Found).strainId)
        }
    }

    LaunchedEffect(Unit) {
        if (!cameraPermission.status.isGranted) cameraPermission.launchPermissionRequest()
    }

    Box(modifier = Modifier.fillMaxSize().background(DeepSpaceBlack)) {
        if (cameraPermission.status.isGranted) {
            CameraPreviewView(
                onBarcodeDetected = viewModel::onBarcodeDetected,
                modifier = Modifier.fillMaxSize()
            )
            ScanOverlay(modifier = Modifier.fillMaxSize())
        } else {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text("Camera permission required", color = TextSecondary, fontSize = 16.sp)
                    Spacer(Modifier.height(12.dp))
                    GlowingButton("Grant Permission", onClick = { cameraPermission.launchPermissionRequest() })
                }
            }
        }

        // Top bar overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
        ) {
            IconButton(onClick = onBack, modifier = Modifier.align(Alignment.TopStart)) {
                Icon(Icons.Filled.ArrowBack, contentDescription = "Back", tint = Color.White)
            }
        }

        // Bottom overlay
        Column(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .navigationBarsPadding()
                .padding(bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            when (uiState) {
                is ScanUiState.Scanning -> {
                    LoadingPulse(color = NeonGreenPrimary)
                    Spacer(Modifier.height(8.dp))
                    Text("Searching…", color = NeonGreenPrimary, fontSize = 14.sp)
                }
                is ScanUiState.NotFound -> {
                    Text("Strain not found. Try typing it.", color = TextSecondary, fontSize = 14.sp)
                    Spacer(Modifier.height(8.dp))
                    GlowingButton("Try Again", onClick = viewModel::reset)
                }
                else -> {
                    Text("Point at barcode or QR code", color = TextSecondary, fontSize = 13.sp)
                }
            }

            Spacer(Modifier.height(16.dp))
            GlowingButton(
                text = "Type Manually",
                onClick = { showManualSheet = true },
                color = NeonGreenPrimary
            )
        }
    }

    if (showManualSheet) {
        ModalBottomSheet(
            onDismissRequest = { showManualSheet = false },
            sheetState = sheetState,
            containerColor = SurfaceCard
        ) {
            ManualInputSheet(viewModel = viewModel)
        }
    }
}
