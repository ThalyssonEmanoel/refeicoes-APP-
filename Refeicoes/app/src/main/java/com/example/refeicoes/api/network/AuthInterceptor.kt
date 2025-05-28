package com.example.refeicoes.api.network

import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.api.model.auth.RefreshTokenRequest
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response

class AuthInterceptor(
    private val dataStoreManager: DataStoreManager,
    private val authlessApi: ApiService // não pode usar apiService com interceptor
) : Interceptor {

    override fun intercept(chain: Interceptor.Chain): Response {
        var request = chain.request()
        val accessToken = runBlocking { dataStoreManager.getAccessToken() }

        if (!accessToken.isNullOrBlank()) {
            request = request.newBuilder()
                .addHeader("Authorization", "Bearer $accessToken")
                .build()
        }

        val response = chain.proceed(request)

        // Se o token expirou, tenta usar o refresh token
        if (response.code == 401) {
            response.close() // Fecha a resposta original
            val newAccessToken = runBlocking { tryRefreshToken() }

            if (newAccessToken != null) {
                val newRequest = request.newBuilder()
                    .removeHeader("Authorization")
                    .addHeader("Authorization", "Bearer $newAccessToken")
                    .build()
                return chain.proceed(newRequest)
            }
        }

        return response
    };

    private suspend fun tryRefreshToken(): String? {
        val refreshToken = dataStoreManager.getRefreshToken() ?: return null

        return try {
            val response = authlessApi.refreshToken(RefreshTokenRequest(refreshToken.toString()))
            if (!response.error) {
                val newAccessToken = response.data?.accessToken
                if (!newAccessToken.isNullOrBlank()) {
                    dataStoreManager.saveTokens(newAccessToken, refreshToken)
                    newAccessToken
                } else null
            } else null
        } catch (e: Exception) {
            null // refresh falhou, forçar logout
        }
    }

}
