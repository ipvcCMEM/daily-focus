package com.example.dailyfocus.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.dailyfocus.ui.screens.FocusScreen
import com.example.dailyfocus.ui.screens.HomeScreen
import com.example.dailyfocus.ui.screens.SettingsScreen

@Composable
fun NavGraph(navController: NavHostController) {

    NavHost(
        navController = navController,
        startDestination = "home",
        modifier = Modifier
    ) {

        composable("home") {
            HomeScreen(navController)
        }

        composable("focus") {
            FocusScreen(navController)
        }

        composable("settings") {
            SettingsScreen(navController)
        }
    }
}