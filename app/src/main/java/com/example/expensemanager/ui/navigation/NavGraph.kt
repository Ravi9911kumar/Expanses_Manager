package com.example.expensemanager.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.navigation.compose.*
import com.example.expensemanager.ui.screen.add.AddTransactionScreen
import com.example.expensemanager.ui.screen.analytics.AnalyticsScreen
import com.example.expensemanager.ui.screen.auth.AuthScreen
import com.example.expensemanager.ui.screen.category.CategoryScreen
import com.example.expensemanager.ui.screen.edit.EditTransactionScreen
import com.example.expensemanager.ui.screen.home.HomeScreen
import com.example.expensemanager.ui.screen.splash.SplashScreen
import com.example.expensemanager.ui.screen.splash.SplashViewModel

/* ---------------- Routes ---------------- */

object Routes {
    const val SPLASH = "splash"
    const val AUTH = "auth"
    const val HOME = "home"
    const val ADD_TRANSACTION = "add_transaction"
    const val CATEGORY = "category"
    const val ANALYTICS = "analytics"
    const val EDIT_TRANSACTION = "edit_transaction/{transactionId}"
}

/* ---------------- NavGraph ---------------- */

@Composable
fun NavGraph() {

    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()

    /* Bottom bar visible only on main screens */
    val showBottomBar = when (backStackEntry?.destination?.route) {
        Routes.HOME,
        Routes.CATEGORY,
        Routes.ANALYTICS -> true
        else -> false
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                AnimatedBottomBar(navController)
            }
        }
    ) { paddingValues ->

        NavHost(
            navController = navController,
            startDestination = Routes.SPLASH,
            modifier = Modifier.padding(paddingValues)
        ) {

            /* 🌟 Splash Screen */

                composable(Routes.SPLASH) {
                    SplashScreen(
                        onGoHome = {
                            navController.navigate(Routes.HOME) {
                                popUpTo(Routes.SPLASH) { inclusive = true }
                            }
                        },
                        onGoAuth = {
                            navController.navigate(Routes.AUTH) {
                                popUpTo(Routes.SPLASH) { inclusive = true }
                            }
                        }
                    )
                }


                /* 🔐 Auth Screen (ONE TIME SETUP) */
            composable(Routes.AUTH) {
                AuthScreen(
                    onSuccess = {
                        navController.navigate(Routes.HOME) {
                            popUpTo(Routes.AUTH) { inclusive = true }
                        }
                    }
                )
            }

            /* 🏠 Home */
            composable(Routes.HOME) {
                HomeScreen(
                    onAddClick = {
                        navController.navigate(Routes.ADD_TRANSACTION)
                    },
                    onCategoryClick = {
                        navController.navigate(Routes.CATEGORY)
                    },
                    onTransactionClick = { transactionId ->
                        navController.navigate("edit_transaction/$transactionId")
                    },
                    onAnalyticsClick = {
                        navController.navigate(Routes.ANALYTICS)
                    }
                )
            }

            /* ➕ Add Transaction */
            composable(Routes.ADD_TRANSACTION) {
                AddTransactionScreen(
                    onDone = { navController.popBackStack() }
                )
            }

            /* 🗂 Category */
            composable(Routes.CATEGORY) {
                CategoryScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            /* 📊 Analytics */
            composable(Routes.ANALYTICS) {
                AnalyticsScreen(
                    onBack = { navController.popBackStack() }
                )
            }

            /* ✏️ Edit Transaction */
            composable(Routes.EDIT_TRANSACTION) { entry ->

                val transactionId =
                    entry.arguments
                        ?.getString("transactionId")
                        ?.toLongOrNull() ?: 0L

                EditTransactionScreen(
                    transactionId = transactionId,
                    onDone = { navController.popBackStack() }
                )
            }
        }
    }
}
