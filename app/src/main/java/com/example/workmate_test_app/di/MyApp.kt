package com.example.workmate_test_app.di

import android.app.Application
import com.example.mainscreen.di.MainFeatureInjector
import com.example.mainscreen.ui.MainFragment

class MyApp : Application(), MainFeatureInjector {

    val appComponent: AppComponent by lazy {
        DaggerAppComponent.create()
    }

    override fun injectMain(fragment: MainFragment) {
        appComponent.injectMain(fragment)
    }
}