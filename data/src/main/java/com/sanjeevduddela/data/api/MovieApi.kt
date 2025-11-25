package com.sanjeevduddela.data.api

import com.sanjeevduddela.data.model.MovieSearchResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface MovieApi {

    @GET("/")
    suspend fun fetchMoviesForQuery(
        @Query("apiKey") apiKey: String, @Query("s") query: String
    ): MovieSearchResponse
}
