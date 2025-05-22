package com.example.refeicoes.api.model.auth.Login

/**
 * Classe principal que representa a resposta do login.
 * Ela contém o "message", o objeto "data" e uma lista de erros.
 */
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

