package com.sanjeevduddela.newimdb.ui.presentation.screen

import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.sanjeevduddela.newimdb.R
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieEvent
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieState
import com.sanjeevduddela.newimdb.viewmodel.behavior.MovieUiState


@Composable
fun MovieScreen(
    modifier: Modifier = Modifier, query: String, uiState: MovieState, onEvent: (MovieEvent) -> Unit
) {
    Column(modifier) {
        SearchTextFieldComponent(
            Modifier
                .padding(horizontal = 4.dp)
                .fillMaxWidth(), query, onValueChanged = { query ->
                onEvent(MovieEvent.SearchQueryChanged(query))
            })

        Crossfade(uiState) { state ->
            when (state) {
                is MovieState.Empty -> EmptyComponent(Modifier.padding(top = 40.dp).fillMaxWidth(), state.text)
                is MovieState.Failure -> EmptyComponent(Modifier.padding(top = 40.dp).fillMaxWidth(), state.text)
                is MovieState.Loading -> LoadingComponent(Modifier)
                is MovieState.Success -> SuccessComponent(Modifier, state)
            }
        }

    }
}

@Composable
fun EmptyComponent(modifier: Modifier = Modifier, text: String) {
    Text(text, style = MaterialTheme.typography.labelLarge, modifier = modifier, textAlign = TextAlign.Center)
}

@Composable
fun SuccessComponent(modifier: Modifier = Modifier, uiState: MovieState.Success) {
    LazyVerticalGrid(GridCells.Fixed(2), contentPadding = PaddingValues(vertical = 20.dp)) {
        items(uiState.movies) { movie ->
            MovieItemComponent(Modifier.padding(vertical = 12.dp, horizontal = 4.dp), movie)
        }
    }
}

@Composable
fun LoadingComponent(modifier: Modifier = Modifier) {
    LazyVerticalGrid(GridCells.Fixed(2), contentPadding = PaddingValues(vertical = 20.dp)) {
        items(10) { movie ->
            ShimmerComponent(Modifier.padding(vertical = 12.dp, horizontal = 4.dp).fillMaxWidth().aspectRatio(1 / 1.3f))
        }
    }
}

@Composable
fun ShimmerComponent(modifier: Modifier = Modifier) {
    val transition = rememberInfiniteTransition()
    val animX by transition.animateFloat(
        0f, 1000f, infiniteRepeatable(tween(1000, easing = LinearEasing))
    )
    val startOffset = Offset(animX - 1000f, 0f)
    val endOffset = Offset(animX, 1000f)
    val shimmerColors = if (isSystemInDarkTheme()) listOf(
        Color(0xFF2C2C2C),
        Color(0xFF3A3A3A),
        Color(0xFF2C2C2C)
    ) else {
        listOf(Color(0xFFE0E0E0), Color(0xFFF5F5F5), Color(0xFFE0E0E0))
    }
    Box(modifier.background(Brush.linearGradient(shimmerColors, startOffset, endOffset), RoundedCornerShape(8.dp)))
}

@Composable
fun MovieItemComponent(modifier: Modifier = Modifier, movie: MovieUiState) {
    Column(modifier) {
        AsyncImage(
            movie.imgUrl,
            contentDescription = "poster",
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(1 / 1.3f)
                .background(Color.Gray.copy(0.1f), RoundedCornerShape(8.dp))
                .padding(8.dp)
                .clip(RoundedCornerShape(8.dp)),
            contentScale = ContentScale.Crop
        )
        Text(
            movie.title,
            style = MaterialTheme.typography.bodyMedium,
            modifier = Modifier.padding(top = 8.dp)
        )
        Text(
            movie.year,
            style = MaterialTheme.typography.bodySmall.copy(MaterialTheme.colorScheme.primary),
            modifier = Modifier.padding(top = 8.dp)
        )
    }
}

@Composable
fun SearchTextFieldComponent(
    modifier: Modifier = Modifier, query: String, onValueChanged: (String) -> Unit
) {
    TextField(value = query, onValueChange = onValueChanged, modifier = modifier, placeholder = {
        Text(stringResource(R.string.search_for_your_favorite_movies), style = MaterialTheme.typography.labelMedium)
    }, trailingIcon = {
        if (query.isNotBlank()) {
            IconButton(onClick = {
                onValueChanged("")
            }) {
                Icon(Icons.Default.Clear, contentDescription = "clear")
            }
        }
    })
}

@Preview(showBackground = true)
@Composable
private fun DefaultPreview() {
    MovieScreen(
        Modifier, "", MovieState.Success(
            listOf(
                MovieUiState(
                    id = "1", title = "Star Wars #1", year = "2000", imgUrl = ""
                ),
                MovieUiState(
                    id = "2", title = "Star Wars #2", year = "2000", imgUrl = ""
                ),
                MovieUiState(
                    id = "3", title = "Star Wars #3", year = "2000", imgUrl = ""
                ),
                MovieUiState(
                    id = "4", title = "Star Wars #4", year = "2000", imgUrl = ""
                ),
            )
        )
    ) {

    }
}