package com.pe.yala.notifications

import androidx.compose.runtime.Stable

@Stable
data class PendingNotification(
    val id: Long = System.currentTimeMillis(),
    val destination: NotificationDestination
)