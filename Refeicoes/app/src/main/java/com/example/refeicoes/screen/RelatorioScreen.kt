package com.example.refeicoes.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.DateRange
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.refeicoes.componentes.CustomDatePickerDialog
import com.example.refeicoes.componentes.InputTexto
import com.example.refeicoes.componentes.PressButtom
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE
import com.example.refeicoes.ui.theme.plataformaFontBlack
import java.time.LocalDate
import java.time.format.DateTimeFormatter
import java.util.*

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RelatorioScreen(navController: NavController) {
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
                        "Relatórios",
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

        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy", Locale.getDefault())

        var dataInicio by remember { mutableStateOf(LocalDate.now()) }
        var dataTermino by remember { mutableStateOf(LocalDate.now()) }

        var showDatePickerInicio by remember { mutableStateOf(false) }
        var showDatePickerTermino by remember { mutableStateOf(false) }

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

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            InputTexto(
                value = dataInicio.format(formatter),
                onValueChange = {}, // não altera manualmente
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
                // para não permitir digitar manualmente
                readOnly = true
            )

            InputTexto(
                value = dataTermino.format(formatter),
                onValueChange = {}, // não altera manualmente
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
                    // Ação para gerar relatório
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp, start = 24.dp, end = 24.dp)
                    .height(56.dp),
                texto = "Gerar relatório"
            )
        }
    }
}
