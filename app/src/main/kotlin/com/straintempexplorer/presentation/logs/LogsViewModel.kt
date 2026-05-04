package com.straintempexplorer.presentation.logs

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.straintempexplorer.domain.model.TastingLog
import com.straintempexplorer.domain.usecase.GetTastingLogsUseCase
import com.straintempexplorer.domain.repository.LogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

data class LogsUiState(
    val logs: List<TastingLog> = emptyList(),
    val isLoading: Boolean = true,
    val showAddSheet: Boolean = false
)

@HiltViewModel
class LogsViewModel @Inject constructor(
    private val getTastingLogs: GetTastingLogsUseCase,
    private val logRepository: LogRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(LogsUiState())
    val uiState: StateFlow<LogsUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            getTastingLogs().collect { logs ->
                _uiState.update { it.copy(logs = logs, isLoading = false) }
            }
        }
    }

    fun showAddSheet() = _uiState.update { it.copy(showAddSheet = true) }
    fun hideAddSheet() = _uiState.update { it.copy(showAddSheet = false) }

    fun deleteLog(log: TastingLog) = viewModelScope.launch {
        logRepository.deleteLog(log)
    }
}
