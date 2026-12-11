package com.example.mobileproject.data.types

import com.example.mobileproject.R

data class CarData(
    val id: Number,
    val model: String,
    val brand: String,
    val price: Number,
    val fuel: String,
    val type: String,
    val imageUrl: Int // String
)

//val carList = listOf(
//    CarData(1, "Camry","Toyota",  3000, "Бензин","А/Т", R.drawable.ic_launcher_background),
//    CarData(2, "X5", "BMW", 8000,"Дизель", "А/Т", R.drawable.ic_launcher_background),
//    CarData(3, "Rio","Kia",  2000, "Бензин","Механика",  R.drawable.ic_launcher_background),
//    CarData(4, "Solaris","Hyundai",  2500, "Бензин", "А/Т", R.drawable.ic_launcher_background),
//    CarData(5, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.ic_launcher_background)
//)
val carList = listOf(
    CarData(1, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.mercedes),
    CarData(2, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.mercedes),
    CarData(3, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.mercedes)

)
