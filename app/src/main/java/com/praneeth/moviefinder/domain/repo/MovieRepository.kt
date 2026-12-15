package com.praneeth.moviefinder.domain.repo

import com.praneeth.moviefinder.domain.model.Movie

interface MovieRepository {

    suspend fun searchMovies(query: String, page: Int): List<Movie>
}