package com.example.refeicoes.api.network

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
            var errorMessage = "Erro: ${response.message()}"

            if (!errorBody.isNullOrEmpty()) {
                try {
                    val gson = Gson()
                    val baseError = gson.fromJson(errorBody, ErrorResponse::class.java)

                    // Detecta se `message` é uma lista (Zod)
                    if (baseError.message is List<*>) {
                        val listaErros = gson.fromJson(errorBody, ZodErrorResponse::class.java)
                        errorMessage = listaErros.message.joinToString(", ") { it.message }
                    } else {
                        errorMessage = baseError.message.toString()
                    }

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
