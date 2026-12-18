package com.example.mobileproject.data.types

import java.time.LocalDate

data class UserData(
    val id: Long,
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

