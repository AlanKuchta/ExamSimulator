package com.example.examsimulator

import android.content.Intent
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AlertDialog
import com.example.examsimulator.model.Question
import com.example.examsimulator.repository.QuestionRepository

class ExamActivity : AppCompatActivity() {

    private lateinit var tvQuestionNumber: TextView
    private lateinit var tvTimer: TextView
    private lateinit var tvQuestion: TextView
    private lateinit var radioGroup: RadioGroup
    private lateinit var radioButton1: RadioButton
    private lateinit var radioButton2: RadioButton
    private lateinit var radioButton3: RadioButton
    private lateinit var radioButton4: RadioButton
    private lateinit var btnPrevious: Button
    private lateinit var btnNext: Button
    private lateinit var btnFinish: Button

    private var questions: List<Question> = emptyList()
    private var currentQuestionIndex = 0
    private val userAnswers = mutableMapOf<Int, Int>()
    private var timer: CountDownTimer? = null
    private var timeLeftInMillis: Long = 0
    private val totalTimeInMillis: Long = 300000 // 5 minutes in milliseconds

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_exam)

        initializeViews()
        setupQuestions()
        setupTimer()
        setupListeners()
        displayQuestion()
    }

    private fun initializeViews() {
        tvQuestionNumber = findViewById(R.id.tvQuestionNumber)
        tvTimer = findViewById(R.id.tvTimer)
        tvQuestion = findViewById(R.id.tvQuestion)
        radioGroup = findViewById(R.id.radioGroup)
        radioButton1 = findViewById(R.id.radioButton1)
        radioButton2 = findViewById(R.id.radioButton2)
        radioButton3 = findViewById(R.id.radioButton3)
        radioButton4 = findViewById(R.id.radioButton4)
        btnPrevious = findViewById(R.id.btnPrevious)
        btnNext = findViewById(R.id.btnNext)
        btnFinish = findViewById(R.id.btnFinish)
    }

    private fun setupQuestions() {
        val numberOfQuestions = intent.getIntExtra("NUMBER_OF_QUESTIONS", 5)
        val allQuestions = QuestionRepository().getQuestions()
        questions = allQuestions.shuffled().take(numberOfQuestions)
    }

    private fun setupTimer() {
        timeLeftInMillis = totalTimeInMillis
        timer = object : CountDownTimer(timeLeftInMillis, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timeLeftInMillis = millisUntilFinished
                updateTimerDisplay()
            }

            override fun onFinish() {
                timeLeftInMillis = 0
                updateTimerDisplay()
                showTimeIsUpDialog()
            }
        }.start()
    }

    private fun updateTimerDisplay() {
        val minutes = (timeLeftInMillis / 1000) / 60
        val seconds = (timeLeftInMillis / 1000) % 60
        tvTimer.text = String.format("%02d:%02d", minutes, seconds)
    }

    private fun setupListeners() {
        btnPrevious.setOnClickListener {
            saveCurrentAnswer()
            if (currentQuestionIndex > 0) {
                currentQuestionIndex--
                displayQuestion()
            }
        }

        btnNext.setOnClickListener {
            saveCurrentAnswer()
            if (currentQuestionIndex < questions.size - 1) {
                currentQuestionIndex++
                displayQuestion()
            }
        }

        btnFinish.setOnClickListener {
            saveCurrentAnswer()
            showFinishConfirmationDialog()
        }
    }

    private fun saveCurrentAnswer() {
        val selectedRadioButtonId = radioGroup.checkedRadioButtonId
        if (selectedRadioButtonId != -1) {
            val selectedIndex = when (selectedRadioButtonId) {
                R.id.radioButton1 -> 0
                R.id.radioButton2 -> 1
                R.id.radioButton3 -> 2
                R.id.radioButton4 -> 3
                else -> -1
            }
            if (selectedIndex != -1) {
                userAnswers[questions[currentQuestionIndex].id] = selectedIndex
            }
        }
    }

    private fun displayQuestion() {
        val question = questions[currentQuestionIndex]
        tvQuestionNumber.text = "Pytanie ${currentQuestionIndex + 1} z ${questions.size}"
        tvQuestion.text = question.questionText

        val options = question.options
        radioButton1.text = options.getOrNull(0) ?: ""
        radioButton2.text = options.getOrNull(1) ?: ""
        radioButton3.text = options.getOrNull(2) ?: ""
        radioButton4.text = options.getOrNull(3) ?: ""

        // Restore previous answer if exists
        val previousAnswer = userAnswers[question.id]
        if (previousAnswer != null) {
            when (previousAnswer) {
                0 -> radioButton1.isChecked = true
                1 -> radioButton2.isChecked = true
                2 -> radioButton3.isChecked = true
                3 -> radioButton4.isChecked = true
            }
        } else {
            radioGroup.clearCheck()
        }

        // Update navigation buttons
        btnPrevious.isEnabled = currentQuestionIndex > 0
        btnNext.isEnabled = currentQuestionIndex < questions.size - 1
    }

    private fun showFinishConfirmationDialog() {
        AlertDialog.Builder(this)
            .setTitle("Zakończ egzamin")
            .setMessage("Czy na pewno chcesz zakończyć egzamin?")
            .setPositiveButton("Tak") { _, _ ->
                finishExam()
            }
            .setNegativeButton("Nie", null)
            .show()
    }

    private fun showTimeIsUpDialog() {
        AlertDialog.Builder(this)
            .setTitle("Koniec czasu")
            .setMessage("Czas przeznaczony na egzamin minął.")
            .setPositiveButton("OK") { _, _ ->
                finishExam()
            }
            .setCancelable(false)
            .show()
    }

    private fun finishExam() {
        timer?.cancel()
        val score = calculateScore()
        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("SCORE", score)
        intent.putExtra("TOTAL_QUESTIONS", questions.size)
        intent.putExtra("TIME_SPENT", totalTimeInMillis - timeLeftInMillis)
        startActivity(intent)
        finish()
    }

    private fun calculateScore(): Int {
        var correctAnswers = 0
        questions.forEach { question ->
            val userAnswer = userAnswers[question.id]
            if (userAnswer == question.correctAnswerIndex) {
                correctAnswers++
            }
        }
        return correctAnswers
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}