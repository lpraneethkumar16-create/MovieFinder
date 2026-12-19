package com.praneeth.moviefinder.ui.search

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.praneeth.moviefinder.R
import com.praneeth.moviefinder.domain.common.ErrorType

@Composable
fun SearchScreen(
    onMovieClick: (String) -> Unit,
    viewModel: SearchViewModel = hiltViewModel()
) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()

    Column(Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        OutlinedTextField(
            value = state.query,
            onValueChange = viewModel::onQueryChange,
            label = { Text(stringResource(R.string.search_hint)) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(Modifier.height(12.dp))
        when {
            state.isLoading -> Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                CircularProgressIndicator()
            }

            state.error != null -> Box(
                Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text(stringResource(state.error!!.messageRes()))
            }

            else -> LazyColumn {
                items(state.movies, key = { it.id }) { movie ->
                    Text(
                        "${movie.title} (${movie.year})",
                        modifier = Modifier.clickable { onMovieClick(movie.id) }
                    )
                }
            }
        }
    }
}

private fun ErrorType.messageRes(): Int = when (this) {
    ErrorType.NO_INTERNET -> R.string.error_no_internet
    ErrorType.INVALID_API_KEY -> R.string.error_invalid_api_key
    ErrorType.NOT_FOUND -> R.string.error_not_found
    ErrorType.UNKNOWN -> R.string.error_unknown
}