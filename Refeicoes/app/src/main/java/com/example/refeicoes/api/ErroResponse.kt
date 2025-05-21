package com.example.refeicoes.api

data class ErrorResponse(
    val error: Boolean? = null,
    val code: Int,
    val message: Any // pode ser String ou List<ErroDetalhado>
)

data class ErroDetalhado(
    val path: String,
    val message: String
)
