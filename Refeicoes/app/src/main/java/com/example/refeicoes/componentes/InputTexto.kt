package com.example.refeicoes.componentes

import android.annotation.SuppressLint
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.selection.LocalTextSelectionColors
import androidx.compose.foundation.text.selection.TextSelectionColors
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.*
import com.example.refeicoes.R
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.WHITE

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
fun InputTexto(
    value: String,
    onValueChange: (String) -> Unit,
    modifier: Modifier,
    label: String,
    maxLines: Int,
    keyboardType: KeyboardType,
    isPassword: Boolean = false,
    trailingIcon: @Composable (() -> Unit)? = null,
    readOnly: Boolean = false// Novo parâmetroreadOnly: Boolean = false
) {
    val customTextSelectionColors = TextSelectionColors(
        handleColor = Color.Black,
        backgroundColor = Color.Gray
    )

    var passwordVisible by remember { mutableStateOf(false) }

    CompositionLocalProvider(LocalTextSelectionColors provides customTextSelectionColors) {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            modifier = modifier,
            label = { Text(text = label) },
            maxLines = maxLines,
            keyboardOptions = KeyboardOptions(
                keyboardType = keyboardType,
                imeAction = ImeAction.Done
            ),
            visualTransformation = if (isPassword && !passwordVisible) PasswordVisualTransformation() else VisualTransformation.None,
            trailingIcon = {
                when {
                    isPassword -> {
                        val iconRes = if (passwordVisible)
                            R.drawable.baseline_visibility_off_24
                        else
                            R.drawable.baseline_visibility_24
                        val contentDescRes = if (passwordVisible)
                            R.string.hide_password
                        else
                            R.string.show_password

                        IconButton(onClick = { passwordVisible = !passwordVisible }) {
                            Icon(
                                painter = painterResource(id = iconRes),
                                contentDescription = stringResource(id = contentDescRes)
                            )
                        }
                    }
                    trailingIcon != null -> trailingIcon() // Usa o ícone externo se fornecido
                }
            },
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = GREEN,
                cursorColor = GREEN,
                unfocusedContainerColor = WHITE,
                focusedContainerColor = WHITE,
                disabledContainerColor = WHITE,
                errorContainerColor = WHITE,
                focusedLabelColor = GREEN
            ),
            readOnly = readOnly
        )
    }
}
