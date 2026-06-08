package com.pe.common.model.platform

sealed class Result<out T> {
    data class Success<T>(val response: T?) : Result<T>()
    data class Failure(val exception: Exception) : Result<Nothing>()
}

class FailureNetwork(message: String = "", cause: Throwable? = null) : Exception(message, cause)
class FailureUnauthorized(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureForbidden(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureServer(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureTimeout(message: String = "", cause: Throwable? = null) : Exception(message, cause)
class FailureDataNullError(message: String = "", cause: Throwable? = null) : Exception(message, cause)
class FailureSecureConnection(message: String = "", cause: Throwable? = null) : Exception(message, cause)
class FailureDetected(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureJobCancellation(message: String = "", cause: Throwable? = null) : Exception(message, cause)
class FailureNone(message: String = "", cause: Throwable? = null) : Exception(message, cause)
class FailureBadRequest(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureNotFound(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailurePayloadTooLarge(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureMakePayment(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureConflict(message: String = "", cause: Throwable? = null, val isBackendMessage: Boolean = false) : Exception(message, cause)
class FailureLocal(val resId: Int, val args: List<Any> = emptyList()) : Exception()