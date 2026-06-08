package com.pe.analytics.utils

import android.os.Bundle
import com.google.firebase.analytics.FirebaseAnalytics
import com.pe.common.EMPTY_STRING

fun FirebaseAnalytics.setUserPropertyAnalytics(
    key: String,
    value: String?
) {
    this.setUserProperty(
        resizePropertyKeyToFirebase(phrase = key),
        resizePropertyValueToFirebase(phrase = value)
    )
}

fun Bundle.putStringAnalytics(key: String, value: String?) {
    this.putString(
        resizeEventKeyToFirebase(phrase = key),
        resizeEventValueToFirebase(phrase = value)
    )
}

fun Bundle.putDoubleAnalytics(key: String, value: Double) {
    this.putDouble(
        resizeEventKeyToFirebase(phrase = key),
        value // numeric, no resize needed
    )
}

fun Bundle.putIntAnalytics(key: String, value: Int) {
    this.putInt(
        resizeEventKeyToFirebase(phrase = key),
        value // numeric, no resize needed
    )
}

fun Bundle.putLongAnalytics(key: String, value: Long) {
    this.putLong(
        resizeEventKeyToFirebase(phrase = key),
        value // numeric, no resize needed
    )
}

private fun resizeToFirebase(
    phrase: String?,
    maxLength: Int
): String {
    if (phrase.isNullOrBlank()) {
        return EMPTY_STRING
    }
    return if (phrase.length <= maxLength) {
        phrase
    } else {
        phrase.substring(startIndex = 0, endIndex = maxLength)
    }
}

fun resizeEventKeyToFirebase(phrase: String) = resizeToFirebase(phrase = phrase, maxLength = 40)
fun resizeEventValueToFirebase(phrase: String?) = resizeToFirebase(phrase = phrase, maxLength = 100)
fun resizePropertyKeyToFirebase(phrase: String) = resizeToFirebase(phrase = phrase, maxLength = 24)
fun resizePropertyValueToFirebase(phrase: String?) = resizeToFirebase(phrase = phrase, maxLength = 36)