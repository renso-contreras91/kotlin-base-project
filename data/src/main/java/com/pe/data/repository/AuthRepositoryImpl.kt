package com.pe.data.repository

import com.pe.common.model.domain.DataAuth
import com.pe.common.model.platform.FailureDataNullError
import com.pe.common.model.platform.Result
import com.pe.data.network.request.LogOutRequest
import com.pe.data.network.request.SignInRequest
import com.pe.data.network.response.DataAuthResponse
import com.pe.data.network.source.interfaces.MockDataSource
import com.pe.data.network.source.interfaces.RemoteAuthDataSource
import com.pe.domain.preferences.DataStorePreference
import com.pe.domain.repository.AuthRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.NonCancellable
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class AuthRepositoryImpl(
    private val remoteSource: RemoteAuthDataSource,
    private val mockDataSource: MockDataSource,
    private val dataStorePreference: DataStorePreference,
    private val appScope: CoroutineScope
) : AuthRepository {

    override suspend fun signIn(
        email: String?,
        password: String?
    ): Result<DataAuth> {
        return when (
            val result = remoteSource.signIn(
                signInRequest = SignInRequest(
                    email = email,
                    password = password
                )
            )
        ) {
            is Result.Success -> {
                result.response?.data?.let {
                    val dataAuth = DataAuthResponse.toDataAuth(
                        response = it
                    )
                    if (dataAuth.isDataAuthValidated()) {
                        Result.Success(response = dataAuth)
                    } else {
                        Result.Failure(exception = FailureDataNullError())
                    }
                } ?: run {
                    Result.Failure(exception = FailureDataNullError())
                }
            }

            is Result.Failure -> {
                result
            }
        }
    }

    //Es fire-and-forget
    override fun logOut(): Job = appScope.launch {
        try {
            val refresh = runCatching {
                dataStorePreference.getRefreshTokenOnce()
            }.getOrNull()
            if (!refresh.isNullOrBlank()) {
                runCatching {
                    remoteSource.logOut(
                        logOutRequest = LogOutRequest(
                            refreshToken = refresh
                        )
                    )
                }
            }
        } finally {
            // Limpieza local garantizada
            withContext(context = NonCancellable) {
                dataStorePreference.clearSession()
            }
        }
    }
}