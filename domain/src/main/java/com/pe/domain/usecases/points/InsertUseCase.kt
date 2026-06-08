package com.pe.domain.usecases.points

import com.pe.common.model.domain.UserPoints
import com.pe.domain.repository.UserPointsRepository
import javax.inject.Inject

class InsertUseCase @Inject constructor(
    private val userPointsRepository: UserPointsRepository
) {
    suspend operator fun invoke(
        userPoints: UserPoints
    ) {
        userPointsRepository.insert(
            userPoints = userPoints
        )
    }
}