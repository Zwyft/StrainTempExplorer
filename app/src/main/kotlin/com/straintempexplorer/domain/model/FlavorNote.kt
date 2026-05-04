package com.straintempexplorer.domain.model

data class FlavorNote(
    val name: String,
    val category: FlavorCategory,
    val intensity: Float,
    val minActiveTemp: Int,
    val maxActiveTemp: Int,
    val colorHex: String
)

enum class FlavorCategory {
    FRUITY, EARTHY, FLORAL, DIESEL, SWEET, HERBAL, SPICY, CHEMICAL
}
