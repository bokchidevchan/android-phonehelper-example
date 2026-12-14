package com.example.phonehelper

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlin.random.Random

sealed interface AppsState {
    data object Loading : AppsState
    data class Success(val apps: List<AppItem>) : AppsState
    data class Error(val message: String) : AppsState
}

class MainViewModel : ViewModel() {
    var count by mutableIntStateOf(0)
        private set

    private val _apps = MutableStateFlow<AppsState>(AppsState.Loading)
    val apps: StateFlow<AppsState> = _apps

    init {
        Log.d("Helper", "ViewModel 생성")
        load()
    }

    fun plus() { count++ }

    fun load() {
        viewModelScope.launch {  // 화면이 아니라 ViewModel이 사는 동안 도는 코루틴
            _apps.value = AppsState.Loading
            delay(1000)  // 1초 걸리는 일이라고 칩니다. 화면은 멈추지 않습니다
            _apps.value = if (Random.nextInt(3) == 0) {
                AppsState.Error("불러오기 실패")  // 세 번에 한 번은 일부러 실패
            } else {
                AppsState.Success(listOf(AppItem("가짜 앱 1", "fake.one"), AppItem("가짜 앱 2", "fake.two")))
            }
        }
    }

    override fun onCleared() { Log.d("Helper", "ViewModel onCleared") }
}
