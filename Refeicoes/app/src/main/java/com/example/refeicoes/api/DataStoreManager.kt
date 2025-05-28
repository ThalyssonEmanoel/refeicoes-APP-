package com.example.refeicoes.api

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.first

// Extensão do Context para acessar o DataStore
private val Context.dataStore by preferencesDataStore(name = "auth_preferences")

class DataStoreManager(private val context: Context) {

    suspend fun saveTokens(accessToken: String, refreshToken: String) {
        context.dataStore.edit { prefs ->
            prefs[stringPreferencesKey("access_token")] = accessToken
            prefs[stringPreferencesKey("refresh_token")] = refreshToken
        }
    }

    suspend fun getAccessToken(): String? {
        val prefs = context.dataStore.data.first()
        return prefs[stringPreferencesKey("access_token")]
    }

    suspend fun getRefreshToken(): String? {  //AQUI ESTÁ O PROBLEMA DO TOKEN NÃO EXPIRAR
        val prefs = context.dataStore.data.first()
        return prefs[stringPreferencesKey("refresh_token")]
    }

    suspend fun clearTokens() {
        context.dataStore.edit { prefs ->
            prefs.remove(stringPreferencesKey("access_token"))
            prefs.remove(stringPreferencesKey("refresh_token"))
        }
    }
}
