package com.straintempexplorer.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.straintempexplorer.data.sample.SAMPLE_STRAINS
import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.domain.repository.StrainRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class HomeUiState(
    val recentStrains: List<Strain> = emptyList(),
    val featuredStrains: List<Strain> = emptyList(),
    val isLoading: Boolean = true
)

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val strainRepository: StrainRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState())
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            strainRepository.getAllStrains().collect { strains ->
                _uiState.update {
                    it.copy(
                        featuredStrains = strains.ifEmpty { SAMPLE_STRAINS },
                        recentStrains = strains.take(5).ifEmpty { SAMPLE_STRAINS.take(3) },
                        isLoading = false
                    )
                }
            }
        }
    }
}
