package com.example.refeicoes.screen

import android.annotation.SuppressLint
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.refeicoes.model.relatorio.RelatorioDto
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE
import com.example.refeicoes.ui.theme.plataformaFontBlack
import com.example.refeicoes.R
import java.time.ZonedDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRelatorioScreen(
    navController: NavController,
    relatorios: List<RelatorioDto>
) {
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
                        "Relatório",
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
                val imagemSorteada = remember { imagens.random() }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.Start
                ) {
                    Image(
                        painter = painterResource(id = imagemSorteada),
                        contentDescription = "Imagem do relatório",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                    )
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        // Aqui você coloca os campos que quiser mostrar do seu RelatorioDto
                        Text(
                            text = relatorio.estudante.nome?.toString() ?: "Nome não informado",
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = relatorio.estudante.turma?: "Descrição não disponível",
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Refeição: ${relatorio.tipoRefeicao ?: "Não informada"}",
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Data: ${formatarData(relatorio.data)}",
                            style = MaterialTheme.typography.bodySmall,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
                Divider()
            }
        }
    }
}
fun formatarData(dataIso: String?): String {
    return try {
        val data = ZonedDateTime.parse(dataIso)
        val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm", Locale.getDefault())
        data.format(formatter)
    } catch (e: Exception) {
        "Data inválida"
    }
}