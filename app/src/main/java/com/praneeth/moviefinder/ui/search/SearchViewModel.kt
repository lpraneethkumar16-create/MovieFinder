package com.praneeth.moviefinder.ui.search

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.praneeth.moviefinder.domain.common.DataResult
import com.praneeth.moviefinder.domain.usecase.SearchMoviesUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val searchMovies : SearchMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SearchUiState())
    val uiState: StateFlow<SearchUiState> = _uiState.asStateFlow()

    private var searchJob: Job? = null

    init {
        searchJob = viewModelScope.launch {
            search(_uiState.value.query)
        }
    }

    fun onQueryChange(newQuery: String) {
        _uiState.update { it.copy(query = newQuery) }
        // cancel the previous wait/search
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            // debounce wait
            delay(500)
            search(newQuery)
        }
    }


    private suspend fun search(searchQuery: String) {
        _uiState.update { it.copy(isLoading = true, error = null) }
        when (val res = searchMovies.invoke(searchQuery, 1)) {
            is DataResult.Success -> {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        movies = res.movies,
                    )
                }
            }

            is DataResult.Failure -> {
                _uiState.update {
                    it.copy(
                        isLoading = false,
                        movies = emptyList(),
                        error = res.reason
                    )
                }
            }
        }
    }
}