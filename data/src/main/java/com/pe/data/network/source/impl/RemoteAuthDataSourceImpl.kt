package com.pe.data.network.source.impl

import com.pe.common.model.platform.Result
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.data.network.base.BaseResponse
import com.pe.data.network.remote.api.AuthApi
import com.pe.data.network.remote.retrofit.NetworkHandler
import com.pe.data.network.request.LogOutRequest
import com.pe.data.network.request.SignInRequest
import com.pe.data.network.response.DataAuthResponse
import com.pe.data.network.source.interfaces.RemoteAuthDataSource
import java.util.concurrent.CancellationException

class RemoteAuthDataSourceImpl(
    private val api: AuthApi,
    private val networkHandler: NetworkHandler
) : RemoteAuthDataSource {

    override suspend fun signIn(
        signInRequest: SignInRequest
    ): Result<BaseResponse<DataAuthResponse?>> {
        return networkHandler.handleServerResponse {
            api.signIn(
                signInRequest = signInRequest
            )
        }
    }

    override suspend fun logOut(
        logOutRequest: LogOutRequest
    ) {
        // Si no te importa la respuesta, no hace falta chequear body
        try {
            api.logOut(
                logOutRequest = logOutRequest
            )
        } catch (e: CancellationException) {
            throw e // respeta la cancelación
        } catch (e: Exception) {
            // Log, pero no propagas si no te importa el resultado
            CrashlyticsLogger.recordException(throwable = e)
        }
    }
}