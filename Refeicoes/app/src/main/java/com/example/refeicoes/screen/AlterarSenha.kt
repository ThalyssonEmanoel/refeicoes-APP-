//package com.example.refeicoes.screen
//import android.annotation.SuppressLint
//import android.widget.Toast
//import androidx.compose.foundation.layout.Column
//import androidx.compose.foundation.layout.fillMaxSize
//import androidx.compose.foundation.layout.fillMaxWidth
//import androidx.compose.foundation.layout.height
//import androidx.compose.foundation.layout.padding
//import androidx.compose.foundation.rememberScrollState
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
//import androidx.compose.ui.platform.LocalContext
//import androidx.compose.ui.text.style.TextOverflow
//import com.example.refeicoes.api.network.BaseCallback
//import com.example.refeicoes.api.config.RetrofitClient
//import com.example.refeicoes.ui.theme.GREEN
//import com.example.refeicoes.ui.theme.plataformaFontBlack
//import com.example.refeicoes.componentes.Dialog
//import com.example.refeicoes.api.model.auth.ResetarSenha.ResetPasswordRequest
//import com.example.refeicoes.api.model.auth.ResetarSenha.ResetPasswordResponse
//import retrofit2.Response
//
//
//@Composable
//@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
//@OptIn(ExperimentalMaterial3Api::class)
//fun AlterarSenha( navController: NavController ){
//    val context = LocalContext.current
//    Scaffold(
//        containerColor = WHITE,
//        topBar = {
//            val scrollBehavior = null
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
//                    IconButton(onClick = {
//                        navController.navigate("recuperarSenha"){
//                        popUpTo("alterarSenha") { inclusive = true }
//                    }}) {
//                        Icon(
//                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
//                            contentDescription = "Localized description"
//                        )
//                    }
//                },
//                scrollBehavior = scrollBehavior,
//            )
//        },
//
//        ) { paddingValues ->
//        Column(
//            modifier = Modifier
//                .fillMaxSize()
//                .padding(paddingValues)
//                .verticalScroll(rememberScrollState())
//        ) {
//            var showDialog by remember { mutableStateOf(true) }
//            var email by remember {
//                mutableStateOf("")
//            }
//            var code by remember {
//                mutableStateOf("")
//            }
//            var senha by remember { mutableStateOf("")}
//            if (showDialog) {
//                Dialog(
//                    texto = "Enviamos um código para o seu email.",
//                    onDismissRequest = { showDialog = false }
//                )
//            }
//            InputTexto(
//                value = email,
//                onValueChange = {
//                    email = it
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(24.dp, 24.dp, 24.dp, 0.dp),
//                label = "Email",
//                maxLines = 1,
//                keyboardType = KeyboardType.Text,
//                isPassword = false
//            )
//            InputTexto(
//                value = code,
//                onValueChange = {
//                    code = it
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(24.dp, 16.dp, 24.dp, 0.dp),
//                label = "Código",
//                maxLines = 1,
//                keyboardType = KeyboardType.Text,
//                isPassword = false
//            )
//            InputTexto(
//                value = senha,
//                onValueChange = {
//                    senha = it
//                },
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .padding(24.dp, 16.dp, 24.dp, 0.dp),
//                label = "Nova senha",
//                maxLines = 1,
//                keyboardType = KeyboardType.Text,
//                isPassword = true
//            )
//            PressButtom(
//                onClick = {
//                    val request = ResetPasswordRequest(email = email, code = code.toInt(), senha = senha)
//                    RetrofitClient.apiService.resetPassword(request)
//                        .enqueue(object : BaseCallback<ResetPasswordResponse>() {
//                            override fun onSuccess(response: Response<ResetPasswordResponse>) {
//                                println("Sucesso!")
//                                Toast.makeText(
//                                    context,
//                                    "Sua senha foi alterada com sucesso!",
//                                    Toast.LENGTH_LONG
//                                ).show()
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
////fun AlterarSenhaPreview() {
////    val context = androidx.compose.ui.platform.LocalContext.current
////    val navController = remember { NavController(context) }
////
////    AlterarSenha(navController = navController)
////}
