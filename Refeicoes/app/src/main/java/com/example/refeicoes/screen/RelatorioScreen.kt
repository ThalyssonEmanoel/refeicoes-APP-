package com.example.refeicoes.screen

import android.annotation.SuppressLint
import android.net.Uri
import android.util.Log
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.refeicoes.api.DataStoreManager
import com.example.refeicoes.componentes.CustomDatePickerDialog
import com.example.refeicoes.componentes.InputTexto
import com.example.refeicoes.componentes.MenuDrawer
import com.example.refeicoes.componentes.PressButtom
import com.example.refeicoes.model.relatorio.RelatorioViewModel
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE
import com.example.refeicoes.ui.theme.plataformaFontBlack
import com.google.gson.Gson
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RelatorioScreen(
    navController: NavController,
    viewModel: RelatorioViewModel
) {
    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.getDefault())

    var dataInicio by remember { mutableStateOf(LocalDate.now()) }
    var dataTermino by remember { mutableStateOf(LocalDate.now()) }

    var showDatePickerInicio by remember { mutableStateOf(false) }
    var showDatePickerTermino by remember { mutableStateOf(false) }

    val loading by viewModel.loading.collectAsState()
    val error by viewModel.error.collectAsState()
    val relatorios by viewModel.relatorios.collectAsState()

    var navegarParaLista by remember { mutableStateOf(false) }

    val context = LocalContext.current
    var logoutRequested by remember { mutableStateOf(false) }

    if (logoutRequested) {
        LaunchedEffect(Unit) {
            val dataStoreManager = DataStoreManager(context)
            dataStoreManager.limparTokens()
            navController.navigate("loginScreen") {
                popUpTo("refeicao") { inclusive = true }
            }
        }
    }

    LaunchedEffect(relatorios) {
        if (relatorios.isNotEmpty() && navegarParaLista) {
            val formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy")
            val inicioStr = dataInicio.format(formatter)
            val terminoStr = dataTermino.format(formatter)
            val relatoriosJson = Uri.encode(Gson().toJson(relatorios))
            navController.navigate("listaRelatorioScreen/$relatoriosJson/$inicioStr/$terminoStr")
            navegarParaLista = false
        }
    }

    if (showDatePickerInicio) {
        CustomDatePickerDialog(
            initialDate = dataInicio,
            onDateSelected = {
                dataInicio = it
                showDatePickerInicio = false
            },
            onDismissRequest = { showDatePickerInicio = false }
        )
    }

    if (showDatePickerTermino) {
        CustomDatePickerDialog(
            initialDate = dataTermino,
            onDateSelected = {
                dataTermino = it
                showDatePickerTermino = false
            },
            onDismissRequest = { showDatePickerTermino = false }
        )
    }

    MenuDrawer(
        currentScreen = "Relatórios",
        onItemSelected = { item ->
            when (item) {
                "Refeição" -> navController.navigate("refeicao") {
                    popUpTo("relatorioScreen") { inclusive = true }
                }
                "Relatórios" -> {}
                "Logout" -> {
                    logoutRequested = true
                }
            }
        }
    ) { paddingValues ->

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            InputTexto(
                value = dataInicio.format(formatter),
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, top = 24.dp),
                label = "Data de início",
                maxLines = 1,
                keyboardType = KeyboardType.Text,
                isPassword = false,
                trailingIcon = {
                    IconButton(onClick = { showDatePickerInicio = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Selecionar data")
                    }
                },
                readOnly = true
            )

            InputTexto(
                value = dataTermino.format(formatter),
                onValueChange = {},
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(start = 24.dp, end = 24.dp, top = 16.dp),
                label = "Data de término",
                maxLines = 1,
                keyboardType = KeyboardType.Text,
                isPassword = false,
                trailingIcon = {
                    IconButton(onClick = { showDatePickerTermino = true }) {
                        Icon(Icons.Default.DateRange, contentDescription = "Selecionar data")
                    }
                },
                readOnly = true
            )

            PressButtom(
                onClick = {
                    viewModel.buscarRelatorios(
                        dataInicio,
                        dataTermino
                    )
                    navegarParaLista = true
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp, start = 24.dp, end = 24.dp)
                    .height(56.dp),
                texto = "Gerar relatório"

            )
            

            if (loading) {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
            }
            error?.let {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "Erro: $it", 
                        color = MaterialTheme.colorScheme.error
                    )
                }
            }
        }
    }
}
