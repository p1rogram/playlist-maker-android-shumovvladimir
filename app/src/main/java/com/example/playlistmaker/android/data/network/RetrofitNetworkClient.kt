package com.example.playlistmaker.android.data.network

import com.example.playlistmaker.android.data.NetworkClient
import com.example.playlistmaker.android.data.dto.BaseResponse
import com.example.playlistmaker.android.data.dto.TrackDto
import com.example.playlistmaker.android.data.dto.TracksSearchRequest
import com.example.playlistmaker.android.data.dto.TracksSearchResponse

class RetrofitNetworkClient(private val tracks: List<TrackDto>) : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return when (dto) {
            is TracksSearchRequest -> TracksSearchResponse(tracks)
            else -> BaseResponse(400)
        }
    }
}