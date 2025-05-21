package com.example.refeicoes.api

data class ZodErrorResponse(
    val code: Int,
    val message: List<ErroDetalhado>
)
