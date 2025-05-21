package com.example.refeicoes.api
import com.example.refeicoes.dto.auth.LoginRequest
import com.example.refeicoes.dto.auth.LoginResponse
import com.example.refeicoes.dto.auth.RecoverPasswordRequest
import com.example.refeicoes.dto.auth.RecoverPasswordResponse
import com.example.refeicoes.dto.refeicoes.RefeicaoRequest
import com.example.refeicoes.dto.refeicoes.RefeicaoResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.Header
import retrofit2.http.POST

interface ApiService {
    // Endpoint para loginukj
    @POST("/login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    // Endpoint para recuperação de senha
    @POST("/forgot-password")
    fun recoverPassword(@Body request: RecoverPasswordRequest): Call<RecoverPasswordResponse>

    @POST("/refeicoes")
    fun refeicoes( @Header("Authorization") token: String, @Body request: RefeicaoRequest): Call<RefeicaoResponse>
}
