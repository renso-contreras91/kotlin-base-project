package com.pe.common.utils

import android.annotation.SuppressLint
import com.pe.common.utils.firebase.CrashlyticsLogger
import timber.log.Timber
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.Calendar

@SuppressLint("NewApi")
object CalendarUtils {

    private val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy")
    private val isoFormatter = DateTimeFormatter.ISO_LOCAL_DATE //yyyy-MM-dd

    fun isValidDate(
        date: String
    ): Boolean {
        return try {
            LocalDate.parse(
                date,
                formatter
            )
            true
        } catch (e: Exception) {
            Timber.e(t = e)
            CrashlyticsLogger.recordException(throwable = e)
            false
        }
    }

    fun formatDateToDdMMyyyy(
        localDate: LocalDate
    ): String? {
        return localDate.format(formatter)
    }

    fun formatToLocalDate(
        date: String?
    ): LocalDate? {
        return if (date.isNullOrBlank()) {
            null
        } else {
            LocalDate.parse(date, formatter)
        }
    }

    fun formatToIsoDate(
        date: String?
    ): String? {
        if (date.isNullOrBlank()) {
            return null
        }
        return try {
            LocalDate
                .parse(date, formatter)
                .format(isoFormatter)
        } catch (e: Exception) {
            Timber.e(t = e)
            CrashlyticsLogger.recordException(throwable = e)
            null
        }
    }

    fun formatIsoToDdMMyyyy(
        date: String?
    ): String? {
        if (date.isNullOrBlank()) {
            return null
        }
        return try {
            LocalDate
                .parse(date, isoFormatter) // yyyy-MM-dd
                .format(formatter) // dd/MM/yyyy
        } catch (e: Exception) {
            Timber.e(t = e)
            CrashlyticsLogger.recordException(throwable = e)
            null
        }
    }

    //calcular cuánto falta para la próxima medianoche
    fun millisUntilMidnight(): Long {
        // Esto hace que el reset ocurra cada medianoche, no “cada 24h random”.
        val now = Calendar.getInstance()
        val nextMidnight = Calendar.getInstance().apply {
            timeInMillis = now.timeInMillis
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)

            // próxima medianoche
            add(Calendar.DAY_OF_MONTH, 1)
        }
        return nextMidnight.timeInMillis
            .minus(other = now.timeInMillis)
    }

    fun getCurrentYear(): Int {
        val now = LocalDate.now()
        return now.year
    }
}