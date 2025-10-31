package com.example.xhawpoe

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.content.Intent
import android.widget.Button

class SixMonthCoursesActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_six_month_courses)

        // Setup back button
        findViewById<com.google.android.material.appbar.MaterialToolbar>(R.id.toolbar).setNavigationOnClickListener {
            finish()
        }

        setupCourseClickListeners()
    }

    private fun setupCourseClickListeners() {
        // First Aid
        findViewById<Button>(R.id.btnFirstAid).setOnClickListener {
            openCourseDetail(
                "First Aid",
                1500,
                "To provide first aid awareness and basic life support",
                "• Wounds and bleeding\n• Burns and fractures\n• Emergency scene management\n• Cardio-Pulmonary Resuscitation (CPR)\n• Respiratory distress e.g., Choking, blocked airway"
            )
        }

        // Sewing
        findViewById<Button>(R.id.btnSewing).setOnClickListener {
            openCourseDetail(
                "Sewing",
                1500,
                "To provide alterations and new garment tailoring services",
                "• Types of stitches\n• Threading a sewing machine\n• Sewing buttons, zips, hems and seams\n• Alterations\n• Designing and sewing new garments"
            )
        }

        // Add similar for Landscaping and Life Skills
    }

    private fun openCourseDetail(name: String, fee: Int, purpose: String, content: String) {
        val intent = Intent(this, CourseDetailActivity::class.java)
        intent.putExtra("COURSE_NAME", name)
        intent.putExtra("COURSE_FEE", fee)
        intent.putExtra("COURSE_PURPOSE", purpose)
        intent.putExtra("COURSE_CONTENT", content)
        intent.putExtra("DURATION", "6 months")
        startActivity(intent)
    }
}