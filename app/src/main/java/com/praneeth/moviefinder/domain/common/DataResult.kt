package com.praneeth.moviefinder.domain.common

import com.praneeth.moviefinder.domain.model.Movie

sealed interface DataResult {

    data class Success(val movies : List<Movie>) : DataResult

    data class Failure(val reason : ErrorType) : DataResult
}