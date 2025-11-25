package com.sanjeevduddela.domain.usecase

import com.sanjeevduddela.domain.entity.Movie
import com.sanjeevduddela.domain.repository.MovieRepository
import javax.inject.Inject

class FetchMoviesForQueryUseCase @Inject constructor(
    private val repository: MovieRepository
) {
    suspend operator fun invoke(query: String): Result<List<Movie>> = runCatching {
        repository.fetchMoviesForQuery(query)
    }
}
