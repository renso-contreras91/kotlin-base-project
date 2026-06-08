package com.pe.data.network.remote.retrofit

import okhttp3.Authenticator
import okhttp3.Interceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    private const val CONNECT_TIMEOUT_S = 20L // holgado para redes lentas
    private const val READ_TIMEOUT_S = 50L // I/O amplio
    private const val WRITE_TIMEOUT_S = 50L // I/O amplio
    private const val CALL_TIMEOUT_S = 100L // tope global duro

    fun create(
        url: String,
        interceptor: Interceptor,
        authenticator: Authenticator? = null,
        retryTimeout: RetryTimeoutInterceptor
    ): Retrofit {
        val client = buildOkHttpClient(
            interceptor = interceptor,
            authenticator = authenticator,
            retryTimeout = retryTimeout
        )
        return Retrofit.Builder()
            .baseUrl(url)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    private fun buildOkHttpClient(
        interceptor: Interceptor,
        authenticator: Authenticator?,
        retryTimeout: RetryTimeoutInterceptor
    ): OkHttpClient {
        return OkHttpClient.Builder()
            .connectTimeout(timeout = CONNECT_TIMEOUT_S, unit = TimeUnit.SECONDS)
            .readTimeout(timeout = READ_TIMEOUT_S, unit = TimeUnit.SECONDS)
            .writeTimeout(timeout = WRITE_TIMEOUT_S, unit = TimeUnit.SECONDS)
            .callTimeout(timeout = CALL_TIMEOUT_S, unit = TimeUnit.SECONDS)
            .apply {
                authenticator?.let {
                    authenticator(authenticator = it)
                }
                addInterceptor(interceptor = retryTimeout)
                addInterceptor(interceptor = interceptor)
                addInterceptor(interceptor = createHttpLoggingInterceptor())
            }
            .build()
    }
}