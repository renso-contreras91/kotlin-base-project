package com.pe.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.pe.data.local.dto.DbUserPoints
import kotlinx.coroutines.flow.Flow

@Dao
interface UserPointsDao {

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insert(
        entity: DbUserPoints
    )

    @Query(value = "SELECT * FROM tb_user_points WHERE user_id = :userId")
    suspend fun findByUserId(
        userId: String
    ): DbUserPoints?

    @Query(
        value = """
                UPDATE tb_user_points
                SET score = score + :increment 
                WHERE user_id = :userId
    """
    )
    suspend fun incrementScore(
        userId: String,
        increment: Int
    ): Int

    @Query(
        value = """
                UPDATE tb_user_points
                SET score = score - 1
                WHERE user_id = :userId AND score > 0
        """
    )
    suspend fun consumeIfAvailable(
        userId: String
    ): Int

    @Query(
        value = """
                UPDATE tb_user_points
                SET last_action_at = :lastActionAt
                WHERE user_id = :userId
    """
    )
    suspend fun updateLastActionAt(
        userId: String,
        lastActionAt: Long
    ): Int

    @Query(
        """
        UPDATE tb_user_points
        SET score = :score,
            last_action_at = :lastActionAt
        WHERE user_id = :userId
    """
    )
    suspend fun updateScoreAndLastActionAt(
        userId: String,
        score: Int,
        lastActionAt: Long
    ): Int

    @Query(
        value = """
                SELECT *
                FROM tb_user_points
                WHERE user_id = :userId
        """
    )
    fun observeByUserId(
        userId: String
    ): Flow<DbUserPoints?>

    @Query(
        value = """
                SELECT score
                FROM tb_user_points
                WHERE user_id = :userId
        """
    )
    fun observeScoreByUserId(
        userId: String
    ): Flow<Int?>
}