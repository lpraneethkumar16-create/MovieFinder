package com.praneeth.moviefinder.domain.repo

import com.praneeth.moviefinder.domain.common.DataResult

interface MovieRepository {

    suspend fun searchMovies(query: String, page: Int): DataResult
}