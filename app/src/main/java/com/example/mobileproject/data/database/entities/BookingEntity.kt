package com.example.mobileproject.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val carId: Long,
    val userId: Long,
    val startDate: String,
    val endDate: String,
    val status: String = "Одобрено",
    val totalSum: Int,
    val isActive: Boolean = true
)
