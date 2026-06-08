package com.pe.domain.usecases.preference

import com.pe.common.model.domain.User
import com.pe.domain.preferences.DataStorePreference
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class PreferenceUseCase @Inject constructor(
    private val dataStorePreference: DataStorePreference
) : DataStorePreference {

    override suspend fun clearSession(force: Boolean) {
        dataStorePreference.clearSession(force = force)
    }

    override suspend fun saveFcmToken(fmcToken: String) {
        dataStorePreference.saveFcmToken(fmcToken = fmcToken)
    }

    override suspend fun getTokenFcmOnce(): String {
        return dataStorePreference.getTokenFcmOnce()
    }

    override suspend fun saveShowedPreGuide(isShowed: Boolean) {
        dataStorePreference.saveShowedPreGuide(isShowed = isShowed)
    }

    override suspend fun isShowedPreGuideOnce(): Boolean {
        return dataStorePreference.isShowedPreGuideOnce()
    }

    override fun isShowedPreGuideReactive(): Flow<Boolean> {
        return dataStorePreference.isShowedPreGuideReactive()
    }

    override suspend fun saveRememberAccount(isChecked: Boolean) {
        dataStorePreference.saveRememberAccount(isChecked = isChecked)
    }

    override suspend fun isRememberAccountOnce(): Boolean {
        return dataStorePreference.isRememberAccountOnce()
    }

    override fun isRememberAccountReactive(): Flow<Boolean> {
        return dataStorePreference.isRememberAccountReactive()
    }

    override suspend fun saveEmail(email: String) {
        dataStorePreference.saveEmail(email = email)
    }

    override fun getEmailReactive(): Flow<String?> {
        return dataStorePreference.getEmailReactive()
    }

    override suspend fun deleteEmail() {
        dataStorePreference.deleteEmail()
    }

    override suspend fun saveAccessToken(token: String) {
        dataStorePreference.saveAccessToken(token = token)
    }

    override suspend fun getAccessTokenOnce(): String {
        return dataStorePreference.getAccessTokenOnce()
    }

    override suspend fun deleteAccessToken() {
        dataStorePreference.deleteAccessToken()
    }

    override suspend fun saveRefreshToken(token: String) {
        dataStorePreference.saveRefreshToken(token = token)
    }

    override suspend fun getRefreshTokenOnce(): String {
        return dataStorePreference.getRefreshTokenOnce()
    }

    override suspend fun deleteRefreshToken() {
        dataStorePreference.deleteRefreshToken()
    }

    override suspend fun saveUser(user: User) {
        return dataStorePreference.saveUser(user = user)
    }

    override suspend fun getUserOnce(): User? {
        return dataStorePreference.getUserOnce()
    }

    override fun getUserReactive(): Flow<User?> {
        return dataStorePreference.getUserReactive()
    }

    override suspend fun deleteUser() {
        dataStorePreference.deleteUser()
    }

    override suspend fun saveThemePreference(themePreference: Int) {
        return dataStorePreference.saveThemePreference(themePreference = themePreference)
    }

    override fun getThemePreferenceReactive(): Flow<Int> {
        return dataStorePreference.getThemePreferenceReactive()
    }

    override suspend fun deleteThemePreference() {
        dataStorePreference.deleteThemePreference()
    }

    override fun isMigrationBannerDismissedReactive(): Flow<Boolean> {
        return dataStorePreference.isMigrationBannerDismissedReactive()
    }

    override suspend fun saveMigrationBannerDismissed(dismissed: Boolean) {
        return dataStorePreference.saveMigrationBannerDismissed(dismissed = dismissed)
    }

    override suspend fun deleteMigrationBannerDismissed() {
        dataStorePreference.deleteMigrationBannerDismissed()
    }

    override fun isAddCollectionBadgeDismissedReactive(): Flow<Boolean> {
        return dataStorePreference.isAddCollectionBadgeDismissedReactive()
    }

    override suspend fun saveAddCollectionBadgeDismissed(dismissed: Boolean) {
        dataStorePreference.saveAddCollectionBadgeDismissed(dismissed = dismissed)
    }
}