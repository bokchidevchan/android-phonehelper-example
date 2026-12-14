package com.example.phonehelper

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun HelperScreen() {
    var count by remember { mutableIntStateOf(0) }  // 값이 바뀌면 화면을 다시 그립니다

    Column(Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp)) {
        Text("내 폰 도우미", style = MaterialTheme.typography.headlineSmall)
        Button(onClick = { count++ }) { Text("누른 횟수 $count") }
    }
}
