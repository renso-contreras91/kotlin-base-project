package com.pe.domain.repository

import com.pe.common.model.domain.DataAuth
import com.pe.common.model.platform.Result
import kotlinx.coroutines.Job

interface AuthRepository {

    suspend fun signIn(
        email: String?,
        password: String?,
    ): Result<DataAuth>

    fun logOut(): Job
}