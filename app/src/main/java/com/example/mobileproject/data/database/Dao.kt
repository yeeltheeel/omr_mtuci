package com.example.mobileproject.data.database

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.mobileproject.data.database.entities.BookingEntity
import com.example.mobileproject.data.database.entities.CarEntity
import com.example.mobileproject.data.database.entities.FavoriteEntity
import com.example.mobileproject.data.database.entities.UserEntity

@Dao
interface UserDao {
    @Query("SELECT * FROM users")
    suspend fun getAll(): List<UserEntity>

    @Query("SELECT * FROM users WHERE id = :id")
    suspend fun getById(id: Long): UserEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(user: UserEntity)
}

@Dao
interface CarDao {
    @Query("SELECT * FROM cars")
    suspend fun getAll(): List<CarEntity>

    @Query("SELECT * FROM cars WHERE id = :id")
    suspend fun getById(id: Long): CarEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fav: CarEntity)
}

@Dao
interface FavoriteDao {

    @Query("SELECT * FROM favorites WHERE userId = :userId")
    suspend fun getAllForUser(userId: Long): List<FavoriteEntity>

    @Query("SELECT EXISTS(SELECT 1 FROM favorites WHERE carId = :carId AND userId = :userId)")
    suspend fun isFavorite(carId: Long, userId: Long): Boolean

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(fav: FavoriteEntity)

    @Query("DELETE FROM favorites WHERE carId = :carId AND userId = :userId")
    suspend fun delete(carId: Long, userId: Long)
}

@Dao
interface BookingDao {
    @Query("SELECT * FROM bookings ORDER BY id DESC")
    suspend fun getAll(): List<BookingEntity>

    @Query("SELECT * FROM bookings WHERE id = :id")
    suspend fun getById(id: Long): BookingEntity?

    @Insert
    suspend fun insert(booking: BookingEntity): Long

    @Query("DELETE FROM bookings WHERE id = :id")
    suspend fun delete(id: Long)

    @Query("UPDATE bookings SET isActive = 0, status = 'Завершено' WHERE id = :id")
    suspend fun cancel(id: Long)
}
