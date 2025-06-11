package com.example.refeicoes.api.network

import android.content.Context
import android.util.Log
import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.api.model.auth.RefreshTokenRequest
import okhttp3.Authenticator
import okhttp3.Request
import okhttp3.Response
import okhttp3.Route
import retrofit2.Retrofit
import kotlinx.coroutines.runBlocking
import retrofit2.converter.gson.GsonConverterFactory


class TokenAuthenticator(private val context: Context) : Authenticator {
    override fun authenticate(route: Route?, response: Response): Request? {
        val dataStoreManager = DataStoreManager(context)
        var newAccessToken: String? = null
        val refreshToken = runBlocking { dataStoreManager.getRefreshToken() }

        Log.d("LOGIN", "\n\uD83D\uDD25TokenAuthenticator\n")
        Log.d("LOGIN", "❌\uD83D\uDD25codigo--- ${response.code}")

        if (refreshToken.isNullOrEmpty()) {
            Log.d("LOGIN", "Refresh token vazio, precisa fazer logout")
            return null
        }

        // Chama o endpoint de refresh token
        val retrofit = Retrofit.Builder()
            .baseUrl("https://sistema-de-refeicoes-api.app.fslab.dev") // coloca tua base url
            .addConverterFactory(GsonConverterFactory.create())
            .build()

        val api = retrofit.create(ApiService::class.java)

        val refreshResponse = runBlocking { api.refreshToken(RefreshTokenRequest(refreshToken)) }

        if (refreshResponse.isSuccessful) {
            newAccessToken = refreshResponse.body()?.data?.accessToken
            if (newAccessToken != null) {
                // Salva o novo access token
                Log.d("LOGIN", "\nRota refresh executada e cruou um novo accessToken")
                runBlocking {
                    dataStoreManager.salvarTokens(newAccessToken, refreshToken)
                }
                // Refaz a request original com o novo token
                return response.request.newBuilder()
                    .header("Authorization", "Bearer $newAccessToken")
                    .build()
            }
        } else {
            Log.d("LOGIN", "Falha ao atualizar token, precisa fazer logout")
        }

        runBlocking {
            dataStoreManager.limparTokens()
        }
        return null // se não conseguir, null desloga o usuário
    }
}