package com.praneeth.moviefinder.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen {
    @Serializable data object Search : Screen()
    @Serializable data object Favorites : Screen()
    @Serializable data class Detail(val imdbId: String) : Screen()
}
