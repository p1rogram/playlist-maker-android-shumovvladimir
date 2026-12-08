package com.example.playlistmaker.android.data.network

import com.example.playlistmaker.android.data.NetworkClient
import com.example.playlistmaker.android.data.dto.BaseResponse
import com.example.playlistmaker.android.data.dto.TracksSearchRequest
import com.example.playlistmaker.android.data.dto.TracksSearchResponse
import com.example.playlistmaker.android.data.local.Storage

class RetrofitNetworkClient(private val storage: Storage) : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return when (dto) {
            is TracksSearchRequest -> TracksSearchResponse(storage.tracksDto)
            else -> BaseResponse(400)
        }
    }
}
