package com.pe.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.pe.common.DBNAME
import com.pe.data.local.dao.UserPointsDao
import com.pe.data.local.dto.DbUserPoints

@Database(
    entities = [DbUserPoints::class],
    version = 1,
    exportSchema = false
)
//@TypeConverters(Converters::class)
abstract class YalaDatabase : RoomDatabase() {

    abstract fun userPointsDao(): UserPointsDao

    companion object {
        fun getInstance(
            context: Context
        ): YalaDatabase {
            return Room.databaseBuilder(
                context = context.applicationContext,
                klass = YalaDatabase::class.java,
                name = DBNAME
            )
                .fallbackToDestructiveMigration(dropAllTables = true)
                .build()
        }
    }
}