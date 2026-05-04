package com.straintempexplorer.presentation.scan

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.straintempexplorer.domain.usecase.GetStrainByNameUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

sealed class ScanUiState {
    object Idle : ScanUiState()
    object Scanning : ScanUiState()
    data class Found(val strainId: String) : ScanUiState()
    data class NotFound(val rawValue: String) : ScanUiState()
    data class Error(val message: String) : ScanUiState()
}

@HiltViewModel
class ScanViewModel @Inject constructor(
    private val getStrainByName: GetStrainByNameUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<ScanUiState>(ScanUiState.Idle)
    val uiState: StateFlow<ScanUiState> = _uiState.asStateFlow()

    var manualQuery = MutableStateFlow("")
        private set

    fun onBarcodeDetected(rawValue: String) {
        if (_uiState.value is ScanUiState.Found) return
        viewModelScope.launch {
            _uiState.update { ScanUiState.Scanning }
            val strain = getStrainByName(rawValue)
            _uiState.update {
                if (strain != null) ScanUiState.Found(strain.id)
                else ScanUiState.NotFound(rawValue)
            }
        }
    }

    fun onManualQueryChange(q: String) { manualQuery.value = q }

    fun onManualSearch() {
        val q = manualQuery.value.trim()
        if (q.isBlank()) return
        viewModelScope.launch {
            _uiState.update { ScanUiState.Scanning }
            val strain = getStrainByName(q)
            _uiState.update {
                if (strain != null) ScanUiState.Found(strain.id)
                else ScanUiState.NotFound(q)
            }
        }
    }

    fun reset() { _uiState.update { ScanUiState.Idle } }
}
