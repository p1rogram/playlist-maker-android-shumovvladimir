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
        internal val tracksDto = listOf<TrackDto>(
            TrackDto(1, "Yesterday (Remastered 2009)", "The Beatles", 125000L),
            TrackDto(2, "Here Comes The Sun (Remastered...)", "The Beatles", 187000L),
            TrackDto(3, "No Reply", "The Beatles", 152000L),
            TrackDto(4, "Let It Be", "The Beatles", 243000L),
            TrackDto(5, "Girl", "The Beatles", 138000L),
            TrackDto(6, "Michelle", "The Beatles", 167000L),
            TrackDto(7, "Eleanor Rigby", "The Beatles", 198000L),
            TrackDto(8, "Come Together", "The Beatles", 259000L)
        )
    }
}
