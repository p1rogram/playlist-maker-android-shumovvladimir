package com.example.playlistmaker.android.domain.impl

import com.example.playlistmaker.android.domain.api.TrackSearchInteractor
import com.example.playlistmaker.android.domain.api.TracksRepository
import com.example.playlistmaker.android.domain.model.Track

class TrackSearchInteractorImpl(
    private val repository: TracksRepository
) : TrackSearchInteractor {

    override fun searchTracks(expression: String): List<Track> {
        return repository.searchTracks(expression)
    }
}