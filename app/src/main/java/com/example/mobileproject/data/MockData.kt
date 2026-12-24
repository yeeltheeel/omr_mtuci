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

val carList = listOf(
    CarData(1, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.mercedes, "Авиамоторная ул., 8, стр. 2"),
    CarData(2, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.mercedes, "Авиамоторная ул., 8, стр. 2"),
    CarData(3, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.mercedes, "Авиамоторная ул., 8, стр. 2"),
    CarData(4, "Model 3 2019", "Tesla", 2500, "Электро", "А/Т", R.drawable.mercedes, "Авиамоторная ул., 8, стр. 2",
        "Tesla Model 3 оснащена 2-х литровым турбированным 4-х рядным бензмновым двигателем, который обеспечивает 255 лошадиных сил и 273 фунт/фут крутящего момента. Она имеет задний привод и 9-ти ступенчатую автоматическую коробку.")
)

val bookingList = listOf(
    BookingData(
        1,
        1,
        1,
        LocalDateTime.of(2024, 9, 27, 8, 0),
        LocalDateTime.of(2024, 9, 30, 8, 0),
        status = "Завершено",
        isActive = false
        )
)

val favesList = listOf(
    carList[0]
)
