package com.example.notification

import android.content.BroadcastReceiver
import android.content.Context
import androidx.core.app.NotificationCompat
import android.app.NotificationManager
import android.content.Intent
import android.media.RingtoneManager


class AlarmReciever: BroadcastReceiver() {

    override fun onReceive(context: Context, intent: Intent?) {
        val message = intent?.getStringExtra("Message") ?: return
        println("Alarm Triggered : $message")
        showNotification(context)

    }

    private fun showNotification(context: Context) {   // ✅ receives context
        val notification = NotificationCompat.Builder(context,  "alarm_channel_v2")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("Hello world")
            .setContentText("This is a description")// ✅ Sticky - cannot be swiped away
            .setOngoing(true)

            // ✅ Highest priority - shows as heads-up popup
            .setPriority(NotificationCompat.PRIORITY_MAX)

            // ✅ Alarm sound
            .setSound(RingtoneManager.getDefaultUri(RingtoneManager.TYPE_ALARM))

            // ✅ Vibration pattern (wait, vibrate, wait, vibrate)
            .setVibrate(longArrayOf(0, 500, 200, 500))
            .setOngoing(true)

            .build()

        val notificationManager = context.getSystemService(
            Context.NOTIFICATION_SERVICE
        ) as NotificationManager

        notificationManager.notify(1, notification)
    }
}