package com.pe.yala.worker

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.pe.common.NUMBER_ZERO
import com.pe.domain.usecases.points.GetOrCreateUserPointsUseCase
import com.pe.domain.usecases.points.UpdateLastActionAtUseCase
import com.pe.domain.usecases.points.UpdateScoreAndLastActionAtUseCase
import com.pe.domain.usecases.preference.PreferenceUseCase
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class DailyActionResetWorker @AssistedInject constructor(
    @Assisted context: Context,
    @Assisted workerParams: WorkerParameters,
    private val preferenceUseCase: PreferenceUseCase,
    private val getOrCreateUserPointsUseCase: GetOrCreateUserPointsUseCase,
    private val updateScoreAndLastActionAtUseCase: UpdateScoreAndLastActionAtUseCase,
    private val updateLastActionAtUseCase: UpdateLastActionAtUseCase
) : CoroutineWorker(
    appContext = context,
    params = workerParams
) {
    companion object {
        private const val FREE_DAILY_ACTIONS = 2
        private const val DAY_MS = 24 * 60 * 60 * 1000L
    }

    override suspend fun doWork(): Result {
        val userId = preferenceUseCase.getUserOnce()?.id
        if (userId.isNullOrBlank()) {
            return Result.success()
        }
        val userPoints = getOrCreateUserPointsUseCase(
            userId = userId
        )
        val lastReset = userPoints.lastActionAt
        val points = userPoints.score
        val now = System.currentTimeMillis()
        val isNewDay = now - lastReset >= DAY_MS
        if (isNewDay) {
            if (points <= NUMBER_ZERO) {
                updateScoreAndLastActionAtUseCase(
                    userId = userId,
                    score = FREE_DAILY_ACTIONS,
                    lastActionAt = now
                )
            } else {
                updateLastActionAtUseCase(
                    userId = userId,
                    lastActionAt = now
                )
            }
        }
        return Result.success()
    }
}