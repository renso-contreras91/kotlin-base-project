package com.pe.common.utils.firebase

import com.google.firebase.crashlytics.FirebaseCrashlytics

private fun getInstanceCrash(): FirebaseCrashlytics {
    return FirebaseCrashlytics.getInstance()
}

object CrashlyticsLogger {
    fun log(message: String) = FirebaseCrashlytics.getInstance().log(message)
    fun recordException(throwable: Throwable) = FirebaseCrashlytics.getInstance().recordException(throwable)
}

fun setCrashCollectionEnabled(isEnabled: Boolean) {
    return getInstanceCrash().setCrashlyticsCollectionEnabled(isEnabled)
}