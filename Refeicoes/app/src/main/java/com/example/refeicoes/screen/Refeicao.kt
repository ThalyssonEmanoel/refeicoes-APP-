package com.example.refeicoes.screen

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.refeicoes.R
import com.example.refeicoes.componentes.MenuDrawer
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE
import com.example.refeicoes.ui.theme.plataformaFontBlack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Refeicao(navController: NavController) {
    MenuDrawer(
        currentScreen = "Refeição",
        onItemSelected = { item ->
            when (item) {
                "Refeição" -> {} // já está
                "Relatórios" -> navController.navigate("relatorios")
                "Logout" -> navController.navigate("loginScreen") {
                    popUpTo("refeicao") { inclusive = true }
                }
            }
        }
    ) { paddingValues ->

        var qrCodeValue by remember { mutableStateOf("") }
        var refeicoesCadastradas by remember { mutableIntStateOf(0) }
        var usuarioEncontrado by remember { mutableStateOf(false) }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Button(
                onClick = {
                    qrCodeValue = "5756317944178"
                    refeicoesCadastradas++
                    usuarioEncontrado = true
                },
                modifier = Modifier.padding(top = 16.dp)
            ) {
                Text("Simular leitura de QR Code")
            }

            if (usuarioEncontrado) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(top = 16.dp)
                ) {
                    OutlinedButton(
                        onClick = {},
                        enabled = false,
                        border = BorderStroke(1.dp, Color(0xFF388E3C)),
                        colors = ButtonDefaults.outlinedButtonColors(
                            containerColor = Color.Transparent,
                            contentColor = Color(0xFF388E3C),
                            disabledContentColor = Color(0xFF388E3C)
                        ),
                        modifier = Modifier
                            .padding(vertical = 16.dp)
                            .height(48.dp)
                    ) {
                        Icon(Icons.Default.Check, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text("Refeição cadastrada!")
                    }
                }

                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Min) // altura mínima que acomoda os filhos
                        .padding(16.dp),
                    elevation = CardDefaults.cardElevation(4.dp)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .fillMaxHeight() // garante altura total do Card
                            .padding(16.dp)
                    ) {
                        // Dados à esquerda
                        Column(
                            modifier = Modifier
                                .weight(1f) // ocupa espaço restante
                                .align(Alignment.CenterVertically)
                        ) {
                            Text("Kim Carter", fontWeight = FontWeight.Bold)
                            Text("Matrícula: $qrCodeValue")
                            Text("Edificações 2A")
                        }

                        // Imagem à direita, ocupando toda altura do Card
                        Image(
                            painter = painterResource(R.drawable.ic_launcher_foreground),
                            contentDescription = null,
                            modifier = Modifier
                                .fillMaxHeight()
                                .width(80.dp) // ajuste a largura conforme desejar
                        )
                    }
                }
            }

            Text(
                text = "Refeições cadastradas hoje: $refeicoesCadastradas",
                fontSize = 16.sp,
                modifier = Modifier
                    .align(Alignment.CenterHorizontally)
                    .padding(top = 24.dp)
            )
        }
    }
}


@Preview(showSystemUi = true, showBackground = true)
@Composable
fun RefeicaoPreview() {
    val context = androidx.compose.ui.platform.LocalContext.current
    val navController = remember { NavController(context) }
    Refeicao(navController = navController)

}
