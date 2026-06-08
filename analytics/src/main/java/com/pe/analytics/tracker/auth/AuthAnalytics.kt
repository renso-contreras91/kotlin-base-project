package com.pe.analytics.tracker.auth

import com.google.firebase.analytics.FirebaseAnalytics
import com.pe.analytics.BaseAnalytics
import com.pe.domain.preferences.DataStorePreference
import javax.inject.Inject

class AuthAnalytics @Inject constructor(
    dataStorePreference: DataStorePreference,
    firebaseAnalytics: FirebaseAnalytics
) : BaseAnalytics(
    dataStorePreference = dataStorePreference,
    firebaseAnalytics = firebaseAnalytics
) {
    suspend fun onAppStart() {
        if (!isEnabledAnalytics()) {
            return
        }
        sendProperties()
    }

    suspend fun onLoginSuccess() {
        if (!isEnabledAnalytics()) {
            return
        }
        sendProperties()
    }

    suspend fun onLogout() {
        if (!isEnabledAnalytics()) {
            return
        }
        sendProperties()
    }
}