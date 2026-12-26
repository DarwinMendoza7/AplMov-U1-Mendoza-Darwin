package com.mendoza.mesaya.domain

import java.time.LocalDateTime

data class Reserva(
    val id: Int,
    val restaurante: String,
    val fecha: LocalDateTime,
    val personas: Int
)
