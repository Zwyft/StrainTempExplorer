package com.straintempexplorer.data.repository

import com.google.gson.Gson
import com.straintempexplorer.data.local.database.dao.SavedStrainDao
import com.straintempexplorer.data.local.database.entity.SavedStrainEntity
import com.straintempexplorer.data.sample.SAMPLE_STRAINS
import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.domain.repository.StrainRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton


@Singleton
class StrainRepositoryImpl @Inject constructor(
    private val savedStrainDao: SavedStrainDao,
    private val gson: Gson
) : StrainRepository {

    override fun getAllStrains(): Flow<List<Strain>> =
        savedStrainDao.getAllSaved().map { entities ->
            val saved = entities.mapNotNull { runCatching { gson.fromJson(it.strainJson, Strain::class.java) }.getOrNull() }
            val sampleIds = SAMPLE_STRAINS.map { it.id }.toSet()
            SAMPLE_STRAINS + saved.filter { it.id !in sampleIds }
        }

    override suspend fun getStrainById(id: String): Strain? {
        val fromSamples = SAMPLE_STRAINS.firstOrNull { it.id == id }
        if (fromSamples != null) return fromSamples
        val entity = savedStrainDao.getById(id) ?: return null
        return runCatching { gson.fromJson(entity.strainJson, Strain::class.java) }.getOrNull()
    }

    override suspend fun searchStrains(query: String): List<Strain> =
        SAMPLE_STRAINS.filter {
            it.name.lowercase().contains(query) || it.id.contains(query)
        }

    override suspend fun saveStrain(strain: Strain) {
        savedStrainDao.insert(
            SavedStrainEntity(
                id = strain.id,
                name = strain.name,
                type = strain.type.name,
                thcPercent = strain.thcPercent,
                cbdPercent = strain.cbdPercent,
                strainJson = gson.toJson(strain),
                savedAtMs = System.currentTimeMillis()
            )
        )
    }

    override fun getSavedStrains(): Flow<List<Strain>> =
        savedStrainDao.getAllSaved().map { entities ->
            entities.mapNotNull { runCatching { gson.fromJson(it.strainJson, Strain::class.java) }.getOrNull() }
        }
}
