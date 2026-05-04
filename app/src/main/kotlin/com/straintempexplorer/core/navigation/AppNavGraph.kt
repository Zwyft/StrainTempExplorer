package com.straintempexplorer.core.navigation

import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.straintempexplorer.presentation.home.HomeScreen
import com.straintempexplorer.presentation.logs.LogsScreen
import com.straintempexplorer.presentation.profile.ProfileScreen
import com.straintempexplorer.presentation.scan.ScanScreen
import com.straintempexplorer.presentation.straindetail.StrainDetailScreen

@Composable
fun AppNavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = NavDestinations.Home.route,
        enterTransition = { fadeIn() + slideInHorizontally { it / 4 } },
        exitTransition  = { fadeOut() + slideOutHorizontally { -it / 4 } },
        popEnterTransition  = { fadeIn() + slideInHorizontally { -it / 4 } },
        popExitTransition   = { fadeOut() + slideOutHorizontally { it / 4 } }
    ) {
        composable(NavDestinations.Home.route) {
            HomeScreen(
                onStrainClick = { id -> navController.navigate(NavDestinations.StrainDetail.createRoute(id)) },
                onScanClick   = { navController.navigate(NavDestinations.Scan.route) }
            )
        }

        composable(NavDestinations.Scan.route) {
            ScanScreen(
                onStrainFound = { id ->
                    navController.navigate(NavDestinations.StrainDetail.createRoute(id)) {
                        popUpTo(NavDestinations.Scan.route) { inclusive = true }
                    }
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = NavDestinations.StrainDetail.route,
            arguments = listOf(navArgument(NavDestinations.StrainDetail.ARG) { type = NavType.StringType })
        ) { backStack ->
            val strainId = backStack.arguments?.getString(NavDestinations.StrainDetail.ARG) ?: return@composable
            StrainDetailScreen(
                strainId = strainId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(NavDestinations.Logs.route)    { LogsScreen() }
        composable(NavDestinations.Profile.route) { ProfileScreen() }
    }
}
