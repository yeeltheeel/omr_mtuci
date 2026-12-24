package com.example.mobileproject.secondary.host

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileproject.R

class BecomeHostActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_become_host)

        findViewById<TextView>(R.id.btn_back).setOnClickListener {
            finish()
        }

        findViewById<androidx.appcompat.widget.AppCompatButton>(R.id.btnStart).setOnClickListener {
            startActivity(Intent(this, AddCarActivity::class.java))
        }
    }
}
