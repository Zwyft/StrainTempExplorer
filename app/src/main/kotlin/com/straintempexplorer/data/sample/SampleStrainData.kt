package com.straintempexplorer.data.sample

import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.model.FlavorCategory
import com.straintempexplorer.domain.model.FlavorNote
import com.straintempexplorer.domain.model.Strain
import com.straintempexplorer.domain.model.StrainType
import com.straintempexplorer.domain.model.TemperatureRange

val SAMPLE_STRAINS: List<Strain> = listOf(

    // ──────────────── OG KUSH ────────────────
    Strain(
        id = "og-kush",
        name = "OG Kush",
        type = StrainType.HYBRID,
        thcPercent = 23.5f,
        cbdPercent = 0.3f,
        leafColorHex = "#2ECC71",
        crystalColorHex = "#F5A623",
        glowColorHex = "#39FF14",
        description = "The legendary West Coast hybrid. Earthy pine meets fuel with citrus undertones.",
        flowerTempRanges = listOf(
            TemperatureRange(
                minTemp = 300, maxTemp = 340,
                label = "Low & Smooth",
                glowColorHex = "#00E5FF",
                mode = ConsumptionMode.FLOWER,
                description = "Delicate citrus and pine emerge. Light, smooth draw.",
                flavorProfile = listOf(
                    FlavorNote("Citrus", FlavorCategory.FRUITY, 0.85f, 290, 370, "#FFD700"),
                    FlavorNote("Pine", FlavorCategory.HERBAL, 0.70f, 295, 420, "#39FF14"),
                    FlavorNote("Lemon", FlavorCategory.FRUITY, 0.60f, 295, 350, "#FFFF00")
                )
            ),
            TemperatureRange(
                minTemp = 341, maxTemp = 392,
                label = "Peak Flavor",
                glowColorHex = "#9D4EDD",
                mode = ConsumptionMode.FLOWER,
                description = "Full OG expression. Earthy depth meets fuel with citrus clarity.",
                flavorProfile = listOf(
                    FlavorNote("Earthy", FlavorCategory.EARTHY, 0.90f, 330, 450, "#8B6914"),
                    FlavorNote("Diesel", FlavorCategory.DIESEL, 0.75f, 345, 450, "#FF6B35"),
                    FlavorNote("Citrus", FlavorCategory.FRUITY, 0.50f, 290, 370, "#FFD700"),
                    FlavorNote("Pine", FlavorCategory.HERBAL, 0.80f, 295, 420, "#39FF14")
                )
            ),
            TemperatureRange(
                minTemp = 393, maxTemp = 450,
                label = "Intense & Dense",
                glowColorHex = "#FF6B35",
                mode = ConsumptionMode.FLOWER,
                description = "Heavy vapor, dominant diesel and earth. Maximum effect.",
                flavorProfile = listOf(
                    FlavorNote("Diesel", FlavorCategory.DIESEL, 1.0f, 345, 460, "#FF6B35"),
                    FlavorNote("Earthy", FlavorCategory.EARTHY, 1.0f, 330, 460, "#8B6914"),
                    FlavorNote("Spice", FlavorCategory.SPICY, 0.60f, 385, 460, "#FF4500")
                )
            )
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(
                minTemp = 315, maxTemp = 399,
                label = "Cold Start",
                glowColorHex = "#00E5FF",
                mode = ConsumptionMode.CONCENTRATE,
                description = "Maximum terpene preservation. Light milky vapor. Every note crystal clear.",
                flavorProfile = listOf(
                    FlavorNote("Pine Resin", FlavorCategory.HERBAL, 0.95f, 310, 420, "#39FF14"),
                    FlavorNote("Lemon Zest", FlavorCategory.FRUITY, 0.85f, 310, 380, "#FFFF00"),
                    FlavorNote("Fresh Herb", FlavorCategory.HERBAL, 0.70f, 310, 400, "#7CFF6B")
                )
            ),
            TemperatureRange(
                minTemp = 400, maxTemp = 499,
                label = "Low Temp Dab",
                glowColorHex = "#9D4EDD",
                mode = ConsumptionMode.CONCENTRATE,
                description = "Full terpene profile blooms. Light-medium cloud. Smooth and flavorful.",
                flavorProfile = listOf(
                    FlavorNote("Pine Resin", FlavorCategory.HERBAL, 0.90f, 310, 420, "#39FF14"),
                    FlavorNote("Citrus", FlavorCategory.FRUITY, 0.80f, 390, 480, "#FFD700"),
                    FlavorNote("Fuel", FlavorCategory.DIESEL, 0.65f, 395, 520, "#FF6B35"),
                    FlavorNote("Earthy", FlavorCategory.EARTHY, 0.60f, 400, 600, "#8B6914")
                )
            ),
            TemperatureRange(
                minTemp = 500, maxTemp = 599,
                label = "Terp Sweet Spot",
                glowColorHex = "#FF6B35",
                mode = ConsumptionMode.CONCENTRATE,
                description = "Balanced flavor and cloud production. OG\'s signature diesel and earth.",
                flavorProfile = listOf(
                    FlavorNote("Diesel", FlavorCategory.DIESEL, 0.95f, 395, 650, "#FF6B35"),
                    FlavorNote("Earthy", FlavorCategory.EARTHY, 0.90f, 400, 650, "#8B6914"),
                    FlavorNote("Spice", FlavorCategory.SPICY, 0.70f, 490, 650, "#FF4500")
                )
            ),
            TemperatureRange(
                minTemp = 600, maxTemp = 700,
                label = "High Temp Rip",
                glowColorHex = "#CC0000",
                mode = ConsumptionMode.CONCENTRATE,
                description = "Dense vapor, intense effect. Charred earth and heavy fuel dominate.",
                flavorProfile = listOf(
                    FlavorNote("Heavy Diesel", FlavorCategory.DIESEL, 1.0f, 590, 710, "#CC2200"),
                    FlavorNote("Charred Earth", FlavorCategory.EARTHY, 1.0f, 590, 710, "#5C3317"),
                    FlavorNote("Pepper", FlavorCategory.SPICY, 0.70f, 595, 710, "#FF4500")
                )
            )
        )
    ),

    // ──────────────── BLUE DREAM ────────────────
    Strain(
        id = "blue-dream",
        name = "Blue Dream",
        type = StrainType.SATIVA,
        thcPercent = 21.0f,
        cbdPercent = 0.1f,
        leafColorHex = "#4FC3F7",
        crystalColorHex = "#FFD700",
        glowColorHex = "#00B4FF",
        description = "California dreaming in berry and sweet earth. The perfect daytime sativa.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Blueberry", FlavorCategory.FRUITY, 0.90f, 290, 360, "#6A5ACD"),
                FlavorNote("Sweet Berry", FlavorCategory.SWEET, 0.75f, 295, 370, "#FF69B4"),
                FlavorNote("Vanilla", FlavorCategory.SWEET, 0.50f, 295, 355, "#FFFACD")
            ), "Fresh blueberry bursts forward. Sweet and light.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Blueberry", FlavorCategory.FRUITY, 0.85f, 290, 360, "#6A5ACD"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.80f, 335, 430, "#39FF14"),
                FlavorNote("Sweet", FlavorCategory.SWEET, 0.70f, 295, 400, "#FF69B4"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.50f, 340, 450, "#8B6914")
            ), "Berry and herb balance perfectly. Classic Blue Dream profile.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.90f, 340, 460, "#8B6914"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.75f, 335, 460, "#39FF14"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.55f, 385, 460, "#FF4500")
            ), "Earthy and herbal with lingering berry. Dense and potent.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Fresh Blueberry", FlavorCategory.FRUITY, 0.95f, 310, 400, "#6A5ACD"),
                FlavorNote("Candy Sweet", FlavorCategory.SWEET, 0.80f, 310, 390, "#FF69B4"),
                FlavorNote("Floral", FlavorCategory.FLORAL, 0.65f, 310, 395, "#DDA0DD")
            ), "Berry terpenes shine bright. Tastes like fresh blueberry candy.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Blueberry", FlavorCategory.FRUITY, 0.90f, 310, 400, "#6A5ACD"),
                FlavorNote("Lavender", FlavorCategory.FLORAL, 0.75f, 395, 510, "#DDA0DD"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.65f, 400, 520, "#39FF14")
            ), "Fruit and floral notes blend beautifully.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.85f, 400, 620, "#39FF14"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.80f, 490, 630, "#8B6914"),
                FlavorNote("Berry Residue", FlavorCategory.FRUITY, 0.50f, 310, 400, "#6A5ACD")
            ), "Balanced vapor. Herbal backbone with sweet undertones.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 1.0f, 490, 710, "#8B6914"),
                FlavorNote("Hash", FlavorCategory.HERBAL, 0.80f, 590, 710, "#A0522D"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.65f, 595, 710, "#FF4500")
            ), "Dense clouds, hash-like depth. Earthy and intense.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── GIRL SCOUT COOKIES ────────────────
    Strain(
        id = "girl-scout-cookies",
        name = "Girl Scout Cookies",
        type = StrainType.HYBRID,
        thcPercent = 28.0f,
        cbdPercent = 0.2f,
        leafColorHex = "#C9A84C",
        crystalColorHex = "#F5C842",
        glowColorHex = "#FFD700",
        description = "Powerfully sweet and earthy with minty, cookie-like complexity.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Mint", FlavorCategory.HERBAL, 0.85f, 290, 360, "#7FFFD4"),
                FlavorNote("Sweet Cookie", FlavorCategory.SWEET, 0.80f, 295, 365, "#DEB887"),
                FlavorNote("Vanilla", FlavorCategory.SWEET, 0.65f, 290, 355, "#FFFACD")
            ), "Minty sweetness and vanilla up front. Crisp and delightful.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Sweet Cookie", FlavorCategory.SWEET, 0.90f, 295, 420, "#DEB887"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.80f, 335, 450, "#8B6914"),
                FlavorNote("Mint", FlavorCategory.HERBAL, 0.65f, 290, 400, "#7FFFD4"),
                FlavorNote("Cherry", FlavorCategory.FRUITY, 0.55f, 340, 410, "#DC143C")
            ), "Full GSC cookie dough and earthy sweetness. Complex and satisfying.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.95f, 335, 460, "#8B6914"),
                FlavorNote("Dough", FlavorCategory.SWEET, 0.75f, 385, 460, "#DEB887"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.60f, 385, 460, "#FF4500")
            ), "Rich dough and earth with spice on the exhale.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Vanilla Cream", FlavorCategory.SWEET, 0.95f, 310, 395, "#FFFACD"),
                FlavorNote("Mint", FlavorCategory.HERBAL, 0.85f, 310, 390, "#7FFFD4"),
                FlavorNote("Butter Cookie", FlavorCategory.SWEET, 0.80f, 310, 400, "#DEB887")
            ), "Cold vapor delivers rich pastry notes. Indulgent and smooth.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Butter Cookie", FlavorCategory.SWEET, 0.90f, 310, 480, "#DEB887"),
                FlavorNote("Nutty", FlavorCategory.EARTHY, 0.75f, 395, 510, "#8B6914"),
                FlavorNote("Cherry Hint", FlavorCategory.FRUITY, 0.60f, 390, 490, "#DC143C")
            ), "Nutty dough and cherry emerge. The full GSC extract experience.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Nutty Earthy", FlavorCategory.EARTHY, 0.90f, 395, 630, "#8B6914"),
                FlavorNote("Sweet Caramel", FlavorCategory.SWEET, 0.80f, 480, 620, "#C19A6B"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.65f, 490, 620, "#FF4500")
            ), "Caramel and nutty depth with spice. Dense and sweet clouds.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Toasted Earth", FlavorCategory.EARTHY, 1.0f, 590, 710, "#5C3317"),
                FlavorNote("Dark Caramel", FlavorCategory.SWEET, 0.75f, 590, 710, "#C19A6B"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.70f, 595, 710, "#FF4500")
            ), "Intense dark sweetness and toasted earth. Potent and complex.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── SOUR DIESEL ────────────────
    Strain(
        id = "sour-diesel",
        name = "Sour Diesel",
        type = StrainType.SATIVA,
        thcPercent = 22.0f,
        cbdPercent = 0.2f,
        leafColorHex = "#F9E04B",
        crystalColorHex = "#FFB800",
        glowColorHex = "#FFEA00",
        description = "Pungent fuel and citrus with an energizing, cerebral kick.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Citrus", FlavorCategory.FRUITY, 0.80f, 290, 360, "#FFD700"),
                FlavorNote("Lemon", FlavorCategory.FRUITY, 0.75f, 290, 355, "#FFF44F"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.55f, 295, 370, "#39FF14")
            ), "Bright citrus and lemon lead. Energizing and light.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Diesel", FlavorCategory.DIESEL, 0.90f, 340, 450, "#FF6B35"),
                FlavorNote("Citrus", FlavorCategory.FRUITY, 0.75f, 290, 400, "#FFD700"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.65f, 340, 450, "#8B6914")
            ), "Classic Sour D profile. Sharp fuel with citrus backbone.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Heavy Diesel", FlavorCategory.DIESEL, 1.0f, 340, 460, "#FF6B35"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.85f, 340, 460, "#8B6914"),
                FlavorNote("Acrid", FlavorCategory.CHEMICAL, 0.50f, 390, 460, "#808080")
            ), "Full fuel and earth. Intense and pungent.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Sharp Citrus", FlavorCategory.FRUITY, 0.95f, 310, 395, "#FFD700"),
                FlavorNote("Fuel Terpene", FlavorCategory.DIESEL, 0.70f, 310, 390, "#FF6B35"),
                FlavorNote("Lime", FlavorCategory.FRUITY, 0.65f, 310, 385, "#ADFF2F")
            ), "Citrus terpenes explode cold. Sharp, bright, and energizing.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Diesel", FlavorCategory.DIESEL, 0.90f, 390, 520, "#FF6B35"),
                FlavorNote("Citrus", FlavorCategory.FRUITY, 0.80f, 310, 400, "#FFD700"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.60f, 395, 510, "#39FF14")
            ), "Full Sour D expression. Fuel meets citrus in perfect balance.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Heavy Diesel", FlavorCategory.DIESEL, 0.95f, 390, 640, "#FF6B35"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.85f, 490, 640, "#8B6914"),
                FlavorNote("Chemical", FlavorCategory.CHEMICAL, 0.60f, 495, 640, "#808080")
            ), "Dominant fuel and earth. Characteristic Sour D vapor.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Tar", FlavorCategory.CHEMICAL, 0.85f, 590, 710, "#333333"),
                FlavorNote("Diesel", FlavorCategory.DIESEL, 1.0f, 390, 710, "#CC2200"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.80f, 490, 710, "#5C3317")
            ), "Maximum intensity. Harsh fuel and earth. Not for the faint.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── WEDDING CAKE ────────────────
    Strain(
        id = "wedding-cake",
        name = "Wedding Cake",
        type = StrainType.INDICA,
        thcPercent = 25.0f,
        cbdPercent = 0.1f,
        leafColorHex = "#E8B4CB",
        crystalColorHex = "#FAEBD7",
        glowColorHex = "#FF9FC3",
        description = "Rich tangy sweetness with earthy pepper notes. Deeply relaxing.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Vanilla", FlavorCategory.SWEET, 0.85f, 290, 355, "#FFFACD"),
                FlavorNote("Sweet Cream", FlavorCategory.SWEET, 0.80f, 290, 360, "#FFF8DC"),
                FlavorNote("Floral", FlavorCategory.FLORAL, 0.60f, 290, 350, "#FFB6C1")
            ), "Creamy vanilla and floral sweetness. Smooth as cake frosting.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Sweet Earthy", FlavorCategory.EARTHY, 0.85f, 335, 430, "#8B6914"),
                FlavorNote("Vanilla", FlavorCategory.SWEET, 0.80f, 290, 400, "#FFFACD"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.65f, 340, 420, "#FF4500"),
                FlavorNote("Tangy", FlavorCategory.FRUITY, 0.55f, 335, 400, "#FF8C00")
            ), "Full Wedding Cake expression. Sweet earth with peppery depth.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.95f, 335, 460, "#8B6914"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.90f, 340, 460, "#FF4500"),
                FlavorNote("Dough", FlavorCategory.SWEET, 0.65f, 385, 460, "#DEB887")
            ), "Earthy pepper dominates with sweet undertones. Deeply sedating.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Vanilla Cream", FlavorCategory.SWEET, 0.95f, 310, 395, "#FFFACD"),
                FlavorNote("Sweet Cake", FlavorCategory.SWEET, 0.90f, 310, 400, "#FFF8DC"),
                FlavorNote("Floral Rose", FlavorCategory.FLORAL, 0.70f, 310, 390, "#FFB6C1")
            ), "Pure dessert terpenes at cold temps. Like vaping a cream cake.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Caramel", FlavorCategory.SWEET, 0.90f, 395, 510, "#C19A6B"),
                FlavorNote("Vanilla", FlavorCategory.SWEET, 0.80f, 310, 480, "#FFFACD"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.65f, 395, 520, "#8B6914"),
                FlavorNote("Pepper Hint", FlavorCategory.SPICY, 0.50f, 400, 520, "#FF4500")
            ), "Caramel and vanilla deepen. Earthy notes begin emerging.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Caramel Earth", FlavorCategory.EARTHY, 0.90f, 490, 620, "#8B6914"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.85f, 490, 630, "#FF4500"),
                FlavorNote("Sweet Caramel", FlavorCategory.SWEET, 0.75f, 395, 570, "#C19A6B")
            ), "Rich caramel-earth and pepper balance. Full indica experience.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Charred Earth", FlavorCategory.EARTHY, 1.0f, 590, 710, "#5C3317"),
                FlavorNote("Hot Pepper", FlavorCategory.SPICY, 0.90f, 590, 710, "#CC2200"),
                FlavorNote("Dark Sweet", FlavorCategory.SWEET, 0.60f, 590, 700, "#8B4513")
            ), "Intense heat and earth. Dark pepper and charred sweetness.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── PURPLE HAZE ────────────────
    Strain(
        id = "purple-haze",
        name = "Purple Haze",
        type = StrainType.SATIVA,
        thcPercent = 20.0f,
        cbdPercent = 0.1f,
        leafColorHex = "#9B59B6",
        crystalColorHex = "#E0B0FF",
        glowColorHex = "#D100FF",
        description = "Jimi's legendary strain. Berry and floral with a psychedelic haze.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Blueberry", FlavorCategory.FRUITY, 0.85f, 290, 360, "#6A5ACD"),
                FlavorNote("Lavender", FlavorCategory.FLORAL, 0.80f, 290, 360, "#DDA0DD"),
                FlavorNote("Sweet Berry", FlavorCategory.SWEET, 0.65f, 290, 355, "#FF69B4")
            ), "Berry and lavender float on smooth, light vapor.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Berry", FlavorCategory.FRUITY, 0.85f, 290, 400, "#6A5ACD"),
                FlavorNote("Floral", FlavorCategory.FLORAL, 0.80f, 335, 420, "#DDA0DD"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.60f, 335, 450, "#8B6914"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.45f, 340, 410, "#FF4500")
            ), "Full berry and floral expression with earthy depth.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.90f, 335, 460, "#8B6914"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.75f, 380, 460, "#39FF14"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.65f, 385, 460, "#FF4500")
            ), "Earthy and herbal dominate with spice. Dense haze effect.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Grape", FlavorCategory.FRUITY, 0.90f, 310, 395, "#8B008B"),
                FlavorNote("Lavender", FlavorCategory.FLORAL, 0.85f, 310, 390, "#DDA0DD"),
                FlavorNote("Berry", FlavorCategory.FRUITY, 0.80f, 310, 395, "#6A5ACD")
            ), "Vivid grape and lavender. The most floral terpene experience.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Berry Floral", FlavorCategory.FLORAL, 0.90f, 390, 520, "#DDA0DD"),
                FlavorNote("Grape", FlavorCategory.FRUITY, 0.85f, 310, 450, "#8B008B"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.60f, 395, 510, "#39FF14")
            ), "Floral and berry bloom opens fully. Purple perfection.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Earthy Floral", FlavorCategory.EARTHY, 0.85f, 490, 630, "#8B6914"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.80f, 490, 630, "#39FF14"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.60f, 490, 620, "#FF4500")
            ), "Earthy haze with herbal backbone. Medium vapor cloud.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Charred Herb", FlavorCategory.HERBAL, 0.90f, 590, 710, "#5C3317"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 1.0f, 590, 710, "#5C3317"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.70f, 595, 710, "#FF4500")
            ), "Heavy earth and charred herb. Intense and thick vapor.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── GELATO ────────────────
    Strain(
        id = "gelato",
        name = "Gelato",
        type = StrainType.HYBRID,
        thcPercent = 26.0f,
        cbdPercent = 0.1f,
        leafColorHex = "#FFA07A",
        crystalColorHex = "#FFC87C",
        glowColorHex = "#FF7F50",
        description = "Dessert-like sweetness with citrus and lavender. Euphoric and balanced.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Citrus Sweet", FlavorCategory.FRUITY, 0.85f, 290, 360, "#FFD700"),
                FlavorNote("Lavender", FlavorCategory.FLORAL, 0.75f, 290, 355, "#DDA0DD"),
                FlavorNote("Cream", FlavorCategory.SWEET, 0.70f, 290, 355, "#FFFACD")
            ), "Creamy citrus and lavender. Tastes like Italian ice cream.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Sweet Citrus", FlavorCategory.FRUITY, 0.85f, 290, 400, "#FFD700"),
                FlavorNote("Lavender", FlavorCategory.FLORAL, 0.80f, 335, 420, "#DDA0DD"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.60f, 335, 450, "#8B6914"),
                FlavorNote("Nutty", FlavorCategory.EARTHY, 0.50f, 340, 415, "#8B4513")
            ), "Complex dessert profile. Citrus, lavender, and earthy sweetness.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.90f, 335, 460, "#8B6914"),
                FlavorNote("Sweet Spice", FlavorCategory.SPICY, 0.75f, 385, 460, "#FF4500"),
                FlavorNote("Nutty", FlavorCategory.EARTHY, 0.65f, 380, 460, "#8B4513")
            ), "Earthy and spiced sweet notes. Rich and potent.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Orange Cream", FlavorCategory.FRUITY, 0.95f, 310, 395, "#FF8C00"),
                FlavorNote("Lavender", FlavorCategory.FLORAL, 0.85f, 310, 390, "#DDA0DD"),
                FlavorNote("Dessert Sweet", FlavorCategory.SWEET, 0.85f, 310, 395, "#FFFACD")
            ), "The coldest dab reveals pure dessert terpenes. Extraordinary.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Citrus", FlavorCategory.FRUITY, 0.90f, 390, 510, "#FFD700"),
                FlavorNote("Sweet Lavender", FlavorCategory.FLORAL, 0.85f, 390, 510, "#DDA0DD"),
                FlavorNote("Nutty Cream", FlavorCategory.SWEET, 0.70f, 395, 510, "#FFFACD")
            ), "Complex lavender-citrus balance. The Gelato experience perfected.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Earthy Sweet", FlavorCategory.EARTHY, 0.85f, 490, 620, "#8B6914"),
                FlavorNote("Nutty", FlavorCategory.EARTHY, 0.80f, 490, 625, "#8B4513"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.60f, 490, 620, "#FF4500")
            ), "Nutty earth with spice. Warm and complex vapor.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Charred Earth", FlavorCategory.EARTHY, 1.0f, 590, 710, "#5C3317"),
                FlavorNote("Dark Nutty", FlavorCategory.EARTHY, 0.80f, 590, 710, "#5C3317"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.70f, 595, 710, "#FF4500")
            ), "Dark roasted earthiness. Full-body concentrate vapor.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── JACK HERER ────────────────
    Strain(
        id = "jack-herer",
        name = "Jack Herer",
        type = StrainType.SATIVA,
        thcPercent = 18.0f,
        cbdPercent = 0.1f,
        leafColorHex = "#27AE60",
        crystalColorHex = "#F0E68C",
        glowColorHex = "#2ECC71",
        description = "Blissful, clear-headed, and creative. Pine and spice with herbal warmth.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Pine", FlavorCategory.HERBAL, 0.90f, 290, 380, "#39FF14"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.65f, 295, 365, "#FF4500"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.65f, 290, 370, "#7CFF6B")
            ), "Fresh pine and spice lead. Clean and invigorating.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Pine", FlavorCategory.HERBAL, 0.85f, 290, 420, "#39FF14"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.80f, 295, 430, "#FF4500"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.75f, 335, 440, "#7CFF6B"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.55f, 335, 450, "#8B6914")
            ), "Classic Jack profile. Pine and spice with herbal warmth.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.90f, 335, 460, "#8B6914"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.85f, 295, 460, "#FF4500"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.70f, 335, 460, "#7CFF6B")
            ), "Spice and earthy dominate. Dense and warming vapor.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Terpinolene", FlavorCategory.HERBAL, 0.95f, 310, 395, "#39FF14"),
                FlavorNote("Pine Sap", FlavorCategory.HERBAL, 0.85f, 310, 395, "#39FF14"),
                FlavorNote("Fresh Spice", FlavorCategory.SPICY, 0.70f, 310, 390, "#FF4500")
            ), "Terpinolene forward. Fresh forest pine and herbal spice.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Pine", FlavorCategory.HERBAL, 0.90f, 310, 450, "#39FF14"),
                FlavorNote("Spice Bloom", FlavorCategory.SPICY, 0.85f, 390, 520, "#FF4500"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.75f, 395, 520, "#7CFF6B")
            ), "Spice blooms alongside pine. Jack's signature character.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Herbal Spice", FlavorCategory.SPICY, 0.90f, 490, 630, "#FF4500"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.80f, 490, 630, "#8B6914"),
                FlavorNote("Wood", FlavorCategory.HERBAL, 0.70f, 490, 625, "#8B4513")
            ), "Warming spice and earthy wood. Comfortable and complex.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Charred Wood", FlavorCategory.HERBAL, 0.90f, 590, 710, "#5C3317"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 1.0f, 590, 710, "#5C3317"),
                FlavorNote("Hot Pepper", FlavorCategory.SPICY, 0.80f, 590, 710, "#CC2200")
            ), "Charred wood and hot pepper. Intense herbal vapor.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── GRANDDADDY PURPLE ────────────────
    Strain(
        id = "granddaddy-purple",
        name = "Granddaddy Purple",
        type = StrainType.INDICA,
        thcPercent = 20.0f,
        cbdPercent = 0.1f,
        leafColorHex = "#7B2FBE",
        crystalColorHex = "#C3A0E8",
        glowColorHex = "#8A2BE2",
        description = "Deep grape and berry with earthy pine. The quintessential relaxation indica.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Concord Grape", FlavorCategory.FRUITY, 0.90f, 290, 365, "#8B008B"),
                FlavorNote("Berry", FlavorCategory.FRUITY, 0.80f, 290, 360, "#6A5ACD"),
                FlavorNote("Floral", FlavorCategory.FLORAL, 0.60f, 290, 355, "#DDA0DD")
            ), "Rich concord grape and berry. Smooth and deeply fruity.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Grape", FlavorCategory.FRUITY, 0.85f, 290, 400, "#8B008B"),
                FlavorNote("Berry", FlavorCategory.FRUITY, 0.80f, 290, 400, "#6A5ACD"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.65f, 335, 450, "#8B6914"),
                FlavorNote("Pine", FlavorCategory.HERBAL, 0.50f, 335, 420, "#39FF14")
            ), "Full GDP expression. Grape and berry with earthy pine depth.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.95f, 335, 460, "#8B6914"),
                FlavorNote("Hash", FlavorCategory.HERBAL, 0.75f, 385, 460, "#A0522D"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.60f, 385, 460, "#FF4500")
            ), "Earthy hash and spice. Maximum sedating effect.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Concord Grape", FlavorCategory.FRUITY, 0.95f, 310, 395, "#8B008B"),
                FlavorNote("Mixed Berry", FlavorCategory.FRUITY, 0.90f, 310, 395, "#6A5ACD"),
                FlavorNote("Floral Sweet", FlavorCategory.FLORAL, 0.70f, 310, 390, "#DDA0DD")
            ), "Grape juice in vapor form. Extraordinarily fruity cold.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Berry", FlavorCategory.FRUITY, 0.90f, 310, 460, "#6A5ACD"),
                FlavorNote("Grape Candy", FlavorCategory.SWEET, 0.80f, 390, 510, "#8B008B"),
                FlavorNote("Earthy Hint", FlavorCategory.EARTHY, 0.55f, 395, 520, "#8B6914")
            ), "Sweet grape and mixed berry. Rich and fruity concentrate vapor.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Earthy Berry", FlavorCategory.EARTHY, 0.85f, 490, 625, "#8B6914"),
                FlavorNote("Hash", FlavorCategory.HERBAL, 0.80f, 490, 630, "#A0522D"),
                FlavorNote("Spice", FlavorCategory.SPICY, 0.65f, 490, 625, "#FF4500")
            ), "Earthy hash with spice. Classic indica concentrate experience.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Heavy Hash", FlavorCategory.HERBAL, 1.0f, 590, 710, "#5C3317"),
                FlavorNote("Charred Earth", FlavorCategory.EARTHY, 0.90f, 590, 710, "#5C3317"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.65f, 595, 710, "#CC2200")
            ), "Dense hash clouds. Powerful and sedating.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    ),

    // ──────────────── DURBAN POISON ────────────────
    Strain(
        id = "durban-poison",
        name = "Durban Poison",
        type = StrainType.SATIVA,
        thcPercent = 20.0f,
        cbdPercent = 0.1f,
        leafColorHex = "#1ABC9C",
        crystalColorHex = "#A8E6CF",
        glowColorHex = "#1DE9B6",
        description = "South African landrace. Anise, pine, and sweet with electric energy.",
        flowerTempRanges = listOf(
            TemperatureRange(300, 340, "Low & Smooth", listOf(
                FlavorNote("Anise", FlavorCategory.HERBAL, 0.90f, 290, 360, "#7CFC00"),
                FlavorNote("Sweet Pine", FlavorCategory.HERBAL, 0.80f, 290, 360, "#39FF14"),
                FlavorNote("Licorice", FlavorCategory.SWEET, 0.65f, 290, 355, "#1ABC9C")
            ), "Anise and sweet pine lead. Unique and refreshing.", "#00E5FF", ConsumptionMode.FLOWER),
            TemperatureRange(341, 392, "Peak Flavor", listOf(
                FlavorNote("Anise", FlavorCategory.HERBAL, 0.85f, 290, 400, "#7CFC00"),
                FlavorNote("Pine", FlavorCategory.HERBAL, 0.80f, 295, 420, "#39FF14"),
                FlavorNote("Sweet", FlavorCategory.SWEET, 0.70f, 295, 400, "#1DE9B6"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.55f, 340, 450, "#8B6914")
            ), "Full Durban expression. Anise and pine with sweet undertones.", "#9D4EDD", ConsumptionMode.FLOWER),
            TemperatureRange(393, 450, "Intense & Dense", listOf(
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.90f, 340, 460, "#8B6914"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.80f, 385, 460, "#FF4500"),
                FlavorNote("Herbal", FlavorCategory.HERBAL, 0.70f, 380, 460, "#39FF14")
            ), "Earthy pepper with herbal backbone. Energizing intensity.", "#FF6B35", ConsumptionMode.FLOWER)
        ),
        concentrateTempRanges = listOf(
            TemperatureRange(315, 399, "Cold Start", listOf(
                FlavorNote("Anise Terpene", FlavorCategory.HERBAL, 0.95f, 310, 395, "#7CFC00"),
                FlavorNote("Licorice", FlavorCategory.SWEET, 0.85f, 310, 390, "#1ABC9C"),
                FlavorNote("Sweet Pine", FlavorCategory.HERBAL, 0.80f, 310, 395, "#39FF14")
            ), "Anise terpenes at full expression cold. Unlike any other strain.", "#00E5FF", ConsumptionMode.CONCENTRATE),
            TemperatureRange(400, 499, "Low Temp Dab", listOf(
                FlavorNote("Anise Sweet", FlavorCategory.HERBAL, 0.90f, 390, 510, "#7CFC00"),
                FlavorNote("Pine", FlavorCategory.HERBAL, 0.80f, 295, 450, "#39FF14"),
                FlavorNote("Sweet Spice", FlavorCategory.SPICY, 0.65f, 390, 510, "#FF4500")
            ), "Pine and anise bloom together. Sweet spice adds complexity.", "#9D4EDD", ConsumptionMode.CONCENTRATE),
            TemperatureRange(500, 599, "Terp Sweet Spot", listOf(
                FlavorNote("Herbal Spice", FlavorCategory.SPICY, 0.85f, 490, 620, "#FF4500"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 0.80f, 490, 625, "#8B6914"),
                FlavorNote("Pepper", FlavorCategory.SPICY, 0.70f, 490, 625, "#CC2200")
            ), "Pepper and herbal spice dominate. Electric and stimulating.", "#FF6B35", ConsumptionMode.CONCENTRATE),
            TemperatureRange(600, 700, "High Temp Rip", listOf(
                FlavorNote("Charred Herb", FlavorCategory.HERBAL, 0.90f, 590, 710, "#5C3317"),
                FlavorNote("Earthy", FlavorCategory.EARTHY, 1.0f, 590, 710, "#5C3317"),
                FlavorNote("Hot Pepper", FlavorCategory.SPICY, 0.80f, 590, 710, "#CC2200")
            ), "Heavy herbal and earthy vapor. Intensely stimulating.", "#CC0000", ConsumptionMode.CONCENTRATE)
        )
    )
)
