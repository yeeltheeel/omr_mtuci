package com.example.mobileproject.data.database.entities

import com.example.mobileproject.R
import com.example.mobileproject.data.database.entities.DateTimeMapper.toLocalDateTime
import com.example.mobileproject.data.database.entities.DateTimeMapper.toString
import com.example.mobileproject.data.types.BookingData
import com.example.mobileproject.data.types.CarData
import com.example.mobileproject.data.types.UserData
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter
import java.util.Locale

object DateTimeMapper {
    private val isoFmt = DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm")
    private val displayFmt = DateTimeFormatter.ofPattern("HH:mm, d MMMM yyyy", Locale("ru"))

    fun toString(dt: LocalDateTime): String = dt.format(isoFmt)
    fun toLocalDateTime(s: String): LocalDateTime = LocalDateTime.parse(s, isoFmt)

    fun toDisplay(dt: LocalDateTime): String = dt.format(displayFmt)
}

fun imageResByName(name: String?): Int = when (name) {
    "mercedes" -> R.drawable.mercedes
    "tesla" -> R.drawable.image_31
    else -> R.drawable.mercedes
}

fun UserData.toEntity() = UserEntity(
    id = id,
    surname = surname, name = name, patronim = patronim,
    email = email, gender = gender,
    birthday = birthday.toString(),
    licenseNum = licenseNum, licenseDate = licenseDate.toString(),
    licenseUrl = licenseUrl ?: "", passportUrl = passportUrl ?: "",
    gmail = gmail ?: "", dateRegistered = dateRegistered.toString()
)

fun CarData.toEntity() = CarEntity(
    id = id,
    model = model,
    brand = brand,
    price = price.toInt(),
    fuel = fuel,
    type = type,
    imageUrl = imageUrl.toString(),
    address = address ?: "",
    description = description ?: ""
)

fun BookingData.toEntity() = BookingEntity(
    id = id,
    carId = carId,
    userId = userId,
    startDate = toString(dateStart),
    endDate = toString(dateEnd),
    totalSum = totalSum,
    isActive = isActive
)

fun CarEntity.toCarData(): CarData = CarData(
    id = id,
    model = model,
    brand = brand,
    price = price,
    fuel = fuel,
    type = type,
    imageUrl = imageResByName(imageUrl),
    address = address,
    description = description
)

fun BookingEntity.toBookingData() = BookingData(
    id = id,
    carId = carId,
    userId = userId,
    dateStart = toLocalDateTime(startDate),
    dateEnd = toLocalDateTime(endDate),
    totalSum = totalSum,
    isActive = isActive
)

