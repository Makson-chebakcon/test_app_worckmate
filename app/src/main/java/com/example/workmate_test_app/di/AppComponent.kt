package com.example.workmate_test_app.di

import android.content.Context
import com.example.mainscreen.di.MainFeatureInjector
import com.example.mainscreen.di.MainFeatureModule
import com.example.mainscreen.ui.MainFragment
import com.example.mainscreen.ui.vm.MainViewModelFactory
import dagger.BindsInstance
import dagger.Component
import javax.inject.Singleton


@Singleton
@Component(
    modules = [
        AppModule::class,
        MainFeatureModule::class,
    ]
)
interface AppComponent: MainFeatureInjector {

    override fun injectMain(fragment: MainFragment)

    fun mainViewModelFactory(): MainViewModelFactory

}