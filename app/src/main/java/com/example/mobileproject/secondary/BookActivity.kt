package com.example.mobileproject.secondary

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileproject.R
import com.example.mobileproject.main.MainActivity

class BookActivity: AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_new_booking)

        findViewById<Button>(R.id.btn_finish).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            onSuccess()
        }
    }

    private fun onSuccess(){
        setContentView(R.layout.activity_new_booking_success)

        findViewById<TextView>(R.id.btn_bookings).setOnClickListener {
            startActivity(Intent(this, BookingsActivity::class.java))
            finish()
        }

        findViewById<Button>(R.id.btn_home).setOnClickListener {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }
    }
}