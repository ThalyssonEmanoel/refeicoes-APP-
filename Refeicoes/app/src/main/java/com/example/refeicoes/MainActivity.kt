package com.example.refeicoes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
//import com.example.refeicoes.screen.AlterarSenha
import com.example.refeicoes.screen.ListaRelatorioScreen
import com.example.refeicoes.screen.LoginScreen
//import com.example.refeicoes.screen.RecuperarSenha
import com.example.refeicoes.screen.Refeicao
import com.example.refeicoes.screen.RelatorioScreen
import com.example.refeicoes.ui.theme.RefeicoesTheme
import androidx.compose.runtime.*
import androidx.compose.ui.platform.LocalContext
import com.example.refeicoes.api.DataStoreManager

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


                // Se o usuário for deslogado (ex: refresh token inválido), redireciona para login
                val startDestination = if (isLoggedIn) "refeicao" else "loginScreen"



                NavHost(navController = navController, startDestination = startDestination) {
                    composable("loginScreen") { LoginScreen(navController) }
//                    composable("recuperarSenha") { RecuperarSenha(navController) }
//                    composable("alterarSenha") { AlterarSenha(navController) }
                    composable("refeicao") { Refeicao(navController) }
                    composable("relatorioScreen") { RelatorioScreen(navController) }
                    composable("listaRelatorioScreen") { ListaRelatorioScreen(navController) }
                }
            }
        }
    }
}

