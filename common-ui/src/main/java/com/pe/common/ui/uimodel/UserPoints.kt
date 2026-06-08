package com.pe.common.ui.uimodel

import androidx.compose.runtime.Stable
import com.pe.common.EMPTY_STRING
import com.pe.common.NUMBER_ZERO
import com.pe.common.model.domain.UserPoints

@Stable
class UserPointsUiModel(
    val userId: String,
    val score: Int,
    val lastActionAt: Long
) {
    companion object {
        fun createUserPointsUiModel(
            userId: String = EMPTY_STRING,
            score: Int = NUMBER_ZERO,
            lastActionAt: Long = 0L
        ): UserPointsUiModel {
            return UserPointsUiModel(
                userId = userId,
                score = score,
                lastActionAt = lastActionAt
            )
        }
    }
}

fun UserPoints.toUi(): UserPointsUiModel = UserPointsUiModel(
    userId = userId,
    score = score,
    lastActionAt = lastActionAt
)

fun UserPointsUiModel.toDomain(): UserPoints = UserPoints(
    userId = userId,
    score = score,
    lastActionAt = lastActionAt
)