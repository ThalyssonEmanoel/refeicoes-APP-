package com.example.refeicoes.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE
import com.example.refeicoes.ui.theme.plataformaFontBlack

data class Relatorio(
    val nome: String,
    val turma: String,
    val refeicao: String,
    val dataHora: String
)

val relatoriosFakes = listOf(
    Relatorio("Velma Lang", "Edificações 2ºA", "Contraturno", "29/04/2025 12:38"),
    Relatorio("Toni Sporer", "Edificações 2ºA", "Projeto", "29/04/2025 12:39"),
    Relatorio("Kent Smith", "Edificações 2ºA", "Contraturno", "29/04/2025 12:40"),
    Relatorio("Stewart Streich", "Edificações 2ºA", "Projeto", "29/04/2025 12:41"),
    Relatorio("Clarence Feil", "Edificações 2ºA", "Turma", "29/04/2025 12:42"),
    Relatorio("Leslie Kilback", "Edificações 2ºA", "Estágio", "29/04/2025 12:43")
)

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRelatorioScreen(navController: NavController) {
    Scaffold(
        containerColor = WHITE,
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text("Relatórios", maxLines = 1, overflow = TextOverflow.Ellipsis)
                },
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GREEN,
                    titleContentColor = plataformaFontBlack
                ),
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .padding(horizontal = 16.dp)
        ) {
            items(relatoriosFakes) { relatorio ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 4.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(text = relatorio.nome, style = MaterialTheme.typography.titleMedium)
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(text = relatorio.turma)
                        Text(text = "Refeição: ${relatorio.refeicao}")
                        Text(text = relatorio.dataHora)
                    }
                }
            }
        }
    }
}

@Preview(showSystemUi = true)
@Composable
fun ListaRelatoriosPreview() {
    val navController = rememberNavController()
    ListaRelatorioScreen(navController = navController)
}
