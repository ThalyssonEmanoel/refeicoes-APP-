package com.example.refeicoes.dto.refeicoes

data class EstudanteSimplificadoSimples(
    val matricula: String,
    val nome: String,
    val turma: TurmaSimples
)

data class TurmaSimples(
    val descricao: String
)
