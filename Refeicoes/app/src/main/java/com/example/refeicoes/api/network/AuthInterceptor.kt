package com.example.refeicoes.api.network

import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.api.model.auth.RefreshTokenRequest
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val dataStoreManager: DataStoreManager,
    private val authlessApi: ApiService
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        val originalRequest = chain.request()
        val accessToken = runBlocking { dataStoreManager.getAccessToken() }

        val authenticatedRequest = originalRequest.newBuilder()
            .addHeader("Authorization", "Bearer $accessToken")
            .build()

        val response = chain.proceed(authenticatedRequest)

        if (response.code == 401) {
            val errorBody = response.peekBody(Long.MAX_VALUE).string()
            if (errorBody.contains("jwt expired")) {
                val refreshToken = runBlocking { dataStoreManager.getRefreshToken() }

                if (!refreshToken.isNullOrEmpty()) {
                    val newAccessToken = runBlocking {
                        try {
                            val refreshResponse = authlessApi.refreshToken(RefreshTokenRequest(refreshToken))
                            val token = refreshResponse.data.accessToken

                            if (!token.isNullOrEmpty()) {
                                dataStoreManager.saveTokens(token, refreshToken)
                                token
                            } else {
                                null
                            }
                        } catch (e: Exception) {
                            dataStoreManager.clearTokens()
                            null
                        }
                    }

                    newAccessToken?.let {
                        val newRequest = originalRequest.newBuilder()
                            .removeHeader("Authorization")
                            .addHeader("Authorization", "Bearer $it")
                            .build()

                        return chain.proceed(newRequest)
                    }
                }

                runBlocking {
                    dataStoreManager.clearTokens()
                }

                return response
            }
        }

        return response
    }

}
