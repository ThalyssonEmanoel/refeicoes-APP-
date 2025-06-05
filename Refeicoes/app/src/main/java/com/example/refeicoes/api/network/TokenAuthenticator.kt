package com.example.refeicoes.api.network

import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.api.model.auth.RefreshTokenRequest
import kotlinx.coroutines.flow.firstOrNull
import kotlinx.coroutines.runBlocking
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route

class TokenAuthenticator(
    private val dataStoreManager: DataStoreManager,
    private val apiService: ApiService
) : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        if (responseCount(response) >= 2) return null

        val refreshToken = runBlocking { dataStoreManager.refreshToken.firstOrNull() }
        if (refreshToken.isNullOrBlank()) return null

        val newAccessToken = runBlocking {
            try {
                val refreshResponse = apiService.refreshToken(RefreshTokenRequest(refreshToken))
                if (refreshResponse.error == false) {
                    val newToken = refreshResponse.data.accessToken
                    dataStoreManager.saveTokens(newToken, refreshToken)
                    newToken
                } else {
                    dataStoreManager.clearTokens()
                    null
                }
            } catch (e: Exception) {
                dataStoreManager.clearTokens()
                null
            }
        }

        return newAccessToken?.let {
            response.request.newBuilder()
                .header("Authorization", "Bearer $it")
                .build()
        }
    }

    private fun responseCount(response: Response): Int {
        var count = 1
        var prior = response.priorResponse
        while (prior != null) {
            count++
            prior = prior.priorResponse
        }
        return count
    }
}


