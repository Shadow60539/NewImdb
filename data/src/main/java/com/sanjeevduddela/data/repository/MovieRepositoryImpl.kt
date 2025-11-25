package com.sanjeevduddela.data.repository

import com.sanjeevduddela.data.api.MovieApi
import com.sanjeevduddela.data.mapper.toDomain
import com.sanjeevduddela.domain.entity.Movie
import com.sanjeevduddela.domain.repository.MovieRepository
import javax.inject.Inject

class MovieRepositoryImpl @Inject constructor(
    private val api: MovieApi,
    private val apiKey: String
) : MovieRepository {
    override suspend fun fetchMoviesForQuery(query: String): List<Movie> {
        val response = api.fetchMoviesForQuery(apiKey, query)
        if (response.response == "True") {
            return response.toDomain()
        }

        throw Exception("Network Failure")
    }
}