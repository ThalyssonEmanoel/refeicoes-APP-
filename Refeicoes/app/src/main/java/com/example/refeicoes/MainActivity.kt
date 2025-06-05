package com.example.refeicoes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.runtime.LaunchedEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
//import com.example.refeicoes.screen.AlterarSenha
import com.example.refeicoes.screen.ListaRelatorioScreen
import com.example.refeicoes.screen.LoginScreen
//import com.example.refeicoes.screen.RecuperarSenha
//import com.example.refeicoes.screen.Refeicao
import com.example.refeicoes.screen.RelatorioScreen
import com.example.refeicoes.ui.theme.RefeicoesTheme
import androidx.compose.runtime.*
import com.example.refeicoes.viewModel.MainViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    private val mainViewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            RefeicoesTheme {
                val navController = rememberNavController()

                // Observar o estado de login
                val isLoggedIn by mainViewModel.isLoggedIn.collectAsState()

                // Decide a rota inicial
                val startDestination = if (isLoggedIn) "relatorioScreen" else "loginScreen"

                // Se o usuário for deslogado (ex: refresh token inválido), redireciona para login
                LaunchedEffect(isLoggedIn) {
                    if (!isLoggedIn) {
                        navController.navigate("loginScreen") {
                            popUpTo("relatorioScreen") { inclusive = true }
                        }
                    }
                }

                NavHost(navController = navController, startDestination = startDestination) {
                    composable("loginScreen") { LoginScreen(navController) }
//                    composable("recuperarSenha") { RecuperarSenha(navController) }
//                    composable("alterarSenha") { AlterarSenha(navController) }
//                    composable("refeicao") { Refeicao(navController) }
                    composable("relatorioScreen") { RelatorioScreen(navController) }
                    composable("listaRelatorioScreen") { ListaRelatorioScreen(navController) }
                }
            }
        }
    }
}

