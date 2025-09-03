package com.example.composeapplication.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    // Don't initialize with empty string otherwise it will clear the TextField on recomposition
    // val textFieldState = MutableLiveData<String>("")
    val textFieldState = MutableLiveData<String>()

    fun onTextFieldValueChange(newValue: String) {
        textFieldState.value = newValue
    }
}
