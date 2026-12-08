package com.example.playlistmaker.android.data.network

import com.example.playlistmaker.android.data.NetworkClient
import com.example.playlistmaker.android.data.dto.TracksSearchRequest
import com.example.playlistmaker.android.data.dto.TracksSearchResponse
import com.example.playlistmaker.android.domain.api.TracksRepository
import com.example.playlistmaker.android.domain.model.Track
import java.util.Locale

class TracksRepositoryImpl(
    private val networkClient: NetworkClient
) : TracksRepository {

    override fun searchTracks(expression: String): List<Track> {
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        return if (response.resultCode == 200) {
            (response as TracksSearchResponse).results.map {
                val seconds = it.trackTimeMillis / 1000
                val minutes = seconds / 60
                val trackTime = String.format(Locale.getDefault(), "%02d:%02d", minutes, seconds % 60)
                Track(it.id, it.trackName, it.artistName, trackTime)
            }
        } else {
            emptyList()
        }
    }
}