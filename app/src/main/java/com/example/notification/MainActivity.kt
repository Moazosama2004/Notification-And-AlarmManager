package com.example.notification

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.notification.ui.theme.NotificationTheme
import java.time.LocalDateTime
import kotlin.contracts.contract

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val alarm = AndroidAlarmManager(this)
        var alarmItem : AlarmItem? = null
        setContent {
            NotificationTheme {
                var secondsTexts by remember { mutableStateOf("") }
                var message by remember { mutableStateOf("") }


                Column(
                    modifier = Modifier.fillMaxSize().padding(16.dp),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    OutlinedTextField(
                        value = secondsTexts,
                        onValueChange = {
                            secondsTexts = it
                        }

                    )

                    OutlinedTextField(
                        value = message,
                        onValueChange = {
                            message = it
                        }

                    )


                    Row(

                        horizontalArrangement = Arrangement.Center
                    ) {
                        Button(
                            onClick = {
                                alarmItem = AlarmItem(
                                    time = LocalDateTime.now()
                                        .plusSeconds(secondsTexts.toLong()),
                                    message = message
                                )

                                alarmItem?.let(
                                    alarm::schedule
                                )

                            }
                        ) {
                            Text(
                                text = "Schdule"
                            )
                        }

                        Button(
                            onClick = {
                                alarmItem?.let(
                                    alarm::cancel
                                )
                            }
                        ) {
                            Text(
                                text = "Cancel"
                            )
                        }
                    }
                }

            }
        }
    }
}

// 1. Define item of Alarm {done}
// 2. Define Alarm Service
// 3. Define BroadCast
// 4. Use it in ui