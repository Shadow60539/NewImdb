package com.sanjeevduddela.newimdb.viewmodel.behavior

sealed interface MovieState {
    data class Empty(val text: String) : MovieState
    data object Loading : MovieState
    data class Failure(val text: String) : MovieState
    data class Success(val movies: List<MovieUiState>) : MovieState
}

data class MovieUiState(val id: String, val title: String, val year: String, val imgUrl: String)