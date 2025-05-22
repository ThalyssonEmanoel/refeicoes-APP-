package com.example.refeicoes.api.model.auth.ResetarSenha

data class ResetPasswordRequest (
    val email: String,
    val code: Int,
    val senha: String
)