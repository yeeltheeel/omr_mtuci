package com.example.mobileproject.data.types

import java.time.LocalDate
import java.time.LocalDateTime

data class BookingData(
    val id: Long,
    val carId: Long,
    val userId: Long,
    val dateStart: LocalDateTime,
    val dateEnd: LocalDateTime,
    val status: String = "Одобрено",
    val totalSum: Int = 0,
    val isActive: Boolean = true
)
