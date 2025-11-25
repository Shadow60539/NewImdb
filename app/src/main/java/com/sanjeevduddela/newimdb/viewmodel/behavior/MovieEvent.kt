package com.sanjeevduddela.newimdb.viewmodel.behavior

sealed interface MovieEvent {
    data class SearchQueryChanged(val query: String): MovieEvent
}