package com.straintempexplorer.core.navigation

sealed class NavDestinations(val route: String) {
    object Home   : NavDestinations("home")
    object Scan   : NavDestinations("scan")
    object Logs   : NavDestinations("logs")
    object Profile: NavDestinations("profile")

    object StrainDetail : NavDestinations("strain_detail/{strainId}") {
        const val ARG = "strainId"
        fun createRoute(strainId: String) = "strain_detail/$strainId"
    }
}
