package com.example.refeicoes.api
import com.example.refeicoes.api.model.auth.Login.LoginRequest
import com.example.refeicoes.api.model.auth.Login.LoginResponse
import com.example.refeicoes.api.model.auth.RecuperarSenha.RecoverPasswordRequest
import com.example.refeicoes.api.model.auth.RecuperarSenha.RecoverPasswordResponse
import com.example.refeicoes.api.model.auth.ResetarSenha.ResetPasswordRequest
import com.example.refeicoes.api.model.auth.ResetarSenha.ResetPasswordResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    // Endpoint para loginukj
    @POST("/login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    // Endpoint para recuperação de senha
    @POST("/forgot-password")
    fun recoverPassword(@Body request: RecoverPasswordRequest): Call<RecoverPasswordResponse>

    @POST("/reset-password")
    fun resetPassword(@Body request: ResetPasswordRequest): Call<ResetPasswordResponse>
}
