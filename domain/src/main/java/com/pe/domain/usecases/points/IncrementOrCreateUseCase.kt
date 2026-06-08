package com.pe.domain.usecases.points

import com.pe.domain.repository.UserPointsRepository
import javax.inject.Inject

class IncrementOrCreateUseCase @Inject constructor(
    private val userPointsRepository: UserPointsRepository
) {
    suspend operator fun invoke(
        userId: String,
        increment: Int
    ): Int = userPointsRepository.incrementOrCreate(
        userId = userId,
        increment = increment
    )
}