package com.straintempexplorer.presentation.scan.components

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.straintempexplorer.core.theme.GlassBorder
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.TextPrimary
import com.straintempexplorer.core.theme.TextSecondary
import com.straintempexplorer.core.ui.components.GlowingButton
import com.straintempexplorer.presentation.scan.ScanViewModel

@Composable
fun ManualInputSheet(
    viewModel: ScanViewModel,
    modifier: Modifier = Modifier
) {
    val query by viewModel.manualQuery.collectAsStateWithLifecycle()

    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 20.dp, vertical = 8.dp)
            .navigationBarsPadding()
            .imePadding()
    ) {
        Text("Enter Strain Name", color = NeonGreenPrimary, fontSize = 18.sp)
        Spacer(Modifier.height(12.dp))

        OutlinedTextField(
            value = query,
            onValueChange = viewModel::onManualQueryChange,
            modifier = Modifier.fillMaxWidth(),
            placeholder = { Text("e.g. OG Kush, Blue Dream…", color = TextSecondary) },
            singleLine = true,
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = NeonGreenPrimary,
                unfocusedBorderColor = GlassBorder,
                focusedTextColor = TextPrimary,
                unfocusedTextColor = TextPrimary,
                cursorColor = NeonGreenPrimary
            )
        )

        Spacer(Modifier.height(16.dp))

        GlowingButton(
            text = "Search",
            onClick = viewModel::onManualSearch,
            enabled = query.isNotBlank(),
            color = NeonGreenPrimary,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))
    }
}
