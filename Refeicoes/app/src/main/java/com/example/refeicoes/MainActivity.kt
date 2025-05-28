package com.example.refeicoes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.screen.AlterarSenha
import com.example.refeicoes.screen.ListaRelatorioScreen
import com.example.refeicoes.screen.LoginScreen
import com.example.refeicoes.screen.RecuperarSenha
import com.example.refeicoes.screen.Refeicao
import com.example.refeicoes.screen.RelatorioScreen
import com.example.refeicoes.ui.theme.RefeicoesTheme
import androidx.compose.runtime.*
import com.example.refeicoes.api.config.RetrofitClient

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        RetrofitClient.init(applicationContext)
        val dataStoreManager = DataStoreManager(applicationContext)

        enableEdgeToEdge()

        setContent {
            var startDestination by remember { mutableStateOf<String?>(null) }

            LaunchedEffect(Unit) {
                val refreshToken = dataStoreManager.getRefreshToken()
                startDestination = if (!refreshToken.isNullOrEmpty()) {
                    "refeicao"
                } else {
                    "loginScreen"
                }
            }

            // Só exibe a UI depois que definimos a tela inicial
            startDestination?.let { initialRoute ->
                RefeicoesTheme {
                    val navController = rememberNavController()
                    NavHost(navController = navController, startDestination = initialRoute) {
                        composable("loginScreen") { LoginScreen(navController) }
                        composable("recuperarSenha") { RecuperarSenha(navController) }
                        composable("alterarSenha") { AlterarSenha(navController) }
                        composable("refeicao") { Refeicao(navController) }
                        composable("relatorioScreen") { RelatorioScreen(navController) }
                        composable("listaRelatorioScreen") { ListaRelatorioScreen(navController) }
                    }
                }
            }
        }
    }
}
