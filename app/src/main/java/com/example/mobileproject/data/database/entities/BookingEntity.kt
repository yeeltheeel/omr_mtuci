package com.example.mobileproject.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "bookings")
data class BookingEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val carId: Int,
    val userId: Int,
    val startDate: String,
    val endDate: String,
    val status: String = "Одобрено",
    val totalSum: Int,
    val isActive: Boolean = true
)
