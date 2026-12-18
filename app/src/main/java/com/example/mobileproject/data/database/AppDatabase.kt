package com.example.mobileproject.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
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
    abstract fun careDao(): CarDao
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
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
