package com.example.refeicoes.componentes

import android.app.DatePickerDialog
import android.content.Context
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import java.time.LocalDate
import java.time.ZoneId
import java.util.*

@Composable
fun CustomDatePickerDialog(
    initialDate: LocalDate,
    onDateSelected: (LocalDate) -> Unit,
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current

    // Estado para controlar visibilidade do DatePickerDialog
    var showDialog by remember { mutableStateOf(true) }

    if (showDialog) {
        val year = initialDate.year
        val month = initialDate.monthValue - 1 // Calendar.MONTH é 0-indexado
        val day = initialDate.dayOfMonth

        DatePickerDialog(
            context,
            { _, selectedYear, selectedMonth, selectedDay ->
                val selectedDate = LocalDate.of(selectedYear, selectedMonth + 1, selectedDay)
                onDateSelected(selectedDate)
                showDialog = false
                onDismissRequest()
            },
            year,
            month,
            day
        ).apply {
            setOnCancelListener {
                showDialog = false
                onDismissRequest()
            }
            // Configurações de estilo podem ser feitas aqui se quiser
            show()
        }
    }
}
