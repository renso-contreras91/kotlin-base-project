package com.pe.domain.usecases.points

import com.pe.domain.repository.UserPointsRepository
import javax.inject.Inject

class UpdateScoreAndLastActionAtUseCase @Inject constructor(
    private val userPointsRepository: UserPointsRepository
) {
    suspend operator fun invoke(
        userId: String,
        score: Int,
        lastActionAt: Long
    ): Int = userPointsRepository.updateScoreAndLastActionAt(
        userId = userId,
        score = score,
        lastActionAt = lastActionAt
    )
}