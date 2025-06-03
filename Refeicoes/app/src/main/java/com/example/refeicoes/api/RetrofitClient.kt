package com.example.refeicoes.api

import com.example.refeicoes.BuildConfig
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitClient {
    private const val BASE_URL = BuildConfig.API_BASE_URL

    // Cliente HTTP com timeouts aumentados
    private val okHttpClient = OkHttpClient
        .Builder()
//        .addInterceptor(AuthInterceptor(context))    // intercepta para adicionar token no header
//        .authenticator(TokenAuthenticator(context))  // autentica e renova token se receber 401
        .connectTimeout(30, TimeUnit.SECONDS) // tempo para conectar
        .readTimeout(30, TimeUnit.SECONDS)    // tempo para ler resposta
        .writeTimeout(30, TimeUnit.SECONDS)   // tempo para enviar requisição, sim eu sei VAI DEMORAR MUITO
        .build()

    val apiService: ApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://sistema-de-refeicoes-api.app.fslab.dev")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}
