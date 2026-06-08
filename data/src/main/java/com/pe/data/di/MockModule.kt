package com.pe.data.di

import android.content.Context
import com.google.gson.Gson
import com.pe.data.mock.MockHandler
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object MockModule {

    @Singleton
    @Provides
    fun provideMockHandler(
        @ApplicationContext context: Context,
        gson: Gson
    ): MockHandler {
        return MockHandler(
            context = context,
            gson = gson
        )
    }
}