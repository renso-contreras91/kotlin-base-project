package com.pe.domain.usecases.points

import com.pe.domain.repository.UserPointsRepository
import javax.inject.Inject

class ConsumeActionUseCase @Inject constructor(
    private val userPointsRepository: UserPointsRepository
) {
    suspend operator fun invoke(
        userId: String
    ): Boolean {
        val rows = userPointsRepository.consumeIfAvailable(
            userId = userId
        )
        return rows > 0
    }
}