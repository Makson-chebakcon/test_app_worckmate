package com.example.mainscreen.ui.event

sealed class MainUiEvent {
    object NavigateToBack: MainUiEvent()
    object NavigateToNext: MainUiEvent()
    object ErrorMessage: MainUiEvent()
}