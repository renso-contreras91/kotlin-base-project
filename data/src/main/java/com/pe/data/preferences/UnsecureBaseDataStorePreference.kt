package com.pe.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.longPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

class UnsecureBaseDataStorePreference(
    private val dataStore: DataStore<Preferences>
) {

    suspend fun setValue(
        key: String,
        value: String
    ) {
        dataStore.edit { preferences ->
            preferences[stringPreferencesKey(name = key)] = value
        }
    }

    suspend fun setValue(
        key: String,
        value: Int
    ) {
        dataStore.edit { preferences ->
            preferences[intPreferencesKey(name = key)] = value
        }
    }

    suspend fun setValue(
        key: String,
        value: Boolean
    ) {
        dataStore.edit { preferences ->
            preferences[booleanPreferencesKey(name = key)] = value
        }
    }

    suspend fun setValue(
        key: String,
        value: Float
    ) {
        dataStore.edit { preferences ->
            preferences[floatPreferencesKey(name = key)] = value
        }
    }

    suspend fun setValue(
        key: String,
        value: Long
    ) {
        dataStore.edit { preferences ->
            preferences[longPreferencesKey(name = key)] = value
        }
    }

    suspend fun getStringOnce(
        key: String
    ): String {
        return dataStore.data
            .firstOrNull()
            ?.get(key = stringPreferencesKey(name = key))
            .orEmpty()
    }

    suspend fun getIntOnce(
        key: String,
        defValue: Int = 0
    ): Int {
        return dataStore.data
            .firstOrNull()
            ?.get(key = intPreferencesKey(name = key))
            ?: defValue
    }

    suspend fun getBooleanOnce(
        key: String,
        defValue: Boolean = false
    ): Boolean {
        return dataStore.data
            .firstOrNull()
            ?.get(key = booleanPreferencesKey(name = key))
            ?: defValue
    }

    suspend fun getFloatOnce(
        key: String,
        defValue: Float = 0f
    ): Float {
        return dataStore.data
            .firstOrNull()
            ?.get(key = floatPreferencesKey(name = key))
            ?: defValue
    }

    suspend fun getLongOnce(
        key: String,
        defValue: Long = 0L
    ): Long {
        return dataStore.data
            .firstOrNull()
            ?.get(key = longPreferencesKey(name = key))
            ?: defValue
    }

    fun getStringReactive(
        key: String,
        defValue: String? = null
    ): Flow<String?> {
        return dataStore.data
            .map { preferences ->
                preferences[stringPreferencesKey(name = key)] ?: defValue
            }
    }

    fun getIntReactive(
        key: String,
        defValue: Int = 0
    ): Flow<Int> {
        return dataStore.data
            .map { preferences ->
                preferences[intPreferencesKey(name = key)] ?: defValue
            }
    }

    fun getBooleanReactive(
        key: String,
        defValue: Boolean = false
    ): Flow<Boolean> {
        return dataStore.data
            .map { preferences ->
                preferences[booleanPreferencesKey(name = key)] ?: defValue
            }
    }

    fun getFloatReactive(
        key: String,
        defValue: Float = 0f
    ): Flow<Float> {
        return dataStore.data
            .map { preferences ->
                preferences[floatPreferencesKey(name = key)] ?: defValue
            }
    }

    fun getLongReactive(
        key: String,
        defValue: Long = 0L
    ): Flow<Long> {
        return dataStore.data
            .map { preferences ->
                preferences[longPreferencesKey(name = key)] ?: defValue
            }
    }

    suspend fun clearData() {
        dataStore.edit {
            it.clear()
        }
    }

    suspend fun removeString(
        key: String
    ) {
        dataStore.edit { prefs ->
            prefs.remove(
                key = stringPreferencesKey(name = key)
            )
        }
    }
}