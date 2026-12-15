package com.praneeth.moviefinder.domain.model

data class Movie(
    val id: String,        // "tt0372784"
    val title: String,     // "Batman Begins"
    val year: String,      // "2005", but also "1992–1995"
    val posterUrl: String?  // a URL, or missing ("N/A")
)
