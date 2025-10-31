package com.example.xhawpoe

import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        setupClickListeners()
    }

    private fun setupClickListeners() {
        // Six-Month Courses
        findViewById<CardView>(R.id.cardSixMonth).setOnClickListener {
            val intent = Intent(this, SixMonthCoursesActivity::class.java)
            startActivity(intent)
        }

        // Six-Week Courses
        findViewById<CardView>(R.id.cardSixWeek).setOnClickListener {
            val intent = Intent(this, SixWeekCoursesActivity::class.java)
            startActivity(intent)
        }

        // Fee Calculator
        findViewById<CardView>(R.id.cardFeeCalculator).setOnClickListener {
            val intent = Intent(this, FeeCalculatorActivity::class.java)
            startActivity(intent)
        }

        // Contact Us
        findViewById<CardView>(R.id.cardContact).setOnClickListener {
            val intent = Intent(this, ContactActivity::class.java)
            startActivity(intent)
        }
    }
}