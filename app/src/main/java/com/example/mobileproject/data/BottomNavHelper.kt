package com.example.mobileproject.data

import android.content.Intent
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import com.example.mobileproject.R
import com.example.mobileproject.main.fragments.BookingsFragment
import com.example.mobileproject.main.fragments.HomeFragment
import com.example.mobileproject.main.fragments.SettingsFragment

object BottomNavHelper {

    fun setup(activity: AppCompatActivity, currentTab: Int) {
        val active = ContextCompat.getColor(activity, R.color.purple)
        val inactive = ContextCompat.getColor(activity, R.color.gray)

        val iconHome = activity.findViewById<ImageView>(R.id.nav_home)
        val iconBookings = activity.findViewById<ImageView>(R.id.nav_bookmark)
        val iconSettings = activity.findViewById<ImageView>(R.id.nav_profile)

        val icons = listOf(iconHome, iconBookings, iconSettings)
        icons.forEach { it.setColorFilter(inactive) }
        icons[currentTab].setColorFilter(active)

        activity.findViewById<View>(R.id.nav_home).setOnClickListener {
            if (currentTab != 0) {
                activity.startActivity(Intent(activity, HomeFragment::class.java))
                activity.overridePendingTransition(0, 0)
                activity.finish()
            }
        }
        activity.findViewById<View>(R.id.nav_bookmark).setOnClickListener {
            if (currentTab != 1) {
                activity.startActivity(Intent(activity, BookingsFragment::class.java))
                activity.overridePendingTransition(0, 0)
                activity.finish()
            }
        }
        activity.findViewById<View>(R.id.bottom_navigation).setOnClickListener {
            if (currentTab != 2) {
                activity.startActivity(Intent(activity, SettingsFragment::class.java))
                activity.overridePendingTransition(0, 0)
                activity.finish()
            }
        }
    }
}
