package com.example.mobileproject.main

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.lifecycle.lifecycleScope
import com.example.mobileproject.R
import com.example.mobileproject.data.database.AppDatabase
import com.example.mobileproject.main.fragments.FavesFragment
import com.example.mobileproject.main.fragments.HomeFragment
import com.example.mobileproject.main.fragments.SettingsFragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    private lateinit var bottomNav: BottomNavigationView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        AppDatabase.getInstance(this)

        bottomNav = findViewById(R.id.bottom_navigation)

        if (savedInstanceState == null) {
            bottomNav.selectedItemId = R.id.nav_home
            loadFragment(HomeFragment())
        } else {
            val currentId = savedInstanceState.getInt("nav_id", R.id.nav_home)
            bottomNav.selectedItemId = currentId
            loadFragment(getFragmentForId(currentId))
        }

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> {
                    loadFragment(HomeFragment())
                    true
                }
                R.id.nav_bookmark -> {
                    loadFragment(FavesFragment())
                    true
                }
                R.id.nav_profile -> {
                    loadFragment(SettingsFragment())
                    true
                }
                else -> false
            }
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putInt("nav_id", bottomNav.selectedItemId)
    }

    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }

    private fun getFragmentForId(id: Int): Fragment = when (id) {
        R.id.nav_home -> HomeFragment()
        R.id.nav_bookmark -> FavesFragment()
        R.id.nav_profile -> SettingsFragment()
        else -> HomeFragment()
    }
}