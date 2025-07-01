package com.example.refeicoes.model.relatorio

data class RelatorioResponse(
    val error: Boolean,
    val code: Int,
    val message: String,
    val data: List<RelatorioDto>  // array direto aqui
)

data class RelatorioDto(
    val _id: String,  // note que no JSON é _id, não id
    val estudante: EstudanteRelatorio,
    val data: String,  // timestamp ISO 8601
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
