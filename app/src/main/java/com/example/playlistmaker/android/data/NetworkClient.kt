package com.example.playlistmaker.android.data

import com.example.playlistmaker.android.data.dto.BaseResponse

interface NetworkClient {
    fun doRequest(dto: Any): BaseResponse
}