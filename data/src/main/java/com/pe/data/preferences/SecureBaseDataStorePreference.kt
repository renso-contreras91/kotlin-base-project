package com.pe.data.preferences

import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import com.pe.data.utils.crypto.CryptoManager
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.flow.map

class SecureBaseDataStorePreference(
    private val dataStore: DataStore<Preferences>,
    private val cryptoManager: CryptoManager
) {

    suspend fun setValue(
        key: String,
        value: String?
    ) {
        dataStore.edit { prefs ->
            if (value == null) {
                prefs.remove(key = stringPreferencesKey(name = key))
            } else {
                prefs[stringPreferencesKey(name = key)] = cryptoManager.encrypt(value)
            }
        }
    }

    fun encryptedStringFlow(
        key: String
    ): Flow<String?> =
        dataStore.data.map { prefs ->
            val encrypted = prefs[stringPreferencesKey(name = key)]
            encrypted?.let {
                runCatching {
                    cryptoManager.decrypt(
                        cipherTextBase64 = it
                    )
                }.getOrNull()
            }
        }

    suspend fun getStringOnce(
        key: String
    ): String {
        val stored = dataStore.data
            .firstOrNull()
            ?.get(stringPreferencesKey(name = key))
            .orEmpty()

        return runCatching {
            cryptoManager.decrypt(cipherTextBase64 = stored)
        }.getOrElse {
            ""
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