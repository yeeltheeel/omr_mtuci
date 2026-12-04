package com.example.mobileproject.general

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.edit
import androidx.fragment.app.Fragment
import androidx.viewpager2.adapter.FragmentStateAdapter
import androidx.viewpager2.widget.ViewPager2
import com.example.mobileproject.auth.AuthChoiceActivity
import com.example.mobileproject.R

class OnboardingActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_onboarding)

        val viewPager = findViewById<ViewPager2>(R.id.view_pager)
        val btnSkip = findViewById<TextView>(R.id.btn_skip)
        val btnNext = findViewById<Button>(R.id.btn_next)
        val btnStart = findViewById<Button>(R.id.btn_start)

        viewPager.adapter = OnboardingAdapter(this)

        viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                val last = (position == 2)
                btnNext.visibility = if (last) View.GONE else View.VISIBLE
                btnStart.visibility = if (last) View.VISIBLE else View.GONE

                updateDots(position)
            }
        })

        val goToLogin = {
            getSharedPreferences("app", MODE_PRIVATE).edit {
                putBoolean("onboarding_done", true)
            }
            startActivity(Intent(this, AuthChoiceActivity::class.java))
            finish()
        }

        btnSkip.setOnClickListener { goToLogin() }
        btnStart.setOnClickListener { goToLogin() }
        btnNext.setOnClickListener { viewPager.currentItem++ }
    }

    private fun updateDots(position: Int) {
        val dot1 = findViewById<View>(R.id.dot1)
        val dot2 = findViewById<View>(R.id.dot2)
        val dot3 = findViewById<View>(R.id.dot3)
        val dots = listOf(dot1, dot2, dot3)

        for (i in dots.indices) {
            val params = dots[i].layoutParams
            if (i == position) {
                params.width = (24 * resources.displayMetrics.density).toInt()
                dots[i].setBackgroundResource(R.drawable.bg_dot_active)
            } else {
                params.width = (8 * resources.displayMetrics.density).toInt()
                dots[i].setBackgroundResource(R.drawable.bg_dot_inactive)
            }
            dots[i].layoutParams = params
        }
    }
}

class OnboardingAdapter(activity: AppCompatActivity) : FragmentStateAdapter(activity) {
    override fun getItemCount() = 3
    override fun createFragment(position: Int) = OnboardingFragment.newInstance(position)
}

class OnboardingFragment : Fragment(R.layout.fragment_onboarding) {
    companion object {
        fun newInstance(pos: Int) = OnboardingFragment().apply {
            arguments = Bundle().apply { putInt("pos", pos) }
        }
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        val pos = requireArguments().getInt("pos")

        val titles = arrayOf(
            "Аренда автомобилей",
            "Безопасно и удобно",
            "Лучшие предложения"
        )
        val descrs  = arrayOf(
            "Открой для себя удобный и доступный способ передвижения",
            "Арендуй автомобиль и наслаждайся его удобством",
            "Выбирай понравившиеся среди сотен доступных автомобилей"
        )
        val images = intArrayOf(R.drawable.frame_1, R.drawable.frame_2, R.drawable.frame_3)

        view.findViewById<TextView>(R.id.tvTitle).text = titles[pos]
        view.findViewById<TextView>(R.id.tvDesc).text  = descrs[pos]
        view.findViewById<ImageView>(R.id.ivImage).setImageResource(images[pos])
    }
}
