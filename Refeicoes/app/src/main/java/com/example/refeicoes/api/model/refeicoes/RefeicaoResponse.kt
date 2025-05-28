package com.example.refeicoes.api.model.refeicoes

data class RefeicaoResponse(
    val error: Boolean,
    val code: Int,
    val message: String,
    val data: RefeicaoData
)

data class RefeicaoData(
    val dadosAluno: List<EstudanteSimplificado>,
    val refeicoesHoje: Int
)

data class EstudanteSimplificado(
    val _id: String,
    val matricula: String,
    val nome: String,
    val turma: Turma,
    val curso: Curso,
    val ativo: Boolean
)

data class Turma(
    val _id: String,
    val descricao: String
)

data class Curso(
    val _id: String,
    val nome: String,
    val contra_turnos: ContraTurnos
)

data class ContraTurnos(
    val segunda: Boolean,
    val terca: Boolean,
    val quarta: Boolean,
    val quinta: Boolean,
    val sexta: Boolean,
    val sabado: Boolean,
    val domingo: Boolean
)
