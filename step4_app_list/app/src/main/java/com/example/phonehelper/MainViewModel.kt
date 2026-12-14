package com.example.phonehelper

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.setValue
import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

sealed interface AppsState {
    data object Loading : AppsState
    data class Success(val apps: List<AppItem>) : AppsState
    data class Error(val message: String) : AppsState
}

class MainViewModel(app: Application) : AndroidViewModel(app) {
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
            _apps.value = try {
                AppsState.Success(AppRepository.load(getApplication()))
            } catch (e: Exception) {
                AppsState.Error(e.message ?: "불러오기 실패")
            }
        }
    }

    override fun onCleared() { Log.d("Helper", "ViewModel onCleared") }
}
