package com.example.refeicoes.screen
import android.annotation.SuppressLint
import android.app.Application
import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.refeicoes.componentes.InputTexto
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import com.example.refeicoes.componentes.PressButtom
import com.example.refeicoes.ui.theme.WHITE
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.ui.res.painterResource
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.refeicoes.R
import com.example.refeicoes.viewModel.LoginUiState
import com.example.refeicoes.viewModel.LoginViewModel


/**
 * Boa parte de todo esse código foi pego do KelSvin haha
 * Chat tbm tem seu mérito pq meu deus do céu eu não entendi bulhufas da estrutura que foi utilizada para guardar e utilizar os tokens
 */
@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
fun LoginScreen(
    navController: NavController,
) {
    val context = LocalContext.current
    val application = context.applicationContext as Application

    // Cria a instância do LoginViewModel passando a Application pelo ViewModelProvider.Factory
    // Isso é necessário porque o LoginViewModel é um AndroidViewModel, que precisa de Application no construtor.
    val loginViewModel: LoginViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                if (modelClass.isAssignableFrom(LoginViewModel::class.java)) {
                    @Suppress("UNCHECKED_CAST")
                    return LoginViewModel(application) as T
                }
                throw IllegalArgumentException("Unknown ViewModel class")
            }
        }
    )

    val uiState = loginViewModel.loginUiState

    Scaffold(
        containerColor = WHITE,
        topBar = {
            TopAppBar(
                title = {},
                modifier = Modifier.height(25.dp)
            )
        },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            var email by remember { mutableStateOf("") }
            var senha by remember { mutableStateOf("") }

            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 32.dp, 0.dp, 0.dp)
            ){
                Text(
                    text = "Sistema de refeições",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Normal
                )
            }

            Image(
                painter = painterResource(id = R.mipmap.ic_launcher_foreground),
                contentDescription = "Logo do app",
                modifier = Modifier
                    .height(200.dp)
                    .width(1000.dp)
                    .align(Alignment.CenterHorizontally)
            )

            InputTexto(
                value = email,
                onValueChange = { email = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 0.dp, 24.dp, 0.dp),
                label = "Email",
                maxLines = 1,
                keyboardType = KeyboardType.Text,
                isPassword = false
            )

            InputTexto(
                value = senha,
                onValueChange = { senha = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 16.dp, 24.dp, 0.dp),
                label = "Senha",
                maxLines = 1,
                keyboardType = KeyboardType.Text,
                isPassword = true
            )

            PressButtom(
                onClick = {
                    loginViewModel.login(email, senha)
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp, start = 24.dp, end = 24.dp)
                    .height(56.dp),
                texto = "Entrar"
            )

            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp, vertical = 32.dp ),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = "Esqueceu a senha?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal
                )
                Spacer(modifier = Modifier.weight(1f))
                ClickableText(
                    text = AnnotatedString("Recuperar senha"),
                    onClick = {
                        navController.navigate("recuperarSenha") {
                            popUpTo("login") { inclusive = true }
                        }
                    },
                    style = TextStyle(
                        color = Color(0xFF42A5F5),
                        fontSize = 16.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }

            when (val state = uiState) {
                is LoginUiState.Loading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.CenterHorizontally)
                    )
                }
                is LoginUiState.Success -> {
                    LaunchedEffect(Unit) {
                        navController.navigate("refeicao") {
                            popUpTo("loginScreen") { inclusive = true }
                        }
                    }
                }
                is LoginUiState.Error -> {
                    LaunchedEffect(state.message) {
                        Toast.makeText(context, state.message, Toast.LENGTH_LONG).show()
                    }
                }
                else -> {
                    // Caso padrão para quando o estado for 'Idle' ou algo que não esteja tratado explicitamente.
                    // Você pode deixar vazio ou adicionar um fallback.
                }
            }

        }
    }
}


//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun LoginScreenPreview() {
//    val context = androidx.compose.ui.platform.LocalContext.current
//    val navController = remember { NavController(context) }
//
//    LoginScreen(navController = navController)
//}
