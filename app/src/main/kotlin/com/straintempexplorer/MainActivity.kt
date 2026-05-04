package com.straintempexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.straintempexplorer.core.navigation.AppNavGraph
import com.straintempexplorer.core.navigation.BottomNavBar
import com.straintempexplorer.core.navigation.NavDestinations
import com.straintempexplorer.core.theme.AppTheme
import com.straintempexplorer.core.theme.DeepSpaceBlack
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            AppTheme {
                val navController = rememberNavController()
                val navBackStack by navController.currentBackStackEntryAsState()
                val currentRoute = navBackStack?.destination?.route

                val showBottomBar = currentRoute != NavDestinations.StrainDetail.route &&
                        !currentRoute.orEmpty().startsWith("strain_detail/")

                Scaffold(
                    containerColor = DeepSpaceBlack,
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        if (showBottomBar) BottomNavBar(navController)
                    }
                ) { _ ->
                    AppNavGraph(
                        navController = navController
                    )
                }
            }
        }
    }
}
