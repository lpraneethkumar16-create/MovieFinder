package com.praneeth.moviefinder.data.remote.dto

interface OmdbResponse {
    val response: String?
    val error: String?

    fun isSuccess(): Boolean = response == "True"
}
