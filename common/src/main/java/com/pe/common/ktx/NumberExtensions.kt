package com.pe.common.ktx

import com.google.firebase.crashlytics.FirebaseCrashlytics
import com.pe.common.CHARACTER_DOT
import com.pe.common.EMPTY_STRING
import com.pe.common.SPACE_STRING
import com.pe.common.STRING_COMMA
import timber.log.Timber
import java.math.BigDecimal
import java.math.BigInteger
import java.math.RoundingMode

const val DOS_DECIMAL = 2
const val DIEZ_DECIMAL = 10

fun BigDecimal.toQuantityText(
    scale: Int = DOS_DECIMAL,
    removeTrailingZeros: Boolean = true
): String {
    return if (removeTrailingZeros) {
        this.setScale(scale, RoundingMode.HALF_UP).stripTrailingZeros().toPlainString()
    } else {
        this.setScale(scale, RoundingMode.HALF_UP).toPlainString()
    }
}

/**
 * Compara solo el valor numérico de dos BigDecimal (ignora la escala).
 */
fun BigDecimal?.equalsByValue(other: BigDecimal?): Boolean {
    if (this == null && other == null) {
        return true
    }
    if (this == null) {
        return false
    }
    if (other == null) {
        return false
    }
    return this.compareTo(other) == 0
}

fun BigDecimal.divideByValue(
    other: BigDecimal,
    scale: Int = DIEZ_DECIMAL
): BigDecimal =
    this.divide(other, scale, RoundingMode.HALF_UP)

fun BigDecimal.divideByValue(
    other: Int,
    scale: Int = DIEZ_DECIMAL
): BigDecimal =
    this.divide(BigDecimal(other), scale, RoundingMode.HALF_UP)

fun BigDecimal.divideByValue(
    other: Double,
    scale: Int = DIEZ_DECIMAL
): BigDecimal =
    this.divide(BigDecimal.valueOf(other), scale, RoundingMode.HALF_UP)

fun BigDecimal.divideByValue(
    other: Long,
    scale: Int = DIEZ_DECIMAL
): BigDecimal =
    this.divide(BigDecimal.valueOf(other), scale, RoundingMode.HALF_UP)

fun BigDecimal.toSafeInt(): Int {
    val integerPart = this.toBigInteger()
    if (integerPart < BigInteger.valueOf(Int.MIN_VALUE.toLong()) ||
        integerPart > BigInteger.valueOf(Int.MAX_VALUE.toLong())
    ) {
        throw ArithmeticException("Overflow: $integerPart no cabe en Int")
    }
    return integerPart.toInt()
}

fun String?.convertToInt(): Int {
    val text = this
        .orEmpty()
        .replace(oldValue = STRING_COMMA, newValue = EMPTY_STRING)
        .replace(oldValue = SPACE_STRING, newValue = EMPTY_STRING)
        .trim()
    try {
        return if (text.isBlank() || text.isSameCharacter(c = CHARACTER_DOT)) {
            BigDecimal.ZERO.toSafeInt()
        } else {
            BigDecimal(text).toSafeInt()
        }
    } catch (e: Exception) {
        Timber.e(t = e)
        FirebaseCrashlytics.getInstance().log(text)
        FirebaseCrashlytics.getInstance().recordException(e)
        throw RuntimeException(e)
    }
}