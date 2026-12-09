package com.example.playlistmaker.android.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.android.domain.api.TracksRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class SearchViewModel(private val tracksRepository: TracksRepository) : ViewModel() {
    private val mutableState = MutableStateFlow<SearchState>(SearchState.Initial)
    val state: StateFlow<SearchState> = mutableState.asStateFlow()

    private val mutableQuery = MutableStateFlow("")
    val query: StateFlow<String> = mutableQuery.asStateFlow()

    private var searchJob: Job? = null

    fun updateQuery(query: String) {
        mutableQuery.value = query
    }

    fun searchTracks(query: String) {
        val expression = query.trim()
        if (expression.isEmpty()) return

        searchJob?.cancel()
        mutableState.value = SearchState.Searching
        searchJob = viewModelScope.launch {
            mutableState.value = try {
                SearchState.Success(tracksRepository.searchTracksContains(expression))
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                SearchState.Fail
            }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        mutableQuery.value = ""
        mutableState.value = SearchState.Initial
    }
}
