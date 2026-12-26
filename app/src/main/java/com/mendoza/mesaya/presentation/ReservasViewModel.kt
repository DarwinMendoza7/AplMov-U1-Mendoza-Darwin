package com.mendoza.mesaya.presentation

import androidx.lifecycle.ViewModel
import com.mendoza.mesaya.domain.CancelarReserva
import com.mendoza.mesaya.domain.Reserva
import com.mendoza.mesaya.domain.ReservasRepository
import java.time.LocalDateTime
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class ReservasUiState(
    val reservas: List<Reserva> = emptyList(),
    val mensaje: String = ""
)

class ReservasViewModel(private val repository: ReservasRepository) : ViewModel() {

    private val cancelarReserva = CancelarReserva(repository)

    private val _estado = MutableStateFlow(ReservasUiState(repository.listar()))
    val estado: StateFlow<ReservasUiState> = _estado.asStateFlow()

    fun crear(restaurante: String, fecha: LocalDateTime, personas: Int) {
        if (restaurante.isBlank() || personas <= 0) {
            _estado.value = _estado.value.copy(mensaje = "Datos no válidos")
            return
        }
        val id = (repository.listar().maxOfOrNull { it.id } ?: 0) + 1
        repository.crear(Reserva(id, restaurante, fecha, personas))
        _estado.value = ReservasUiState(repository.listar(), "Reserva creada")
    }

    fun cancelar(id: Int) {
        val cancelada = cancelarReserva(id)
        val mensaje = if (cancelada) "Reserva cancelada"
        else "No se puede cancelar: faltan 2 horas o menos"
        _estado.value = ReservasUiState(repository.listar(), mensaje)
    }
}