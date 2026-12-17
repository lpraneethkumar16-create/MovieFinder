package com.praneeth.moviefinder.data.mapper

import com.praneeth.moviefinder.data.remote.dto.SearchResponseDto
import com.praneeth.moviefinder.domain.model.Movie

private const val OMDB_NO_VALUE = "N/A"

fun SearchResponseDto.MovieDto.toMovie(): Movie? {
    if (title.isNullOrBlank() || imdbId.isNullOrBlank()) return null

    return Movie(
        id = imdbId,
        title = title,
        year = year.orEmpty(),
        posterUrl = poster?.takeIf{ it.isNotBlank() && it != OMDB_NO_VALUE }
    )
}