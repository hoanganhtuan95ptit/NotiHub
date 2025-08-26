package com.tuanha.notification.manager

import android.app.Application
import android.content.Context

class App : Application() {

    override fun attachBaseContext(base: Context?) {
        super.attachBaseContext(base)
        share = this
    }

    companion object {

        lateinit var share: App
    }
}