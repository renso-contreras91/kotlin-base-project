package com.pe.data.repository

import com.pe.common.model.domain.UserPoints
import com.pe.data.local.source.interfaces.LocalUserPointsDataSource
import com.pe.domain.repository.UserPointsRepository
import kotlinx.coroutines.flow.Flow

class UserPointsRepositoryImpl(
    private val localSource: LocalUserPointsDataSource
) : UserPointsRepository {

    override suspend fun insert(
        userPoints: UserPoints
    ) {
        localSource.insert(
            userPoints = userPoints
        )
    }

    override suspend fun findByUserId(
        userId: String
    ): UserPoints? {
        return localSource.findByUserId(
            userId = userId
        )
    }

    override suspend fun getOrCreate(
        userId: String
    ): UserPoints {
        return localSource.getOrCreate(
            userId = userId
        )
    }

    override suspend fun incrementOrCreate(
        userId: String,
        increment: Int
    ): Int {
        return localSource.incrementOrCreate(
            userId = userId,
            increment = increment
        )
    }

    override suspend fun consumeIfAvailable(
        userId: String
    ): Int {
        return localSource.consumeIfAvailable(
            userId = userId
        )
    }

    override suspend fun updateLastActionAt(
        userId: String,
        lastActionAt: Long
    ): Int {
        return localSource.updateLastActionAt(
            userId = userId,
            lastActionAt = lastActionAt
        )
    }

    override suspend fun updateScoreAndLastActionAt(
        userId: String,
        score: Int,
        lastActionAt: Long
    ): Int {
        return localSource.updateScoreAndLastActionAt(
            userId = userId,
            score = score,
            lastActionAt = lastActionAt
        )
    }

    override fun observe(
        userId: String
    ): Flow<UserPoints?> {
        return localSource.observe(
            userId = userId
        )
    }

    override fun observeScore(
        userId: String
    ): Flow<Int> {
        return localSource.observeScore(
            userId = userId
        )
    }
}