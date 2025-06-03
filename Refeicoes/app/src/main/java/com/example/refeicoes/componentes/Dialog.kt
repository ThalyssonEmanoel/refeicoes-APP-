package com.example.refeicoes.componentes

import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.plataformaFontBlack

@Composable
fun Dialog(
    texto: String,
    onDismissRequest: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismissRequest,
        confirmButton = {
            TextButton(onClick = onDismissRequest) {
                Text(
                    text = "OK",
                    color = GREEN,
                    fontWeight = FontWeight.Bold,
                    fontSize = 16.sp
                )
            }
        },
        title = {
            Text(
                text = "Recuperar senha",
                fontWeight = FontWeight.Bold,
                fontSize = 20.sp,
                color = plataformaFontBlack
            )
        },
        text = {
            Text(
                text = texto,
                textAlign = TextAlign.Start,
                fontSize = 16.sp
            )
        }
    )
}
