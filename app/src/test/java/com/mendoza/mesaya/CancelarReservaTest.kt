package com.mendoza.mesaya

import com.mendoza.mesaya.domain.CancelarReserva
import com.mendoza.mesaya.domain.Reserva
import com.mendoza.mesaya.domain.ReservasRepository
import java.time.LocalDateTime
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class RepositorioFalso(private val reserva: Reserva) : ReservasRepository {
    var idCancelado: Int? = null

    override fun listar(): List<Reserva> = listOf(reserva)
    override fun buscarPorId(id: Int): Reserva? = if (id == reserva.id) reserva else null
    override fun crear(reserva: Reserva) {}
    override fun cancelar(id: Int) { idCancelado = id }
}

class CancelarReservaTest {
    private val ahora = LocalDateTime.of(2026, 1, 10, 12, 0)

    private fun repositorioEn(horas: Long) = RepositorioFalso(Reserva(1, "La Casona", ahora.plusHours(horas), 4))

    @Test
    fun cancelaSiFaltaMasDeDosHoras() {
        val repo = repositorioEn(3)
        assertTrue(CancelarReserva(repo)(1, ahora))
        assertEquals(1, repo.idCancelado)
    }

    @Test
    fun noCancelaSiFaltaUnaHora() {
        val repo = repositorioEn(1)
        assertFalse(CancelarReserva(repo)(1, ahora))
        assertEquals(null, repo.idCancelado)
    }

    @Test
    fun noCancelaSiFaltanExactamenteDosHoras() {
        assertFalse(CancelarReserva(repositorioEn(2))(1, ahora))
    }

    @Test
    fun noCancelaSiLaReservaNoExiste() {
        assertFalse(CancelarReserva(repositorioEn(5))(99, ahora))
    }
}