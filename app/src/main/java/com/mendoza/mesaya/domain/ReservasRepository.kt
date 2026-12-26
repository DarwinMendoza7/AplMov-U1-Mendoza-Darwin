package com.mendoza.mesaya.domain

interface ReservasRepository {
    fun listar(): List<Reserva>
    fun buscarPorId(id: Int): Reserva?
    fun crear(reserva: Reserva)
    fun cancelar(id: Int)
}