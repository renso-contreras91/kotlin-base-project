package com.pe.authentication.screen.signin

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.pe.analytics.tracker.auth.AuthAnalytics
import com.pe.common.EMPTY_STRING
import com.pe.common.model.platform.Result
import com.pe.common.ui.enums.SnackbarEnum
import com.pe.common.ui.ext.toUiText
import com.pe.common.ui.uimodel.GlobalUiEvent
import com.pe.common.ui.uimodel.toDomain
import com.pe.common.ui.uimodel.toUi
import com.pe.domain.usecases.auth.SignInUseCase
import com.pe.domain.usecases.preference.PreferenceUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SignInViewModel @Inject constructor(
    private val signInUseCase: SignInUseCase,
    private val preferenceUseCase: PreferenceUseCase,
    private val authAnalytics: AuthAnalytics
) : ViewModel() {

    val email: MutableStateFlow<String> = MutableStateFlow(value = EMPTY_STRING)
    val password: MutableStateFlow<String> = MutableStateFlow(value = EMPTY_STRING)
    val rememberAccount: MutableStateFlow<Boolean> = MutableStateFlow(value = false)

    private val _isLoading = MutableStateFlow(value = false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _uiEvent = Channel<GlobalUiEvent>()
    val uiEvent = _uiEvent.receiveAsFlow()

    init {
        viewModelScope.launch(context = Dispatchers.IO) {
            val isRemember = preferenceUseCase.isRememberAccountOnce()
            rememberAccount.value = isRemember
            if (isRemember) {
                val savedEmail = preferenceUseCase.getEmailReactive().first()
                if (!savedEmail.isNullOrBlank()) {
                    email.value = savedEmail
                }
            }
        }
    }

    fun signIn() {
        viewModelScope.launch(context = Dispatchers.IO) {
            _isLoading.value = true
            val result = signInUseCase(
                email = email.value.trim(),
                password = password.value
            )
            when (result) {
                is Result.Success -> {
                    val dataAuth = result.response?.toUi() ?: run {
                        _isLoading.value = false
                        return@launch
                    }
                    if (rememberAccount.value) {
                        preferenceUseCase.saveEmail(
                            email = email.value.trim()
                        )
                    } else {
                        preferenceUseCase.deleteEmail()
                    }
                    preferenceUseCase.saveRememberAccount(
                        isChecked = rememberAccount.value
                    )
                    preferenceUseCase.saveAccessToken(
                        token = dataAuth.accessToken
                    )
                    preferenceUseCase.saveRefreshToken(
                        token = dataAuth.refreshToken
                    )
                    dataAuth.user?.let { user ->
                        preferenceUseCase.saveUser(user = user.toDomain())
                    }
                    authAnalytics.onLoginSuccess()
                    _uiEvent.send(
                        element = GlobalUiEvent.NavigateToHome
                    )
                }

                is Result.Failure -> {
                    _uiEvent.send(
                        element = GlobalUiEvent.ShowSnackbar(
                            message = result.exception.toUiText(),
                            type = SnackbarEnum.ERROR
                        )
                    )
                }
            }
            _isLoading.value = false
        }
    }
}
