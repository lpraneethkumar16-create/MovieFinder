package com.praneeth.moviefinder.domain.model

data class Movie(
    val id: String,
    val title: String,
    val year: String,
    val posterUrl: String?
)
