package com.example.refeicoes.model.refeicoes

data class EstudanteSimplificadoSimples(
    val matricula: String,
    val nome: String,
    val turma: TurmaSimples
)

data class TurmaSimples(
    val descricao: String
)
