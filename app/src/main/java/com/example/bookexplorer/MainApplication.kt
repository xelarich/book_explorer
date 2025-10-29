package com.example.bookexplorer

import android.app.Application
import com.example.bookexplorer.di.repositoryModule
import com.example.bookexplorer.di.viewModelModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin


class MainApplication : Application() {

    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@MainApplication)
            androidLogger()
            modules(viewModelModule, repositoryModule)
        }

    }
}
