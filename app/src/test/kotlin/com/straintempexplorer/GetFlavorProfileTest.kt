package com.straintempexplorer

import com.straintempexplorer.data.sample.SAMPLE_STRAINS
import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.usecase.GetFlavorProfileForTempUseCase
import org.junit.Assert.assertTrue
import org.junit.Test

class GetFlavorProfileTest {

    private val useCase = GetFlavorProfileForTempUseCase()
    private val ogKush = SAMPLE_STRAINS.first { it.id == "og-kush" }

    @Test
    fun `flower low temp returns fruity notes`() {
        val flavors = useCase(ogKush, 310, ConsumptionMode.FLOWER)
        assertTrue("Expected flavors at 310°F flower", flavors.isNotEmpty())
        assertTrue("Citrus or Pine should dominate low flower",
            flavors.any { it.name == "Citrus" || it.name == "Pine" || it.name == "Lemon" })
    }

    @Test
    fun `flower peak temp returns mixed profile`() {
        val flavors = useCase(ogKush, 375, ConsumptionMode.FLOWER)
        assertTrue("Expected flavors at 375°F flower", flavors.isNotEmpty())
    }

    @Test
    fun `flower high temp returns diesel dominated`() {
        val flavors = useCase(ogKush, 440, ConsumptionMode.FLOWER)
        assertTrue("Diesel should dominate high flower", flavors.isNotEmpty())
        assertTrue("Diesel should be first at high temp",
            flavors.first().name == "Diesel" || flavors.first().name.contains("Earthy"))
    }

    @Test
    fun `concentrate cold start returns terpene notes`() {
        val flavors = useCase(ogKush, 350, ConsumptionMode.CONCENTRATE)
        assertTrue("Expected flavors at 350°F concentrate", flavors.isNotEmpty())
    }

    @Test
    fun `concentrate high temp returns heavy notes`() {
        val flavors = useCase(ogKush, 660, ConsumptionMode.CONCENTRATE)
        assertTrue("Expected flavors at 660°F concentrate", flavors.isNotEmpty())
    }

    @Test
    fun `all sample strains have both mode ranges`() {
        SAMPLE_STRAINS.forEach { strain ->
            assertTrue("${strain.name} needs flower ranges", strain.flowerTempRanges.isNotEmpty())
            assertTrue("${strain.name} needs concentrate ranges", strain.concentrateTempRanges.isNotEmpty())
        }
    }

    @Test
    fun `flavor intensities are in valid range`() {
        SAMPLE_STRAINS.forEach { strain ->
            listOf(ConsumptionMode.FLOWER, ConsumptionMode.CONCENTRATE).forEach { mode ->
                val temps = if (mode == ConsumptionMode.FLOWER) listOf(310, 375, 440) else listOf(350, 450, 550, 660)
                temps.forEach { temp ->
                    val flavors = useCase(strain, temp, mode)
                    flavors.forEach { flavor ->
                        assertTrue("Intensity must be 0..1 for ${strain.name}", flavor.intensity in 0f..1f)
                    }
                }
            }
        }
    }
}
