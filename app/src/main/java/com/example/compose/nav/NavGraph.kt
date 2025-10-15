package com.example.compose.nav

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.compose.ui.screens.*

@Composable
fun AppNavGraph(
    navController: NavHostController,
    modifier: Modifier = Modifier,
    startDestination: String = NavItem.Dashboard.route
) {
    NavHost(
        navController = navController,
        startDestination = startDestination,
        modifier = modifier
    ) {
        composable(NavItem.Dashboard.route) { DashboardScreen() }
        composable(NavItem.Counter.route)   { CounterScreen() }
        composable(NavItem.Settings.route)  { SettingsScreen() }
        composable(NavItem.Profile.route)   { ProfileScreen() }
    }
}
