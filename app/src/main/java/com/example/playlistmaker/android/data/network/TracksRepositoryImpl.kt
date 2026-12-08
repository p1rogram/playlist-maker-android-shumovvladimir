package com.example.playlistmaker.android.data.network

import com.example.playlistmaker.android.data.NetworkClient
import com.example.playlistmaker.android.data.dto.TrackDto
import com.example.playlistmaker.android.data.dto.TracksSearchRequest
import com.example.playlistmaker.android.data.dto.TracksSearchResponse
import com.example.playlistmaker.android.domain.api.TracksRepository
import com.example.playlistmaker.android.domain.model.Track
import java.util.Locale
import kotlinx.coroutines.delay

class TracksRepositoryImpl(private val networkClient: NetworkClient) : TracksRepository {
    override suspend fun searchTracksContains(expression: String): List<Track> {
        delay(3000)
        val response = networkClient.doRequest(TracksSearchRequest(expression))
        check(response is TracksSearchResponse && response.resultCode == 200)

        return response.results
            .filter { dto ->
                dto.trackName.contains(expression, ignoreCase = true) ||
                    dto.artistName.contains(expression, ignoreCase = true)
            }
            .map { dto ->
                val seconds = dto.trackTimeMillis / 1000
                val trackTime = String.format(Locale.ROOT, "%02d:%02d", seconds / 60, seconds % 60)
                Track(dto.id, dto.trackName, dto.artistName, trackTime)
            }
    }

    companion object {
        private const val ARTIST = "The Beatles"

        internal val localTracks = listOf(
            TrackDto(1, "Yesterday", ARTIST, 125000),
            TrackDto(2, "Hey Jude", ARTIST, 431000),
            TrackDto(3, "Let It Be", ARTIST, 243000),
            TrackDto(4, "Come Together", ARTIST, 259000),
            TrackDto(5, "Here Comes the Sun", ARTIST, 185000),
            TrackDto(6, "Something", ARTIST, 183000),
            TrackDto(7, "Help!", ARTIST, 138000),
            TrackDto(8, "All You Need Is Love", ARTIST, 230000),
        )
    }
}