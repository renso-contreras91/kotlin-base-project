package com.pe.domain.repository

import com.pe.common.model.domain.UserPoints
import kotlinx.coroutines.flow.Flow

interface UserPointsRepository {

    suspend fun insert(
        userPoints: UserPoints
    )

    suspend fun findByUserId(
        userId: String
    ): UserPoints?

    suspend fun getOrCreate(
        userId: String
    ): UserPoints

    suspend fun incrementOrCreate(
        userId: String,
        increment: Int
    ): Int

    suspend fun consumeIfAvailable(
        userId: String
    ): Int

    suspend fun updateLastActionAt(
        userId: String,
        lastActionAt: Long
    ): Int

    suspend fun updateScoreAndLastActionAt(
        userId: String,
        score: Int,
        lastActionAt: Long
    ): Int

    fun observe(
        userId: String
    ): Flow<UserPoints?>

    fun observeScore(
        userId: String
    ): Flow<Int>
}