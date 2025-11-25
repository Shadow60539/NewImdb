package com.sanjeevduddela.data.model

import com.google.gson.annotations.SerializedName

data class MovieSearchResponse(
    @SerializedName("Response") val response: String? = null,
    @SerializedName("Search") val search: List<SearchDto>? = null,
    @SerializedName("totalResults") val totalResults: String? = null
)
