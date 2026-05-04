package com.straintempexplorer.domain.model

data class TastingLog(
    val id: Long = 0,
    val strainId: String,
    val strainName: String,
    val consumptionMode: ConsumptionMode,
    val concentrateType: ConcentrateType? = null,
    val temperatureF: Int,
    val selectedFlavors: List<String>,
    val notes: String,
    val timestampMs: Long,
    val rating: Int
)
