package com.skif.app.ui.navigation

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.skif.app.ui.detail.DetailScreen
import com.skif.app.ui.home.HomeScreen
import com.skif.app.ui.theme.SkifAppTheme


@Composable
fun AppNavGraph() {
    SkifAppTheme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            val navController = rememberNavController()
            NavHost(navController = navController, startDestination = AppScreens.Home.route) {
                composable(AppScreens.Home.route) { HomeScreen(navController = navController) }
                composable(AppScreens.Details.route) { backStackEntry ->
                    val id = backStackEntry.arguments?.getString("id") ?: ""
                    DetailScreen(id = id, navController = navController)
                }
            }
        }
    }
}