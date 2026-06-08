package com.pe.domain.usecases.points

import com.pe.domain.repository.UserPointsRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ObserveScoreUseCase @Inject constructor(
    private val userPointsRepository: UserPointsRepository
) {
    operator fun invoke(
        userId: String
    ): Flow<Int> = userPointsRepository.observeScore(
        userId = userId
    )
}