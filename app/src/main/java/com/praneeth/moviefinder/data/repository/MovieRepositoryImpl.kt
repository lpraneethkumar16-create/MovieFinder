package com.praneeth.moviefinder.data.repository

import com.praneeth.moviefinder.data.mapper.toMovie
import com.praneeth.moviefinder.data.remote.OmdbApi
import com.praneeth.moviefinder.data.remote.dto.SearchResponseDto
import com.praneeth.moviefinder.domain.common.DataResult
import com.praneeth.moviefinder.domain.common.ErrorType
import com.praneeth.moviefinder.domain.repo.MovieRepository
import retrofit2.HttpException
import java.io.IOException
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: OmdbApi
) : MovieRepository {

    override suspend fun searchMovies(
        query: String,
        page: Int
    ): DataResult {
        try {

            val reply: SearchResponseDto = api.searchMovies(query, page)   // 1. API gives a DTO

            return if (reply.isSuccess()) {
                // MoviesList can be null we cant call mapNotNull on null
                // so to get empty list we use orEmpty on it
                val movies = reply.moviesList.orEmpty().mapNotNull {
                    it.toMovie()
                }   //    DTO → Movie (mapper)
                DataResult.Success(movies)
            } else {
                DataResult.Failure(ErrorType.NOT_FOUND)
            }
        }catch (exception : IOException){
            return DataResult.Failure(ErrorType.NO_INTERNET)
        }
        catch (httpException : HttpException){
            return if(httpException.code() == 401){
                DataResult.Failure(ErrorType.INVALID_API_KEY)
            }else{
                DataResult.Failure(ErrorType.UNKNOWN)
            }
        }
    }
}