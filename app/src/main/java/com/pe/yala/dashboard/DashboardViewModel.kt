package com.pe.yala.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.google.firebase.messaging.FirebaseMessaging
import com.pe.common.NOTIFICATION_ALL_USERS
import com.pe.common.ui.enums.SystemTheme
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.domain.usecases.preference.PreferenceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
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
class DashboardViewModel @Inject constructor(
    private val preferenceUseCase: PreferenceUseCase
) : ViewModel() {

    init {
        viewModelScope.launch(context = Dispatchers.IO) {
            try {
                val existingToken = preferenceUseCase.getTokenFcmOnce()
                if (existingToken.isBlank()) {
                    val token = FirebaseMessaging.getInstance().token.await()
                    preferenceUseCase.saveFcmToken(fmcToken = token)
                }
                // Token garantizado, suscribirse al topic
                FirebaseMessaging.getInstance().subscribeToTopic(NOTIFICATION_ALL_USERS).await()
                Timber.d(message = "Suscrito al topic exitosamente")
            } catch (e: Exception) {
                CrashlyticsLogger.recordException(throwable = e)
                Timber.e(t = e)
            }
        }
    }

    val isDarkMode: StateFlow<Boolean?> =
        preferenceUseCase.getThemePreferenceReactive() // Flow<Int>
            .map { themeCode ->
                SystemTheme.isDarkTheme(
                    code = themeCode
                )
            }
            .distinctUntilChanged()
            //convierte un Flow en un StateFlow
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(
                    stopTimeoutMillis = 5_000
                ),
                initialValue = null
            )

    /*

     EQUIVALENTE A ESTO:

     private val _isDarkMode = MutableStateFlow<Boolean?>(value = null)
     val isDarkMode: StateFlow<Boolean?> = _isDarkMode.asStateFlow()

     init {
         getDarkTheme()
     }

     fun getDarkTheme() {
         viewModelScope.launch {
             preferenceUseCase.getUserReactive()
                 .collect { user ->
                     SystemTheme.isDarkTheme(
                         code = user?.themePreference,
                         callback = { isDarkMode ->
                             _isDarkMode.value = isDarkMode
                         }
                     )
                 }
         }
     }
     */
}