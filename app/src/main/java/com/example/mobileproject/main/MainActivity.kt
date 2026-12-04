package com.example.mobileproject.main

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.Button
import android.widget.ProgressBar
import android.widget.SearchView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.secondary.BookActivity
import com.example.mobileproject.secondary.DetailsActivity

class MainActivity: AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var contentLayout: View
    private lateinit var carAdapter: CarAdapter

    private var allCars: List<CarData> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        recyclerView = findViewById(R.id.recycler_view)
        progressBar = findViewById(R.id.progressBar)
        errorLayout = findViewById(R.id.errorLayout)
        contentLayout = findViewById(R.id.content_layout)
        val searchView = findViewById<SearchView>(R.id.search_view)

        recyclerView.layoutManager = LinearLayoutManager(this)
        carAdapter = CarAdapter(
            emptyList(),
            onDetailsClick = { car ->
                val intent = Intent(this@MainActivity, DetailsActivity::class.java)
                intent.putExtra("car_id", car.id.toInt())
                startActivity(intent)
            },
            onBookClick = { car ->
                val intent = Intent(this@MainActivity, BookActivity::class.java)
                intent.putExtra("car_id", car.id.toInt())
                startActivity(intent)
            }
        )
        recyclerView.adapter = carAdapter

        searchView.setOnQueryTextListener(object : SearchView.OnQueryTextListener {
            override fun onQueryTextSubmit(query: String?): Boolean {
                if (!query.isNullOrBlank()) {
                    filterCars(query)
                }
                return true
            }

            override fun onQueryTextChange(newText: String?): Boolean {
                if (newText.isNullOrBlank()) {
                    carAdapter.updateCars(allCars)
                } else {
                    filterCars(newText)
                }
                return true
            }
        })

        findViewById<Button>(R.id.btnRetry).setOnClickListener {
            loadCars()
        }

        loadCars()
    }

    private fun loadCars() {
        progressBar.visibility = View.VISIBLE
        errorLayout.visibility = View.GONE
        contentLayout.visibility = View.GONE

        val runnable = Runnable {
            val isSuccess = true // false

            if (isSuccess) {
                allCars = listOf(
                    CarData(1, "Camry","Toyota",  3000, "Бензин","А/Т", R.drawable.ic_launcher_background),
                    CarData(2, "X5", "BMW", 8000,"Дизель", "А/Т", R.drawable.ic_launcher_background),
                    CarData(3, "Rio","Kia",  2000, "Бензин","Механика",  R.drawable.ic_launcher_background),
                    CarData(4, "Solaris","Hyundai",  2500, "Бензин", "А/Т", R.drawable.ic_launcher_background),
                    CarData(5, "S 500 Sedan", "Mercedes Benz", 2500, "Бензин", "А/Т", R.drawable.ic_launcher_background)
                )
                carAdapter.updateCars(allCars)

                progressBar.visibility = View.GONE
                contentLayout.visibility = View.VISIBLE
            } else {
                progressBar.visibility = View.GONE
                errorLayout.visibility = View.VISIBLE
            }
        }
        Handler(Looper.getMainLooper()).postDelayed(runnable, 1500)
    }

    private fun filterCars(query: String) {
        val filtered = allCars.filter {
            it.brand.contains(query, ignoreCase = true) ||
                    it.model.contains(query, ignoreCase = true)
        }
        if (filtered.isEmpty()) {
            Toast.makeText(
                this,
                "Не удалось выполнить поиск. Попробуйте снова",
                Toast.LENGTH_SHORT
            ).show()
            carAdapter.updateCars(emptyList())
        } else {
            carAdapter.updateCars(filtered)
        }
    }
}
