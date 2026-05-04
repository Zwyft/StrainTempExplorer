package com.straintempexplorer.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "saved_strains")
data class SavedStrainEntity(
    @PrimaryKey val id: String,
    val name: String,
    val type: String,
    val thcPercent: Float,
    val cbdPercent: Float,
    val strainJson: String,
    val savedAtMs: Long
)
