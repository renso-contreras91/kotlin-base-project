package com.pe.common.utils

import android.annotation.SuppressLint
import android.content.Context
import android.net.Uri
import androidx.core.content.FileProvider
import com.pe.common.BEARER
import com.pe.common.BuildConfig
import com.pe.common.EMPTY_STRING
import com.pe.common.FILE_PROVIDER
import com.pe.common.MB
import com.pe.common.MINIMUM_LENGTH_PASSWORD
import com.pe.common.MIN_YEAR
import com.pe.common.NUMBER_ONE
import com.pe.common.NUMBER_TWO
import com.pe.common.NUMBER_ZERO
import com.pe.common.SIZE_1_MB
import com.pe.common.SPACE_STRING
import com.pe.common.STRING_COMMA
import com.pe.common.ktx.convertToInt
import com.pe.common.ktx.createCameraImageFile
import com.pe.common.ktx.isValidEmail
import timber.log.Timber
import java.util.Calendar
import java.util.UUID

@SuppressLint("NewApi")
object DeviceUtils {

    fun getVersionName(): String {
        return BuildConfig.BASE_VERSION_NAME
    }

    fun getVersionCode(): Int {
        return BuildConfig.BASE_VERSION_CODE.toInt()
    }

    fun getOS(): String {
        return "Android"
    }

    fun isDebug(): Boolean {
        return BuildConfig.DEBUG
    }

    fun getSupportEmail(): String {
        return BuildConfig.SUPPORT_EMAIL
    }

    fun concatToken(
        tokenService: String
    ): String {
        return BEARER
            .plus(other = tokenService)
    }

    fun getIdAutogenerate(): String {
        return UUID.randomUUID().toString()
    }

    fun fullNameHasError(
        fullName: String?
    ): Boolean {
        return fullName.isNullOrBlank()
    }

    fun emailHasError(
        email: String?
    ): Boolean {
        if (email.isNullOrBlank()) {
            return true
        }
        return !email.isValidEmail()
    }

    fun birthdateHasError(
        birthDate: String?
    ): Boolean {
        if (birthDate.isNullOrBlank()) {
            return true
        }
        return !CalendarUtils.isValidDate(date = birthDate)
    }

    fun countryHasError(
        countryCode: String?,
        countryName: String?
    ): Boolean {
        if (countryCode.isNullOrBlank()) {
            return true
        }
        if (countryName.isNullOrBlank()) {
            return true
        }
        return false
    }

    fun passwordHasError(
        password: String?
    ): Boolean {
        if (password.isNullOrBlank()) {
            return true
        }
        return password.length < MINIMUM_LENGTH_PASSWORD
    }

    fun collectionNameHasError(
        collectionName: String?
    ): Boolean {
        return collectionName.isNullOrBlank()
    }

    fun sectionNameHasError(
        sectionName: String?
    ): Boolean {
        return sectionName.isNullOrBlank()
    }

    fun compareInitialAndFinalNumberHasError(
        initialNumber: String?,
        finalNumber: String?
    ): Boolean {
        if (initialNumber.isNullOrBlank()) {
            return true
        }
        if (finalNumber.isNullOrBlank()) {
            return true
        }
        val firstNumber = initialNumber.convertToInt()
        val secondNumber = finalNumber.convertToInt()
        return firstNumber !in NUMBER_ZERO..<secondNumber
    }

    fun compareInitialAndFinalLetterHasError(
        initialLetter: String?,
        finalLetter: String?
    ): Boolean {
        if (
            initialLetter.isNullOrBlank() ||
            finalLetter.isNullOrBlank()
        ) {
            return true
        }
        val compare = initialLetter.compareTo(finalLetter)
        return compare >= NUMBER_ZERO
    }

    fun countLettersInRange(
        initialLetter: String,
        finalLetter: String
    ): Int {
        if (
            compareInitialAndFinalLetterHasError(
                initialLetter = initialLetter,
                finalLetter = finalLetter
            )
        ) {
            return NUMBER_ZERO
        }
        val start = initialLetter.first()
        val end = finalLetter.first()
        return (end - start) + 1
    }

    fun generateStringConcatSectionByLetters(
        prefix: String,
        initialLetter: String,
        finalLetter: String
    ): String {
        if (compareInitialAndFinalLetterHasError(
                initialLetter = initialLetter,
                finalLetter = finalLetter
            )
        ) {
            return EMPTY_STRING
        }
        var sum = EMPTY_STRING
        var initLetterChar: Char = initialLetter.first()
        val finalLetterChar: Char = finalLetter.first()
        while (initLetterChar <= finalLetterChar) {
            sum = if (initLetterChar == initialLetter.first()) {
                sum
                    .plus(other = prefix)
                    .plus(other = initLetterChar)
                    .trim()
            } else {
                sum
                    .plus(other = SPACE_STRING)
                    .plus(other = STRING_COMMA)
                    .plus(other = prefix)
                    .plus(other = initLetterChar)
                    .trim()
            }
            ++initLetterChar
        }
        return sum
    }

    fun countNumbersInRange(
        initialNumber: String,
        finalNumber: String
    ): Int {
        if (
            compareInitialAndFinalNumberHasError(
                initialNumber = initialNumber,
                finalNumber = finalNumber
            )
        ) {
            return NUMBER_ZERO
        }
        val firstNumber = initialNumber.convertToInt()
        val secondNumber = finalNumber.convertToInt()
        return (secondNumber - firstNumber) + 1
    }

    fun generateStringConcatSectionByNumbers(
        prefix: String,
        initialNumber: String,
        finalNumber: String
    ): String {
        if (compareInitialAndFinalNumberHasError(
                initialNumber = initialNumber,
                finalNumber = finalNumber
            )
        ) {
            return EMPTY_STRING
        }
        val firstNumber = initialNumber.convertToInt()
        val secondNumber = finalNumber.convertToInt()
        var sum = EMPTY_STRING
        val total = secondNumber
            .minus(other = firstNumber)
            .plus(other = NUMBER_ONE)
        for (number in firstNumber..secondNumber) {
            when {
                total <= NUMBER_ZERO -> {
                    sum = EMPTY_STRING
                }

                total == NUMBER_ONE -> {
                    sum = prefix
                        .plus(other = number)
                        .trim()
                }

                else -> {
                    sum = if (number == secondNumber) {
                        sum
                            .plus(other = prefix)
                            .plus(other = number)
                            .trim()
                    } else {
                        sum
                            .plus(other = prefix)
                            .plus(other = number)
                            .plus(other = SPACE_STRING)
                            .plus(other = STRING_COMMA)
                            .trim()
                    }
                }
            }
        }
        return sum
    }

    fun prepareOutputUri(
        context: Context
    ): Uri {
        val file = context.createCameraImageFile()
        return FileProvider.getUriForFile(
            context,
            "${context.packageName}$FILE_PROVIDER",
            file
        )
    }

    fun stickerHasError(
        name: String?
    ): Boolean {
        return name.isNullOrBlank()
    }

    fun resolveOrNull(
        host: String
    ): List<java.net.InetAddress>? = try {
        java.net.InetAddress.getAllByName(host).toList()
    } catch (e: Exception) {
        Timber.e(t = e)
        null
    }

    fun toReadableMb(
        bytes: Long
    ): String {
        val mb = bytes / SIZE_1_MB.toDouble()
        return if (mb % 1.0 == 0.0) {
            "${mb.toInt()} $MB"
        } else {
            "${mb.toString().trimEnd('0').trimEnd('.')} $MB"
        }
    }

    fun yearHasError(
        year: String?
    ): Boolean {
        if (year.isNullOrBlank()) {
            return true
        }
        val yearValidate = year.convertToInt()
        val currentYear = Calendar.getInstance().get(Calendar.YEAR)
        return yearValidate !in MIN_YEAR..currentYear
    }

    fun publisherHasError(
        publisherId: String?,
        publisherName: String?
    ): Boolean {
        if (publisherId.isNullOrBlank()) {
            return true
        }
        if (publisherName.isNullOrBlank()) {
            return true
        }
        return false
    }

    fun bioHasError(
        bio: String?
    ): Boolean {
        if (bio.isNullOrBlank()) {
            return true
        }
        return bio.length <= NUMBER_TWO
    }

    fun countryCodeToFlag(code: String): String {
        return code.uppercase().map {
            Character.toChars(it.code + 0x1F1A5).concatToString()
        }.joinToString(separator = "")
    }
}