package com.praneeth.moviefinder.data.remote.dto

import com.google.gson.annotations.SerializedName

data class SearchResponseDto(
    @SerializedName("Search") val moviesList: List<MovieDto>? = null,
    @SerializedName("totalResults") val totalResults: String? = null,
    @SerializedName("Response") override val response: String? = null,
    @SerializedName("Error") override val error: String? = null
) : OmdbResponse {

    data class MovieDto(
        @SerializedName("Title") val title: String? = null,
        @SerializedName("Year") val year: String? = null,
        @SerializedName("imdbID") val imdbId: String? = null,
        @SerializedName("Type") val type: String? = null,
        @SerializedName("Poster") val poster: String? = null
    )
}
