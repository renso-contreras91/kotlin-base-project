package com.pe.data.network.remote.retrofit

import com.pe.common.utils.DeviceUtils.concatToken
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.data.network.remote.api.AuthApi
import com.pe.data.network.request.RefreshTokenRequest
import com.pe.data.network.session.SessionManager
import com.pe.domain.preferences.DataStorePreference
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import timber.log.Timber

class RefreshTokenAuthenticator(
    private val dataStorePreference: DataStorePreference,
    private val sessionManager: SessionManager,
    private val authApi: AuthApi
) : Authenticator {

    companion object {
        private const val MAX_RETRY_COUNT = 5
    }

    /**
     * Cuenta cuántas veces OkHttp ya reintentó este request
     * usando priorResponse encadenados.
     */
    private fun responseCount(
        response: Response
    ): Int {
        var result = 1
        var prior = response.priorResponse
        while (prior != null) {
            result++
            prior = prior.priorResponse
        }
        return result
    }

    override fun authenticate(
        route: Route?,
        response: Response
    ): Request? {
        // 1. Máximo 5 reintentos por request
        if (responseCount(response = response) >= MAX_RETRY_COUNT) {
            return null
        }

        // 2. Evitar bucle infinito si el que falla es el propio refresh
        if (response.request.url.encodedPath.endsWith(suffix = "auth/refresh")) {
            return null
        }

        // 3. Obtener refreshToken guardado
        val refreshToken = runBlocking {
            dataStorePreference.getRefreshTokenOnce()
        }

        if (refreshToken.isBlank()) {
            // No hay refreshToken => no se puede refrescar, devolver null
            return null
        }

        // 4. Llamar al endpoint /auth/refresh
        val refreshResponse = runBlocking {
            try {
                authApi.refresh(
                    refreshTokenRequest = RefreshTokenRequest(
                        refreshToken = refreshToken
                    )
                )
            } catch (e: Exception) {
                Timber.e(t = e)
                CrashlyticsLogger.recordException(throwable = e)
                null
            }
        } ?: return null

        if (!refreshResponse.isSuccessful) {
            // El refresh falló (401, 400, 500, etc.)
            if (refreshResponse.code() == 401) {
                // El refresh token ya no es válido
                runBlocking {
                    dataStorePreference.clearSession()
                    sessionManager.notifySessionExpired()
                }
            }
            return null
        }

        val body = refreshResponse.body() ?: return null
        val data = body.data ?: return null

        // Ajusta estos nombres a tu DataAuthResponse real
        val newAccessToken = data.accessToken
        val newRefreshToken = data.refreshToken

        if (newAccessToken.isNullOrBlank() || newRefreshToken.isNullOrBlank()) {
            return null
        }

        // 5. Guardar nueva sesión
        runBlocking {
            dataStorePreference.saveAccessToken(
                token = newAccessToken
            )
            dataStorePreference.saveRefreshToken(
                token = newRefreshToken
            )
        }

        // 6. Crear nuevo request con el accessToken actualizado
        return response.request.newBuilder()
            .header(
                name = "Authorization",
                value = concatToken(
                    tokenService = newAccessToken
                )
            )
            .build()
    }
}