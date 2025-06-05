//package com.example.refeicoes.screen
//import android.annotation.SuppressLint
//import android.widget.Toast
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
//import androidx.compose.foundation.shape.RoundedCornerShape
//import androidx.compose.foundation.verticalScroll
//import androidx.compose.material3.ExperimentalMaterial3Api
//import androidx.compose.material3.Scaffold
//import androidx.compose.material3.Text
//import androidx.compose.material3.TopAppBarDefaults
//import androidx.compose.runtime.Composable
//import androidx.compose.runtime.mutableStateOf
//import androidx.compose.runtime.remember
//import androidx.compose.ui.Modifier
//import androidx.compose.ui.text.input.KeyboardType
//import androidx.compose.ui.unit.dp
//import androidx.navigation.NavController
//import com.example.refeicoes.componentes.InputTexto
//import androidx.compose.runtime.getValue
//import androidx.compose.runtime.setValue
//import com.example.refeicoes.componentes.PressButtom
//import com.example.refeicoes.ui.theme.WHITE
//import androidx.compose.material.icons.Icons
//import androidx.compose.material.icons.automirrored.filled.ArrowBack
//import androidx.compose.material3.CenterAlignedTopAppBar
//import androidx.compose.material3.Icon
//import androidx.compose.material3.IconButton
//import androidx.compose.ui.graphics.Color
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.style.TextOverflow
//import com.example.refeicoes.api.network.BaseCallback
//import com.example.refeicoes.api.config.RetrofitClient
//import com.example.refeicoes.api.model.auth.RecuperarSenha.RecoverPasswordRequest
//import com.example.refeicoes.api.model.auth.RecuperarSenha.RecoverPasswordResponse
//import com.example.refeicoes.ui.theme.GREEN
//import com.example.refeicoes.ui.theme.plataformaFontBlack
//import retrofit2.Response
//
//
//@Composable
//@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
//@OptIn(ExperimentalMaterial3Api::class)
//fun RecuperarSenha(navController: NavController) {
//    val context = LocalContext.current
//    Scaffold(
//        containerColor = WHITE,
//        topBar = {
//            CenterAlignedTopAppBar(
//                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
//                    containerColor = GREEN,
//                    titleContentColor = plataformaFontBlack,
//                ),
//                title = {
//                    Text(
//                        "Recuperar senha",
//                        maxLines = 1,
//                        overflow = TextOverflow.Ellipsis
//                    )
//                },
//                navigationIcon = {
//                    IconButton(onClick = { navController.navigate("loginScreen"){
//                        popUpTo("recuperarSenha") { inclusive = true }
//                    } }) {
//                        Icon(
//                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                            contentDescription = "Voltar"
//                        )
//                    }
//                },
//                scrollBehavior = null
//            )
//        }
//    ) { paddingValues ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//                .verticalScroll(rememberScrollState())
//        ) {
//            var email by remember { mutableStateOf("") }
//
//            androidx.compose.material3.Surface(
//                color = Color(0xFFE6E0E9),
//                tonalElevation = 0.dp,
//                shadowElevation = 5.dp,
//                shape = RoundedCornerShape(5.dp),
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 16.dp, vertical = 24.dp)
//            ) {
//                Text(
//                    text = "Digite seu e-mail cadastrado. Enviaremos um link para redefinir sua senha.",
//                    modifier = Modifier.padding(16.dp)
//                )
//            }
//
//            InputTexto(
//                value = email,
//                onValueChange = { email = it },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(horizontal = 24.dp, vertical = 0.dp),
//                label = "Email",
//                maxLines = 1,
//                keyboardType = KeyboardType.Text,
//                isPassword = false
//            )
//
//            PressButtom(
//                onClick = {
//                    val request = RecoverPasswordRequest(email = email)
//                    RetrofitClient.apiService.recoverPassword(request)
//                        .enqueue(object : BaseCallback<RecoverPasswordResponse>() {
//                            override fun onSuccess(response: Response<RecoverPasswordResponse>) {
//                                println("Indo para a tela de recuperar senha!")
//                                navController.navigate("alterarSenha") {
//                                    popUpTo("recuperarSenha") { inclusive = true }
//                                }
//                            }
//                            override fun onError(errorMessage: String) {
//                                Toast.makeText(
//                                    context,
//                                    errorMessage,
//                                    Toast.LENGTH_LONG
//                                ).show()
//                            }
//                        })
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(top = 32.dp, start = 24.dp, end = 24.dp)
//                    .height(56.dp),
//                texto = "Enviar código"
//            )
//        }
//    }
//}
//
////@Preview(showBackground = true, showSystemUi = true)
////@Composable
////fun RecuperarSenhaPreview() {
////    val context = androidx.compose.ui.platform.LocalContext.current
////    val navController = remember { NavController(context) }
////
////    RecuperarSenha(navController = navController)
////}
//
