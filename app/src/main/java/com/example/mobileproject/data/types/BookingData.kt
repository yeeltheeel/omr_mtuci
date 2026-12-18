package com.example.mobileproject.data.types

import java.time.LocalDate
import java.time.LocalDateTime

data class BookingData(
    val id: Long,
    val dateStart: LocalDateTime,
    val dateEnd: LocalDateTime,
    val carId: Long,
    val userId: Long
)
