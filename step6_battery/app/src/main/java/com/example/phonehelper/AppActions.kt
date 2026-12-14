package com.example.phonehelper

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.provider.Settings
import android.widget.Toast

fun openApp(context: Context, app: AppItem) {
    val intent = context.packageManager.getLaunchIntentForPackage(app.packageName)
    if (intent == null) {  // 그사이 지워진 앱
        Toast.makeText(context, "${app.label}을(를) 열 수 없습니다", Toast.LENGTH_SHORT).show()
        return
    }
    context.startActivity(intent)
}

fun openAppInfo(context: Context, app: AppItem) {
    val uri = Uri.parse("package:${app.packageName}")
    context.startActivity(Intent(Settings.ACTION_APPLICATION_DETAILS_SETTINGS, uri))
}
