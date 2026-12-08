package com.example.playlistmaker.android.ui.view_model

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.playlistmaker.android.domain.api.TracksRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.ensureActive
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class SearchViewModel(private val tracksRepository: TracksRepository) : ViewModel() {
    private val mutableState = MutableStateFlow<SearchState>(SearchState.Initial)
    val state: StateFlow<SearchState> = mutableState.asStateFlow()

    private var searchJob: Job? = null

    fun searchTracks(query: String) {
        val expression = query.trim()
        if (expression.isEmpty()) return

        searchJob?.cancel()
        mutableState.value = SearchState.Searching
        searchJob = viewModelScope.launch {
            mutableState.value = try {
                val foundList = withContext(Dispatchers.IO) {
                    tracksRepository.searchTracksContains(expression)
                }
                SearchState.Success(foundList)
            } catch (cancelled: CancellationException) {
                throw cancelled
            } catch (_: Exception) {
                ensureActive()
                SearchState.Fail
            }
        }
    }

    fun clearSearch() {
        searchJob?.cancel()
        mutableState.value = SearchState.Initial
    }
}
