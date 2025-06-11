package com.example.refeicoes.componentes

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Divider
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.refeicoes.ui.theme.plataformaFontBlack

@Composable
fun DrawerContent(onItemSelected: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(top = 50.dp, start = 16.dp, end = 16.dp, bottom = 16.dp)
    ) {
        Text("Menu", fontWeight = FontWeight.Bold, fontSize = 20.sp, color = plataformaFontBlack)
        Divider(modifier = Modifier.padding(vertical = 20.dp))

        DrawerItem("Refeição", onItemSelected)
        DrawerItem("Relatórios", onItemSelected)
        DrawerItem("Logout", onItemSelected)
    }
}

@Composable
fun DrawerItem(label: String, onClick: (String) -> Unit) {
    Text(
        text = label,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick(label) }
            .padding(vertical = 12.dp),
        fontSize = 18.sp
    )
}
