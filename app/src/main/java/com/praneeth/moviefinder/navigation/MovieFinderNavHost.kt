package com.praneeth.moviefinder.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.toRoute
import com.praneeth.moviefinder.ui.detail.DetailScreen
import com.praneeth.moviefinder.ui.favorites.FavoritesScreen
import com.praneeth.moviefinder.ui.search.SearchScreen

@Composable
fun MovieFinderNavHost(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(navController = navController, startDestination = Screen.Search, modifier = modifier) {
        composable<Screen.Search> {
            SearchScreen(onMovieClick = { id -> navController.navigate(Screen.Detail(id)) })
        }
        composable<Screen.Favorites> {
            FavoritesScreen(onMovieClick = { id -> navController.navigate(Screen.Detail(id)) })
        }
        composable<Screen.Detail> { entry ->
            val args = entry.toRoute<Screen.Detail>()
            DetailScreen(imdbId = args.imdbId)
        }
    }
}
