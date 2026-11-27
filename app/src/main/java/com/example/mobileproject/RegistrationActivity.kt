package com.example.mobileproject

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class RegistrationActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        startStep1()
    }

    fun startStep1(){
        setContentView(R.layout.activity_register1)

        findViewById<TextView>(R.id.btn_reg1_back).setOnClickListener {
            startActivity(Intent(this, AuthChoiceActivity::class.java))
            finish()
        }

        findViewById<Button>(R.id.btn_reg1_next).setOnClickListener {
            startStep2()
        }
    }

    fun startStep2(){
        setContentView(R.layout.activity_register2)

        findViewById<TextView>(R.id.btn_reg2_back).setOnClickListener {
            startStep1()
        }

        findViewById<Button>(R.id.btn_reg2_next).setOnClickListener {
            startStep3()
        }
    }

    fun startStep3(){
        setContentView(R.layout.activity_register3)

        findViewById<TextView>(R.id.btn_reg3_back).setOnClickListener {
            startStep2()
        }

        findViewById<Button>(R.id.btn_reg3_next).setOnClickListener {
            startStep4()
        }
    }

    fun startStep4(){
        setContentView(R.layout.activity_register4)

        findViewById<Button>(R.id.btn_reg4_next).setOnClickListener {
            startActivity(Intent(this, AuthChoiceActivity::class.java))
            finish()
        }
    }
}
