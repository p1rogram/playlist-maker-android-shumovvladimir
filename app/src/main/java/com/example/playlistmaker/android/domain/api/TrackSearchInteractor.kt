package com.example.playlistmaker.android.domain.api

import com.example.playlistmaker.android.domain.model.Track

interface TrackSearchInteractor {
    fun searchTracks(expression: String): List<Track>
}