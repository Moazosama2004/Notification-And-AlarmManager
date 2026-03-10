package com.example.notification

import org.jetbrains.annotations.Async

interface AlarmService {
    fun schedule(item : AlarmItem)
    fun cancel(item : AlarmItem)
}