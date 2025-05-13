package com.example.refeicoes.screen
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.refeicoes.componentes.InputTexto
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import com.example.refeicoes.componentes.PressButtom
import com.example.refeicoes.ui.theme.WHITE
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.ui.text.style.TextOverflow
import com.example.refeicoes.ui.theme.GREEN
import com.example.refeicoes.ui.theme.plataformaFontBlack
import com.example.refeicoes.componentes.Dialog


@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
fun AlterarSenha( navController: NavController ){
    Scaffold(
        containerColor = WHITE,
        topBar = {
            val scrollBehavior = null
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
                    containerColor = GREEN,
                    titleContentColor = plataformaFontBlack,
                ),
                title = {
                    Text(
                        "Recuperar senha",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                },
                navigationIcon = {
                    IconButton(onClick = { navController.navigate("loginScreen") }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Localized description"
                        )
                    }
                },
                scrollBehavior = scrollBehavior,
            )
        },

        ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            var showDialog by remember { mutableStateOf(true) }
            var email by remember {
                mutableStateOf("")
            }
            var codigo by remember {
                mutableStateOf("")
            }
            var senha by remember { mutableStateOf("")}
            if (showDialog) {
                Dialog(
                    texto = "Digite seu e-mail cadastrado. Enviaremos um link para redefinir sua senha.",
                    onDismissRequest = { showDialog = false }
                )
            }
            InputTexto(
                value = email,
                onValueChange = {
                    email = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 24.dp, 24.dp, 0.dp),
                label = "Email",
                maxLines = 1,
                keyboardType = KeyboardType.Text,
                isPassword = false
            )
            InputTexto(
                value = codigo,
                onValueChange = {
                    codigo = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 16.dp, 24.dp, 0.dp),
                label = "Código",
                maxLines = 1,
                keyboardType = KeyboardType.Text,
                isPassword = false
            )
            InputTexto(
                value = senha,
                onValueChange = {
                    senha = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 16.dp, 24.dp, 0.dp),
                label = "Senha",
                maxLines = 1,
                keyboardType = KeyboardType.Text,
                isPassword = true
            )
            PressButtom(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 32.dp, start = 24.dp, end = 24.dp)
                    .height(56.dp),
                texto = "Enviar código"
            )
        }
    }
}

//@Preview(showBackground = true, showSystemUi = true)
//@Composable
//fun AlterarSenhaPreview() {
//    val context = androidx.compose.ui.platform.LocalContext.current
//    val navController = remember { NavController(context) }
//
//    AlterarSenha(navController = navController)
//}
