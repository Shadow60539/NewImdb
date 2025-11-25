@file:OptIn(ExperimentalCoroutinesApi::class)

package com.sanjeevduddela.newimdb.viewmodel

import com.sanjeevduddela.domain.entity.Movie
import com.sanjeevduddela.domain.repository.MovieRepository
import com.sanjeevduddela.domain.usecase.FetchMoviesForQueryUseCase
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieEvent
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieState
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieUiState
import junit.framework.TestCase.assertEquals
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Test

class MovieViewModelTest {

    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setUp() {
        Dispatchers.setMain(testDispatcher)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `given query is not blank, when viewmodel onQueryChanged is called, uiState should be Success`() =
        runTest {
            // arrange
            val repository = object : MovieRepository {
                override suspend fun fetchMoviesForQuery(query: String): List<Movie> {
                    return listOf(
                        Movie(
                            id = "1", title = "Star Wars #1", year = "2000", imgUrl = ""
                        ), Movie(
                            id = "2", title = "Star Wars #2", year = "2000", imgUrl = ""
                        ), Movie(
                            id = "3", title = "Star Wars #3", year = "2000", imgUrl = ""
                        ), Movie(
                            id = "4", title = "Star Wars #4", year = "2000", imgUrl = ""
                        )
                    )
                }

            }
            val fetchMoviesForQueryUseCase = FetchMoviesForQueryUseCase(repository)
            val viewModel = MovieViewModel(fetchMoviesForQueryUseCase)
            // act
            viewModel.onEvent(MovieEvent.SearchQueryChanged("some"))
            advanceTimeBy(400)
            advanceUntilIdle()
            // assert
            assert(viewModel.uiState.value is MovieState.Success)
            assertEquals((viewModel.uiState.value as MovieState.Success).movies.size, 4)
        }
}