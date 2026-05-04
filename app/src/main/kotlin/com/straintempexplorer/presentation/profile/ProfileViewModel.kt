package com.straintempexplorer.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.straintempexplorer.data.local.preferences.UserPreferencesStore
import com.straintempexplorer.domain.model.UserPreferences
import com.straintempexplorer.domain.repository.LogRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val prefsStore: UserPreferencesStore,
    private val logRepository: LogRepository
) : ViewModel() {

    val prefs = prefsStore.preferences.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        UserPreferences()
    )

    fun toggleCelsius(useCelsius: Boolean) = viewModelScope.launch {
        prefsStore.update { it.copy(useCelsius = useCelsius) }
    }

    fun toggleHaptic(haptic: Boolean) = viewModelScope.launch {
        prefsStore.update { it.copy(hapticFeedback = haptic) }
    }

    fun setParticleIntensity(intensity: Float) = viewModelScope.launch {
        prefsStore.update { it.copy(particleIntensity = intensity) }
    }

    fun clearAllLogs() = viewModelScope.launch {
        logRepository.clearAllLogs()
    }
}
