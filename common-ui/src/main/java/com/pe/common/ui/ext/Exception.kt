package com.pe.common.ui.ext

import com.pe.common.model.platform.FailureBadRequest
import com.pe.common.model.platform.FailureConflict
import com.pe.common.model.platform.FailureDataNullError
import com.pe.common.model.platform.FailureDetected
import com.pe.common.model.platform.FailureForbidden
import com.pe.common.model.platform.FailureJobCancellation
import com.pe.common.model.platform.FailureLocal
import com.pe.common.model.platform.FailureMakePayment
import com.pe.common.model.platform.FailureNetwork
import com.pe.common.model.platform.FailureNone
import com.pe.common.model.platform.FailureNotFound
import com.pe.common.model.platform.FailurePayloadTooLarge
import com.pe.common.model.platform.FailureSecureConnection
import com.pe.common.model.platform.FailureServer
import com.pe.common.model.platform.FailureTimeout
import com.pe.common.model.platform.FailureUnauthorized
import com.pe.common.ui.R
import com.pe.common.ui.uimodel.UiText

fun Exception.toUiText(): UiText {
    return when (this) {
        is FailureNetwork -> {
            if (message.isNullOrBlank()) {
                UiText.StringResource(resId = R.string.error_network)
            } else {
                UiText.DynamicString(value = message.orEmpty())
            }
        }

        is FailureTimeout -> {
            if (message.isNullOrBlank()) {
                UiText.StringResource(resId = R.string.error_timeout)
            } else {
                UiText.DynamicString(value = message.orEmpty())
            }
        }

        is FailureSecureConnection -> {
            if (message.isNullOrBlank()) {
                UiText.StringResource(resId = R.string.error_secure_connection)
            } else {
                UiText.DynamicString(value = message.orEmpty())
            }
        }

        is FailureJobCancellation -> {
            if (message.isNullOrBlank()) {
                UiText.StringResource(resId = R.string.error_job_cancellation)
            } else {
                UiText.DynamicString(value = message.orEmpty())
            }
        }

        is FailureDataNullError -> {
            if (message.isNullOrBlank()) {
                UiText.StringResource(resId = R.string.error_unknown)
            } else {
                UiText.DynamicString(value = message.orEmpty())
            }
        }

        is FailureNone -> {
            if (message.isNullOrBlank()) {
                UiText.StringResource(resId = R.string.error_empty_response)
            } else {
                UiText.DynamicString(value = message.orEmpty())
            }
        }

        is FailureLocal -> {
            UiText.StringResource(
                resId = resId,
                // ✅ args vacío por default — solo se usa cuando hay placeholders en el string
                args = args
            )
        }

        is FailureUnauthorized ->
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_unauthorized,
                    args = listOf(message.orEmpty())
                )
            }

        is FailureForbidden -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_forbidden,
                    args = listOf(message.orEmpty())
                )
            }
        }

        is FailureBadRequest -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_bad_request,
                    args = listOf(message.orEmpty())
                )
            }
        }

        is FailureNotFound -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_not_found,
                    args = listOf(message.orEmpty())
                )
            }
        }

        is FailureConflict -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_conflict,
                    args = listOf(message.orEmpty())
                )
            }
        }

        is FailurePayloadTooLarge -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_payload_too_large,
                    args = listOf(message.orEmpty())
                )
            }
        }

        is FailureMakePayment -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_make_payment,
                    args = listOf(message.orEmpty())
                )
            }
        }

        is FailureDetected -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_server,
                    args = listOf(message.orEmpty())
                )
            }
        }

        is FailureServer -> {
            if (isBackendMessage) {
                UiText.DynamicString(value = message.orEmpty())
            } else {
                UiText.StringResource(
                    resId = R.string.error_server,
                    args = listOf(message.orEmpty())
                )
            }
        }

        else -> {
            UiText.StringResource(
                resId = R.string.error_unknown,
                args = listOf(message.orEmpty())
            )
        }
    }
}