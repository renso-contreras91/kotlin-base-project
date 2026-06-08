package com.pe.data.local.dto

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.pe.common.model.domain.UserPoints

@Entity(tableName = "tb_user_points")
data class DbUserPoints(
    @PrimaryKey @ColumnInfo(name = "user_id") val userId: String,
    @ColumnInfo(name = "score") val score: Int,
    @ColumnInfo(name = "last_action_at") val lastActionAt: Long
) {
    fun toDomain(): UserPoints {
        return UserPoints(
            userId = userId,
            score = score,
            lastActionAt = lastActionAt
        )
    }

    companion object {
        fun fromDomain(
            domain: UserPoints
        ): DbUserPoints {
            return DbUserPoints(
                userId = domain.userId,
                score = domain.score,
                lastActionAt = domain.lastActionAt
            )
        }
    }
}