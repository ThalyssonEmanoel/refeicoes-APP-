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
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE
import com.example.refeicoes.ui.theme.plataformaFontBlack

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRelatorioScreen(
    navController: NavController,
    relatorios: List<RelatorioDto>
) {
    Scaffold(
        containerColor = WHITE,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GREEN,
                    titleContentColor = plataformaFontBlack,
                ),
                title = {
                    Text(
                        "Lista de Relatórios",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
            )
        },
    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(relatorios) { relatorio ->
                // Exiba os campos do seu RelatorioDto aqui
                Text(relatorio.toString(), modifier = Modifier.padding(16.dp))
                Divider()
            }
        }
    }
}