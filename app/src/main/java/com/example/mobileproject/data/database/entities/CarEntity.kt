package com.example.mobileproject.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cars")
data class CarEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val model: String,
    val brand: String,
    val price: Int,
    val fuel: String,
    val type: String,
    val imageUrl: String,
    val address: String,
    val description: String
)
