package com.example.phonehelper

import androidx.compose.foundation.combinedClickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun HelperScreen(vm: MainViewModel = viewModel()) {
    val state by vm.apps.collectAsStateWithLifecycle()
    var query by rememberSaveable { mutableStateOf("") }
    val context = LocalContext.current

    Column(Modifier.fillMaxSize().safeDrawingPadding().padding(16.dp)) {
        Text("내 폰 도우미", style = MaterialTheme.typography.headlineSmall)
        BatteryText()
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { vm.plus() }) { Text("누른 횟수 ${vm.count}") }
            Button(onClick = { startTimer(context) }) { Text("10초 타이머") }
        }
        OutlinedTextField(query, { query = it }, label = { Text("앱 찾기") })
        when (val s = state) {
            AppsState.Loading -> Text("불러오는 중...")
            is AppsState.Error -> Button(onClick = { vm.load() }) { Text("${s.message}. 다시 시도") }
            is AppsState.Success -> AppList(filterApps(s.apps, query))
        }
    }
}

@Composable
fun AppList(apps: List<AppItem>) {
    val context = LocalContext.current
    LazyColumn {
        items(apps) { app ->
            Text(
                app.label,
                Modifier.fillMaxWidth()
                    .combinedClickable(
                        onClick = { openApp(context, app) },  // 누르면 그 앱 열기
                        onLongClick = { openAppInfo(context, app) },  // 길게 누르면 앱 정보
                    )
                    .padding(vertical = 12.dp),
            )
        }
    }
}
