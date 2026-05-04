package com.straintempexplorer.data.local.database.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "tasting_logs")
data class TastingLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val strainId: String,
    val strainName: String,
    val consumptionMode: String,
    val concentrateType: String?,
    val temperatureF: Int,
    val selectedFlavorsJson: String,
    val notes: String,
    val timestampMs: Long,
    val rating: Int
)
