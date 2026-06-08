package com.pe.domain.usecases.points

import com.pe.domain.repository.UserPointsRepository
import javax.inject.Inject

class UpdateLastActionAtUseCase @Inject constructor(
    private val userPointsRepository: UserPointsRepository
) {
    suspend operator fun invoke(
        userId: String,
        lastActionAt: Long
    ): Int = userPointsRepository.updateLastActionAt(
        userId = userId,
        lastActionAt = lastActionAt
    )
}