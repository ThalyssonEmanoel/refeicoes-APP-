package com.example.refeicoes.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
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
import com.example.refeicoes.dto.estudantes.EstudanteResponse
import com.example.refeicoes.dto.refeicoes.RefeicaoRequest
import com.example.refeicoes.dto.refeicoes.RefeicaoResponse
import com.example.refeicoes.dto.refeicoes.EstudanteSimplificadoSimples
import com.example.refeicoes.dto.refeicoes.TurmaSimples
import retrofit2.Response

@Composable
fun Refeicao(navController: NavController) {
    MenuDrawer(
        currentScreen = "Refeição",
        onItemSelected = { item ->
            when (item) {
                "Refeição" -> {}
                "Relatórios" -> navController.navigate("relarioScreen")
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
        var aluno by remember { mutableStateOf<EstudanteSimplificadoSimples?>(null) }

        val acessToken = "Bearer eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJfaWQiOiI2ODNmMzA4ZjYyN2YxOWZjMGEwNTkzNTUiLCJlbWFpbCI6ImFkbWluQGdtYWlsLmNvbSIsImlhdCI6MTc0OTYwNjMxNiwiZXhwIjoxNzQ5NjkyNzE2fQ.SbktJOnC8nmiaZs_G5lis3GxT0xP46fmqsq8hq8J2ac"

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {

            // Scanner QR Code
            QRCodeScannerView(onCodeScanned = { scannedCode ->
                if (scannedCode != ultimaMatriculaLida) {
                    ultimaMatriculaLida = scannedCode
                    qrCodeValue = scannedCode

                    val request = RefeicaoRequest(matricula = qrCodeValue)

                    RetrofitClient.apiService.refeicoes(acessToken, request)
                        .enqueue(object : BaseCallback<RefeicaoResponse>() {
                            override fun onSuccess(response: Response<RefeicaoResponse>) {
                                val data = response.body()?.data
                                val estudante = data?.dadosAluno?.firstOrNull()
                                estudante?.let {
                                    aluno = EstudanteSimplificadoSimples(
                                        matricula = it.matricula,
                                        nome = it.nome,
                                        turma = TurmaSimples(it.turma.descricao)
                                    )
                                }
                                refeicoesCadastradas = data?.refeicoesHoje ?: 0

                                if (response.body()?.code == 201) {
                                    mensagem = "Refeição cadastrada!"
                                }
                            }

                            override fun onError(errorMessage: String) {
                                // Zera os dados antigos
                                aluno = null

                                val estudanteRequest = qrCodeValue
                                RetrofitClient.apiService.estudantes(acessToken, estudanteRequest)
                                    .enqueue(object : BaseCallback<EstudanteResponse>() {
                                        override fun onSuccess(response: Response<EstudanteResponse>) {
                                            val estudante = response.body()?.data?.data?.firstOrNull()
                                            if(estudante != null) {
                                                aluno = EstudanteSimplificadoSimples(
                                                    nome = estudante.nome,
                                                    matricula = estudante.matricula,
                                                    turma = TurmaSimples(estudante.turma.descricao)
                                                )
                                            } else {
                                                aluno = null // Garante que zere se a lista vier vazia
                                            }
                                        }

                                        override fun onError(errorMessage: String) {
                                            aluno = null // Garante que o card suma em qualquer erro
                                        }
                                    })

                                mensagem = errorMessage
                            }
                        })
                }
            })

            // Mensagens e informações do aluno
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {

                if (mensagem.isNotEmpty()) {
                    val isSucesso = mensagem.contains("cadastrada", ignoreCase = true)

                    OutlinedButton(
                        onClick = {},
                        enabled = false,
                        border = BorderStroke(1.dp, if (isSucesso) Color(0xFF388E3C) else Color.Red),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.Transparent,
                            contentColor = if (isSucesso) Color(0xFF388E3C) else Color.Red,
                            disabledContentColor = if (isSucesso) Color(0xFF388E3C) else Color.Red
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(48.dp)
                    ) {
                        Icon(
                            imageVector = if (isSucesso) Icons.Default.Check else Icons.Default.Close,
                            contentDescription = null
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(mensagem)
                    }

                }

                Spacer(modifier = Modifier.height(32.dp))

                if (aluno != null) {
                    Card(
                        modifier = Modifier.fillMaxWidth(),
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
                                Text("Aluno: ${aluno?.nome}", fontWeight = FontWeight.Bold)
                                Text("Matrícula: ${aluno?.matricula}")
                                Text("Turma: ${aluno?.turma?.descricao}")
                            }
                            val imagens = listOf(
                                R.drawable.estudante1,
                                R.drawable.estudante2,
                                R.drawable.estudante3,
                                R.drawable.estudante4,
                                R.drawable.estudante5,
                                R.drawable.estudante6,
                                R.drawable.estudante7,
                                R.drawable.estudante8,
                                R.drawable.estudante9,
                                R.drawable.estudante10,
                                R.drawable.estudante11,
                                R.drawable.estudante12
                            )
                            val imagemSorteada = remember { imagens.random() }

                            Image(
                                painter = painterResource(id = imagemSorteada),
                                contentDescription = null,
                                contentScale = ContentScale.Crop, // <<< ESSENCIAL
                                modifier = Modifier
                                    .width(100.dp)
                                    .aspectRatio(1f)
                                    .clip(CircleShape)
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
