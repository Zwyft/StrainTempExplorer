package com.straintempexplorer.domain.usecase

import com.straintempexplorer.domain.model.ConsumptionMode
import com.straintempexplorer.domain.model.FlavorNote
import com.straintempexplorer.domain.model.Strain
import javax.inject.Inject
import kotlin.math.abs
import kotlin.math.pow

class GetFlavorProfileForTempUseCase @Inject constructor() {

    operator fun invoke(strain: Strain, tempF: Int, mode: ConsumptionMode): List<FlavorNote> {
        val ranges = if (mode == ConsumptionMode.FLOWER) strain.flowerTempRanges
                     else strain.concentrateTempRanges

        val range = ranges.firstOrNull { tempF in it.minTemp..it.maxTemp }
            ?: ranges.minByOrNull { abs(tempF - (it.minTemp + it.maxTemp) / 2) }
            ?: return emptyList()

        return range.flavorProfile.map { note ->
            val span = (note.maxActiveTemp - note.minActiveTemp).toFloat().coerceAtLeast(1f)
            val tempPos = (tempF - note.minActiveTemp).toFloat() / span
            val bellCurve = 1f - (2f * tempPos - 1f).pow(2)
            note.copy(intensity = (note.intensity * bellCurve).coerceIn(0f, 1f))
        }
            .filter { it.intensity > 0.05f }
            .sortedByDescending { it.intensity }
    }
}
