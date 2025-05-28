package com.example.refeicoes.api.network
import com.example.refeicoes.api.model.auth.Login.LoginRequest
import com.example.refeicoes.api.model.auth.Login.LoginResponse
import com.example.refeicoes.api.model.auth.RecuperarSenha.RecoverPasswordRequest
import com.example.refeicoes.api.model.auth.RecuperarSenha.RecoverPasswordResponse
import com.example.refeicoes.api.model.auth.RefreshToken.RefreshTokenRequest
import com.example.refeicoes.api.model.auth.RefreshToken.RefreshTokenResponse
import com.example.refeicoes.api.model.auth.ResetarSenha.ResetPasswordRequest
import com.example.refeicoes.api.model.auth.ResetarSenha.ResetPasswordResponse
import com.example.refeicoes.api.model.estudantes.EstudanteResponse
import com.example.refeicoes.api.model.refeicoes.RefeicaoRequest
import com.example.refeicoes.api.model.refeicoes.RefeicaoResponse
import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.Header
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    // Endpoint para loginukj
    @POST("/login")
    fun login(@Body request: LoginRequest): Call<LoginResponse>

    // Endpoint para recuperação de senha
    @POST("/forgot-password")
    fun recoverPassword(@Body request: RecoverPasswordRequest): Call<RecoverPasswordResponse>

    @POST("/reset-password")
    fun resetPassword(@Body request: ResetPasswordRequest): Call<ResetPasswordResponse>

    @POST("/refresh-token")
    fun refreshToken(@Body request: RefreshTokenRequest): Call<RefreshTokenResponse>

    @POST("/refeicoes")
    fun refeicoes( @Header("Authorization") token: String, @Body request: RefeicaoRequest): Call<RefeicaoResponse>

    @GET("/estudantes")
    fun estudantes( @Header("Authorization") token: String, @Query("matricula") matricula: String): Call<EstudanteResponse>
}
