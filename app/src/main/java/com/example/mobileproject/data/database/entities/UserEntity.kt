package com.example.mobileproject.data.database.entities

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.time.LocalDate

@Entity(tableName = "users")
data class UserEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val surname: String,
    val name: String,
    val patronim: String,
    val email: String,
    val gender: String,
    val birthday: String,
    val licenseNum: Long,
    val licenseDate: String,
    val licenseUrl: String,
    val passportUrl: String,
    val gmail: String,
    val dateRegistered: String
)
