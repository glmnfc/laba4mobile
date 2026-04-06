package com.example.laba4.ui

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel

class CityUiViewModel : ViewModel() {
    private val _drawerShouldBeOpen = mutableStateOf(false)
    val drawerShouldBeOpen: MutableState<Boolean> = _drawerShouldBeOpen

    fun updateDrawerState(isOpen: Boolean) {
        _drawerShouldBeOpen.value = isOpen
    }
}
