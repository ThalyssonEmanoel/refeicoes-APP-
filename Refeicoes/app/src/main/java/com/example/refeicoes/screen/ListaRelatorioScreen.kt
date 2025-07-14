package com.example.refeicoes.screen

import android.annotation.SuppressLint
import android.content.Context
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.Paint
import android.graphics.pdf.PdfDocument
import android.net.Uri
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.FileProvider
import androidx.navigation.NavController
import com.example.refeicoes.model.relatorio.RelatorioDto
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE
import com.example.refeicoes.ui.theme.plataformaFontBlack
import com.example.refeicoes.R
import java.io.File
import java.io.FileOutputStream
import java.time.ZonedDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.util.Locale
import androidx.compose.material.icons.filled.Share

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ListaRelatorioScreen(
    navController: NavController,
    relatorios: List<RelatorioDto>,
    dataInicio: String,
    dataTermino: String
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

    val context = LocalContext.current
    
    // Ordenar relatórios por data (mais recentes primeiro)
    val relatoriosOrdenados = relatorios.sortedByDescending { relatorio ->
        try {
            ZonedDateTime.parse(relatorio.data)
        } catch (e: Exception) {
            ZonedDateTime.of(1970, 1, 1, 0, 0, 0, 0, ZoneId.systemDefault()) // Coloca datas inválidas no final
        }
    }
    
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
                    IconButton(onClick = { 
                        navController.navigate("relatorioScreen") {
                            popUpTo("listaRelatorioScreen") { inclusive = true }
                        }
                    }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                },
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    gerarPdfRelatorio(context, relatorios,dataInicio, dataTermino)
                },
                containerColor = GREEN
            ) {
                Icon(
                    imageVector = Icons.Filled.Share,
                    contentDescription = "Gerar PDF"
                )
            }
        }

    ) { paddingValues ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
        ) {
            items(relatoriosOrdenados) { relatorio ->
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
                        Text(
                            text = relatorio.estudante.nome ?: "Nome não informado",
                            style = MaterialTheme.typography.titleMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = relatorio.estudante.turma ?: "Turma não disponível",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Refeição: ${relatorio.tipoRefeicao ?: "Não informada"}",
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Data: ${formatarData(relatorio.data)}",
                            style = MaterialTheme.typography.bodySmall
                        )
                    }
                }
                Divider()
            }
        }
    }
}

fun formatarDataSimples(iso: String): String {
    return try {
        val data = ZonedDateTime.parse(iso)
        data.format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
    } catch (e: Exception) {
        "Data inválida"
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
fun gerarPdfRelatorio(
    context: Context,
    relatorios: List<RelatorioDto>,
    dataInicio: String,
    dataTermino: String
) {
    val document = PdfDocument()

    val pageWidth = 595
    val pageHeight = 842
    val margin = 40f
    var y = 0f
    var pageNumber = 1

    val titlePaint = Paint().apply {
        textSize = 20f
        isFakeBoldText = true
        textAlign = Paint.Align.CENTER
    }
    val headerPaint = Paint().apply {
        textSize = 12f
        isFakeBoldText = true
        textAlign = Paint.Align.LEFT
    }
    val normalPaint = Paint().apply {
        textSize = 10f
        textAlign = Paint.Align.LEFT
    }
    val linePaint = Paint().apply {
        strokeWidth = 1f
    }

    val logo = BitmapFactory.decodeResource(context.resources, R.drawable.logo_ifro)

    fun novaPagina(): PdfDocument.Page {
        val pageInfo = PdfDocument.PageInfo.Builder(pageWidth, pageHeight, pageNumber++).create()
        return document.startPage(pageInfo)
    }

    var page = novaPagina()
    var canvas = page.canvas

    fun drawHeader(isFirstPage: Boolean) {
        val logoWidth = pageWidth - 2 * margin
        val logoHeight = logo.height * logoWidth / logo.width
        val scaledLogo = Bitmap.createScaledBitmap(logo, logoWidth.toInt(), logoHeight.toInt(), false)
        canvas.drawBitmap(scaledLogo, margin, margin, null)

        y = margin + logoHeight + 25f

        // Título
        canvas.drawText("Relatório de Refeições", pageWidth / 2f, y, titlePaint)
        y += 25f

        if (isFirstPage) {
            canvas.drawText("Quantidade de refeições: ${relatorios.size}", margin, y, normalPaint)
            y += 20f

            canvas.drawText("Relatório referente ao período: $dataInicio a $dataTermino", margin, y, normalPaint)
            y += 20f
        }

        // Linha separadora
        canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
        y += 15f

        // Cabeçalhos
        val colAluno = margin
        val colTurma = colAluno + 150f
        val colTipo = colTurma + 140f
        val colData = colTipo + 140f

        canvas.drawText("Aluno", colAluno, y, headerPaint)
        canvas.drawText("Turma", colTurma, y, headerPaint)
        canvas.drawText("Refeição", colTipo, y, headerPaint)
        canvas.drawText("Data", colData, y, headerPaint)

        y += 12f
        canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
        y += 15f
    }

    // Primeira página com cabeçalho completo
    drawHeader(isFirstPage = true)

    relatorios.forEach { relatorio ->
        if (y > pageHeight - 60f) {
            document.finishPage(page)
            page = novaPagina()
            canvas = page.canvas
            drawHeader(isFirstPage = false)
        }

        val nome = relatorio.estudante.nome ?: "Sem nome"
        val turma = relatorio.estudante.turma ?: "Sem turma"
        val tipo = relatorio.tipoRefeicao ?: "Tipo não informado"
        val data = formatarData(relatorio.data)

        val colAluno = margin
        val colTurma = colAluno + 150f
        val colTipo = colTurma + 140f
        val colData = colTipo + 110f

        canvas.drawText(nome, colAluno, y, normalPaint)
        canvas.drawText(turma, colTurma, y, normalPaint)
        canvas.drawText(tipo, colTipo, y, normalPaint)
        canvas.drawText(data, colData, y, normalPaint)

        y += 14f
        canvas.drawLine(margin, y, pageWidth - margin, y, linePaint)
        y += 14f
    }

    document.finishPage(page)

    val file = File(context.cacheDir, "relatorio_refeicoes.pdf")
    document.writeTo(FileOutputStream(file))
    document.close()

    val uri: Uri = FileProvider.getUriForFile(
        context,
        "${context.packageName}.fileprovider",
        file
    )

    val intent = Intent(Intent.ACTION_SEND).apply {
        type = "application/pdf"
        putExtra(Intent.EXTRA_STREAM, uri)
        addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION)
    }

    context.startActivity(Intent.createChooser(intent, "Compartilhar Relatório PDF"))
}
