package com.example.mainscreen.ui.event

sealed class MainStateScreen {
    object Сalmness: MainStateScreen()
    object Error: MainStateScreen()

}