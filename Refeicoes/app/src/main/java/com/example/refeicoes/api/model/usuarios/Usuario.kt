package com.example.refeicoes.api.model.usuarios


/**
 * Representa o usuário que vem dentro de "data.user",
 * incluindo tokens, dados pessoais, permissões, grupos, unidades, etc.
 */
data class Usuario(
    val accesstoken: String?,
    val refreshtoken: String?,
    val _id: String?,
    val nome: String?,
    val email: String?,
    val ativo: Boolean?,
)

