package com.example.phonehelper

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class MainViewModel : ViewModel() {
    var count by mutableIntStateOf(0)
        private set

    init { Log.d("Helper", "ViewModel 생성") }

    fun plus() { count++ }

    override fun onCleared() { Log.d("Helper", "ViewModel onCleared") }
}
