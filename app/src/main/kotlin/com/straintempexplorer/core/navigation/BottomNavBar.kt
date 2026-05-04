package com.straintempexplorer.core.navigation

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.ListAlt
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.straintempexplorer.core.theme.DeepSpaceBlack
import com.straintempexplorer.core.theme.GlassWhite
import com.straintempexplorer.core.theme.NeonGreenPrimary
import com.straintempexplorer.core.theme.SurfaceCard
import com.straintempexplorer.core.theme.TextSecondary

@Composable
fun BottomNavBar(navController: NavController) {
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar(
        containerColor = SurfaceCard.copy(alpha = 0.95f),
        contentColor = TextSecondary,
        modifier = Modifier.height(72.dp)
    ) {
        NavigationBarItem(
            selected = currentRoute == NavDestinations.Home.route,
            onClick = { navController.navigate(NavDestinations.Home.route) { launchSingleTop = true } },
            icon = { Icon(Icons.Filled.Home, contentDescription = "Home") },
            label = { Text("Home", fontSize = 10.sp) },
            colors = navItemColors()
        )

        // Centre Scan — elevated dock button
        Box(contentAlignment = Alignment.TopCenter) {
            NavigationBarItem(
                selected = currentRoute == NavDestinations.Scan.route,
                onClick = { navController.navigate(NavDestinations.Scan.route) { launchSingleTop = true } },
                icon = {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .offset(y = (-16).dp)
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(NeonGreenPrimary.copy(alpha = 0.15f))
                    ) {
                        Box(
                            Modifier
                                .size(52.dp)
                                .clip(CircleShape)
                                .background(
                                    if (currentRoute == NavDestinations.Scan.route)
                                        NeonGreenPrimary.copy(alpha = 0.3f)
                                    else DeepSpaceBlack
                                ),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                Icons.Filled.QrCodeScanner,
                                contentDescription = "Scan",
                                tint = NeonGreenPrimary,
                                modifier = Modifier.size(28.dp)
                            )
                        }
                    }
                },
                label = { Text("Scan", fontSize = 10.sp) },
                colors = navItemColors()
            )
        }

        NavigationBarItem(
            selected = currentRoute == NavDestinations.Logs.route,
            onClick = { navController.navigate(NavDestinations.Logs.route) { launchSingleTop = true } },
            icon = { Icon(Icons.Filled.ListAlt, contentDescription = "Logs") },
            label = { Text("Logs", fontSize = 10.sp) },
            colors = navItemColors()
        )

        NavigationBarItem(
            selected = currentRoute == NavDestinations.Profile.route,
            onClick = { navController.navigate(NavDestinations.Profile.route) { launchSingleTop = true } },
            icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") },
            label = { Text("Profile", fontSize = 10.sp) },
            colors = navItemColors()
        )
    }
}

@Composable
private fun navItemColors() = NavigationBarItemDefaults.colors(
    selectedIconColor = NeonGreenPrimary,
    selectedTextColor = NeonGreenPrimary,
    unselectedIconColor = TextSecondary,
    unselectedTextColor = TextSecondary,
    indicatorColor = NeonGreenPrimary.copy(alpha = 0.12f)
)
