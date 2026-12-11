package com.example.mobileproject.secondary

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileproject.R
import com.example.mobileproject.data.types.CarData
import com.example.mobileproject.data.types.carList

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
        val allCars = carList
        return allCars.find { it.id.toInt() == id }
    }

}