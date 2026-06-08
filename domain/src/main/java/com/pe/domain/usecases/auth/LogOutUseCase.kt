package com.pe.domain.usecases.auth

import com.pe.domain.repository.AuthRepository
import kotlinx.coroutines.Job
import javax.inject.Inject

class LogOutUseCase @Inject constructor(
    private val authRepository: AuthRepository,
) {
    operator fun invoke(): Job = authRepository.logOut()
}