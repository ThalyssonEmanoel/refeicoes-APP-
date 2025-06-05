package com.example.refeicoes.api

import com.example.refeicoes.BuildConfig
import com.example.refeicoes.api.network.ApiService
import com.example.refeicoes.api.network.AuthInterceptor
import com.example.refeicoes.api.network.TokenAuthenticator
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

private const val BASE_URL = BuildConfig.API_BASE_URL

fun createRetrofitClient(dataStoreManager: DataStoreManager): Retrofit {
    val client = OkHttpClient.Builder()
        .addInterceptor(AuthInterceptor(dataStoreManager))
        .authenticator(TokenAuthenticator(dataStoreManager, createApiService()))
        .build()

    return Retrofit.Builder()
        .baseUrl(BASE_URL)
        .client(client)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}

private fun createApiService(): ApiService {
    return Retrofit.Builder()
        .baseUrl(BASE_URL)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiService::class.java)
}
