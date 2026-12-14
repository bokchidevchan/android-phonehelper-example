package com.example.phonehelper

// 안드로이드를 전혀 모르는 순수 Kotlin 함수라서 에뮬레이터 없이 테스트할 수 있습니다
fun filterApps(apps: List<AppItem>, query: String): List<AppItem> {
    val q = query.trim()
    if (q.isEmpty()) return apps
    return apps.filter { it.label.contains(q, ignoreCase = true) }
}
