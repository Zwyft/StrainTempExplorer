package com.straintempexplorer.domain.repository

import com.straintempexplorer.domain.model.TastingLog
import kotlinx.coroutines.flow.Flow

interface LogRepository {
    fun getAllLogs(): Flow<List<TastingLog>>
    fun getLogsForStrain(strainId: String): Flow<List<TastingLog>>
    suspend fun saveLog(log: TastingLog): Long
    suspend fun deleteLog(log: TastingLog)
    suspend fun clearAllLogs()
}
