package com.pe.data.network.source.impl

import com.pe.common.model.platform.Result
import com.pe.data.mock.MockHandler
import com.pe.data.network.base.BaseResponse
import com.pe.data.network.request.SignInRequest
import com.pe.data.network.response.DataAuthResponse
import com.pe.data.network.source.interfaces.MockDataSource
import kotlinx.coroutines.flow.Flow

class MockDataSourceImpl(
    private val mockHandler: MockHandler,
) : MockDataSource {

    override suspend fun signIn(
        signInRequest: SignInRequest
    ): Flow<Result<BaseResponse<DataAuthResponse>>> {
        return mockHandler.handleMockFlowResponse(
            file = "json/sign_in.json"
        )
    }
}
