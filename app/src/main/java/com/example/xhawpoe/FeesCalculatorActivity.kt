package com.example.xhawpoe

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.CheckBox
import android.widget.TextView
import android.widget.Toast

class FeeCalculatorActivity : AppCompatActivity() {

    private lateinit var cbFirstAid: CheckBox
    private lateinit var cbSewing: CheckBox
    private lateinit var cbLandscaping: CheckBox
    private lateinit var cbLifeSkills: CheckBox
    private lateinit var cbChildMinding: CheckBox
    private lateinit var cbCooking: CheckBox
    private lateinit var cbGardenMaintenance: CheckBox

    private lateinit var tvSubtotal: TextView
    private lateinit var tvDiscount: TextView
    private lateinit var tvVAT: TextView
    private lateinit var tvTotalFee: TextView
    private lateinit var btnCalculate: Button
    private lateinit var btnReset: Button

    // Course prices
    private val sixMonthCoursePrice = 1500
    private val sixWeekCoursePrice = 750
    private val vatRate = 0.15

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_fees_calculator)

        initViews()
        setupClickListeners()

        // Auto-select course if coming from course detail
        val selectedCourse = intent.getStringExtra("SELECTED_COURSE")
        if (selectedCourse != null) {
            when (selectedCourse) {
                "First Aid" -> cbFirstAid.isChecked = true
                "Sewing" -> cbSewing.isChecked = true
                "Landscaping" -> cbLandscaping.isChecked = true
                "Life Skills" -> cbLifeSkills.isChecked = true
                "Child Minding" -> cbChildMinding.isChecked = true
                "Cooking" -> cbCooking.isChecked = true
                "Garden Maintenance" -> cbGardenMaintenance.isChecked = true
            }
        }
    }

    private fun initViews() {
        // Initialize checkboxes
        cbFirstAid = findViewById(R.id.cbFirstAid)
        cbSewing = findViewById(R.id.cbSewing)
        cbLandscaping = findViewById(R.id.cbLandscaping)
        cbLifeSkills = findViewById(R.id.cbLifeSkills)
        cbChildMinding = findViewById(R.id.cbChildMinding)
        cbCooking = findViewById(R.id.cbCooking)
        cbGardenMaintenance = findViewById(R.id.cbGardenMaintenance)

        // Initialize text views
        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvDiscount = findViewById(R.id.tvDiscount)
        tvVAT = findViewById(R.id.tvVAT)
        tvTotalFee = findViewById(R.id.tvTotalFee)

        // Initialize buttons
        btnCalculate = findViewById(R.id.btnCalculate)
        btnReset = findViewById(R.id.btnReset)
    }

    private fun setupClickListeners() {
        btnCalculate.setOnClickListener {
            calculateTotal()
        }

        btnReset.setOnClickListener {
            resetSelection()
        }
    }

    private fun calculateTotal() {
        var subtotal = 0
        var selectedCourses = 0

        // Calculate subtotal and count selected courses
        if (cbFirstAid.isChecked) {
            subtotal += sixMonthCoursePrice
            selectedCourses++
        }
        if (cbSewing.isChecked) {
            subtotal += sixMonthCoursePrice
            selectedCourses++
        }
        if (cbLandscaping.isChecked) {
            subtotal += sixMonthCoursePrice
            selectedCourses++
        }
        if (cbLifeSkills.isChecked) {
            subtotal += sixMonthCoursePrice
            selectedCourses++
        }
        if (cbChildMinding.isChecked) {
            subtotal += sixWeekCoursePrice
            selectedCourses++
        }
        if (cbCooking.isChecked) {
            subtotal += sixWeekCoursePrice
            selectedCourses++
        }
        if (cbGardenMaintenance.isChecked) {
            subtotal += sixWeekCoursePrice
            selectedCourses++
        }

        // Calculate discount based on number of courses
        val discountPercentage = when (selectedCourses) {
            2 -> 0.05
            3 -> 0.10
            in 4..7 -> 0.15
            else -> 0.0
        }

        val discountAmount = (subtotal * discountPercentage).toInt()
        val amountAfterDiscount = subtotal - discountAmount
        val vatAmount = (amountAfterDiscount * vatRate).toInt()
        val total = amountAfterDiscount + vatAmount

        // Update UI
        tvSubtotal.text = "Subtotal: R$subtotal"
        tvDiscount.text = "Discount: R$discountAmount (${(discountPercentage * 100).toInt()}%)"
        tvVAT.text = "VAT (15%): R$vatAmount"
        tvTotalFee.text = "Total: R$total"

        Toast.makeText(this, "Total calculated: R$total", Toast.LENGTH_SHORT).show()
    }

    private fun resetSelection() {
        cbFirstAid.isChecked = false
        cbSewing.isChecked = false
        cbLandscaping.isChecked = false
        cbLifeSkills.isChecked = false
        cbChildMinding.isChecked = false
        cbCooking.isChecked = false
        cbGardenMaintenance.isChecked = false

        tvSubtotal.text = "Subtotal: R0"
        tvDiscount.text = "Discount: R0"
        tvVAT.text = "VAT (15%): R0"
        tvTotalFee.text = "Total: R0"

        Toast.makeText(this, "Selection reset", Toast.LENGTH_SHORT).show()
    }
}