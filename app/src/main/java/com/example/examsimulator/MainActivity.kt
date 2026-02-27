package com.example.examsimulator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNumberOfQuestions: EditText
    private lateinit var btnStartExam: EditText
    private lateinit var btnStartExam: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNumberOfQuestions = findViewById(R.id.etNumberOfQuestions)
        btnStartExam = findViewById(R.id.btnStartExam)

        btnStartExam.setOnClickListener {
            val numberOfQuestionsStr = etNumberOfQuestions.text.toString()

            if (numberOfQuestionsStr.isNotEmpty()) {
                val numberOfQuestions = numberOfQuestionsStr.toInt()
                if (numberOfQuestions in 1..10) {
                    val intent = Intent(this, ExamActivity::class.java)
                    intent.putExtra("NUMBER_OF_QUESTIONS", numberOfQuestions)
                    startActivity(intent)
                } else {
                    Toast.makeText(this, "Wybierz liczbę pytań od 1 do 10", Toast.LENGTH_SHORT).show()
                }
            } else {
                Toast.makeText(this, "Wprowadź liczbę pytań", Toast.LENGTH_SHORT).show()
            }
        }
    }
}