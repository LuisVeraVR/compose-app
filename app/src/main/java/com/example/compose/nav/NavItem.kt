package com.example.compose.nav

import androidx.annotation.StringRes
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.compose.R

sealed class NavItem(
    val route: String,
    @StringRes val labelRes: Int,
    val icon: ImageVector
) {
    data object Dashboard : NavItem("dashboard", R.string.dashboard_title, Icons.Filled.Dashboard)
    data object Counter   : NavItem("counter",   R.string.counter_title,   Icons.Filled.Home)
    data object Settings  : NavItem("settings",  R.string.settings,         Icons.Filled.Settings)
    data object Profile   : NavItem("profile",   R.string.profile_title,    Icons.Filled.AccountCircle)
}

val bottomNavItems = listOf(
    NavItem.Dashboard,
    NavItem.Counter,
    NavItem.Settings,
    NavItem.Profile
)
