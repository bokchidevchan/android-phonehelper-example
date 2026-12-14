package com.example.phonehelper

import android.Manifest
import android.os.Build
import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.d("Helper", "Activity onCreate")
        if (Build.VERSION.SDK_INT >= 33) {  // 안드로이드 13부터 알림 권한을 묻습니다
            requestPermissions(arrayOf(Manifest.permission.POST_NOTIFICATIONS), 0)
        }
        setContent { MaterialTheme { HelperScreen() } }
    }

    override fun onDestroy() {
        super.onDestroy()
        Log.d("Helper", "Activity onDestroy")
    }
}
