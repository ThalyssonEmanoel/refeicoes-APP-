package com.example.refeicoes.viewModel

import com.example.refeicoes.model.auth.Login.LoginData

sealed class LoginUiState {
    object Idle : LoginUiState()
    object Loading : LoginUiState()
    data class Success(val data: LoginData) : LoginUiState()
    data class Error(val message: String) : LoginUiState()
}

