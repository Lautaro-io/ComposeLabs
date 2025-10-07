package com.chelo.composelabs.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun NavigationComponent() {
    val navController = rememberNavController()
    NavHost(navController, startDestination = "mainscreen") {
        composable("mainscreen") {
            MainScreen() {

            }
        }

    }
}

