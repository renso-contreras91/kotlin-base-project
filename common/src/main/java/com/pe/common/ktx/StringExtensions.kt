package com.pe.common.ktx

import android.os.Build
import android.text.Html
import android.text.Spanned
import android.util.Patterns
import com.pe.common.EMPTY_STRING
import java.text.Normalizer

fun String.isValidEmail(): Boolean = Patterns.EMAIL_ADDRESS.matcher(this).matches()

fun String?.ifNullOrBlank(
    defaultValue: () -> String
): String {
    return if (this.isNullOrBlank()) {
        defaultValue()
    } else {
        this
    }
}

fun String.getSpannedText(): Spanned {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.N) {
        Html.fromHtml(this, Html.FROM_HTML_MODE_LEGACY)
    } else {
        @Suppress("DEPRECATION") Html.fromHtml(this)
    }
}

fun String?.isSameCharacter(
    c: Char
): Boolean {
    if (
        this != null &&
        this.length == 1
    ) {
        return this[0] == c
    }
    return false
}

fun String?.getRegexNumbers(): Boolean {
    val s = this?.trim() ?: return false
    if (s.isEmpty()) {
        return false
    }
    return s.matches(Regex(pattern = "^[0-9]+$"))
}

fun String?.getRegexLetters(): Boolean {
    if (isNullOrBlank()) {
        return false
    }
    val regexLetterLowercaseAndUppercase = "[A-Za-z]".toRegex()
    return matches(regex = regexLetterLowercaseAndUppercase)
}

fun String?.getRegexNotSpace(): Boolean {
    if (isNullOrBlank()) {
        return false
    }
    val regexNotSpace = "^\\S*\$".toRegex()
    return matches(regex = regexNotSpace)
}

fun String.concatCodeError(
    code: Int
): String {
    return this
        .plus(
            other = " [$code]"
        )
}

fun String.normalized(
    applyTrim: Boolean = false
): String {
    val strNormalized = Normalizer
        .normalize(this, Normalizer.Form.NFD)
        .replace(regex = "\\p{Mn}+".toRegex(), replacement = EMPTY_STRING) // quita marcas diacríticas (tildes)
        .lowercase()
    return if (applyTrim) {
        strNormalized.trim()
    } else {
        strNormalized
    }
}