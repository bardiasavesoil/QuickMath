package com.example.quickmath

import android.content.Intent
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

    private var index : Int = 0
    private var username : String = ""
    private var elapsed_time : Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        index = intent.getIntExtra("Question Index", 0)
        username = intent.getStringExtra("Username")!!
        elapsed_time = intent.getLongExtra("Time", 0)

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

        setHearts()

        if (index == 0) {
            time.start()
        } else {
            time.base = elapsed_time
        }

        progress_bar.max = QuickMath.instance.getNumQuestions()
        progress_bar.progress = index

        submit_b.setOnClickListener{ submitClicked() }

    }

    fun submitClicked() {
        var answer_s : String = answer_et.text.toString()

        if (answer_s.isEmpty()) return

        if (QuickMath.instance.checkCorrect(index, answer_s.toInt())) {
            // OPEN NEXT QUESTION/STATS PAGE
            if (index == QuickMath.instance.getNumQuestions() - 1) {
                QuickMath.instance.deductTimeFromScore(time.base)
                startStatsActivity()
            } else {
                startNextQuestionActivity()
            }
        } else {
            // CHECK IS LOST
            if (QuickMath.instance.isLost()) {
                startStatsActivity()
            } else {
                setHearts()
            }
        }
    }

    fun startStatsActivity() {
        var intent : Intent = Intent(this, StatsActivity::class.java)
        intent.putExtra("Username", username)
        intent.putExtra("Time", time.base)
        startActivity(intent)
    }

    fun startNextQuestionActivity() {
        var intent : Intent = Intent(this, QuestionActivity::class.java)
        intent.putExtra("Question Index", index + 1)
        intent.putExtra("Username", username)
        intent.putExtra("Time", time.base)
        startActivity(intent)
    }

    fun setHearts() {
        if (QuickMath.instance.getNumLives() == 2) {
            heart1.visibility = ImageView.INVISIBLE
        }
        if (QuickMath.instance.getNumLives() == 1) {
            heart1.visibility = ImageView.INVISIBLE
            heart2.visibility = ImageView.INVISIBLE
        }
    }
}