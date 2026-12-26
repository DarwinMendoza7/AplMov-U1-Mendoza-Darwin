package com.mendoza.mesaya.data

import com.mendoza.mesaya.domain.Reserva
import com.mendoza.mesaya.domain.ReservasRepository

class ReservasRepositoryEnMemoria(reservasIniciales: List<Reserva> = emptyList()) : ReservasRepository {
    private val reservas = reservasIniciales.toMutableList()

    override fun listar(): List<Reserva> = reservas.toList()

    override fun buscarPorId(id: Int): Reserva? = reservas.find { it.id == id }

    override fun crear(reserva: Reserva) {
        reservas.add(reserva)
    }

    override fun cancelar(id: Int) {
        reservas.removeAll { it.id == id }
    }
}