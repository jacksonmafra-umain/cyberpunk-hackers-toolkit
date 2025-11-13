package com.umain.cyberpunk

import android.app.Application
import com.umain.cyberpunk.di.appModule
import org.koin.android.ext.koin.androidContext
import org.koin.android.ext.koin.androidLogger
import org.koin.core.context.startKoin

class CyberpunkApp : Application() {
    override fun onCreate() {
        super.onCreate()
        startKoin {
            androidLogger()
            androidContext(this@CyberpunkApp)
            modules(appModule)
        }
    }
}
