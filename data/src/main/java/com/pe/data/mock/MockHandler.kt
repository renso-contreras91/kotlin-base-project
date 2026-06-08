package com.pe.data.mock

import android.content.Context
import com.google.gson.Gson
import com.pe.common.model.platform.FailureNone
import com.pe.common.model.platform.Result
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.data.ext.javaTypeOf
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.withContext
import timber.log.Timber
import java.io.InputStreamReader
import java.lang.reflect.Type

class MockHandler(
    private val context: Context,
    private val gson: Gson
) {

    inline fun <reified T> handleMockFlowResponse(
        file: String
    ): Flow<Result<T>> {
        return handleMockFlowResponseWithType<T>(
            file = file,
            type = javaTypeOf<T>()
        )
    }

    suspend inline fun <reified T> handleMockResponseSuspend(
        file: String
    ): Result<T> {
        return handleMockResponseSuspendWithType<T>(
            file = file,
            type = javaTypeOf<T>()
        )
    }

    fun <T> handleMockFlowResponseWithType(
        file: String,
        type: Type
    ): Flow<Result<T>> =
        flow {
            emit(
                value = readMock<T>(
                    file = file,
                    type = type
                )
            )
        }.flowOn(context = Dispatchers.IO)

    suspend fun <T> handleMockResponseSuspendWithType(
        file: String,
        type: Type
    ): Result<T> = withContext(context = Dispatchers.IO) {
        readMock<T>(
            file = file,
            type = type
        )
    }

    private fun <T> readMock(
        file: String,
        type: Type
    ): Result<T> {
        return runCatching {
            context.assets.open(file).use { input ->
                InputStreamReader(input, Charsets.UTF_8).use { reader ->
                    val data: T = gson.fromJson(
                        reader,
                        type
                    )
                    Result.Success(response = data)
                }
            }
        }.getOrElse { throwable ->
            logMockError(throwable)
            Result.Failure(
                exception = FailureNone(message = "Mock error")
            )
        }
    }

    private fun logMockError(
        throwable: Throwable
    ) {
        Timber.e(t = throwable)
        CrashlyticsLogger.log(message = MockHandler::class.java.simpleName)
        CrashlyticsLogger.recordException(throwable = throwable)
    }
}