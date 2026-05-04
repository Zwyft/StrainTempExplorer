package com.straintempexplorer.data.local.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import com.straintempexplorer.domain.model.UserPreferences
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class UserPreferencesStore @Inject constructor(
    private val dataStore: DataStore<Preferences>
) {
    private object Keys {
        val USE_CELSIUS = booleanPreferencesKey("use_celsius")
        val DEFAULT_TEMP = intPreferencesKey("default_temp")
        val HAPTIC_FEEDBACK = booleanPreferencesKey("haptic_feedback")
        val PARTICLE_INTENSITY = floatPreferencesKey("particle_intensity")
    }

    val preferences: Flow<UserPreferences> = dataStore.data.map { prefs ->
        UserPreferences(
            useCelsius = prefs[Keys.USE_CELSIUS] ?: false,
            defaultTemp = prefs[Keys.DEFAULT_TEMP] ?: 375,
            hapticFeedback = prefs[Keys.HAPTIC_FEEDBACK] ?: true,
            particleIntensity = prefs[Keys.PARTICLE_INTENSITY] ?: 1.0f
        )
    }

    suspend fun update(block: suspend (UserPreferences) -> UserPreferences) {
        dataStore.edit { prefs ->
            val current = UserPreferences(
                useCelsius = prefs[Keys.USE_CELSIUS] ?: false,
                defaultTemp = prefs[Keys.DEFAULT_TEMP] ?: 375,
                hapticFeedback = prefs[Keys.HAPTIC_FEEDBACK] ?: true,
                particleIntensity = prefs[Keys.PARTICLE_INTENSITY] ?: 1.0f
            )
            val updated = block(current)
            prefs[Keys.USE_CELSIUS] = updated.useCelsius
            prefs[Keys.DEFAULT_TEMP] = updated.defaultTemp
            prefs[Keys.HAPTIC_FEEDBACK] = updated.hapticFeedback
            prefs[Keys.PARTICLE_INTENSITY] = updated.particleIntensity
        }
    }
}
