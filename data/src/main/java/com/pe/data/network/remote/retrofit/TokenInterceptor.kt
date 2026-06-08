package com.pe.data.network.remote.retrofit

import com.pe.common.utils.DeviceUtils
import com.pe.common.utils.DeviceUtils.concatToken
import com.pe.domain.preferences.DataStorePreference
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response
import timber.log.Timber

class TokenInterceptor(
    private val dataStorePreference: DataStorePreference
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val accessToken = runBlocking {
            dataStorePreference.getAccessTokenOnce()
        }
        Timber.tag(tag = "HEADER-SERVICE-TOKEN").i(message = accessToken)
        var request = chain.request()
        request = request.newBuilder()
            .addHeader(
                name = "Content-Type",
                value = "application/json"
            )
            .addHeader(
                name = "Accept",
                value = "application/json"
            )
            .addHeader(
                name = "Authorization",
                value = concatToken(
                    tokenService = accessToken
                )
            )
            .addHeader(
                name = "App-Version-Name",
                value = DeviceUtils.getVersionName()
            )
            .addHeader(
                name = "App-Version-Code",
                value = DeviceUtils.getVersionCode().toString()
            )
            .addHeader(
                name = "App-Os",
                value = DeviceUtils.getOS()
            )
            .build()
        return chain.proceed(request)
    }
}