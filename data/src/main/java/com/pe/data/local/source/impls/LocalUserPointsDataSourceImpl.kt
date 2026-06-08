package com.pe.data.local.source.impls

import androidx.room.Transaction
import com.pe.common.NUMBER_ONE
import com.pe.common.NUMBER_ZERO
import com.pe.common.model.domain.UserPoints
import com.pe.data.local.dao.UserPointsDao
import com.pe.data.local.dto.DbUserPoints
import com.pe.data.local.source.interfaces.LocalUserPointsDataSource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

class LocalUserPointsDataSourceImpl(
    private val dao: UserPointsDao
) : LocalUserPointsDataSource {

    override suspend fun insert(
        userPoints: UserPoints
    ) {
        dao.insert(
            entity = DbUserPoints.fromDomain(
                domain = userPoints
            )
        )
    }

    override suspend fun findByUserId(
        userId: String
    ): UserPoints? {
        return dao.findByUserId(
            userId = userId
        )?.toDomain()
    }

    override suspend fun getOrCreate(
        userId: String
    ): UserPoints {
        val existing = dao.findByUserId(
            userId = userId
        )
        if (existing != null) {
            return existing.toDomain()
        }
        val domain = UserPoints(
            userId = userId,
            score = 0,
            lastActionAt = 0L
        )
        dao.insert(
            entity = DbUserPoints.fromDomain(
                domain = domain
            )
        )
        return domain
    }

    @Transaction
    override suspend fun incrementOrCreate(
        userId: String,
        increment: Int
    ): Int {
        val updated = dao.incrementScore(
            userId = userId,
            increment = increment
        )
        if (updated == 0) {
            dao.insert(
                entity = DbUserPoints(
                    userId = userId,
                    score = 0,
                    lastActionAt = 0L
                )
            )
            dao.incrementScore(
                userId = userId,
                increment = increment
            )
        }
        return dao.findByUserId(userId = userId)!!.score
    }

    override suspend fun consumeIfAvailable(
        userId: String
    ): Int {
        return dao.consumeIfAvailable(
            userId = userId
        )
    }

    @Transaction
    override suspend fun updateLastActionAt(
        userId: String,
        lastActionAt: Long
    ): Int {
        val updated = dao.updateLastActionAt(
            userId = userId,
            lastActionAt = lastActionAt
        )
        if (updated == 0) {
            dao.insert(
                entity = DbUserPoints.fromDomain(
                    domain = UserPoints(
                        userId = userId,
                        score = 0,
                        lastActionAt = lastActionAt
                    )
                )
            )
        }
        return NUMBER_ONE
    }

    @Transaction
    override suspend fun updateScoreAndLastActionAt(
        userId: String,
        score: Int,
        lastActionAt: Long
    ): Int {
        val updated = dao.updateScoreAndLastActionAt(
            userId = userId,
            score = score,
            lastActionAt = lastActionAt
        )
        if (updated == 0) {
            dao.insert(
                entity = DbUserPoints.fromDomain(
                    domain = UserPoints(
                        userId = userId,
                        score = score,
                        lastActionAt = lastActionAt
                    )
                )
            )
        }
        return NUMBER_ONE
    }

    override fun observe(
        userId: String
    ): Flow<UserPoints?> {
        return dao.observeByUserId(userId = userId)
            .map { db ->
                db?.toDomain()
            }
    }

    override fun observeScore(
        userId: String
    ): Flow<Int> {
        return dao.observeScoreByUserId(userId = userId)
            .map { db ->
                db ?: NUMBER_ZERO
            }
    }
}