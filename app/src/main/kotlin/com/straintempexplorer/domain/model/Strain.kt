package com.straintempexplorer.domain.model

data class Strain(
    val id: String,
    val name: String,
    val type: StrainType,
    val thcPercent: Float,
    val cbdPercent: Float,
    val flowerTempRanges: List<TemperatureRange>,
    val concentrateTempRanges: List<TemperatureRange>,
    val description: String,
    val leafColorHex: String,
    val crystalColorHex: String,
    val glowColorHex: String
)

enum class StrainType {
    INDICA, SATIVA, HYBRID;

    fun displayName(): String = name.lowercase().replaceFirstChar { it.uppercase() }

    fun badgeColorHex(): String = when (this) {
        INDICA -> "#9D4EDD"
        SATIVA -> "#39FF14"
        HYBRID -> "#FF6B35"
    }
}
