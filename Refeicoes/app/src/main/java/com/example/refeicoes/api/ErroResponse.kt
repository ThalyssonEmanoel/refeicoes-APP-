package com.example.refeicoes.api

data class ErrorResponse(
    val message: String,
    val data: Any?,
    val errors: List<String>?
)
