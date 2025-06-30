package com.example.refeicoes.model.relatorio

data class RelatorioResponse(
    val error: Boolean,
    val code: Int,
    val message: String,
    val data: RelatorioData
)

data class RelatorioData(
    val data: List<RelatorioDto>
)

data class RelatorioDto(
    val id: String,
    val dataRefeicao: String,
    val tipoRefeicao: String,
    val estudante: EstudanteRelatorio,
    val consumido: Boolean,
    val dataConsumo: String?
)

data class EstudanteRelatorio(
    val matricula: String,
    val nome: String,
    val turma: String
)