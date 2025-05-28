package com.example.refeicoes.api.model.estudantes

data class EstudanteResponse(
    val error: Boolean,
    val code: Int,
    val message: String,
    val data: EstudanteData
)

data class EstudanteData(
    val data: List<Estudante>
)

data class Estudante(
    val matricula: String,
    val nome: String,
    val turma: TurmaEstudante
)

data class TurmaEstudante(
    val descricao: String
)