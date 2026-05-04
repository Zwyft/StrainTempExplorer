package com.straintempexplorer.domain.model

data class TemperatureRange(
    val minTemp: Int,
    val maxTemp: Int,
    val label: String,
    val flavorProfile: List<FlavorNote>,
    val description: String,
    val glowColorHex: String,
    val mode: ConsumptionMode
)
