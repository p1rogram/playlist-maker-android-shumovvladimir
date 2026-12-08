package com.example.playlistmaker.android

import android.app.Application
import com.example.playlistmaker.android.data.di.repositoryModule
import com.example.playlistmaker.android.ui.view_model.SearchViewModel
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.startKoin
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

class MyApplication : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidContext(this@MyApplication)
            modules(repositoryModule, viewModelModule)
        }
    }
}

private val viewModelModule = module {
    viewModel { SearchViewModel(get()) }
}