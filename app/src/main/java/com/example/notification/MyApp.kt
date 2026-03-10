package com.example.notification

import android.app.Application
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.annotation.RequiresApi

class MyApp : Application() {
    override fun onCreate() {
        super.onCreate()
        createNorificationChannel()
    }


    private fun createNorificationChannel() {
         if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
             val channel =  NotificationChannel(
                "channel_id",
                "Channel",
                NotificationManager.IMPORTANCE_DEFAULT
            )
            channel.description = "Explain little about the channel for user to understand"
             val notificationManager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
             notificationManager.createNotificationChannel(channel)

        }
    }
}