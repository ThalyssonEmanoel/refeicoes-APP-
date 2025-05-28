package com.example.refeicoes.api.config

import com.example.refeicoes.BuildConfig
import com.example.refeicoes.api.network.ApiService
import com.example.refeicoes.api.network.AuthInterceptor
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {
    private const val BASE_URL = BuildConfig.API_BASE_URL

    // Cliente HTTP com timeouts aumentados
    private val okHttpClient = OkHttpClient
        .Builder()
        .addInterceptor(AuthInterceptor(dataStoreManager, apiService))
        .connectTimeout(30, TimeUnit.SECONDS) // tempo para conectar
        .readTimeout(30, TimeUnit.SECONDS)    // tempo para ler resposta
        .writeTimeout(30, TimeUnit.SECONDS)   // tempo para enviar requisição, sim eu sei VAI DEMORAR MUITO
        .build()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
