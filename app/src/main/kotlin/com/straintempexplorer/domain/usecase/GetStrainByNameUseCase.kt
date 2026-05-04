package com.straintempexplorer.domain.usecase

import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.domain.repository.StrainRepository
import javax.inject.Inject

class GetStrainByNameUseCase @Inject constructor(
    private val repository: StrainRepository
) {
    suspend operator fun invoke(query: String): Strain? {
        val normalized = query.trim().lowercase()
        val results = repository.searchStrains(normalized)
        return results.firstOrNull { it.name.lowercase() == normalized }
            ?: results.firstOrNull { it.name.lowercase().contains(normalized) }
            ?: results.firstOrNull()
    }
}
