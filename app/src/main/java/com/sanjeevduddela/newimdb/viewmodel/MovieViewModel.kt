package com.sanjeevduddela.newimdb.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.sanjeevduddela.domain.usecase.FetchMoviesForQueryUseCase
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieEvent
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieState
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieUiEffect
import com.sanjeevduddela.newimdb.viewmodel.mapper.toUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.transformLatest
import javax.inject.Inject

@OptIn(FlowPreview::class, ExperimentalCoroutinesApi::class)
@HiltViewModel
class MovieViewModel @Inject constructor(
    private val fetchMoviesForQueryUseCase: FetchMoviesForQueryUseCase
) : ViewModel() {
    // state
    private val _uiState = MutableStateFlow<MovieState>(MovieState.Empty(""))
    val uiState: StateFlow<MovieState> get() = _uiState.asStateFlow()

    private val _queryState = MutableStateFlow<String>("")
    val queryState: StateFlow<String> get() = _queryState.asStateFlow()

    // uiEffect
    private val _uiEffect = MutableSharedFlow<MovieUiEffect>()
    val uiEffect: SharedFlow<MovieUiEffect> get() = _uiEffect.asSharedFlow()

    init {
        _queryState.debounce(400).distinctUntilChanged().transformLatest { query ->
            if (query.isBlank()) {
                emit(MovieState.Empty(""))
            } else {
                emit(MovieState.Loading)
                fetchMoviesForQueryUseCase(query).onFailure {
                    emit(
                        MovieState.Failure(
                            it.message ?: "Unknown Error occurred, please try again in sometime"
                        )
                    )
                }.onSuccess { movies ->
                    if (movies.isEmpty()) {
                        emit(MovieState.Empty("No movies found for query: \"$query\""))
                    } else {
                        emit(MovieState.Success(movies.toUiState()))
                    }
                }
            }
        }.onEach { newState -> _uiState.value = newState }.launchIn(viewModelScope)
    }

    // onEvent
    fun onEvent(event: MovieEvent) {
        when (event) {
            is MovieEvent.SearchQueryChanged -> _queryState.value = event.query
        }
    }
}