package com.example.playlistmaker.android

import com.example.playlistmaker.android.data.NetworkClient
import com.example.playlistmaker.android.data.dto.BaseResponse
import com.example.playlistmaker.android.data.network.RetrofitNetworkClient
import com.example.playlistmaker.android.data.network.TracksRepositoryImpl
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class TracksRepositoryTest {
    private val repository = TracksRepositoryImpl(
        RetrofitNetworkClient(TracksRepositoryImpl.localTracks)
    )

    @Test
    fun findsByArtistIgnoringCase() = runBlocking {
        assertEquals(8, repository.searchTracksContains("beatles").size)
    }

    @Test
    fun findsByTitleAndFormatsDuration() = runBlocking {
        val track = repository.searchTracksContains("YESterDAY").single()
        assertEquals("Yesterday", track.trackName)
        assertEquals("02:05", track.trackTime)
    }

    @Test
    fun returnsEmptyListWhenNothingMatches() = runBlocking {
        assertTrue(repository.searchTracksContains("unknown song").isEmpty())
    }

    @Test(expected = IllegalStateException::class)
    fun invalidResponseIsAnError() {
        val failingClient = object : NetworkClient {
            override fun doRequest(dto: Any) = BaseResponse(500)
        }
        runBlocking { TracksRepositoryImpl(failingClient).searchTracksContains("Beatles") }
    }
}
