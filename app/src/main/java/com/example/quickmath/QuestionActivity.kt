package com.example.quickmath

import android.os.Bundle
import android.widget.Button
import android.widget.Chronometer
import android.widget.EditText
import android.widget.ImageView
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuestionActivity  : AppCompatActivity() {

    private lateinit var progress_bar : ProgressBar
    private lateinit var time : Chronometer
    private lateinit var heart1 : ImageView
    private lateinit var heart2 : ImageView
    private lateinit var heart3 : ImageView
    private lateinit var question_tv : TextView
    private lateinit var answer_et : EditText
    private lateinit var submit_b : Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        var index : Int = intent.getIntExtra("Question Index", 0)
        var username : String = intent.getStringExtra("Username")!!

        setContentView(R.layout.activity_question)

        progress_bar = findViewById(R.id.progress_bar)
        time = findViewById(R.id.time)
        heart1 = findViewById(R.id.heart1)
        heart2 = findViewById(R.id.heart2)
        heart3 = findViewById(R.id.heart3)
        question_tv = findViewById(R.id.question_tv)
        answer_et = findViewById(R.id.answer_et)
        submit_b = findViewById(R.id.submit_b)

        question_tv.text = QuickMath.instance.getQuestion(index)

        if (QuickMath.instance.getNumLives() == 2) {
            heart1.visibility = ImageView.INVISIBLE
        }
        if (QuickMath.instance.getNumLives() == 1) {
            heart1.visibility = ImageView.INVISIBLE
            heart2.visibility = ImageView.INVISIBLE
        }

        progress_bar.max = QuickMath.instance.getNumQuestions()
        progress_bar.progress = index

    }
}