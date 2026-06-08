package com.pe.yala.launcher.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.messaging.FirebaseMessaging
import com.pe.analytics.tracker.auth.AuthAnalytics
import com.pe.common.NOTIFICATION_ALL_USERS
import com.pe.common.model.domain.User
import com.pe.common.ui.enums.SystemTheme
import com.pe.domain.usecases.auth.LogOutUseCase
import com.pe.domain.usecases.preference.PreferenceUseCase
import com.pe.yala.notifications.NotificationDestination
import com.pe.yala.notifications.PendingNotification
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import kotlinx.coroutines.tasks.await
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class LauncherViewModel @Inject constructor(
    private val authAnalytics: AuthAnalytics,
    private val logOutUseCase: LogOutUseCase,
    private val preferenceUseCase: PreferenceUseCase
) : ViewModel(),
    LauncherContract {

    private val _pendingNotificationDestination = MutableStateFlow<PendingNotification?>(value = null)
    val pendingNotificationDestination: StateFlow<PendingNotification?> = _pendingNotificationDestination

    val isDarkMode: StateFlow<Boolean?> =
        preferenceUseCase.getThemePreferenceReactive()
            .map { themeCode ->
                SystemTheme.isDarkTheme(
                    code = themeCode
                )
            }
            .distinctUntilChanged()
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(
                    stopTimeoutMillis = 5_000
                ),
                initialValue = null
            )

    init {
        viewModelScope.launch(context = Dispatchers.IO) {
            authAnalytics.onAppStart()
        }
        viewModelScope.launch(context = Dispatchers.IO) {
            try {
                FirebaseMessaging.getInstance().subscribeToTopic(NOTIFICATION_ALL_USERS).await()
                Timber.d(message = "Suscrito al topic exitosamente")
            } catch (e: Exception) {
                Timber.e(t = e)
            }
        }
    }

    fun setPendingNotificationDestination(
        destination: NotificationDestination
    ) {
        _pendingNotificationDestination.value = PendingNotification(destination = destination)
    }

    fun consumePendingNotificationDestination() {
        _pendingNotificationDestination.value = null
    }

    fun logOut() {
        val job = logOutUseCase()
        viewModelScope.launch(context = Dispatchers.IO) {
            job.join()
            authAnalytics.onLogout()
        }
    }

    override suspend fun getUser(): User? {
        return preferenceUseCase.getUserOnce()
    }
}
