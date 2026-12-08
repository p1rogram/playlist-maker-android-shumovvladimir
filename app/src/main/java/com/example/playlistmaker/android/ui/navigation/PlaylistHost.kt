package com.example.playlistmaker.android

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

enum class Screen {
    MAIN,
    SEARCH,
    SETTINGS
}

@Composable
fun PlaylistHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.MAIN.name
    ) {
        composable(Screen.MAIN.name) {
            MainScreen(
                onSearchClick = { navigateToSearch(navController) },
                onSettingsClick = { navigateToSettings(navController) }
            )
        }
        composable(Screen.SEARCH.name) {
            SearchScreen(
                onBackClick = { navigateBack(navController) }
            )
        }
        composable(Screen.SETTINGS.name) {
            SettingsScreen(
                onBackClick = { navigateBack(navController) }
            )
        }
    }
}

private fun navigateToSearch(navController: NavHostController) {
    navController.navigate(Screen.SEARCH.name)
}

private fun navigateToSettings(navController: NavHostController) {
    navController.navigate(Screen.SETTINGS.name)
}

private fun navigateBack(navController: NavHostController) {
    navController.popBackStack()
}