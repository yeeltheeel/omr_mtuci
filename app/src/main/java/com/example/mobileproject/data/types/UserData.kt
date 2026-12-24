package com.example.mobileproject.data.types

import android.content.Context
import com.example.mobileproject.data.testUser
import java.time.LocalDate
import androidx.core.content.edit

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

object CurrentUser {
    private const val PREFS = "app"
    private const val KEY_USER_ID = "user_id"

    fun get(context: Context): UserData {
        val id = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).getLong(KEY_USER_ID, 1L)
        return if (id == testUser.id) testUser else testUser
    }

    fun save(context: Context, user: UserData) {
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE).edit {
                putLong(KEY_USER_ID, user.id)
            }
    }
}

