package com.straintempexplorer.domain.usecase

import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.domain.repository.StrainRepository
import javax.inject.Inject

class SearchStrainsUseCase @Inject constructor(
    private val repository: StrainRepository
) {
    suspend operator fun invoke(query: String): List<Strain> =
        repository.searchStrains(query.trim().lowercase())
}
