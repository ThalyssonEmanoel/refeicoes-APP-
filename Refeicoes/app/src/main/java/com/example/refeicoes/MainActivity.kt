package com.example.refeicoes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.refeicoes.screen.ListaRelatorioScreen
import com.example.refeicoes.screen.LoginScreen
import com.example.refeicoes.screen.Refeicao
import com.example.refeicoes.screen.RelatorioScreen
import com.example.refeicoes.ui.theme.RefeicoesTheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.model.relatorio.RelatorioDto
import com.example.refeicoes.model.relatorio.RelatorioViewModel
import com.example.refeicoes.screen.AlterarSenha
import com.example.refeicoes.screen.RecuperarSenha

import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            RefeicoesTheme {
                val navController = rememberNavController()
                val context = LocalContext.current
                val dataStoreManager = DataStoreManager(context)

                val tokens by dataStoreManager.tokensFlow.collectAsState(initial = Pair(null, null))
                val isLoggedIn = !tokens.first.isNullOrEmpty() && !tokens.second.isNullOrEmpty()

                val startDestination = if (isLoggedIn) "refeicao" else "loginScreen"

                NavHost(navController = navController, startDestination = startDestination) {
                    composable("loginScreen") { LoginScreen(navController) }
                    composable("recuperarSenha") { RecuperarSenha(navController) }
                    composable("alterarSenha") { AlterarSenha(navController) }
                    composable("refeicao") { Refeicao(navController) }
                    composable("relatorioScreen") {
                        val context = LocalContext.current
                        val apiService = remember { com.example.refeicoes.api.RetrofitInstance.api(context) }
                        val viewModel: RelatorioViewModel = remember { RelatorioViewModel(apiService) }

                        RelatorioScreen(navController = navController, viewModel = viewModel)
                    }
                    composable(
                        route = "listaRelatorioScreen/{relatoriosJson}/{inicio}/{termino}",
                        arguments = listOf(
                            navArgument("relatoriosJson") { type = NavType.StringType },
                            navArgument("inicio") { type = NavType.StringType },
                            navArgument("termino") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val relatoriosJson = backStackEntry.arguments?.getString("relatoriosJson") ?: "[]"
                        val inicio = backStackEntry.arguments?.getString("inicio") ?: ""
                        val termino = backStackEntry.arguments?.getString("termino") ?: ""

                        val relatorios = Gson().fromJson(relatoriosJson, Array<RelatorioDto>::class.java).toList()
                        ListaRelatorioScreen(navController, relatorios, inicio, termino)
                    }
                }
            }
        }
    }
}