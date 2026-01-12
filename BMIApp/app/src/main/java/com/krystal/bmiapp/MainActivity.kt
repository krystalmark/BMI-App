package com.example.bmiapp

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {
    var etWeight: EditText? = null
    var etHeight: EditText? = null
    var btnCalculate: Button? = null
    var tvResult: TextView? = null

    protected override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etWeight = findViewById(R.id.etWeight)
        etHeight = findViewById(R.id.etHeight)
        btnCalculate = findViewById(R.id.btnCalculate)
        tvResult = findViewById(R.id.tvResult)

        btnCalculate.setOnClickListener(object : OnClickListener() {
            override fun onClick(view: View?) {
                val weightStr: String = etWeight.getText().toString()
                val heightStr: String = etHeight.getText().toString()

                if (weightStr.isEmpty() || heightStr.isEmpty()) {
                    tvResult.setText("Please enter both weight and height")
                    return
                }

                val weight: Double = weightStr.toDouble()
                val height: Double = heightStr.toDouble()

                val bmi: Double = weight / (height * height)

                val category: String

                if (bmi < 18.5) {
                    category = "Underweight"
                } else if (bmi < 25) {
                    category = "Normal"
                } else if (bmi < 30) {
                    category = "Overweight"
                } else {
                    category = "Obese"
                }

                tvResult.setText(
                    String.format("BMI: %.2f\nCategory: %s", bmi, category)
                )
            }
        })
    }
}