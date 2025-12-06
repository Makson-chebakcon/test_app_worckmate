package com.example.mainscreen.ui.vm

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mainscreen.ui.event.MainStateScreen
import com.example.mainscreen.ui.event.MainUiEvent
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch

class MainViewModel: ViewModel(){

    private var _state = MutableStateFlow<MainStateScreen>(MainStateScreen.Сalmness)
    var state: MutableStateFlow<MainStateScreen> = _state

    private var _events = Channel<MainUiEvent>(Channel.Factory.BUFFERED)
    var events = _events.receiveAsFlow()

    private var _genderData = MutableLiveData<String?>()
    var genderData: LiveData<String?> = _genderData

    private var _countyData = MutableLiveData<String?>()
    var countyData: LiveData<String?> = _countyData

    fun sendEvent(event: MainUiEvent) {
        if ((genderData.value.isNullOrEmpty() && countyData.value.isNullOrEmpty()) && state == MainUiEvent.NavigateToNext){
            viewModelScope.launch {
                _events.send(MainUiEvent.ErrorMessage)
            }
        }
        else {
            viewModelScope.launch {
                _events.send(event)
            }
        }
    }

    fun updateGender(gender: String) {
        _genderData.value = gender
    }

    fun updateCountry(country: String) {
        _countyData.value = country
    }


}