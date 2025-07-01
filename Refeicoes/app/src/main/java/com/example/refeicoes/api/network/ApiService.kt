package com.example.refeicoes.api.network
import com.example.refeicoes.api.model.auth.RefreshTokenRequest
import com.example.refeicoes.api.model.auth.RefreshTokenResponse
import com.example.refeicoes.model.auth.Login.LoginRequest
import com.example.refeicoes.model.auth.Login.LoginResponse
import com.example.refeicoes.model.auth.RecuperarSenha.RecoverPasswordRequest
import com.example.refeicoes.model.auth.RecuperarSenha.RecoverPasswordResponse
import com.example.refeicoes.model.auth.ResetarSenha.ResetPasswordRequest
import com.example.refeicoes.model.auth.ResetarSenha.ResetPasswordResponse
import com.example.refeicoes.model.estudantes.EstudanteResponse
import com.example.refeicoes.model.refeicoes.RefeicaoRequest
import com.example.refeicoes.model.refeicoes.RefeicaoResponse
import com.example.refeicoes.model.relatorio.RelatorioResponse
import retrofit2.Call
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query

interface ApiService {
    // Endpoint para loginukj
    @POST("/login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    // Endpoint para recuperação de senha
    @POST("/forgot-password")
    suspend fun recoverPassword(@Body request: RecoverPasswordRequest): Call<RecoverPasswordResponse>

    //Endpoint para mudar a senha
    @POST("/reset-password")
    suspend fun resetPassword(@Body request: ResetPasswordRequest): Call<ResetPasswordResponse>

    @POST("/refresh-token")
    suspend fun refreshToken(@Body request: RefreshTokenRequest): Response<RefreshTokenResponse>

    @POST("/refeicoes")
    fun refeicoes(@Body request: RefeicaoRequest): Call<RefeicaoResponse>

    @GET("/estudantes")
    fun estudantes( @Query("matricula") matricula: String): Call<EstudanteResponse>

    @GET("refeicoes")
    suspend fun getRelatorios(
        @Query("dataInicio") dataInicio: String,
        @Query("dataTermino") dataFim: String
    ): Response<RelatorioResponse>
}
