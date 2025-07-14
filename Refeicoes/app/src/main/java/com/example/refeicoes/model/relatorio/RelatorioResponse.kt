package com.example.refeicoes.model.relatorio

data class RelatorioResponse(
    val error: Boolean,
    val code: Int,
    val message: String,
    val data: RelatorioData
)

data class RelatorioData(
    val data: List<RelatorioDto>,
    val totalCount: Int,
    val dataInicio: String,
    val dataTermino: String
)

data class RelatorioDto(
    val _id: String,
    val estudante: EstudanteRelatorio,
    val data: String,
    val tipoRefeicao: String,
    val usuarioRegistrou: String
)

data class EstudanteRelatorio(
    val id: String,
    val nome: String,
    val matricula: String,
    val curso: String,
    val turma: String
)
