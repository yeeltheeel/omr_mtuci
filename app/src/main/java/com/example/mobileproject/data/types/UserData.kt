package com.example.mobileproject.data.types

import java.time.LocalDate

data class UserData(
    val id: Int,
    val surname: String,
    val name: String,
    val patronim: String,
    val email: String,
    val gender: String,
    val birthday: LocalDate,
    val licenseNum: Long,
    val licenseDate: LocalDate,
    val licenseUrl: String? = null,
    val passportUrl: String? = null,
    val gmail: String? = null,
    val dateRegistered: LocalDate = LocalDate.now()
)

val testUser = UserData(
    1, "Иванов", "Иван", "Иванович", "ivanov@mtuci.ru", "Мужской", LocalDate.of(1997, 1, 1),
    8828384234, LocalDate.of(2026, 7, 12), null, null,
    "ivanov@gmail.com"
)

