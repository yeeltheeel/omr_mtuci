package com.example.mobileproject.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import com.example.mobileproject.data.database.entities.CarEntity
import com.example.mobileproject.data.database.entities.UserEntity
import com.example.mobileproject.data.database.entities.FavoriteEntity
import com.example.mobileproject.data.database.entities.BookingEntity

@Database(entities = [
    UserEntity::class,
    CarEntity::class,
    FavoriteEntity::class,
    BookingEntity::class
], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
    abstract fun carDao(): CarDao
    abstract fun favoriteDao(): FavoriteDao
    abstract fun bookingDao(): BookingDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        fun getInstance(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "app_db"
                ).addCallback(SeedCallback).build()
                INSTANCE = instance
                instance
            }
        }

        private val SeedCallback = object : RoomDatabase.Callback() {
            override fun onCreate(db: SupportSQLiteDatabase) {
                super.onCreate(db)

                db.execSQL(
                    """
                    INSERT INTO users
                        (surname, name, patronim, email, gender, birthday,
                         licenseNum, licenseDate, licenseUrl, passportUrl,
                         gmail, dateRegistered)
                    VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                    """.trimIndent(),
                    arrayOf<Any>(
                        "Иванов", "Иван", "Иванович",
                        "ivanov@mtuci.ru", "Мужской", "1997-01-01",
                        8828384234L, "2026-07-12",
                        "", "",
                        "ivanov@gmail.com", "2024-07-01"
                    )
                )

                val cars = listOf(
                    arrayOf<Any>(
                        "S 500 Sedan",
                        "Mercedes Benz",
                        2500,
                        "Бензин",
                        "А/Т",
                        "mercedes",
                        "Авиамоторная ул., 8, стр. 2",
                        "Mercedes-Benz S 500 Sedan — представительский седан."
                    ),
                    arrayOf<Any>(
                        "S 500 Sedan",
                        "Mercedes Benz",
                        2500,
                        "Бензин",
                        "А/Т",
                        "mercedes",
                        "Авиамоторная ул., 8, стр. 2",
                        "Mercedes-Benz S 500 Sedan — представительский седан."
                    ),
                    arrayOf<Any>(
                        "S 500 Sedan",
                        "Mercedes Benz",
                        2500,
                        "Бензин",
                        "А/Т",
                        "mercedes",
                        "Авиамоторная ул., 8, стр. 2",
                        "Mercedes-Benz S 500 Sedan — представительский седан."
                    ),
                    arrayOf<Any>(
                        "Model 3 2019",
                        "Tesla",
                        2500,
                        "Электро",
                        "А/Т",
                        "mercedes",
                        "Авиамоторная ул., 8, стр. 2",
                        "Tesla Model 3 оснащена 2-х литровым турбированным 4-х рядным электрическим двигателем, который обеспечивает 255 лошадиных сил и 273 фунт/фут крутящего момента. Она имеет задний привод и 9-ти ступенчатую автоматическую коробку."
                    )
                )
                for (c in cars) {
                    db.execSQL(
                        """
                        INSERT INTO cars
                            (model, brand, price, fuel, type, imageUrl, address, description)
                        VALUES (?, ?, ?, ?, ?, ?, ?, ?)
                        """.trimIndent(),
                        c
                    )
                }

                db.execSQL(
                    """
                    INSERT INTO bookings
                        (carId, userId, startDate, endDate, status, totalSum, isActive)
                    VALUES (?, ?, ?, ?, ?, ?, ?)
                    """.trimIndent(), arrayOf<Any>(
                        1,
                        1,
                        "2024-09-27T08:00",
                        "2024-09-30T08:00",
                        "Завершено",
                        8400,
                        0
                    )
                )

                db.execSQL(
                    "INSERT INTO favorites (carId, userId) VALUES (?, ?)",
                    arrayOf<Any>(1L, 1L)
                )
            }
        }

    }
}
