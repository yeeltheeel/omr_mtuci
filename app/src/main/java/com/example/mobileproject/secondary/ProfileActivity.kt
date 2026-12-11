package com.example.mobileproject.secondary

import android.content.Intent
import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.mobileproject.R
import com.example.mobileproject.auth.AuthChoiceActivity

class ProfileActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings_profile)

        findViewById<TextView>(R.id.tvChangePassword).setOnClickListener {
            // change pass
        }

        findViewById<TextView>(R.id.btnLogout).setOnClickListener {
            // logout user
            startActivity(Intent(this, AuthChoiceActivity::class.java))
            finish()
        }
    }
}