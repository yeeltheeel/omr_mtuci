package com.example.mobileproject.data

import com.example.mobileproject.R
import com.example.mobileproject.data.types.BookingData
import com.example.mobileproject.data.types.CarData
import com.example.mobileproject.data.types.UserData
import java.time.LocalDate
import java.time.LocalDateTime

val testUser = UserData(
    1,
    "Иванов", "Иван", "Иванович",
    "ivanov@mtuci.ru",
    "Мужской",
    LocalDate.of(1997, 1, 1),
    8828384234, LocalDate.of(2026, 7, 12),
    null, null,
    "ivanov@gmail.com"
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

val bookingList = listOf(
    BookingData(
        1,
        LocalDateTime.of(2024, 9, 27, 8, 0),
        LocalDateTime.of(2024, 9, 30, 8, 0),
        1,
        1
        )
)
