package com.example.refeicoes.screen

import android.util.Log
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.refeicoes.R
import com.example.refeicoes.api.BaseCallback
import com.example.refeicoes.api.RetrofitClient
import com.example.refeicoes.componentes.MenuDrawer
import com.example.refeicoes.componentes.QRCodeScannerView
import com.example.refeicoes.dto.refeicoes.RefeicaoRequest
import com.example.refeicoes.dto.refeicoes.RefeicaoResponse
import retrofit2.Response

@Composable
fun Refeicao(navController: NavController) {
    MenuDrawer(
        currentScreen = "Refeição",
        onItemSelected = { item ->
            when (item) {
                "Refeição" -> {}
                "Relatórios" -> navController.navigate("relatorios")
                "Logout" -> navController.navigate("loginScreen") {
                    popUpTo("refeicao") { inclusive = true }
                }
            }
        }
    ) { paddingValues ->

        var qrCodeValue by remember { mutableStateOf("") }
        var refeicoesCadastradas by remember { mutableIntStateOf(0) }
        var mensagem by remember { mutableStateOf("") }
        var ultimaMatriculaLida by remember { mutableStateOf("") }

        val acessToken = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODJkMmY0NzNkMjBhYTQwMmRhM2NlODkiLCJlbWFpbCI6ImFkbWluQGdtYWlsLmNvbSIsImlhdCI6MTc0NzgwNTI2NCwiZXhwIjoxNzQ3ODMwNDY0fQ.8nV2BAA3r12chaFd-rGq6HQbgxb5LW6XKJBsOpTEelI"
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Parte superior: scanner
            QRCodeScannerView(onCodeScanned = { scannedCode ->
                if (scannedCode != ultimaMatriculaLida) {
                    ultimaMatriculaLida = scannedCode
                    qrCodeValue = scannedCode

                    // Cria o corpo da requisição com a matrícula do aluno
                    val request = RefeicaoRequest(matricula = qrCodeValue)

                    // Recupera o token salvo (exemplo: do SharedPreferences ou outro lugar)
                    val token = "Bearer ${acessToken}"

                    // Envia requisição com token no header
                    RetrofitClient.apiService.refeicoes(token, request)
                        .enqueue(object : BaseCallback<RefeicaoResponse>() {
                            override fun onSuccess(response: Response<RefeicaoResponse>) {
                                val mensagemApi = response.body()?.message
                                val codeRequisicao = response.body()?.code
                                Log.d("MeuApp", "Mensagem da API: $mensagemApi")

                                if (codeRequisicao == 201) {
                                    refeicoesCadastradas++
                                    mensagem = "Refeição cadastrada!"
                                }
                            //                                else {
//                                    mensagem = "Aluno não autorizado a almoçar."
//                                }
                            }

                            override fun onError(errorMessage: String) {
                                Log.d("MeuApp", "Erro na requisição: $errorMessage")
                                mensagem = errorMessage
                            }
                        })
                }
            })

            // Parte inferior: mensagens, informações e contador
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                if (mensagem.isNotEmpty()) {
                    OutlinedButton(
                        onClick = {},
                        enabled = false,
                        border = BorderStroke(1.dp, if (mensagem.contains("cadastrada")) Color(0xFF388E3C) else Color.Red),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.Transparent,
                            contentColor = if (mensagem.contains("cadastrada")) Color(0xFF388E3C) else Color.Red,
                            disabledContentColor = if (mensagem.contains("cadastrada")) Color(0xFF388E3C) else Color.Red
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(mensagem)
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                if (qrCodeValue.isNotEmpty()) {
                    Card(
                        modifier = Modifier
                            .fillMaxWidth(),
                        elevation = CardDefaults.cardElevation(4.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(128.dp)
                                .padding(8.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .align(Alignment.CenterVertically)
                            ) {
                                Text("Nome do Aluno: Lucas Fernandes da Silva", fontWeight = FontWeight.Bold)
                                Text("Matrícula: $qrCodeValue")
                                Text("Edificações 2A")
                            }
                            Image(
                                painter = painterResource(R.drawable.ic_launcher_foreground),
                                contentDescription = null,
                                modifier = Modifier
                                    .fillMaxHeight()
                                    .width(80.dp)
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "Refeições cadastradas hoje: $refeicoesCadastradas",
                    fontSize = 16.sp,
                    modifier = Modifier
                        .align(Alignment.CenterHorizontally)
                        .padding(bottom = 16.dp)
                )
            }
        }
    }
}