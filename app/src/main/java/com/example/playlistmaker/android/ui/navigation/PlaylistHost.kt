package com.example.playlistmaker.android.ui.navigation

import android.net.Uri
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.playlistmaker.android.MainScreen
import com.example.playlistmaker.android.SettingsScreen
import com.example.playlistmaker.android.domain.model.Track
import com.example.playlistmaker.android.ui.search.DetailsScreen
import com.example.playlistmaker.android.ui.search.SearchScreen
import com.example.playlistmaker.android.ui.view_model.SearchViewModel
import com.google.gson.Gson

private enum class Screen {
    MAIN, SEARCH, SETTINGS, DETAILS
}

private const val TRACK_JSON = "trackJson"

@Composable
fun PlaylistHost(navController: NavHostController, searchViewModel: SearchViewModel) {
    val gson = remember { Gson() }

    NavHost(navController = navController, startDestination = Screen.MAIN.name) {
        composable(Screen.MAIN.name) {
            MainScreen(
                onSearchClick = {
                    searchViewModel.clearSearch()
                    navController.navigate(Screen.SEARCH.name)
                },
                onSettingsClick = { navController.navigate(Screen.SETTINGS.name) },
            )
        }
        composable(Screen.SEARCH.name) {
            SearchScreen(
                searchViewModel = searchViewModel,
                onBackClick = { navController.popBackStack() },
                onTrackClick = { track ->
                    val trackJson = Uri.encode(gson.toJson(track))
                    navController.navigate("${Screen.DETAILS.name}/$trackJson")
                },
            )
        }
        composable(Screen.SETTINGS.name) {
            SettingsScreen(onBackClick = { navController.popBackStack() })
        }
        composable(
            route = "${Screen.DETAILS.name}/{$TRACK_JSON}",
            arguments = listOf(navArgument(TRACK_JSON) { type = NavType.StringType }),
        ) { entry ->
            val json = entry.arguments?.getString(TRACK_JSON) ?: return@composable
            val track = gson.fromJson(json, Track::class.java)
            DetailsScreen(track, onBackClick = { navController.popBackStack() })
        }
    }
}
