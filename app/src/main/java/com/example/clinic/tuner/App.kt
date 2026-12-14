package com.example.clinic.tuner

import android.app.Application
import android.util.Log

class App : Application() {
    override fun onCreate() {
        super.onCreate()
        FaceSdk.start(this) { ok, message -> Log.i("clinic-score-tuning", "engine ready=$ok ($message)") }
    }
}
