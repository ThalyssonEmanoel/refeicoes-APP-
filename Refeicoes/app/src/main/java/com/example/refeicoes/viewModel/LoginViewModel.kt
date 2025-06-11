package com.example.refeicoes.viewModel

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.api.RetrofitInstance
import com.example.refeicoes.model.auth.Login.LoginRequest
import com.example.refeicoes.model.auth.Login.ResponseErrorLogin
import com.google.gson.Gson
import kotlinx.coroutines.launch

class LoginViewModel(application: Application) : AndroidViewModel(application) {

    private val context = application.applicationContext

    var loginUiState by mutableStateOf<LoginUiState>(LoginUiState.Idle)
        private set

    fun login(email: String, senha: String) {
        loginUiState = LoginUiState.Loading

        viewModelScope.launch {
            try {
                val response = RetrofitInstance.api(context).login(LoginRequest(email, senha))

                if (response.isSuccessful) {
                    val body = response.body()
                    val data = body?.data
                    if (data != null) {
                        loginUiState = LoginUiState.Success(data)

                        DataStoreManager(context).salvarTokens(
                            accessToken = data.accessToken,
                            refreshToken = data.refreshToken
                        )
                    } else {
                        loginUiState = LoginUiState.Error("Resposta inválida do servidor")
                    }
                } else {
                    val errorBody = response.errorBody()?.string()
                    val errorResponse = if (errorBody != null) {
                        Gson().fromJson(errorBody, ResponseErrorLogin::class.java)
                    } else null
                    loginUiState = LoginUiState.Error(errorResponse!!.message)
                }
            } catch (e: Exception) {
                loginUiState = LoginUiState.Error(e.message ?: "Erro na requisição")
            }
        }
    }
}
