package com.praneeth.moviefinder.ui.search

import com.praneeth.moviefinder.domain.common.ErrorType
import com.praneeth.moviefinder.domain.model.Movie

data class SearchUiState(
    val query: String = "Marvel",
    val movies: List<Movie> = emptyList(),
    val isLoading: Boolean = false,
    val error: ErrorType? = null
)
