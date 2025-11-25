package com.sanjeevduddela.domain.repository

import com.sanjeevduddela.domain.entity.Movie

interface MovieRepository {
    suspend fun fetchMoviesForQuery(query: String): List<Movie>
}