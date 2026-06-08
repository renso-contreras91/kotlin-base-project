package com.pe.yala

import android.app.Application
import androidx.hilt.work.HiltWorkerFactory
import androidx.work.Configuration
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import com.pe.common.CACHE_CLEANUP_WORKER
import com.pe.common.WORKER_DAILY_ACTION_RESET
import com.pe.common.utils.CalendarUtils
import com.pe.common.utils.timber.SelectiveProductionTree
import com.pe.yala.utils.AppUtils
import com.pe.yala.worker.CacheCleanupWorker
import com.pe.yala.worker.DailyActionResetWorker
import dagger.hilt.android.HiltAndroidApp
import timber.log.Timber
import java.util.concurrent.TimeUnit
import javax.inject.Inject

@HiltAndroidApp
class YalaApplication : Application(),
    Configuration.Provider {

    @Inject
    lateinit var workerFactory: HiltWorkerFactory

    override val workManagerConfiguration: Configuration
        get() = Configuration.Builder()
            .setWorkerFactory(workerFactory)
            .build()

    override fun onCreate() {
        super.onCreate()
        initTimber()
        scheduleDailyResetWorker()
        scheduleCacheCleanupWorker()
    }

    private fun initTimber() {
        if (AppUtils.isDebug()) {
            Timber.plant(tree = Timber.DebugTree())
        } else {
            Timber.plant(tree = SelectiveProductionTree(allowedTags = emptySet()))
        }
    }

    private fun scheduleDailyResetWorker() {
        val request = PeriodicWorkRequestBuilder<DailyActionResetWorker>(
            repeatInterval = 1,
            repeatIntervalTimeUnit = TimeUnit.DAYS
        ).setInitialDelay(
            duration = CalendarUtils.millisUntilMidnight(),
            timeUnit = TimeUnit.MILLISECONDS
        ).build()
        WorkManager.getInstance(context = this).enqueueUniquePeriodicWork(
            uniqueWorkName = WORKER_DAILY_ACTION_RESET,
            existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.UPDATE,
            request = request
        )
    }

    fun scheduleCacheCleanupWorker() {
        val request = PeriodicWorkRequestBuilder<CacheCleanupWorker>(
            repeatInterval = 24,
            repeatIntervalTimeUnit = TimeUnit.HOURS
        ).setInitialDelay(
            duration = CalendarUtils.millisUntilMidnight(),
            timeUnit = TimeUnit.MILLISECONDS
        ).build()
        WorkManager.getInstance(context = this).enqueueUniquePeriodicWork(
            uniqueWorkName = CACHE_CLEANUP_WORKER,
            existingPeriodicWorkPolicy = ExistingPeriodicWorkPolicy.UPDATE,
            request = request
        )
    }
}
