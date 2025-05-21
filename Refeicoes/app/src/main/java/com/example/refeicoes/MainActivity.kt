package com.example.refeicoes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.refeicoes.route.Routes
import com.example.refeicoes.screen.AlterarSenha
import com.example.refeicoes.screen.LoginScreen
import com.example.refeicoes.screen.RecuperarSenha
import com.example.refeicoes.screen.Refeicao
import com.example.refeicoes.ui.theme.RefeicoesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            RefeicoesTheme {
                val navController = rememberNavController()

                NavHost(navController = navController, startDestination = Routes.LOGIN) {
                    composable(route = Routes.LOGIN) {
                        LoginScreen(navController)
                    }
                    composable(route = Routes.RECUPERAR_SENHA) {
                        RecuperarSenha(navController)
                    }
                    composable(route = Routes.ALTERAR_SENHA) {
                        AlterarSenha(navController)
                    }
                    composable(route = Routes.REFEICAO) {
                        Refeicao(navController)
                    }
                }
            }
        }
    }
}
