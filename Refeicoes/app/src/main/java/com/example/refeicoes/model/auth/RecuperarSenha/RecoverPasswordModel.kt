package com.example.refeicoes.model.auth.RecuperarSenha

data class RecoverPasswordRequest (
    val email: String
)

data class RecoverPasswordResponse(
    val message: String  // ou outros campos que sua API retorne
)