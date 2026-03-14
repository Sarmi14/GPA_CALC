package com.example.sem_5   // adjust to your project package

import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity2 : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Collect all grade inputs and checkboxes in lists
        val gradeInputs = listOf(
            findViewById<EditText>(R.id.grade1),
            findViewById<EditText>(R.id.grade2),
            findViewById<EditText>(R.id.grade3),
            findViewById<EditText>(R.id.grade4),
            findViewById<EditText>(R.id.grade5),
            findViewById<EditText>(R.id.grade6),
            findViewById<EditText>(R.id.grade7)
        )

        val checkBoxes = listOf(
            findViewById<CheckBox>(R.id.check1),
            findViewById<CheckBox>(R.id.check2),
            findViewById<CheckBox>(R.id.check3),
            findViewById<CheckBox>(R.id.check4),
            findViewById<CheckBox>(R.id.check5),
            findViewById<CheckBox>(R.id.check6),
            findViewById<CheckBox>(R.id.check7)
        )

        // Credits for each subject (adjust as needed)
        val credits = listOf(3, 3, 3, 3, 3, 3, 3)

        val calcBtn = findViewById<Button>(R.id.calcBtn)
        val resultText = findViewById<TextView>(R.id.resultText)

        calcBtn.setOnClickListener {
            var totalCredits = 0
            var totalPoints = 0.0

            for (i in gradeInputs.indices) {
                if (checkBoxes[i].isChecked) {
                    val gradeStr = gradeInputs[i].text.toString()
                    if (gradeStr.isNotEmpty()) {
                        val grade = gradeStr.toDoubleOrNull() ?: 0.0
                        val credit = credits[i]
                        totalCredits += credit
                        totalPoints += grade * credit
                    }
                }
            }

            val cgpa = if (totalCredits > 0) totalPoints / totalCredits else 0.0
            resultText.text = "Your CGPA: %.2f".format(cgpa)
        }
    }
}
