package com.pe.data.network.remote.retrofit

import okhttp3.Interceptor
import timber.log.Timber

class RetryTimeoutInterceptor(
    private val maxAllowedRetries: Int = 1,
    private val defaultRetries: Int = 0,
    private val defaultDelayMs: Long = 300
) : Interceptor {

    override fun intercept(
        chain: Interceptor.Chain
    ): okhttp3.Response {
        val request = chain.request()

        val enabled = request
            .header(name = "X-Retry-Enabled")
            ?.toBoolean()
            ?: false
        if (!enabled) {
            return chain.proceed(request)
        }

        val allowedMethods = request
            .header(name = "X-Retry-Methods")
            ?.split(",")
            ?.map { str ->
                str.trim().uppercase()
            }
            ?.toSet()
            ?: setOf("GET", "POST")

        if (request.method.uppercase() !in allowedMethods) {
            return chain.proceed(request)
        }

        val requestedRetries = request
            .header(name = "X-Retry-Count")
            ?.toIntOrNull()
            ?: defaultRetries

        val retries = requestedRetries.coerceIn(
            minimumValue = 0,
            maximumValue = maxAllowedRetries
        )

        val delayMs = request
            .header(name = "X-Retry-Delay")
            ?.toLongOrNull()
            ?: defaultDelayMs

        var attempt = 0
        var lastException: Exception? = null

        while (attempt <= retries) {
            try {
                return chain.proceed(request)
            } catch (e: Exception) {
                Timber.e(t = e)
                lastException = e

                val isTimeout =
                    e is java.net.SocketTimeoutException ||
                            e is java.io.InterruptedIOException

                // ❌ jamás reintentar por conexión
                val isConnectionIssue =
                    e is java.net.UnknownHostException ||
                            e is java.net.ConnectException

                if (!isTimeout || isConnectionIssue || attempt == retries) {
                    throw e
                }

                attempt++

                if (delayMs > 0) {
                    try {
                        Thread.sleep(delayMs)
                    } catch (_: InterruptedException) {
                        Thread.currentThread().interrupt()
                        throw e
                    }
                }
            }
        }

        throw lastException ?: IllegalStateException("Retry failed")
    }
}