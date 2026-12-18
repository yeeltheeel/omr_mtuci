package com.example.mobileproject.secondary

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.adapters.BookingAdapter
import com.example.mobileproject.data.types.BookingData
import com.example.mobileproject.data.bookingList
import com.example.mobileproject.main.fragments.SettingsFragment

class BookingsActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var contentLayout: View
    private lateinit var bookingAdapter: BookingAdapter
    private var allBookings: List<BookingData> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bookings)

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        recyclerView = findViewById(R.id.recycler_view)
        bookingAdapter = BookingAdapter(
            emptyList()
        )
        recyclerView.adapter = bookingAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        progressBar = findViewById(R.id.progressBar)
        errorLayout = findViewById(R.id.errorLayout)
        contentLayout = findViewById(R.id.content_layout)

        loadItems()
    }

    private fun loadItems() {
        progressBar.visibility = View.VISIBLE
        errorLayout.visibility = View.GONE
        contentLayout.visibility = View.GONE

        val runnable = Runnable {
            val isSuccess = true

            if (isSuccess) {
                allBookings = bookingList
                bookingAdapter.updateItems(allBookings)

                progressBar.visibility = View.GONE
                contentLayout.visibility = View.VISIBLE
            } else {
                progressBar.visibility = View.GONE
                errorLayout.visibility = View.VISIBLE
            }
        }
        Handler(Looper.getMainLooper()).postDelayed(runnable, 0)
    }
}
