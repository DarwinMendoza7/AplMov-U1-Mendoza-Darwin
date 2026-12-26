package com.mendoza.mesaya.domain

import java.time.Duration
import java.time.LocalDateTime

class CancelarReserva(private val repository: ReservasRepository) {
    operator fun invoke(id: Int, ahora: LocalDateTime = LocalDateTime.now()): Boolean {
        val reserva = repository.buscarPorId(id) ?: return false
        val tiempoRestante = Duration.between(ahora, reserva.fecha)

        if (tiempoRestante <= Duration.ofHours(2)) return false

        repository.cancelar(id)
        return true
    }
}