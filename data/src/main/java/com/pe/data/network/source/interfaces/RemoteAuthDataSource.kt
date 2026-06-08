package com.pe.data.network.source.interfaces

import com.pe.common.model.platform.Result
import com.pe.data.network.base.BaseResponse
import com.pe.data.network.request.LogOutRequest
import com.pe.data.network.request.SignInRequest
import com.pe.data.network.response.DataAuthResponse

interface RemoteAuthDataSource {

    suspend fun signIn(
        signInRequest: SignInRequest
    ): Result<BaseResponse<DataAuthResponse?>>

    suspend fun logOut(
        logOutRequest: LogOutRequest
    )
}