package com.straintempexplorer.domain.usecase

import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.domain.repository.StrainRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetSavedStrainsUseCase @Inject constructor(
    private val repository: StrainRepository
) {
    operator fun invoke(): Flow<List<Strain>> = repository.getSavedStrains()
}
