package com.pe.data.di.datasource

import com.pe.data.local.dao.UserPointsDao
import com.pe.data.local.source.impls.LocalUserPointsDataSourceImpl
import com.pe.data.local.source.interfaces.LocalUserPointsDataSource
import com.pe.data.mock.MockHandler
import com.pe.data.network.source.impl.MockDataSourceImpl
import com.pe.data.network.source.interfaces.MockDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object LocalDataSourceModule {

    @Singleton
    @Provides
    fun provideMockDataSourceImpl(
        mockHandler: MockHandler
    ): MockDataSource {
        return MockDataSourceImpl(
            mockHandler = mockHandler
        )
    }

    @Singleton
    @Provides
    fun provideLocalUserPointsDataSourceImpl(
        userPointsDao: UserPointsDao
    ): LocalUserPointsDataSource {
        return LocalUserPointsDataSourceImpl(
            dao = userPointsDao
        )
    }
}
