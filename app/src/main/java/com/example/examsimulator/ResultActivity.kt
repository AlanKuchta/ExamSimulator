package com.example.examsimulator

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    private lateinit var tvScore: TextView
    private lateinit var tvPercentage: TextView
    private lateinit var tvTimeSpent: TextView
    private lateinit var btnNewExam: Button
    private lateinit var btnExit: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        initializeViews()
        displayResults()
        setupListeners()
    }

    private fun initializeViews() {
        tvScore = findViewById(R.id.tvScore)
        tvPercentage = findViewById(R.id.tvPercentage)
        tvTimeSpent = findViewById(R.id.tvTimeSpent)
        btnNewExam = findViewById(R.id.btnNewExam)
        btnExit = findViewById(R.id.btnExit)
    }

    private fun displayResults() {
        val score = intent.getIntExtra("SCORE", 0)
        val totalQuestions = intent.getIntExtra("TOTAL_QUESTIONS", 0)
        val timeSpent = intent.getLongExtra("TIME_SPENT", 0)

        val percentage = (score.toDouble() / totalQuestions * 100).toInt()

        tvScore.text = "Poprawne odpowiedzi: $score z $totalQuestions"
        tvPercentage.text = "Wynik: $percentage%"

        val minutes = (timeSpent / 1000) / 60
        val seconds = (timeSpent / 1000) % 60
        tvTimeSpent.text = "Czas: ${String.format("%02d:%02d", minutes, seconds)}"
    }

    private fun setupListeners() {
        btnNewExam.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        btnExit.setOnClickListener {
            finishAffinity()
        }
    }
}