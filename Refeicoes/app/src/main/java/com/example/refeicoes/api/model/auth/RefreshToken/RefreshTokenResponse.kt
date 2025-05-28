package com.example.refeicoes.api.model.auth.RefreshToken

data class RefreshTokenResponse(
    val error: Boolean,
    val code: Int,
    val message: String,
    val data: RefreshData
)
data class RefreshData (
    val accessToken: String
)