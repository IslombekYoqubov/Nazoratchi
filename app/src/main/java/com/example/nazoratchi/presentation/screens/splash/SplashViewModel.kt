package com.example.nazoratchi.presentation.screens.splash

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SplashViewModel @Inject constructor() : ViewModel() {

    private val _openLoginScreen = MutableSharedFlow<Unit>()
    val openLoginScreen: SharedFlow<Unit> = _openLoginScreen

    init {
        viewModelScope.launch {
            delay(2000)
            _openLoginScreen.emit(Unit)
        }
    }
}
