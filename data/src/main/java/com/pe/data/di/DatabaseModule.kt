package com.pe.data.di

import android.content.Context
import com.pe.data.local.YalaDatabase
import com.pe.data.local.dao.UserPointsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Singleton
    @Provides
    fun provideYalaDatabase(
        @ApplicationContext context: Context
    ): YalaDatabase {
        return YalaDatabase.getInstance(context)
    }

    @Singleton
    @Provides
    fun provideUserPointsDao(
        yalaDatabase: YalaDatabase
    ): UserPointsDao = yalaDatabase.userPointsDao()
}