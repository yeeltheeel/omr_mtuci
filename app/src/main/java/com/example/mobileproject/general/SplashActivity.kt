package com.example.mobileproject.general

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import com.example.mobileproject.auth.AuthChoiceActivity
import com.example.mobileproject.main.MainActivity
import kotlin.jvm.java

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val splash = installSplashScreen()
        super.onCreate(savedInstanceState)

        val prefs = getSharedPreferences("app", MODE_PRIVATE)
        val onboardingDone = prefs.getBoolean("onboarding_done", false)
        val token = prefs.getString("access_token", null)
        val isLoggedIn = !token.isNullOrEmpty()

        Handler(Looper.getMainLooper()).postDelayed({
            when {
                !hasInternetConnection(this) -> {
                    startActivity(Intent(this, NoInternetActivity::class.java))
                }
                !onboardingDone -> {
                    startActivity(Intent(this, OnboardingActivity::class.java))
                }
                !isLoggedIn -> {
                    startActivity(Intent(this, AuthChoiceActivity::class.java))
                }
                else -> {
                    startActivity(Intent(this, MainActivity::class.java))
                }
            }
            finish()
        }, 2500)
    }
}
