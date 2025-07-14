package com.example.refeicoes.api.network

data class ErrorResponse(
    val error: Boolean? = null,
    val code: Int,
    val message: Any // pode ser String ou List<ErroDetalhado>
)

data class ErroDetalhado(
    val path: String,
    val message: String
)
//Erro do zod é diferente dos erros normais que nós temos
data class ZodErrorResponse(
    val code: Int,
    val message: List<ErroDetalhado>
)

