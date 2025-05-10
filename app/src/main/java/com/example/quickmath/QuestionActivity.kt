package com.example.quickmath

import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import android.util.Log
import android.widget.Button
import android.widget.Chronometer
import android.widget.EditText
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.ProgressBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.gms.ads.AdRequest
import com.google.android.gms.ads.AdSize
import com.google.android.gms.ads.AdView
import com.google.android.gms.ads.MobileAds
import com.google.android.gms.ads.RequestConfiguration

class QuestionActivity  : AppCompatActivity() {

    private lateinit var progress_bar : ProgressBar
    private lateinit var time : Chronometer
    private lateinit var heart1 : ImageView
    private lateinit var heart2 : ImageView
    private lateinit var heart3 : ImageView
    private lateinit var question_tv : TextView
    private lateinit var answer_et : EditText
    private lateinit var submit_b : Button
    private lateinit var adLayout : LinearLayout
    private lateinit var adRequest : AdRequest
    private lateinit var config : RequestConfiguration
    private var adView : AdView? = null

    private var index : Int = 0
    private var username : String = ""
    private var time_base : Long = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        index = intent.getIntExtra("Question Index", 0)
        username = intent.getStringExtra("Username")!!
        time_base = intent.getLongExtra("Time", 0)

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

        if (index != 0) {
            time.base = time_base
        }
        time.start()

        progress_bar.max = QuickMath.instance.getNumQuestions()
        progress_bar.progress = index

        submit_b.setOnClickListener{ submitClicked() }

        config = RequestConfiguration.Builder()
            .setTestDeviceIds(listOf(AdRequest.DEVICE_ID_EMULATOR))
            .build()

        MobileAds.setRequestConfiguration(config)

        // this is not strictly necessary, and
        // can cause the application to become unresponsive for a few seconds
        //MobileAds.initialize(this){}

        adLayout = findViewById(R.id.ad_view)
        adView = AdView(this).apply{
            setAdSize(AdSize.BANNER)
            adUnitId = "ca-app-pub-3940256099942544/6300978111"
        }
        adLayout.addView(adView)

        adRequest = AdRequest.Builder()
            .addKeyword("math")
            .addKeyword("learning")
            .build()

        adView?.loadAd(adRequest)

    }

    fun submitClicked() {
        var answer_s : String = answer_et.text.toString()

        if (answer_s.isEmpty()) return

        var elapsed_time : Long = SystemClock.elapsedRealtime() - time.base
        Log.w("MainActivity", "Elapsed Time: " + elapsed_time + "ms = " + (elapsed_time / 1000.0) + "s")
        if (QuickMath.instance.checkCorrect(index, answer_s.toInt())) {
            // OPEN NEXT QUESTION/STATS PAGE
            if (index == QuickMath.instance.getNumQuestions() - 1) {
                QuickMath.instance.deductTimeFromScore(elapsed_time)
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
        if (QuickMath.instance.getNumLives() == 3) {
            heart1.setImageResource(R.drawable.heart)
            heart2.setImageResource(R.drawable.heart)
            heart3.setImageResource(R.drawable.heart)
        }
        if (QuickMath.instance.getNumLives() == 2) {
            heart1.setImageResource(R.drawable.lost_heart)
            heart2.setImageResource(R.drawable.heart)
            heart3.setImageResource(R.drawable.heart)
        }
        if (QuickMath.instance.getNumLives() == 1) {
            heart1.setImageResource(R.drawable.lost_heart)
            heart2.setImageResource(R.drawable.lost_heart)
            heart3.setImageResource(R.drawable.heart)
        }
    }

    override fun onPause(){
        adView?.pause()
        super.onPause()
    }

    override fun onDestroy(){
        adView?.destroy()
        super.onDestroy()
    }

    override fun onResume(){
        super.onResume()
        adView?.resume()
    }
}