package com.sanjeevduddela.newimdb.viewmodel.mapper

import com.sanjeevduddela.domain.entity.Movie
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieUiState

fun Movie.toUiState(): MovieUiState {
    return MovieUiState(id, title, year, imgUrl)
}

fun List<Movie>.toUiState(): List<MovieUiState> = map { it.toUiState() }
