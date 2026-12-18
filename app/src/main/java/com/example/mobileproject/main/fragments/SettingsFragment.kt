package com.example.mobileproject.main.fragments

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.LinearLayout
import androidx.fragment.app.Fragment
import com.example.mobileproject.R
import com.example.mobileproject.auth.AuthChoiceActivity
import com.example.mobileproject.secondary.BookingsActivity
import com.example.mobileproject.secondary.ProfileActivity

class SettingsFragment : Fragment(R.layout.activity_settings) {

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        view.findViewById<LinearLayout>(R.id.btnProfile)?.setOnClickListener {
            startActivity(Intent(requireContext(), ProfileActivity::class.java))
        }

        view.findViewById<LinearLayout>(R.id.btnBookings)?.setOnClickListener {
            startActivity(Intent(requireContext(), BookingsActivity::class.java))
        }
    }
}
