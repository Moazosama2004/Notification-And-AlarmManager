package com.example.notification

import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat.getSystemService

class NotificationService(
    private val context: Context
) {

    val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager


    fun sendNotification() {
        val notification = NotificationCompat.Builder(context , "channel_id")
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle("New attractions")
            .setContentText("We found a new attractions, you might like it!")
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .build()
        notificationManager.notify(1,notification)

    }
}