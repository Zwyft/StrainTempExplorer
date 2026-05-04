package com.straintempexplorer.data.local.database.dao

import androidx.room.*
import com.straintempexplorer.data.local.database.entity.SavedStrainEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SavedStrainDao {

    @Query("SELECT * FROM saved_strains ORDER BY savedAtMs DESC")
    fun getAllSaved(): Flow<List<SavedStrainEntity>>

    @Query("SELECT * FROM saved_strains WHERE id = :id")
    suspend fun getById(id: String): SavedStrainEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(strain: SavedStrainEntity)

    @Delete
    suspend fun delete(strain: SavedStrainEntity)
}
