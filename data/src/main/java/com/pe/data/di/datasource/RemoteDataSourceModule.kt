package com.pe.data.di.datasource

import com.pe.data.network.remote.api.AuthApi
import com.pe.data.network.remote.retrofit.NetworkHandler
import com.pe.data.network.source.impl.RemoteAuthDataSourceImpl
import com.pe.data.network.source.interfaces.RemoteAuthDataSource
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object RemoteDataSourceModule {

    @Singleton
    @Provides
    fun provideRemoteAuthDataSourceImpl(
        authApi: AuthApi,
        networkHandler: NetworkHandler
    ): RemoteAuthDataSource {
        return RemoteAuthDataSourceImpl(
            api = authApi,
            networkHandler = networkHandler
        )
    }
}
