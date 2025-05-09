package com.example.refeicoes.screen
import android.annotation.SuppressLint
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.refeicoes.componentes.InputTexto
import com.example.refeicoes.ui.theme.GREEN
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import com.example.refeicoes.componentes.PressButtom
import com.example.refeicoes.ui.theme.WHITE


@Composable
@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
fun LoginScreen( navController: NavController ){
    Scaffold(
        containerColor = WHITE,
        topBar = {
            TopAppBar(
                title = {},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = GREEN
                ),
                modifier = Modifier.height(25.dp)
            )
        },
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .verticalScroll(rememberScrollState())
        ) {
            var email by remember {
                mutableStateOf("")
            }

            var senha by remember {
                mutableStateOf("")
            }
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Center,
                modifier = Modifier.fillMaxWidth().padding(24.dp, 32.dp, 24.dp, 24.dp)
            ){
                Text(
                    text = "Sistema de refeições",
                    fontSize = 32.sp,
                    fontWeight = FontWeight.Normal
                )
            }
            InputTexto(
                value = email,
                onValueChange = {
                    email = it
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(24.dp, 64.dp, 24.dp, 0.dp),
                label = "Email",
                maxLines = 1,
                keyboardType = KeyboardType.Text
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
                keyboardType = KeyboardType.Text
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.Start,
                modifier = Modifier.padding(24.dp, 16.dp, 24.dp, 0.dp)
            ){
                Text(
                    text = "Esqueceu a senha?",
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Normal
                )
            }
            PressButtom(
                onClick = { },
                modifier = Modifier.fillMaxWidth().padding(top = 16.dp, start = 24.dp, end = 24.dp).height(56.dp),
                texto = "Enviar"
            )
        }

    }
}
