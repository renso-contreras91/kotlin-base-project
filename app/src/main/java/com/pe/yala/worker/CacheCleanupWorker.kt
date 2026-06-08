package com.pe.yala.worker

import android.content.Context
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.pe.common.utils.firebase.CrashlyticsLogger
import timber.log.Timber
import java.io.File

class CacheCleanupWorker(
    context: Context,
    params: WorkerParameters
) : CoroutineWorker(
    appContext = context,
    params = params
) {
    override suspend fun doWork(): Result {
        return try {
            val now = System.currentTimeMillis()

            // TTL = Time To Live (tiempo de vida).
            // TTL = 2 días
            val maxAge = 2 * 24 * 60 * 60 * 1000L

            // Cache externa general
            applicationContext.externalCacheDir?.cleanOldFiles(
                now = now,
                maxAge = maxAge
            )

            // Cache interna general
            applicationContext.cacheDir?.cleanOldFiles(
                now = now,
                maxAge = maxAge
            )

            // 🔹 Subdirectorio de PDFs temporales compartidos via FileProvider
            File(applicationContext.cacheDir, "pdf_share").cleanOldFiles(
                now = now,
                maxAge = maxAge
            )

            // ✅ Compresiones temporales de imágenes (filesDir, no cacheDir)
            File(applicationContext.filesDir, "compress_temp").cleanOldFiles(
                now = now,
                maxAge = maxAge
            )

            Result.success()
        } catch (e: Exception) {
            Timber.e(t = e)
            CrashlyticsLogger.recordException(throwable = e)
            Result.retry()
        }
    }

    private fun File.cleanOldFiles(
        now: Long,
        maxAge: Long
    ) {
        listFiles()?.forEach { file ->
            val age = now - file.lastModified()
            if (age > maxAge) {
                file.delete()
            }
        }
    }
}