package com.pe.yala.notifications

import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.content.ContextCompat
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage
import com.pe.common.ui.R
import com.pe.domain.usecases.preference.PreferenceUseCase
import com.pe.yala.MainActivity
import dagger.hilt.android.AndroidEntryPoint
import jakarta.inject.Inject
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.launch
import timber.log.Timber

@AndroidEntryPoint
class YalaMessagingService : FirebaseMessagingService() {

    @Inject
    lateinit var preferenceUseCase: PreferenceUseCase

    private val serviceScope = CoroutineScope(context = SupervisorJob() + Dispatchers.IO)

    companion object {
        const val EXTRA_NOTIFICATION_DESTINATION = "extra_notification_destination"
    }

    override fun onMessageReceived(remoteMessage: RemoteMessage) {
        if (remoteMessage.data.isNotEmpty()) {
            Timber.d(
                message = "Data payload: %s",
                remoteMessage.data
            )
        } else {
            Timber.d(message = "Data payload empty")
        }
        val title = remoteMessage.data["title"]
        val body = remoteMessage.data["body"]
        val destination = NotificationDestination.fromData(data = remoteMessage.data)
        showNotification(
            title = title,
            body = body,
            destination = destination
        )
    }

    private fun showNotification(
        title: String?,
        body: String?,
        destination: NotificationDestination?
    ) {
        val channelId = "yala_default_channel"
        val notificationManager = getSystemService(NOTIFICATION_SERVICE) as NotificationManager

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channel = NotificationChannel(
                /* id = */ channelId,
                /* name = */ "Notificaciones Yala",
                /* importance = */ NotificationManager.IMPORTANCE_DEFAULT
            )
            notificationManager.createNotificationChannel(channel)
        }

        val notification = NotificationCompat.Builder(this, channelId)
            .setContentTitle(title)
            .setContentText(body)
            .setSmallIcon(R.drawable.ic_notification)
            .setColor(ContextCompat.getColor(this, R.color.fcm_notification_color))
            .setAutoCancel(true)
            .setContentIntent(buildPendingIntent(destination = destination))
            .build()

        notificationManager.notify(System.currentTimeMillis().toInt(), notification)
    }

    private fun buildPendingIntent(
        destination: NotificationDestination?
    ): PendingIntent {
        val intent = Intent(
            /* packageContext = */ this,
            /* cls = */ MainActivity::class.java
        ).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_BROUGHT_TO_FRONT
            destination?.let {
                putExtra(
                    /* name = */ EXTRA_NOTIFICATION_DESTINATION,
                    /* value = */ it
                )
            }
        }
        return PendingIntent.getActivity(
            /* context = */ this,
            /* requestCode = */ 0,
            /* intent = */ intent,
            /* flags = */ PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
    }

    override fun onNewToken(token: String) {
        Timber.d(message = "New FCM token: %s", token)
        serviceScope.launch {
            preferenceUseCase.saveFcmToken(fmcToken = token)
        }
    }

    override fun onDestroy() {
        super.onDestroy()
        serviceScope.cancel()
    }
}

/*
{
  "message": {
    "token": "<device_token>",
    "topic": "todos_los_usuarios",
    "android": { "priority": "high" },
    "data": {
      "title": "Título aquí",
      "body": "Cuerpo aquí",
      "destination": "album_detail",
      "collection_id": "123"
    }
  }
}
 */