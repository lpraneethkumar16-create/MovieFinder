package com.praneeth.moviefinder.domain.usecase

import com.praneeth.moviefinder.domain.common.DataResult
import com.praneeth.moviefinder.domain.common.ErrorType
import com.praneeth.moviefinder.domain.repo.MovieRepository

class SearchMoviesUseCase(private val repository: MovieRepository) {

    suspend operator fun invoke(query: String, page : Int = 1) : DataResult {

        if(query.isBlank()){
            return DataResult.Failure(ErrorType.NOT_FOUND)
        }
        return repository.searchMovies(query.trim(), page)
    }
}