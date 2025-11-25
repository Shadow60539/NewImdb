package com.sanjeevduddela.data.mapper

import com.sanjeevduddela.data.model.MovieSearchResponse
import com.sanjeevduddela.data.model.SearchDto
import com.sanjeevduddela.domain.entity.Movie

fun SearchDto.toDomain(): Movie {
    return Movie(
        id = imdbID.orEmpty(),
        title = Title.orEmpty(),
        year = Year.orEmpty(),
        imgUrl = Poster.orEmpty()
    )
}

fun MovieSearchResponse?.toDomain(): List<Movie> {
    // only map valid imdb ids
    return this?.search?.filter { !it.imdbID.isNullOrBlank() }?.map { it.toDomain() } ?: emptyList()
}
