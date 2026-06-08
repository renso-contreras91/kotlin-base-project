package com.pe.data.network.remote.retrofit

import com.pe.common.utils.DeviceUtils
import okhttp3.Interceptor
import okhttp3.Response

class HeaderInterceptor() : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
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