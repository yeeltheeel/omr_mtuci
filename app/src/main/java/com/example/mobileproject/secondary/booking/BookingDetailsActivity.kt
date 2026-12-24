package com.example.mobileproject.secondary.booking

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobileproject.R
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.data.database.entities.BookingEntity
import com.example.mobileproject.data.database.entities.DateTimeMapper
import com.example.mobileproject.data.database.entities.toBookingData
import com.example.mobileproject.data.database.entities.toCarData
import com.example.mobileproject.data.types.BookingData
import com.example.mobileproject.data.types.CarData
import com.example.mobileproject.data.types.CurrentUser
import kotlinx.coroutines.launch
import java.time.temporal.ChronoUnit

class BookingDetailsActivity : AppCompatActivity() {

    private var car: CarData? = null
    private var booking: BookingData? = null

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_booking_details)

        db = AppDatabase.getInstance(this)

        val bookingId = intent.getLongExtra("booking_id", -1L)

        findViewById<TextView>(R.id.btn_back).setOnClickListener { finish() }

        loadBooking(bookingId)
    }

    private fun loadBooking(bookingId: Long) {
        lifecycleScope.launch {
            try {
                val entity = db.bookingDao().getById(bookingId)
                if (entity == null) {
                    Toast.makeText(this@BookingDetailsActivity, "Бронирование не найдено", Toast.LENGTH_SHORT).show()
                    finish()
                    return@launch
                }

                booking = entity.toBookingData()
                car = db.carDao().getById(entity.carId)?.toCarData()

                bindBooking(entity, car)
            } catch (e: Exception) {
                Toast.makeText(
                    this@BookingDetailsActivity,
                    "Не удалось загрузить данные. Попробуйте снова",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun bindBooking(
        entity: BookingEntity,
        car: CarData?
    ) {
        findViewById<TextView>(R.id.tvTitle).text = "Бронирование #${entity.id}"

        if (car != null) {
            findViewById<TextView>(R.id.tvCarModel).text = car.model
            findViewById<TextView>(R.id.tvCarBrand).text = car.brand
            findViewById<TextView>(R.id.tvCarPrice).text = "${car.price}₽ в день"
            findViewById<ImageView>(R.id.ivCarImage).setImageResource(car.imageUrl)
        }

        findViewById<TextView>(R.id.tvAddress).text = car?.address ?: "—"

        val start = DateTimeMapper.toLocalDateTime(entity.startDate)
        val end = DateTimeMapper.toLocalDateTime(entity.endDate)

        findViewById<TextView>(R.id.tvStartDate).text = DateTimeMapper.toDisplay(start)
        findViewById<TextView>(R.id.tvEndDate).text = DateTimeMapper.toDisplay(end)

        val user = CurrentUser.get(this)
        findViewById<TextView>(R.id.tvDriverName).text = "${user.name} ${user.surname}"
        findViewById<TextView>(R.id.tvLicenseNumber).text = user.licenseNum.toString()

        findViewById<TextView>(R.id.tvStatus).text = entity.status

        val days = ChronoUnit.DAYS
            .between(start.toLocalDate(), end.toLocalDate())
            .toInt()
            .coerceAtLeast(1)

        val rent = (car?.price?.toInt() ?: 0) * days
        val insurance = 300 * days
        val total = entity.totalSum

        findViewById<TextView>(R.id.tvRentTotal).text = "${car?.price ?: 0}₽/день"
        findViewById<TextView>(R.id.tvInsuranceTotal).text = "300₽/день"
        findViewById<TextView>(R.id.tvTotal).text = "$total₽"

        val btnCancel = findViewById<Button>(R.id.btnCancel)
        if (entity.isActive) {
            btnCancel.visibility = View.VISIBLE
            btnCancel.setOnClickListener { cancelBooking(entity.id) }
        } else {
            btnCancel.visibility = View.GONE
        }
    }

    private fun cancelBooking(bookingId: Long) {
        lifecycleScope.launch {
            try {
                db.bookingDao().delete(bookingId)
                Toast.makeText(
                    this@BookingDetailsActivity,
                    "Бронирование отменено",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
            } catch (e: Exception) {
                Toast.makeText(
                    this@BookingDetailsActivity,
                    "Не удалось отменить бронирование. Попробуйте снова",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
}
