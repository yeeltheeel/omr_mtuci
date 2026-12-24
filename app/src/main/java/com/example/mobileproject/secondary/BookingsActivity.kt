package com.example.mobileproject.secondary

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.view.View
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContentProviderCompat.requireContext
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.mobileproject.R
import com.example.mobileproject.data.adapters.BookingAdapter
import com.example.mobileproject.data.types.BookingData
import com.example.mobileproject.data.bookingList
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.data.database.entities.toBookingData
import com.example.mobileproject.data.database.entities.toCarData
import com.example.mobileproject.main.fragments.SettingsFragment
import kotlinx.coroutines.launch

class BookingsActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var progressBar: ProgressBar
    private lateinit var errorLayout: View
    private lateinit var bookingAdapter: BookingAdapter
    private var allBookings: List<BookingData> = emptyList()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_bookings)

        recyclerView = findViewById(R.id.recycler_view)
        progressBar = findViewById(R.id.progressBar)
        errorLayout = findViewById(R.id.errorLayout)

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        bookingAdapter = BookingAdapter(emptyList()) { booking ->
            if (booking.isActive) {
                val i = Intent(this, BookingDetailsActivity::class.java)
                i.putExtra("booking_id", booking.id)
                startActivity(i)
            }
        }
        recyclerView.adapter = bookingAdapter
        recyclerView.layoutManager = LinearLayoutManager(this)

        loadItems()
    }

    private fun loadItems() {
        progressBar.visibility = View.VISIBLE
        errorLayout.visibility = View.GONE
        recyclerView.visibility = View.GONE

        lifecycleScope.launch {
            try {
                val bookings = AppDatabase.getInstance(this@BookingsActivity)
                    .bookingDao()
                    .getAll()
                    .map { it.toBookingData() }

                allBookings = bookings
                bookingAdapter.updateItems(allBookings)

                progressBar.visibility = View.GONE
                if (allBookings.isEmpty()) {
                    errorLayout.visibility = View.VISIBLE
                } else {
                    recyclerView.visibility = View.VISIBLE
                }
            } catch (e: Exception) {
                android.util.Log.e("BookingsActivity", "loadItems error", e)
                progressBar.visibility = View.GONE
                errorLayout.visibility = View.VISIBLE
            }
        }
    }
}
