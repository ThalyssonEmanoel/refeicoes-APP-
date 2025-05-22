package com.example.refeicoes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.refeicoes.screen.AlterarSenha
import com.example.refeicoes.screen.ListaRelatorioScreen
import com.example.refeicoes.screen.LoginScreen
import com.example.refeicoes.screen.RecuperarSenha
import com.example.refeicoes.screen.Refeicao
import com.example.refeicoes.screen.RelatorioScreen
import com.example.refeicoes.ui.theme.RefeicoesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
        )
        setContent {
            /**
             * @RefeicoesTheme Logo de início já é obrigatório definir o navController, depois utiliza o NavHost, nele irá ser passado a instância do navController e qual tela que será iniciada ao abrir o app
             * composable serve para definir as rotase logo depois terá que chamar a classe que será essa rota, "loginScreen" é um id para a classe "loginScreen"
             * */
            RefeicoesTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = "loginScreen") {
                    composable(
                        route = "loginScreen"
                    ) {
                        LoginScreen(navController)
                    };
                    composable(
                        route = "recuperarSenha"
                    ) {
                        RecuperarSenha(navController)
                    };
                    composable(
                        route = "alterarSenha"
                    ) {
                        AlterarSenha(navController)
                    }
                    composable("refeicao") {
                        Refeicao(navController)
                    }
                    composable(
                        route = "relarioScreen"
                    ) {
                        RelatorioScreen(navController)
                    }
                    composable(
                        route = "listaRelatorioScreen"
                    ) {
                        ListaRelatorioScreen(navController)
                    }
                }
            }
        }
    }
}