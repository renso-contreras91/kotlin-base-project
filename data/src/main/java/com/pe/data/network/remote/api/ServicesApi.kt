package com.pe.data.network.remote.api

import com.pe.data.network.base.BaseResponse
import com.pe.data.network.request.LogOutRequest
import com.pe.data.network.request.RefreshTokenRequest
import com.pe.data.network.request.SignInRequest
import com.pe.data.network.response.DataAuthResponse
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.Headers
import retrofit2.http.POST

interface AuthApi { //AuthPublicApi sin token y AuthSecureApi con token
    @Headers(
        "X-Retry-Enabled: true",
        "X-Retry-Count: 1"
    )
    @POST(value = "auth/login")
    suspend fun signIn(
        @Body signInRequest: SignInRequest
    ): Response<BaseResponse<DataAuthResponse?>>

    @POST(value = "auth/logout")
    suspend fun logOut(
        @Body logOutRequest: LogOutRequest
    ): Response<BaseResponse<Any?>>

    @POST(value = "auth/refresh")
    suspend fun refresh(
        @Body refreshTokenRequest: RefreshTokenRequest
    ): Response<BaseResponse<DataAuthResponse?>>
}