package com.straintempexplorer.domain.usecase

import com.straintempexplorer.domain.model.TastingLog
import com.straintempexplorer.domain.repository.LogRepository
import javax.inject.Inject

class SaveTastingLogUseCase @Inject constructor(
    private val repository: LogRepository
) {
    suspend operator fun invoke(log: TastingLog): Long = repository.saveLog(log)
}
