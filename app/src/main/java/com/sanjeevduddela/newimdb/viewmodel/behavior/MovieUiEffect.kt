package com.sanjeevduddela.newimdb.viewmodel.behavior

sealed interface MovieUiEffect {
    data class OnMoviePressed(val id: String) : MovieUiEffect
}
