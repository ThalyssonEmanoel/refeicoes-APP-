package com.example.refeicoes.model.auth.Login

data class LoginRequest(
    val email: String,
    val senha: String
)

data class LoginResponse(
    val error: Boolean,
    val code: Int,
    val message: String,
    val data: LoginData
)

data class LoginData(
    val accessToken: String,
    val refreshToken: String,
    val usuario: Usuario
)

data class Usuario(
    val _id: String,
    val nome: String,
    val email: String,
    val ativo: Boolean,
    val grupo: String
)

data class ResponseErrorLogin(
    val error: Boolean,
    val code: Int,
    val message: String,
)