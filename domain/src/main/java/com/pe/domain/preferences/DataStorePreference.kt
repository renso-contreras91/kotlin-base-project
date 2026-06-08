package com.pe.domain.preferences

import com.pe.common.model.domain.User
import kotlinx.coroutines.flow.Flow

interface DataStorePreference {

    suspend fun clearSession(force: Boolean = false)

    suspend fun saveFcmToken(fmcToken: String)

    suspend fun getTokenFcmOnce(): String

    suspend fun saveShowedPreGuide(isShowed: Boolean)

    suspend fun isShowedPreGuideOnce(): Boolean

    fun isShowedPreGuideReactive(): Flow<Boolean>

    suspend fun saveRememberAccount(isChecked: Boolean)

    suspend fun isRememberAccountOnce(): Boolean

    fun isRememberAccountReactive(): Flow<Boolean>

    suspend fun saveEmail(email: String)

    fun getEmailReactive(): Flow<String?>

    suspend fun deleteEmail()

    suspend fun saveAccessToken(token: String)

    suspend fun getAccessTokenOnce(): String

    suspend fun deleteAccessToken()

    suspend fun saveRefreshToken(token: String)

    suspend fun getRefreshTokenOnce(): String

    suspend fun deleteRefreshToken()

    suspend fun saveUser(user: User)

    suspend fun getUserOnce(): User?

    fun getUserReactive(): Flow<User?>

    suspend fun deleteUser()

    suspend fun saveThemePreference(themePreference: Int)

    fun getThemePreferenceReactive(): Flow<Int>

    suspend fun deleteThemePreference()

    fun isMigrationBannerDismissedReactive(): Flow<Boolean>

    suspend fun saveMigrationBannerDismissed(dismissed: Boolean)

    suspend fun deleteMigrationBannerDismissed()

    fun isAddCollectionBadgeDismissedReactive(): Flow<Boolean>

    suspend fun saveAddCollectionBadgeDismissed(dismissed: Boolean)
}