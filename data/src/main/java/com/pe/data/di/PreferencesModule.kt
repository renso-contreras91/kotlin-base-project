package com.pe.data.di

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.pe.data.preferences.DataStorePreferencesImpl
import com.pe.data.preferences.SecureBaseDataStorePreference
import com.pe.data.preferences.UnsecureBaseDataStorePreference
import com.pe.data.preferences.YALA_PREFERENCES
import com.pe.data.utils.crypto.CryptoManager
import com.pe.domain.preferences.DataStorePreference
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object PreferencesModule {

    @Provides
    @Singleton
    fun provideGson(): Gson {
        return GsonBuilder().create()
    }

    @Provides
    @Singleton
    fun provideCryptoManager(): CryptoManager {
        return CryptoManager()
    }

    @Provides
    @Singleton
    fun provideDataStore(
        @ApplicationContext appContext: Context
    ): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            produceFile = {
                appContext.preferencesDataStoreFile(
                    name = YALA_PREFERENCES
                )
            }
        )
    }

    @Singleton
    @Provides
    fun provideUnsecureBaseDatastorePreferences(
        dataStorePreferences: DataStore<Preferences>
    ): UnsecureBaseDataStorePreference {
        return UnsecureBaseDataStorePreference(
            dataStore = dataStorePreferences
        )
    }

    @Singleton
    @Provides
    fun provideSecureBaseDatastorePreferences(
        dataStorePreferences: DataStore<Preferences>,
        cryptoManager: CryptoManager
    ): SecureBaseDataStorePreference {
        return SecureBaseDataStorePreference(
            dataStore = dataStorePreferences,
            cryptoManager = cryptoManager
        )
    }

    @Singleton
    @Provides
    fun provideUserPreferencesImpl(
        unsecureBaseDataStorePreference: UnsecureBaseDataStorePreference,
        secureBaseDataStorePreference: SecureBaseDataStorePreference,
        gson: Gson
    ): DataStorePreference {
        return DataStorePreferencesImpl(
            unsecureBaseDataStorePreference = unsecureBaseDataStorePreference,
            secureBaseDataStorePreference = secureBaseDataStorePreference,
            gson = gson
        )
    }
}