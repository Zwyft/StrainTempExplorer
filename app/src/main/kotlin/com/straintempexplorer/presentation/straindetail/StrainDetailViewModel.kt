package com.straintempexplorer.presentation.straindetail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.straintempexplorer.core.theme.NeonPurplePrimary
import com.straintempexplorer.core.ui.util.defaultTemp
import com.straintempexplorer.core.ui.util.sliderMaxTemp
import com.straintempexplorer.core.ui.util.sliderMinTemp
import com.straintempexplorer.core.ui.util.tempToGlowColor
import com.straintempexplorer.domain.model.ConcentrateType
import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.model.FlavorNote
import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.domain.model.TastingLog
import com.straintempexplorer.domain.repository.StrainRepository
import com.straintempexplorer.domain.usecase.GetFlavorProfileForTempUseCase
import com.straintempexplorer.domain.usecase.SaveTastingLogUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject
import androidx.compose.ui.graphics.Color

data class StrainDetailUiState(
    val strain: Strain? = null,
    val consumptionMode: ConsumptionMode = ConsumptionMode.FLOWER,
    val selectedConcentrateType: ConcentrateType? = null,
    val currentTempF: Int = 375,
    val sliderMinTemp: Int = 300,
    val sliderMaxTemp: Int = 450,
    val activeFlavors: List<FlavorNote> = emptyList(),
    val glowColor: Color = NeonPurplePrimary,
    val activeRangeLabel: String = "",
    val activeRangeDescription: String = "",
    val isLoading: Boolean = true,
    val showLogSheet: Boolean = false
)

@HiltViewModel
class StrainDetailViewModel @Inject constructor(
    private val strainRepository: StrainRepository,
    private val getFlavorProfile: GetFlavorProfileForTempUseCase,
    private val saveTastingLog: SaveTastingLogUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(StrainDetailUiState())
    val uiState: StateFlow<StrainDetailUiState> = _uiState.asStateFlow()

    fun loadStrain(strainId: String) {
        viewModelScope.launch {
            val strain = strainRepository.getStrainById(strainId)
            if (strain != null) {
                val mode = ConsumptionMode.FLOWER
                val temp = defaultTemp(mode)
                val flavors = getFlavorProfile(strain, temp, mode)
                val glowColor = tempToGlowColor(temp, mode)
                val range = strain.flowerTempRanges.firstOrNull { temp in it.minTemp..it.maxTemp }
                _uiState.update {
                    it.copy(
                        strain = strain,
                        isLoading = false,
                        currentTempF = temp,
                        sliderMinTemp = sliderMinTemp(mode),
                        sliderMaxTemp = sliderMaxTemp(mode),
                        activeFlavors = flavors,
                        glowColor = glowColor,
                        activeRangeLabel = range?.label ?: "",
                        activeRangeDescription = range?.description ?: ""
                    )
                }
            } else {
                _uiState.update { it.copy(isLoading = false) }
            }
        }
    }

    fun onTempChange(tempF: Int) {
        val state = _uiState.value
        val strain = state.strain ?: return
        val flavors = getFlavorProfile(strain, tempF, state.consumptionMode)
        val glowColor = tempToGlowColor(tempF, state.consumptionMode)
        val ranges = if (state.consumptionMode == ConsumptionMode.FLOWER) strain.flowerTempRanges else strain.concentrateTempRanges
        val range = ranges.firstOrNull { tempF in it.minTemp..it.maxTemp }
            ?: ranges.minByOrNull { Math.abs(tempF - (it.minTemp + it.maxTemp) / 2) }
        _uiState.update {
            it.copy(
                currentTempF = tempF,
                activeFlavors = flavors,
                glowColor = glowColor,
                activeRangeLabel = range?.label ?: "",
                activeRangeDescription = range?.description ?: ""
            )
        }
    }

    fun onModeChange(mode: ConsumptionMode) {
        val strain = _uiState.value.strain ?: return
        val temp = defaultTemp(mode)
        val flavors = getFlavorProfile(strain, temp, mode)
        val glowColor = tempToGlowColor(temp, mode)
        val ranges = if (mode == ConsumptionMode.FLOWER) strain.flowerTempRanges else strain.concentrateTempRanges
        val range = ranges.firstOrNull { temp in it.minTemp..it.maxTemp }
        _uiState.update {
            it.copy(
                consumptionMode = mode,
                currentTempF = temp,
                sliderMinTemp = sliderMinTemp(mode),
                sliderMaxTemp = sliderMaxTemp(mode),
                activeFlavors = flavors,
                glowColor = glowColor,
                activeRangeLabel = range?.label ?: "",
                activeRangeDescription = range?.description ?: "",
                selectedConcentrateType = if (mode == ConsumptionMode.CONCENTRATE) it.selectedConcentrateType else null
            )
        }
    }

    fun onConcentrateTypeSelected(type: ConcentrateType) {
        _uiState.update { it.copy(selectedConcentrateType = type) }
    }

    fun showLogSheet() = _uiState.update { it.copy(showLogSheet = true) }
    fun hideLogSheet() = _uiState.update { it.copy(showLogSheet = false) }

    fun saveLog(selectedFlavors: List<String>, notes: String, rating: Int) {
        val state = _uiState.value
        val strain = state.strain ?: return
        viewModelScope.launch {
            saveTastingLog(
                TastingLog(
                    strainId = strain.id,
                    strainName = strain.name,
                    consumptionMode = state.consumptionMode,
                    concentrateType = state.selectedConcentrateType,
                    temperatureF = state.currentTempF,
                    selectedFlavors = selectedFlavors,
                    notes = notes,
                    timestampMs = System.currentTimeMillis(),
                    rating = rating
                )
            )
            hideLogSheet()
        }
    }
}
