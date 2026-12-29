package io.github.vikie1.itono

import android.app.Application

class ItonoApplication: Application() {
    lateinit var container: AppContainer

    override fun onCreate() {
        super.onCreate()
        container = ItonoAppContainer(this)
    }
}