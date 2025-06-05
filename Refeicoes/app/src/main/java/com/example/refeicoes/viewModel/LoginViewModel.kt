package com.example.refeicoes.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.api.network.ApiService
import com.example.refeicoes.model.auth.Login.LoginRequest
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val apiService: ApiService,
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    private val _loginState = MutableStateFlow<UiState<Unit>>(UiState.Loading)
    val loginState: StateFlow<UiState<Unit>> = _loginState.asStateFlow()

    fun fazerLogin(email: String, senha: String) {
        viewModelScope.launch {
            _loginState.value = UiState.Loading
            try {
                val request = LoginRequest(email, senha)
                val response = apiService.login(request)
                if (response.isSuccessful && response.body()?.data != null) {
                    val loginData = response.body()!!.data
                    dataStoreManager.saveTokens(loginData.accessToken, loginData.refreshToken)
                    _loginState.value = UiState.Success(Unit)
                } else {
                    _loginState.value = UiState.Error("Erro: ${response.code()}")
                }
            } catch (e: Exception) {
                _loginState.value = UiState.Error("Erro: ${e.localizedMessage}")
            }
        }
    }
}
