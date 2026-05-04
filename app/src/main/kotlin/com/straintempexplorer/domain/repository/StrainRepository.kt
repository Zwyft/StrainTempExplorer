package com.straintempexplorer.domain.repository

import com.straintempexplorer.domain.model.Strain
import kotlinx.coroutines.flow.Flow

interface StrainRepository {
    fun getAllStrains(): Flow<List<Strain>>
    suspend fun getStrainById(id: String): Strain?
    suspend fun searchStrains(query: String): List<Strain>
    suspend fun saveStrain(strain: Strain)
    fun getSavedStrains(): Flow<List<Strain>>
}
