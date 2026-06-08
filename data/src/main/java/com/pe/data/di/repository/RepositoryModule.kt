package com.pe.data.di.repository

import com.pe.data.di.ApplicationScope
import com.pe.data.local.source.interfaces.LocalUserPointsDataSource
import com.pe.data.network.source.interfaces.MockDataSource
import com.pe.data.network.source.interfaces.RemoteAuthDataSource
import com.pe.data.repository.AuthRepositoryImpl
import com.pe.data.repository.UserPointsRepositoryImpl
import com.pe.domain.preferences.DataStorePreference
import com.pe.domain.repository.AuthRepository
import com.pe.domain.repository.UserPointsRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import kotlinx.coroutines.CoroutineScope
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {

    @Singleton
    @Provides
    fun provideAuthRepositoryImpl(
        remoteSource: RemoteAuthDataSource,
        mockDataSource: MockDataSource,
        dataStorePreference: DataStorePreference,
        @ApplicationScope appScope: CoroutineScope
    ): AuthRepository {
        return AuthRepositoryImpl(
            remoteSource = remoteSource,
            mockDataSource = mockDataSource,
            dataStorePreference = dataStorePreference,
            appScope = appScope
        )
    }

    @Singleton
    @Provides
    fun provideUserPointsRepositoryImpl(
        localSource: LocalUserPointsDataSource
    ): UserPointsRepository {
        return UserPointsRepositoryImpl(
            localSource = localSource
        )
    }
}
