package com.example.playlistmaker.android.data.di

import com.example.playlistmaker.android.data.NetworkClient
import com.example.playlistmaker.android.data.local.Storage
import com.example.playlistmaker.android.data.network.RetrofitNetworkClient
import com.example.playlistmaker.android.data.network.TracksRepositoryImpl
import com.example.playlistmaker.android.domain.api.TracksRepository
import org.koin.dsl.module

val repositoryModule = module {
    factory { Storage() }
    factory<NetworkClient> { RetrofitNetworkClient(get()) }
    factory<TracksRepository> { TracksRepositoryImpl(get()) }
}
