package com.example.mainscreen.di

import androidx.lifecycle.ViewModelProvider
import com.example.mainscreen.ui.vm.MainViewModelFactory
import dagger.Binds
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class MainFeatureModule {

    @Provides
    @Singleton
    fun provideMainViewModel(): MainViewModelFactory{
        return MainViewModelFactory()
    }

}