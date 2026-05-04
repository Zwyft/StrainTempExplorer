package com.straintempexplorer.domain.usecase

import com.straintempexplorer.domain.model.TastingLog
import com.straintempexplorer.domain.repository.LogRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTastingLogsUseCase @Inject constructor(
    private val repository: LogRepository
) {
    operator fun invoke(): Flow<List<TastingLog>> = repository.getAllLogs()
    fun forStrain(strainId: String): Flow<List<TastingLog>> = repository.getLogsForStrain(strainId)
}
