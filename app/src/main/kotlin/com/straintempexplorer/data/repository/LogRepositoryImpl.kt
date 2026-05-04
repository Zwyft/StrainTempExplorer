package com.straintempexplorer.data.repository

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.straintempexplorer.data.local.database.dao.TastingLogDao
import com.straintempexplorer.data.local.database.entity.TastingLogEntity
import com.straintempexplorer.domain.model.ConcentrateType
import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.model.TastingLog
import com.straintempexplorer.domain.repository.LogRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class LogRepositoryImpl @Inject constructor(
    private val tastingLogDao: TastingLogDao,
    private val gson: Gson
) : LogRepository {

    override fun getAllLogs(): Flow<List<TastingLog>> =
        tastingLogDao.getAllLogs().map { it.map(::toDomain) }

    override fun getLogsForStrain(strainId: String): Flow<List<TastingLog>> =
        tastingLogDao.getLogsForStrain(strainId).map { it.map(::toDomain) }

    override suspend fun saveLog(log: TastingLog): Long =
        tastingLogDao.insert(toEntity(log))

    override suspend fun deleteLog(log: TastingLog) =
        tastingLogDao.delete(toEntity(log))

    override suspend fun clearAllLogs() =
        tastingLogDao.deleteAll()

    private fun toEntity(log: TastingLog) = TastingLogEntity(
        id = log.id,
        strainId = log.strainId,
        strainName = log.strainName,
        consumptionMode = log.consumptionMode.name,
        concentrateType = log.concentrateType?.name,
        temperatureF = log.temperatureF,
        selectedFlavorsJson = gson.toJson(log.selectedFlavors),
        notes = log.notes,
        timestampMs = log.timestampMs,
        rating = log.rating
    )

    private fun toDomain(entity: TastingLogEntity): TastingLog {
        val type = object : TypeToken<List<String>>() {}.type
        val flavors: List<String> = runCatching { gson.fromJson(entity.selectedFlavorsJson, type) }.getOrDefault(emptyList())
        return TastingLog(
            id = entity.id,
            strainId = entity.strainId,
            strainName = entity.strainName,
            consumptionMode = ConsumptionMode.valueOf(entity.consumptionMode),
            concentrateType = entity.concentrateType?.let { runCatching { ConcentrateType.valueOf(it) }.getOrNull() },
            temperatureF = entity.temperatureF,
            selectedFlavors = flavors,
            notes = entity.notes,
            timestampMs = entity.timestampMs,
            rating = entity.rating
        )
    }
}
