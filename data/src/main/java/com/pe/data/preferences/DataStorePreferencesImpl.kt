package com.pe.data.preferences

import com.google.gson.Gson
import com.google.gson.GsonBuilder
import com.google.gson.reflect.TypeToken
import com.pe.common.enums.SystemThemeEnum
import com.pe.common.model.domain.User
import com.pe.common.utils.firebase.CrashlyticsLogger
import com.pe.data.model.UserDeserializer
import com.pe.data.utils.DataUtils
import com.pe.domain.preferences.DataStorePreference
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.flowOn
import kotlinx.coroutines.flow.map
import timber.log.Timber

const val YALA_PREFERENCES = "_YALA_PREFERENCES"
const val YALA_FCM_TOKEN = "_YALA_FCM_TOKEN"
const val PREFERENCE_IS_SHOWED_PRE_GUIDE = "_PREFERENCE_IS_SHOWED_PRE_GUIDE"
const val PREFERENCE_IS_REMEMBER_ACCOUNT = "_PREFERENCE_IS_REMEMBER_ACCOUNT"
const val PREFERENCE_EMAIL = "_PREFERENCE_EMAIL"
const val PREFERENCE_ACCESS_TOKEN = "_PREFERENCE_ACCESS_TOKEN"
const val PREFERENCE_REFRESH_TOKEN = "_PREFERENCE_REFRESH_TOKEN"
const val PREFERENCE_USER = "_PREFERENCE_USER"
const val PREFERENCE_THEME_PREFERENCE = "_PREFERENCE_THEME_PREFERENCE"
const val PREFERENCE_MIGRATION_BANNER_DISMISSED = "_PREFERENCE_MIGRATION_BANNER_DISMISSED"
const val PREFERENCE_ADD_COLLECTION_BADGE_DISMISSED = "_PREFERENCE_ADD_COLLECTION_BADGE_DISMISSED"

class DataStorePreferencesImpl(
    private val unsecureBaseDataStorePreference: UnsecureBaseDataStorePreference,
    private val secureBaseDataStorePreference: SecureBaseDataStorePreference,
    private val gson: Gson
) : DataStorePreference {

    private val userGson: Gson = GsonBuilder()
        .registerTypeAdapter(
            User::class.java,
            UserDeserializer()
        )
        .create()

    override suspend fun clearSession(force: Boolean) {
        if (!isRememberAccountOnce() || force) {
            deleteEmail()
        }
        deleteAccessToken()
        deleteRefreshToken()
        deleteMigrationBannerDismissed()
        deleteUser()
    }

    override suspend fun saveFcmToken(fmcToken: String) {
        secureBaseDataStorePreference.setValue(
            key = YALA_FCM_TOKEN,
            value = fmcToken
        )
    }

    override suspend fun getTokenFcmOnce(): String {
        return secureBaseDataStorePreference.getStringOnce(
            key = YALA_FCM_TOKEN
        )
    }

    override suspend fun saveShowedPreGuide(isShowed: Boolean) {
        unsecureBaseDataStorePreference.setValue(
            key = PREFERENCE_IS_SHOWED_PRE_GUIDE,
            value = isShowed
        )
    }

    override suspend fun isShowedPreGuideOnce(): Boolean {
        return unsecureBaseDataStorePreference.getBooleanOnce(
            key = PREFERENCE_IS_SHOWED_PRE_GUIDE
        )
    }

    override fun isShowedPreGuideReactive(): Flow<Boolean> {
        val isShowedPreGuide = unsecureBaseDataStorePreference.getBooleanReactive(
            key = PREFERENCE_IS_SHOWED_PRE_GUIDE
        )
        return isShowedPreGuide
            .distinctUntilChanged()
            .flowOn(context = Dispatchers.IO)
    }

    override suspend fun saveRememberAccount(isChecked: Boolean) {
        unsecureBaseDataStorePreference.setValue(
            key = PREFERENCE_IS_REMEMBER_ACCOUNT,
            value = isChecked
        )
    }

    override suspend fun isRememberAccountOnce(): Boolean {
        return unsecureBaseDataStorePreference.getBooleanOnce(
            key = PREFERENCE_IS_REMEMBER_ACCOUNT
        )
    }

    override fun isRememberAccountReactive(): Flow<Boolean> {
        val isRememberAccountReactive = unsecureBaseDataStorePreference.getBooleanReactive(
            key = PREFERENCE_IS_REMEMBER_ACCOUNT
        )
        return isRememberAccountReactive
            .distinctUntilChanged()
            .flowOn(context = Dispatchers.IO)
    }

    override suspend fun saveEmail(email: String) {
        unsecureBaseDataStorePreference.setValue(
            key = PREFERENCE_EMAIL,
            value = email
        )
    }

    override fun getEmailReactive(): Flow<String?> {
        val emailReactive = unsecureBaseDataStorePreference.getStringReactive(key = PREFERENCE_EMAIL)
        return emailReactive
            .distinctUntilChanged()
            .flowOn(context = Dispatchers.IO)
    }

    override suspend fun deleteEmail() {
        unsecureBaseDataStorePreference.removeString(
            key = PREFERENCE_EMAIL
        )
    }

    override suspend fun saveAccessToken(token: String) {
        secureBaseDataStorePreference.setValue(
            key = PREFERENCE_ACCESS_TOKEN,
            value = token
        )
    }

    override suspend fun getAccessTokenOnce(): String {
        return secureBaseDataStorePreference.getStringOnce(
            key = PREFERENCE_ACCESS_TOKEN
        )
    }

    override suspend fun deleteAccessToken() {
        secureBaseDataStorePreference.removeString(
            key = PREFERENCE_ACCESS_TOKEN
        )
    }

    override suspend fun saveRefreshToken(token: String) {
        secureBaseDataStorePreference.setValue(
            key = PREFERENCE_REFRESH_TOKEN,
            value = token
        )
    }

    override suspend fun getRefreshTokenOnce(): String {
        return secureBaseDataStorePreference.getStringOnce(
            key = PREFERENCE_REFRESH_TOKEN
        )
    }

    override suspend fun deleteRefreshToken() {
        secureBaseDataStorePreference.removeString(
            key = PREFERENCE_REFRESH_TOKEN
        )
    }

    override suspend fun saveUser(
        user: User
    ) {
        val type = object : TypeToken<User>() {}.type
        val jUser = gson.toJson(user, type)
        if (DataUtils.isDebug()) {
            unsecureBaseDataStorePreference.setValue(
                key = PREFERENCE_USER,
                value = jUser
            )
        } else {
            try {
                unsecureBaseDataStorePreference.setValue(
                    key = PREFERENCE_USER,
                    value = jUser
                )
            } catch (e: Exception) {
                deleteUser()
                Timber.e(t = e)
                CrashlyticsLogger.log(message = DataStorePreferencesImpl::class.java.simpleName)
                CrashlyticsLogger.recordException(throwable = e)
            }
        }
    }

    override suspend fun getUserOnce(): User? {
        val userString = unsecureBaseDataStorePreference.getStringOnce(key = PREFERENCE_USER)
        val type = object : TypeToken<User>() {}.type
        return if (DataUtils.isDebug()) {
            userGson.fromJson<User?>(userString, type)
        } else {
            try {
                userGson.fromJson<User?>(userString, type)
            } catch (e: Exception) {
                deleteUser()
                Timber.e(t = e)
                CrashlyticsLogger.apply {
                    log(message = DataStorePreferencesImpl::class.java.simpleName)
                    recordException(throwable = e)
                }
                null
            }
        }
    }

    override fun getUserReactive(): Flow<User?> {
        val userStringReactive = unsecureBaseDataStorePreference.getStringReactive(
            key = PREFERENCE_USER
        )
        val type = object : TypeToken<User>() {}.type
        return userStringReactive
            .map { json ->
                if (json.isNullOrBlank()) {
                    null
                } else {
                    // Si hay JSON, intentamos parsear. Cualquier error será capturado abajo en .catch
                    userGson.fromJson<User?>(json, type)
                }
            }
            .catch { e ->
                if (DataUtils.isDebug()) {
                    // En debug, deja que explote para ver el stacktrace
                    throw e
                } else {
                    // En release, limpiamos y reportamos
                    deleteUser()
                    CrashlyticsLogger.apply {
                        log(message = DataStorePreferencesImpl::class.java.simpleName)
                        recordException(throwable = e)
                    }
                    emit(value = null) // Emitimos estado "sin usuario" para que el flujo siga vivo
                }
            }
            .distinctUntilChanged() // evita emitir el mismo objeto si no cambió
            .flowOn(context = Dispatchers.IO)
    }

    override suspend fun deleteUser() {
        unsecureBaseDataStorePreference.removeString(
            key = PREFERENCE_USER
        )
    }

    override suspend fun saveThemePreference(themePreference: Int) {
        unsecureBaseDataStorePreference.setValue(
            key = PREFERENCE_THEME_PREFERENCE,
            value = themePreference
        )
    }

    override fun getThemePreferenceReactive(): Flow<Int> {
        val themePreferenceReactive = unsecureBaseDataStorePreference.getIntReactive(
            key = PREFERENCE_THEME_PREFERENCE,
            defValue = SystemThemeEnum.AUTOMATIC.id
        )
        return themePreferenceReactive
            .map { theme ->
                theme
            }
            .distinctUntilChanged() // evita emitir el mismo objeto si no cambió
            .flowOn(context = Dispatchers.IO)
    }

    override suspend fun deleteThemePreference() {
        unsecureBaseDataStorePreference.setValue(
            key = PREFERENCE_THEME_PREFERENCE,
            value = SystemThemeEnum.AUTOMATIC.id
        )
    }

    override fun isMigrationBannerDismissedReactive(): Flow<Boolean> {
        val migrationBannerDismissed = unsecureBaseDataStorePreference.getBooleanReactive(
            key = PREFERENCE_MIGRATION_BANNER_DISMISSED
        )
        return migrationBannerDismissed
            .map { isDismissed ->
                isDismissed
            }
            .distinctUntilChanged()
            .flowOn(context = Dispatchers.IO)
    }

    override suspend fun saveMigrationBannerDismissed(dismissed: Boolean) {
        unsecureBaseDataStorePreference.setValue(
            key = PREFERENCE_MIGRATION_BANNER_DISMISSED,
            value = dismissed
        )
    }

    override suspend fun deleteMigrationBannerDismissed() {
        unsecureBaseDataStorePreference.removeString(
            key = PREFERENCE_MIGRATION_BANNER_DISMISSED
        )
    }

    override fun isAddCollectionBadgeDismissedReactive(): Flow<Boolean> {
        return unsecureBaseDataStorePreference.getBooleanReactive(
            key = PREFERENCE_ADD_COLLECTION_BADGE_DISMISSED
        )
            .distinctUntilChanged()
            .flowOn(context = Dispatchers.IO)
    }

    override suspend fun saveAddCollectionBadgeDismissed(dismissed: Boolean) {
        unsecureBaseDataStorePreference.setValue(
            key = PREFERENCE_ADD_COLLECTION_BADGE_DISMISSED,
            value = dismissed
        )
    }
}