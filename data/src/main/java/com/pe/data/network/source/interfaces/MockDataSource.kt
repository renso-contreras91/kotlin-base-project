package com.pe.data.network.source.interfaces

import com.pe.common.model.platform.Result
import com.pe.data.network.base.BaseResponse
import com.pe.data.network.request.SignInRequest
import com.pe.data.network.response.DataAuthResponse
import kotlinx.coroutines.flow.Flow

interface MockDataSource {

    suspend fun signIn(
        signInRequest: SignInRequest
    ): Flow<Result<BaseResponse<DataAuthResponse>>>
}
