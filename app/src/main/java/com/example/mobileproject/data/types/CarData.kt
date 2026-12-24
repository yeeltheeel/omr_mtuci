package com.example.mobileproject.data.types

import com.example.mobileproject.R

data class CarData(
    val id: Long,
    val model: String,
    val brand: String,
    val price: Number = 0,
    val fuel: String = "Бензин",
    val type: String = "А/Т",
    val imageUrl: Int, // String,
    val address: String = "Авиамоторная ул., 8, стр. 2",
    val description: String = "None"
)
