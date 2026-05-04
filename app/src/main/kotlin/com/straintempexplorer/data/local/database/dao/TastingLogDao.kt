package com.straintempexplorer.data.local.database.dao

import androidx.room.*
import com.straintempexplorer.data.local.database.entity.TastingLogEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TastingLogDao {

    @Query("SELECT * FROM tasting_logs ORDER BY timestampMs DESC")
    fun getAllLogs(): Flow<List<TastingLogEntity>>

    @Query("SELECT * FROM tasting_logs WHERE strainId = :strainId ORDER BY timestampMs DESC")
    fun getLogsForStrain(strainId: String): Flow<List<TastingLogEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(log: TastingLogEntity): Long

    @Delete
    suspend fun delete(log: TastingLogEntity)

    @Query("DELETE FROM tasting_logs")
    suspend fun deleteAll()
}
