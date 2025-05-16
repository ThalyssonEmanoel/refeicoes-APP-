package com.example.refeicoes.api

import com.google.gson.Gson
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response

abstract class BaseCallback<T> : Callback<T> {

    /**
     * Método chamado quando a resposta é bem-sucedida.
     */
    abstract fun onSuccess(response: Response<T>)

    /**
     * Método chamado quando há erro, seja no parse do errorBody ou falha de conexão.
     */
    abstract fun onError(errorMessage: String)

    override fun onResponse(call: Call<T>, response: Response<T>) {
        if (response.isSuccessful) {
            onSuccess(response)
        } else {
            val errorBody = response.errorBody()?.string()
            var errorMessage = "Erro: ${response.code()}"
            if (!errorBody.isNullOrEmpty()) {
                try {
                    val errorResponse = Gson().fromJson(errorBody, ErrorResponse::class.java)
                    errorMessage = errorResponse.message
                } catch (e: Exception) {
                    e.printStackTrace()
                }
            }
            onError(errorMessage)
        }
    }

    override fun onFailure(call: Call<T>, t: Throwable) {
        onError("Falha na conexão: ${t.message}")
    }
}
