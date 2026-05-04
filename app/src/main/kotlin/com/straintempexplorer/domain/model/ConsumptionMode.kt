package com.straintempexplorer.domain.model

enum class ConsumptionMode { FLOWER, CONCENTRATE }

enum class ConcentrateType {
    WAX, SHATTER, LIVE_RESIN, ROSIN, DISTILLATE, OIL, HASH, KIEF, BUDDER, CRUMBLE, SAUCE;

    fun displayName(): String = when (this) {
        WAX -> "Wax"
        SHATTER -> "Shatter"
        LIVE_RESIN -> "Live Resin"
        ROSIN -> "Rosin"
        DISTILLATE -> "Distillate"
        OIL -> "Oil"
        HASH -> "Hash"
        KIEF -> "Kief"
        BUDDER -> "Budder"
        CRUMBLE -> "Crumble"
        SAUCE -> "Sauce"
    }
}
