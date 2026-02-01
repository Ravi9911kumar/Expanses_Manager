package com.example.expensemanager.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.PieChart
import androidx.compose.material.icons.filled.Category
import androidx.compose.ui.graphics.vector.ImageVector

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)

val bottomNavItems = listOf(
    BottomNavItem(
        route = Routes.HOME,
        label = "Home",
        icon = Icons.Default.Home
    ),
    BottomNavItem(
        route = Routes.ANALYTICS,
        label = "Analytics",
        icon = Icons.Default.PieChart
    ),
    BottomNavItem(
        route = Routes.CATEGORY,
        label = "Category",
        icon = Icons.Default.Category
    )
)
