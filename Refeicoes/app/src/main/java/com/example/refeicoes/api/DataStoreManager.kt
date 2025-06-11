package com.example.refeicoes.api

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import kotlinx.coroutines.flow.map
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.firstOrNull

// Criação do DataStore
val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "auth")

class DataStoreManager(private val context: Context) {

    private val refreshTokenKey = stringPreferencesKey("refresh_token")
    private val accessTokenKey = stringPreferencesKey("access_token")

    // Função para salvar os tokens
    suspend fun salvarTokens(accessToken: String, refreshToken: String) {
        context.dataStore.edit { preferences ->
            preferences[accessTokenKey] = accessToken
            preferences[refreshTokenKey] = refreshToken
        }
    }

    suspend fun getRefreshToken(): String? {
        return context.dataStore.data
            .map { preferences ->
                preferences[refreshTokenKey]
            }.firstOrNull()
    }

    suspend fun getAccessToken(): String? {
        return context.dataStore.data
            .map { preferences -> preferences[accessTokenKey] }
            .firstOrNull()
    }

    val tokensFlow: Flow<Pair<String?, String?>> = context.dataStore.data
        .map { preferences ->
            val accessToken = preferences[accessTokenKey]
            val refreshToken = preferences[refreshTokenKey]
            Pair(accessToken, refreshToken)
        }


    suspend fun limparTokens() {
        context.dataStore.edit { preferences ->
            preferences.remove(accessTokenKey)
            preferences.remove(refreshTokenKey)
        }
    }
}

