package com.example.playlistmaker.android.ui.view_model

import com.example.playlistmaker.android.domain.model.Track

sealed interface SearchState {
    data object Initial : SearchState
    data object Searching : SearchState
    data class Success(val foundList: List<Track>) : SearchState
    data object Fail : SearchState
}