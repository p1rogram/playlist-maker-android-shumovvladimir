package com.example.playlistmaker.android.data.network

import com.example.playlistmaker.android.data.NetworkClient
import com.example.playlistmaker.android.data.dto.BaseResponse
import com.example.playlistmaker.android.data.dto.TracksSearchResponse

class RetrofitNetworkClient : NetworkClient {
    override fun doRequest(dto: Any): BaseResponse {
        return TracksSearchResponse(listOf())
    }
}