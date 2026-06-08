package com.pe.analytics

import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import com.pe.analytics.utils.ConstantFirebaseAnalytics
import com.pe.analytics.utils.putStringAnalytics
import com.pe.analytics.utils.resizeEventKeyToFirebase
import com.pe.analytics.utils.setUserPropertyAnalytics
import com.pe.common.utils.DeviceUtils
import com.pe.domain.preferences.DataStorePreference

open class BaseAnalytics(
    private val dataStorePreference: DataStorePreference,
    private val firebaseAnalytics: FirebaseAnalytics
) {
    protected fun isEnabledAnalytics(): Boolean {
        return !DeviceUtils.isDebug()
    }

    private suspend fun getUserId(): String? {
        return dataStorePreference.getUserOnce()?.id
    }

    private suspend fun resolveUserId(): String {
        return getUserId()?.takeIf { it.isNotBlank() }
            ?: ConstantFirebaseAnalytics.ANONYMOUS
    }

    protected suspend fun sendEvent(
        name: String,
        params: Bundle
    ) {
        params.putStringAnalytics(
            ConstantFirebaseAnalytics.USER_ID,
            resolveUserId()
        )
        firebaseAnalytics.logEvent(
            resizeEventKeyToFirebase(phrase = name),
            params
        )
    }

    protected suspend fun sendScreen(
        screenName: String,
        screenClass: String,
        params: Bundle
    ) {
        params.putStringAnalytics(
            ConstantFirebaseAnalytics.USER_ID,
            resolveUserId()
        )
        params.putStringAnalytics(
            FirebaseAnalytics.Param.SCREEN_NAME,
            screenName
        )
        params.putStringAnalytics(
            FirebaseAnalytics.Param.SCREEN_CLASS,
            screenClass
        )
        firebaseAnalytics.logEvent(
            FirebaseAnalytics.Event.SCREEN_VIEW,
            params
        )
    }

    protected suspend fun sendProperties() {
        val userId = getUserId()
        if (!userId.isNullOrBlank()) {
            firebaseAnalytics.setUserPropertyAnalytics(
                ConstantFirebaseAnalytics.USER_ID,
                userId
            )
        } else {
            firebaseAnalytics.setUserPropertyAnalytics(
                ConstantFirebaseAnalytics.USER_ID,
                ConstantFirebaseAnalytics.ANONYMOUS
            )
        }
    }
}