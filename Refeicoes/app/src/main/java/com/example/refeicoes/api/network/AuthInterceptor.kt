package com.example.refeicoes.api.network

import android.content.Context
import android.util.Log
import com.example.refeicoes.api.DataStoreManager
import kotlinx.coroutines.runBlocking
import okhttp3.Interceptor
import okhttp3.Response



class AuthInterceptor(private val context: Context) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        Log.d("LOGIN", "\nInterceptor\n")
        val dataStoreManager = DataStoreManager(context)
        val accessToken = runBlocking { dataStoreManager.getAccessToken() }

        val request = if (!accessToken.isNullOrEmpty()) {
            chain.request().newBuilder()
                .addHeader("Authorization", "Bearer $accessToken")
                .build()
        } else {
            chain.request()
        }

        return chain.proceed(request)
    }
}
