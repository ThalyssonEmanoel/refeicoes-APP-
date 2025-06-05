package com.example.refeicoes.model.auth.ResetarSenha

data class ResetPasswordRequest (
    val email: String,
    val code: Int,
    val senha: String
)

data class ResetPasswordResponse (
    val email: String
)