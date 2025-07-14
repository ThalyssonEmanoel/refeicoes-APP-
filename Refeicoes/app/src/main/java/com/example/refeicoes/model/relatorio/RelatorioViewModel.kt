package com.example.refeicoes.model.relatorio

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.refeicoes.api.network.ApiService
import com.example.refeicoes.model.relatorio.RelatorioDto
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

class RelatorioViewModel(private val apiService: ApiService) : ViewModel() {

    private val _relatorios = MutableStateFlow<List<RelatorioDto>>(emptyList())
    val relatorios: StateFlow<List<RelatorioDto>> = _relatorios

    private val _loading = MutableStateFlow(false)
    val loading: StateFlow<Boolean> = _loading

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun buscarRelatorios(dataInicio: LocalDate, dataFim: LocalDate) {
        val formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd", Locale.getDefault())
        _loading.value = true
        viewModelScope.launch {
            try {
                val response = apiService.getRelatorios(
                    dataInicio.format(formatter),
                    dataFim.format(formatter)
                )
                Log.d("TAG", "Está é a data de inicio: $response")
                if (response.isSuccessful) {
                    val relatorioResponse = response.body()
                    if (relatorioResponse != null && !relatorioResponse.error) {
                        _relatorios.value = relatorioResponse.data.data
                        _error.value = null
                    } else {
                        _error.value = relatorioResponse?.message ?: "Erro ao buscar relatórios"
                    }
                } else {
                    _error.value = "Erro na requisição: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = e.message ?: "Erro desconhecido"
            } finally {
                _loading.value = false
            }
        }
    }
}