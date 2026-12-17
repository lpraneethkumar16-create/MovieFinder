package com.praneeth.moviefinder.data.remote

import com.praneeth.moviefinder.data.remote.dto.SearchResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface OmdbApi {

    @GET("/")
    suspend fun searchMovies(
        @Query("s") query: String,
        @Query("page") page: Int
    ): SearchResponseDto


    companion object {
        const val BASE_URL = "https://www.omdbapi.com/"
    }
}