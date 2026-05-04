package com.straintempexplorer.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.straintempexplorer.data.local.converter.RoomConverters
import com.straintempexplorer.data.local.database.dao.SavedStrainDao
import com.straintempexplorer.data.local.database.dao.TastingLogDao
import com.straintempexplorer.data.local.database.entity.SavedStrainEntity
import com.straintempexplorer.data.local.database.entity.TastingLogEntity

@Database(
    entities = [TastingLogEntity::class, SavedStrainEntity::class],
    version = 1,
    exportSchema = false
)
@TypeConverters(RoomConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun tastingLogDao(): TastingLogDao
    abstract fun savedStrainDao(): SavedStrainDao
}
