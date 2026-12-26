package com.mendoza.mesaya.presentation

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Composable
fun ReservasScreen(viewModel: ReservasViewModel, modifier: Modifier = Modifier) {
    val estado by viewModel.estado.collectAsStateWithLifecycle()
    var restaurante by rememberSaveable { mutableStateOf("") }
    var personas by rememberSaveable { mutableStateOf("") }
    var horas by rememberSaveable { mutableStateOf("") }
    val formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm")

    LazyColumn(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        item {
            Text("MesaYa", style = MaterialTheme.typography.headlineMedium)
            OutlinedTextField(restaurante, { restaurante = it }, label = { Text("Restaurante") })
            OutlinedTextField(personas, { personas = it }, label = { Text("Personas") })
            OutlinedTextField(horas, { horas = it }, label = { Text("¿Dentro de cuántas horas?") })
            Button(onClick = {
                val h = horas.toLongOrNull()?.takeIf { it in 1..720 } ?: return@Button
                viewModel.crear(restaurante, LocalDateTime.now().plusHours(h), personas.toIntOrNull() ?: 0)
            }) { Text("Crear reserva") }
            Text(estado.mensaje)
        }
        items(estado.reservas, key = { it.id }) { reserva ->
            Card(Modifier.fillMaxWidth()) {
                Column(Modifier.padding(12.dp)) {
                    Text(reserva.restaurante, style = MaterialTheme.typography.titleMedium)
                    Text("${reserva.fecha.format(formato)} - ${reserva.personas} personas")
                    TextButton(onClick = { viewModel.cancelar(reserva.id) }) {Text("Cancelar") }
                }
            }
        }
    }
}
