package com.example.mobileproject.secondary.booking

import android.content.Intent
import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.lifecycle.lifecycleScope
import com.example.mobileproject.R
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.data.database.entities.BookingEntity
import com.example.mobileproject.data.database.entities.DateTimeMapper
import com.example.mobileproject.data.database.entities.toCarData
import com.example.mobileproject.data.types.CurrentUser
import com.example.mobileproject.main.MainActivity
import com.google.android.material.datepicker.MaterialDatePicker
import com.google.android.material.timepicker.MaterialTimePicker
import com.google.android.material.timepicker.TimeFormat
import kotlinx.coroutines.launch
import java.time.Instant
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.ZoneId
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.Locale

class BookActivity : AppCompatActivity() {
    private var startDate: LocalDateTime? = null
    private var endDate: LocalDateTime? = null

    private val dateFormatter = DateTimeFormatter.ofPattern("d MMMM yyyy", Locale("ru"))
    private val timeFormatter = DateTimeFormatter.ofPattern("HH:mm", Locale("ru"))

    private var pricePerDay = 0
    private var carId = -1L
    private var carModel = ""
    private var carBrand = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_booking)

        carId = intent.getLongExtra("car_id", -1L)

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        val today = LocalDate.now().atStartOfDay()
        startDate = today
        endDate = today.plusDays(2)

        loadCar()

        findViewById<TextView>(R.id.tv_start_booking).setOnClickListener {
            pickDateTime(true)
        }
        findViewById<TextView>(R.id.tv_end_booking).setOnClickListener {
            pickDateTime(false)
        }

        findViewById<Button>(R.id.btn_finish).setOnClickListener {
            saveBooking()
        }
    }

    private fun loadCar() {
        lifecycleScope.launch {
            val car = AppDatabase.getInstance(this@BookActivity)
                .carDao()
                .getById(carId)
                ?.toCarData()

            if (car == null) {
                Toast.makeText(
                    this@BookActivity,
                    "Автомобиль не найден",
                    Toast.LENGTH_SHORT
                ).show()
                finish()
                return@launch
            }

            carModel = car.model
            carBrand = car.brand
            pricePerDay = car.price.toInt()

            findViewById<TextView>(R.id.tvCarModel).text = car.model
            findViewById<TextView>(R.id.tvCarBrand).text = car.brand
            findViewById<TextView>(R.id.tvCarPrice).text = "${car.price}₽ в день"
            findViewById<TextView>(R.id.tv_address).text = car.address
            findViewById<ImageView>(R.id.ivCarImage).setImageResource(car.imageUrl)

            updateDatesUi()
            updateTotals()
        }
    }

    private fun pickDateTime(isStart: Boolean) {
        val datePicker = MaterialDatePicker.Builder.datePicker()
            .setTitleText(if (isStart) "Дата начала аренды" else "Дата конца аренды")
            .build()

        datePicker.addOnPositiveButtonClickListener { millis ->
            val date = Instant.ofEpochMilli(millis)
                .atZone(ZoneId.systemDefault())
                .toLocalDate()

            val current = if (isStart) startDate else endDate
            val hour = current?.hour ?: 0
            val minute = current?.minute ?: 0

            val timePicker = MaterialTimePicker.Builder()
                .setTitleText(if (isStart) "Время начала аренды" else "Время конца аренды")
                .setTimeFormat(TimeFormat.CLOCK_24H)
                .setHour(hour)
                .setMinute(minute)
                .build()

            timePicker.addOnPositiveButtonClickListener {
                val dt = date.atTime(timePicker.hour, timePicker.minute)

                if (isStart) {
                    startDate = dt
                    if (endDate == null || endDate!! <= dt) {
                        endDate = dt.plusDays(2)
                    }
                } else {
                    if (startDate != null && dt <= startDate) {
                        Toast.makeText(
                            this,
                            "Конец аренды должен быть позже начала",
                            Toast.LENGTH_SHORT
                        ).show()
                        return@addOnPositiveButtonClickListener
                    }
                    endDate = dt
                }

                updateDatesUi()
                updateTotals()
            }
            timePicker.show(supportFragmentManager, "time_picker")
        }
        datePicker.show(supportFragmentManager, "date_picker")
    }

    private fun updateDatesUi() {
        startDate?.let {
            findViewById<TextView>(R.id.tv_start_booking).text = "${it.format(timeFormatter)}, ${it.format(dateFormatter)}"
        }
        endDate?.let {
            findViewById<TextView>(R.id.tv_end_booking).text = "${it.format(timeFormatter)}, ${it.format(dateFormatter)}"
        }
    }

    private fun days(): Int {
        val s = startDate?.toLocalDate() ?: return 0
        val e = endDate?.toLocalDate() ?: return 0
        return ChronoUnit.DAYS.between(s, e).toInt().coerceAtLeast(1)
    }

    private fun updateTotals() {
        val days = days()
        if (days <= 0) return

        val rent = pricePerDay * days
        val insurance = 300 * days
        val total = rent + insurance
        val deposit = 15000

        val gray = ContextCompat.getColor(this, R.color.gray)

        val priceLabel = findViewById<TextView>(R.id.tv_price_label)
        val prefix = "Аренда автомобиля "
        val xDays = "x$days дня"
        val suffix = ":"
        val priceText = prefix + xDays + suffix
        val priceSpannable = SpannableString(priceText)
        priceSpannable.setSpan(
            ForegroundColorSpan(gray),
            prefix.length, prefix.length + xDays.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        priceLabel.text = priceSpannable

        val insLabel = findViewById<TextView>(R.id.tv_insurance_label)
        val insPrefix = "Страховка "
        val insText = insPrefix + xDays + suffix
        val insSpannable = SpannableString(insText)
        insSpannable.setSpan(
            ForegroundColorSpan(gray),
            insPrefix.length, insPrefix.length + xDays.length,
            Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
        )
        insLabel.text = insSpannable

        findViewById<TextView>(R.id.tv_price).text = "${pricePerDay}₽/день"
        findViewById<TextView>(R.id.tv_insurance).text = "300₽/день"
        findViewById<TextView>(R.id.tv_total).text = "${total}₽"
        findViewById<TextView>(R.id.tv_deposit).text = "${deposit}₽"
    }

    private fun saveBooking() {
        val s = startDate
        val e = endDate

        if (s == null || e == null) {
            Toast.makeText(this, "Выберите даты аренды", Toast.LENGTH_SHORT).show()
            return
        }

        val days = days()
        val total = pricePerDay * days
        val userId = CurrentUser.get(this).id

        lifecycleScope.launch {
            try {
                AppDatabase.getInstance(this@BookActivity)
                    .bookingDao()
                    .insert(
                        BookingEntity(
                            carId = carId,
                            userId = userId,
                            startDate = DateTimeMapper.toString(s),
                            endDate = DateTimeMapper.toString(e),
                            totalSum = total,
                            isActive = true
                        )
                    )

                onSuccess()
            } catch (ex: Exception) {
                Toast.makeText(
                    this@BookActivity,
                    "Не удалось оформить бронирование. Попробуйте снова",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }

    private fun onSuccess() {
        setContentView(R.layout.activity_new_booking_success)

        findViewById<TextView>(R.id.btn_bookings).setOnClickListener {
            val i = Intent(this, BookingsActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
        }

        findViewById<Button>(R.id.btn_home).setOnClickListener {
            val i = Intent(this, MainActivity::class.java)
            i.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(i)
        }
    }
}
