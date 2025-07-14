package com.example.refeicoes.api

import android.content.Context
import com.example.refeicoes.BuildConfig
import com.example.refeicoes.api.network.ApiService
import com.example.refeicoes.api.network.AuthInterceptor
import com.example.refeicoes.api.network.TokenAuthenticator
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object RetrofitInstance {
    private const val BASE_URL = BuildConfig.API_BASE_URL
    private var retrofit: Retrofit? = null

    fun api(context: Context): ApiService {
        if (retrofit == null) {
            val client = OkHttpClient.Builder()
                .addInterceptor(AuthInterceptor(context))    // intercepta para adicionar token no header
                .authenticator(TokenAuthenticator(context))
                .connectTimeout(30, TimeUnit.SECONDS) // tempo para conectar
                .readTimeout(30, TimeUnit.SECONDS)    // tempo para ler resposta
                .writeTimeout(30, TimeUnit.SECONDS)
                .build()

            retrofit = Retrofit.Builder()
                .baseUrl("https://sistema-de-refeicoes-api.app.fslab.dev")
                .client(client)
                .addConverterFactory(GsonConverterFactory.create())
                .build()
        }

        return retrofit!!.create(ApiService::class.java)
    }
}


