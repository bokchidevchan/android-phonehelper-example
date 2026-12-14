package com.example.phonehelper

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.os.IBinder
import android.util.Log
import androidx.core.app.NotificationCompat
import androidx.core.app.ServiceCompat
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class TimerService : Service() {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        val manager = getSystemService(NotificationManager::class.java)
        manager.createNotificationChannel(
            NotificationChannel("timer", "타이머", NotificationManager.IMPORTANCE_LOW))
        // 시작하고 5초 안에 알림을 띄워야 합니다
        ServiceCompat.startForeground(this, 1, notification(10),
            ServiceInfo.FOREGROUND_SERVICE_TYPE_DATA_SYNC)
        scope.launch {
            for (left in 10 downTo 1) {
                manager.notify(1, notification(left))
                delay(1000)
            }
            stopSelf()  // 다 세면 스스로 끝냅니다
        }
        return START_NOT_STICKY
    }

    private fun notification(left: Int) =
        NotificationCompat.Builder(this, "timer")
        .setSmallIcon(android.R.drawable.ic_lock_idle_alarm)
        .setContentTitle("남은 시간 ${left}초")
        .setOngoing(true)
        .build()

    override fun onDestroy() {
        scope.cancel()
        Log.d("Helper", "TimerService onDestroy")
        super.onDestroy()
    }
}

fun startTimer(context: Context) {
    val intent = Intent(context, TimerService::class.java)
    context.startForegroundService(intent)
}
