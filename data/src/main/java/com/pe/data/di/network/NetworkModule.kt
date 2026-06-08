package com.pe.data.di.network

import android.content.Context
import com.pe.data.BuildConfig
import com.pe.data.di.RetrofitWithToken
import com.pe.data.di.RetrofitWithoutToken
import com.pe.data.network.remote.api.AuthApi
import com.pe.data.network.remote.retrofit.ApiClient
import com.pe.data.network.remote.retrofit.HeaderInterceptor
import com.pe.data.network.remote.retrofit.NetworkHandler
import com.pe.data.network.remote.retrofit.RefreshTokenAuthenticator
import com.pe.data.network.remote.retrofit.RetryTimeoutInterceptor
import com.pe.data.network.remote.retrofit.TokenInterceptor
import com.pe.data.network.remote.utils.impl.ConnectionUtilsImpl
import com.pe.data.network.remote.utils.interfaces.ConnectionUtils
import com.pe.data.network.session.SessionManager
import com.pe.domain.preferences.DataStorePreference
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {

    @Singleton
    @Provides
    fun provideSessionManager(
    ): SessionManager {
        return SessionManager()
    }

    @Singleton
    @Provides
    fun provideConnectionUtils(
        @ApplicationContext context: Context
    ): ConnectionUtils {
        return ConnectionUtilsImpl(
            context = context
        )
    }

    @Singleton
    @Provides
    fun provideNetworkHandler(
        connectionUtils: ConnectionUtils
    ): NetworkHandler {
        return NetworkHandler(
            connectionUtils = connectionUtils
        )
    }

    @Singleton
    @Provides
    fun provideHeaderInterceptor(): HeaderInterceptor {
        return HeaderInterceptor()
    }

    @Singleton
    @Provides
    fun provideRetryTimeoutInterceptor(): RetryTimeoutInterceptor {
        return RetryTimeoutInterceptor()
    }

    @Singleton
    @Provides
    fun provideTokenInterceptor(
        dataStorePreference: DataStorePreference
    ): TokenInterceptor {
        return TokenInterceptor(
            dataStorePreference = dataStorePreference
        )
    }

    @Singleton
    @Provides
    fun provideRefreshTokenInterceptor(
        dataStorePreference: DataStorePreference,
        @RetrofitWithoutToken retrofit: Retrofit,
        sessionManager: SessionManager
    ): RefreshTokenAuthenticator {
        val authApi = retrofit.create(AuthApi::class.java)
        return RefreshTokenAuthenticator(
            dataStorePreference = dataStorePreference,
            sessionManager = sessionManager,
            authApi = authApi
        )
    }

    @RetrofitWithoutToken
    @Singleton
    @Provides
    fun provideRetrofitWithoutToken(
        headerInterceptor: HeaderInterceptor,
        retryTimeoutInterceptor: RetryTimeoutInterceptor
    ): Retrofit {
        return ApiClient.create(
            url = BuildConfig.BASE_URL,
            interceptor = headerInterceptor,
            retryTimeout = retryTimeoutInterceptor
        )
    }

    @RetrofitWithToken
    @Singleton
    @Provides
    fun provideRetrofitWithToken(
        tokenInterceptor: TokenInterceptor,
        refreshTokenAuthenticator: RefreshTokenAuthenticator,
        retryTimeoutInterceptor: RetryTimeoutInterceptor
    ): Retrofit {
        return ApiClient.create(
            url = BuildConfig.BASE_URL,
            interceptor = tokenInterceptor,
            authenticator = refreshTokenAuthenticator,
            retryTimeout = retryTimeoutInterceptor
        )
    }

    @Provides
    @Singleton
    fun provideAuthApi(
        @RetrofitWithoutToken retrofit: Retrofit
    ): AuthApi {
        return retrofit.create(AuthApi::class.java)
    }
}