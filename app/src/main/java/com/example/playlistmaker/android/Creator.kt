package com.example.playlistmaker.android

import com.example.playlistmaker.android.data.network.RetrofitNetworkClient
import com.example.playlistmaker.android.data.network.TracksRepositoryImpl
import com.example.playlistmaker.android.domain.api.TrackSearchInteractor
import com.example.playlistmaker.android.domain.api.TracksRepository
import com.example.playlistmaker.android.domain.impl.TrackSearchInteractorImpl

object Creator {
    private fun getTracksRepository(): TracksRepository {
        return TracksRepositoryImpl(RetrofitNetworkClient())
    }

    fun provideTrackSearchInteractor(): TrackSearchInteractor {
        return TrackSearchInteractorImpl(getTracksRepository())
    }
}