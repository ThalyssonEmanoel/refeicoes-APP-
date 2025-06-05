package com.example.refeicoes.viewModel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.ViewModelFactoryDsl
import com.example.refeicoes.api.DataStoreManager
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class MainViewModel @Inject constructor(
    private val dataStoreManager: DataStoreManager
) : ViewModel() {

    // Fluxo que indica se o usuário está logado
    val isLoggedIn: StateFlow<Boolean> = dataStoreManager.accessToken
        .map { !it.isNullOrEmpty() }
        .stateIn(viewModelScope, SharingStarted.Eagerly, false)

    // Para logout manual (opcional)
    fun logout() {
        viewModelScope.launch {
            dataStoreManager.clearTokens()
        }
    }
}
