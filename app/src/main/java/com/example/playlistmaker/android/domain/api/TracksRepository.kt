package com.example.playlistmaker.android.domain.api

import com.example.playlistmaker.android.domain.model.Track

interface TracksRepository {
    suspend fun searchTracksContains(expression: String): List<Track>
}