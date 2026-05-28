package com.example.goldapp

import android.app.Application
import com.example.goldapp.Data.DataModule.datamodule
import com.example.goldapp.Domain.DomainModule.domainmodule
import com.example.goldapp.Presentation.UIModule.uiModule
import io.ktor.http.ContentType
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class BaseClass : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@BaseClass)
            modules(datamodule, domainmodule, uiModule) // your modules
        }
    }
}