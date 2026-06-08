package com.pe.data.network.remote.retrofit

import com.google.gson.Gson
import com.pe.common.ktx.concatCodeError
import com.pe.common.model.platform.FailureBadRequest
import com.pe.common.model.platform.FailureConflict
import com.pe.common.model.platform.FailureDataNullError
import com.pe.common.model.platform.FailureDetected
import com.pe.common.model.platform.FailureForbidden
import com.pe.common.model.platform.FailureJobCancellation
import com.pe.common.model.platform.FailureMakePayment
import com.pe.common.model.platform.FailureNetwork
import com.pe.common.model.platform.FailureNone
import com.pe.common.model.platform.FailureNotFound
import com.pe.common.model.platform.FailurePayloadTooLarge
import com.pe.common.model.platform.FailureSecureConnection
import com.pe.common.model.platform.FailureServer
import com.pe.common.model.platform.FailureTimeout
import com.pe.common.model.platform.FailureUnauthorized
import com.pe.common.model.platform.Result
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.data.network.base.BaseResponse
import com.pe.data.network.base.ErrorResponse
import com.pe.data.network.remote.utils.interfaces.ConnectionUtils
import okhttp3.ResponseBody
import okhttp3.internal.http2.StreamResetException
import retrofit2.Response
import timber.log.Timber
import java.io.InterruptedIOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException
import javax.net.ssl.SSLHandshakeException
import kotlin.coroutines.cancellation.CancellationException

class NetworkHandler(
    val connectionUtils: ConnectionUtils
) {
    inline fun <T> handleServerResponse(
        task: () -> Response<BaseResponse<T>>
    ): Result<BaseResponse<T>> {
        when (connectionUtils.isNetworkAvailable()) {
            true -> try {
                val response = task()
                return if (response.isSuccessful) {
                    response.body()?.let {
                        val code = it.status
                        when {
                            it.isProcessedSuccessfully -> {
                                Result.Success(response = it)
                            }

                            code == 400 -> {
                                Result.Failure(
                                    exception = FailureBadRequest(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        // ✅ Solo se marca si el backend mandó mensaje propio
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 401 -> {
                                Result.Failure(
                                    exception = FailureUnauthorized(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 402 -> {
                                Result.Failure(
                                    exception = FailureMakePayment(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 403 -> {
                                Result.Failure(
                                    exception = FailureForbidden(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 404 -> {
                                Result.Failure(
                                    exception = FailureNotFound(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 409 -> {
                                Result.Failure(
                                    exception = FailureConflict(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 413 -> {
                                Result.Failure(
                                    exception = FailurePayloadTooLarge(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 500 -> {
                                Result.Failure(
                                    exception = FailureDetected(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 502 -> {
                                Result.Failure(
                                    exception = FailureServer(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code == 503 -> {
                                Result.Failure(
                                    exception = FailureServer(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            code != null -> {
                                Result.Failure(
                                    exception = FailureServer(
                                        message = it.message.orEmpty().concatCodeError(code),
                                        isBackendMessage = !it.message.isNullOrBlank()
                                    )
                                )
                            }

                            else -> {
                                Result.Success(response = it)
                            }
                        }
                    } ?: run {
                        // ✅ body == null → error_empty_response
                        Result.Failure(exception = FailureDataNullError())
                    }
                } else {
                    analyzeResponseFailure(
                        code = response.code(),
                        errorResponseAsString = response.errorBody()
                            ?.string()
                            .orEmpty()
                    )
                }
            } catch (e: Exception) {
                return parseException(throwable = e)
            }

            else -> {
                return Result.Failure(exception = FailureNetwork())
            }
        }
    }

    inline fun handleServeResponseBody(
        task: () -> Response<ResponseBody?>
    ): Result<ResponseBody?> {
        when (connectionUtils.isNetworkAvailable()) {
            true -> try {
                val response = task()
                return if (response.isSuccessful) {
                    response.body()?.let {
                        Result.Success(
                            response = it
                        )
                    } ?: run {
                        // ✅ body == null → error_empty_response
                        Result.Failure(exception = FailureDataNullError())
                    }
                } else {
                    analyzeResponseFailure(
                        code = response.code(),
                        errorResponseAsString = response.errorBody()
                            ?.string()
                            .orEmpty()
                    )
                }
            } catch (e: Exception) {
                return parseException(throwable = e)
            }

            else -> {
                return Result.Failure(exception = FailureNetwork())
            }
        }
    }

    inline fun <reified T> handleServeResponseJSON(
        task: () -> Response<ResponseBody?>
    ): Result<T> {
        when (connectionUtils.isNetworkAvailable()) {
            true -> try {
                val response = task()
                return if (response.isSuccessful) {
                    response.body()?.let {
                        val json = it.string()
                        Result.Success(
                            response = Gson().fromJson(json, T::class.java)
                        )
                    } ?: run {
                        // ✅ body == null → error_empty_response
                        Result.Failure(exception = FailureDataNullError())
                    }
                } else {
                    analyzeResponseFailure(
                        code = response.code(),
                        errorResponseAsString = response.errorBody()
                            ?.string()
                            .orEmpty()
                    )
                }
            } catch (e: Exception) {
                return parseException(throwable = e)
            }

            else -> {
                return Result.Failure(exception = FailureNetwork())
            }
        }
    }

    fun analyzeResponseFailure(
        code: Int,
        errorResponseAsString: String
    ): Result.Failure {
        if (code == 400) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureBadRequest(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        // ✅ Solo se marca si el backend mandó mensaje propio
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureBadRequest(message = "[$code]"))
            }
        }
        if (code == 401) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureUnauthorized(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(
                    exception = FailureUnauthorized(
                        message = "[$code]"
                    )
                )
            }
        }
        if (code == 402) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureMakePayment(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureMakePayment(message = "[$code]"))
            }
        }
        if (code == 403) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureForbidden(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureForbidden(message = "[$code]"))
            }
        }
        if (code == 404) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureNotFound(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureNotFound(message = "[$code]"))
            }
        }
        if (code == 409) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureConflict(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureConflict(message = "[$code]"))
            }
        }
        if (code == 413) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailurePayloadTooLarge(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailurePayloadTooLarge(message = "[$code]"))
            }
        }

        if (code == 500) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureDetected(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureDetected(message = "[$code]"))
            }
        }

        if (code == 502) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureServer(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureServer(message = "[$code]"))
            }
        }

        if (code == 503) {
            return try {
                val errorResponse = Gson().fromJson(
                    errorResponseAsString,
                    ErrorResponse::class.java
                )
                Result.Failure(
                    exception = FailureServer(
                        message = errorResponse?.message.orEmpty().concatCodeError(code),
                        cause = Throwable(
                            message = errorResponse?.error.orEmpty()
                        ),
                        isBackendMessage = !errorResponse?.message.isNullOrBlank()
                    )
                )
            } catch (_: Exception) {
                Result.Failure(exception = FailureServer(message = "[$code]"))
            }
        }

        return try {
            val errorResponse = Gson().fromJson(
                errorResponseAsString,
                ErrorResponse::class.java
            )
            Result.Failure(
                exception = FailureServer(
                    message = errorResponse?.message.orEmpty().concatCodeError(code),
                    cause = Throwable(
                        message = errorResponse?.error.orEmpty()
                    ),
                    isBackendMessage = !errorResponse?.message.isNullOrBlank()
                )
            )
        } catch (_: Exception) {
            // ✅ JSON no parseable → error_unknown
            Result.Failure(exception = FailureNone(message = "[$code]"))
        }
    }

    fun parseException(
        throwable: Throwable
    ): Result.Failure {
        Timber.e(t = throwable)
        return when (throwable) {
            is SocketTimeoutException -> {
                Result.Failure(exception = FailureTimeout())
            }

            is InterruptedIOException -> {
                Result.Failure(exception = FailureTimeout())
            }

            is SSLHandshakeException -> {
                Result.Failure(exception = FailureSecureConnection())
            }

            is CancellationException -> {
                Result.Failure(exception = FailureJobCancellation())
            }

            is StreamResetException -> {
                Result.Failure(exception = FailureServer())
            }

            is UnknownHostException -> {
                Result.Failure(exception = FailureNetwork())
            }

            else -> {
                CrashlyticsLogger.log(message = NetworkHandler::class.java.simpleName)
                CrashlyticsLogger.recordException(throwable = throwable)
                // ✅ Excepción no mapeada → error_unknown
                Result.Failure(exception = FailureNone())
            }
        }
    }
}