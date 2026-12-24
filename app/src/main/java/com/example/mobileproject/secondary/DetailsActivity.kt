package com.example.mobileproject.secondary

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.mobileproject.R
import com.example.mobileproject.data.types.CarData
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.data.database.FavoriteDao
import com.example.mobileproject.data.database.entities.FavoriteEntity
import com.example.mobileproject.data.database.entities.toCarData
import com.example.mobileproject.data.types.CurrentUser
import com.example.mobileproject.secondary.booking.BookActivity
import kotlinx.coroutines.launch

class DetailsActivity : AppCompatActivity() {

    private lateinit var favDao: FavoriteDao
    private var car: CarData? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_details)

        favDao = AppDatabase.getInstance(this).favoriteDao()

        val carId = intent.getLongExtra("car_id", -1L)
        val userId = CurrentUser.get(this).id
        val btnHeart = findViewById<TextView>(R.id.btn_heart)

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        lifecycleScope.launch {
            car = AppDatabase.getInstance(this@DetailsActivity)
                .carDao()
                .getById(carId)
                ?.toCarData()

            val c = car
            if (c != null) {
                bindCar(c)
                val isFav = favDao.isFavorite(c.id, userId)
                btnHeart.setCompoundDrawablesWithIntrinsicBounds(
                    if (isFav) R.drawable.ic_heart_filled else R.drawable.ic_heart,
                    0, 0, 0
                )
            } else {
                findViewById<TextView>(R.id.carModel).text = "Автомобиль не найден"
            }
        }

        btnHeart.setOnClickListener {
            val c = car ?: return@setOnClickListener
            lifecycleScope.launch {
                try {
                    if (favDao.isFavorite(c.id, userId)) {
                        favDao.delete(c.id, userId)
                        btnHeart.setCompoundDrawablesWithIntrinsicBounds(
                            R.drawable.ic_heart, 0, 0, 0
                        )
                    } else {
                        favDao.insert(FavoriteEntity(carId = c.id, userId = userId))
                        btnHeart.setCompoundDrawablesWithIntrinsicBounds(
                            R.drawable.ic_heart_filled, 0, 0, 0
                        )
                    }
                } catch (e: Exception) {
                    Toast.makeText(
                        this@DetailsActivity,
                        "Не удалось добавить в избранное. Попробуйте снова",
                        Toast.LENGTH_SHORT
                    ).show()
                }
            }
        }

        findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnBook).setOnClickListener {
            val c = car ?: return@setOnClickListener
            val i = Intent(this, BookActivity::class.java)
            i.putExtra("car_id", c.id)
            startActivity(i)
        }
    }

    private fun bindCar(car: CarData) {
        findViewById<TextView>(R.id.carModel).text = "${car.brand} ${car.model}"
        findViewById<TextView>(R.id.carAddress).text = car.address
        findViewById<TextView>(R.id.carDescription).text = car.description
        findViewById<TextView>(R.id.priceLabel).text = "${car.price}₽/день"
        findViewById<ImageView>(R.id.carPreviewImg).setImageResource(car.imageUrl)
    }
}
