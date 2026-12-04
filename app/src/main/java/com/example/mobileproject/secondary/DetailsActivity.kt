package com.example.mobileproject.secondary

import android.os.Bundle
import android.text.Spannable
import android.text.SpannableString
import android.text.style.ForegroundColorSpan
import android.text.style.StyleSpan
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.compose.ui.text.font.Typeface
import androidx.core.content.ContextCompat
import com.example.mobileproject.R
import com.example.mobileproject.main.CarData

class DetailsActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        val carId = intent.getIntExtra("car_id", -1)

        val car = getCarById(carId)

        if (car != null) {
            bindCar(car)
        } else {
            findViewById<TextView>(R.id.tvCarModel).text = "Автомобиль не найден"
        }
    }

    private fun bindCar(car: CarData) {
    }

    private fun getCarById(id: Int): CarData? {
        val allCars = listOf(
            CarData(1, "Camry", "Toyota", 3000, "Бензин", "А/Т", R.drawable.ic_launcher_background),
            CarData(2, "X5", "BMW", 8000, "Дизель", "А/Т", R.drawable.ic_launcher_background),
            CarData(3, "Rio", "Kia", 2000, "Бензин", "Механика", R.drawable.ic_launcher_background),
            CarData(4, "Solaris", "Hyundai", 2500, "Бензин", "А/Т", R.drawable.ic_launcher_background),
            CarData(5, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.ic_launcher_background)
        )
        return allCars.find { it.id.toInt() == id }
    }

}