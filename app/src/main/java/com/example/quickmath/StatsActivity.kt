package com.example.quickmath

import android.content.Intent
import android.os.Bundle
import android.os.SystemClock
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query

class StatsActivity : AppCompatActivity() {

    private lateinit var username_tv : TextView
    private lateinit var score_tv : TextView
    private lateinit var total_time_tv : TextView
    private lateinit var num_questions_tv : TextView
    private lateinit var avg_time_tv : TextView
    private lateinit var lives_left_tv : TextView
    private lateinit var best_score_tv : TextView
    private lateinit var leaderboard_r1_name_tv : TextView
    private lateinit var leaderboard_r1_score_tv : TextView
    private lateinit var leaderboard_r2_name_tv : TextView
    private lateinit var leaderboard_r2_score_tv : TextView
    private lateinit var leaderboard_r3_name_tv : TextView
    private lateinit var leaderboard_r3_score_tv : TextView
    private lateinit var leaderboard_r4_name_tv : TextView
    private lateinit var leaderboard_r4_score_tv : TextView
    private lateinit var leaderboard_r5_name_tv : TextView
    private lateinit var leaderboard_r5_score_tv : TextView

    private lateinit var send_results_b : Button
    private lateinit var back_home_b : Button
    private lateinit var try_again_b : Button

    private var username : String = ""
    private var elapsed_time : Long = 0

    private var storedBestScore: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_stats)

        username = intent.getStringExtra("Username")!!
        elapsed_time = SystemClock.elapsedRealtime() - intent.getLongExtra("Time", 0)

        username_tv = findViewById(R.id.username_tv)
        score_tv = findViewById(R.id.score_tv)
        total_time_tv = findViewById(R.id.total_time_tv)
        num_questions_tv = findViewById(R.id.num_questions_tv)
        avg_time_tv = findViewById(R.id.avg_time_tv)
        lives_left_tv = findViewById(R.id.lives_left_tv)
        best_score_tv = findViewById(R.id.best_score_tv)
        leaderboard_r1_name_tv = findViewById(R.id.leaderboard_r1_name_tv)
        leaderboard_r1_score_tv = findViewById(R.id.leaderboard_r1_score_tv)
        leaderboard_r2_name_tv = findViewById(R.id.leaderboard_r2_name_tv)
        leaderboard_r2_score_tv = findViewById(R.id.leaderboard_r2_score_tv)
        leaderboard_r3_name_tv = findViewById(R.id.leaderboard_r3_name_tv)
        leaderboard_r3_score_tv = findViewById(R.id.leaderboard_r3_score_tv)
        leaderboard_r4_name_tv = findViewById(R.id.leaderboard_r4_name_tv)
        leaderboard_r4_score_tv = findViewById(R.id.leaderboard_r4_score_tv)
        leaderboard_r5_name_tv = findViewById(R.id.leaderboard_r5_name_tv)
        leaderboard_r5_score_tv = findViewById(R.id.leaderboard_r5_score_tv)

        send_results_b = findViewById(R.id.send_results_b)
        back_home_b = findViewById(R.id.back_home_b)
        try_again_b = findViewById(R.id.try_again_b)

        setTextFields()
        setBestScoreTextField()
        setLeaderboardTextFields()

        send_results_b.setOnClickListener{ sendResults() }
        back_home_b.setOnClickListener{ startMainActivity() }
        try_again_b.setOnClickListener{ startQuestionActivity() }
    }

    fun setTextFields() {
        username_tv.text = "User: " + username
        score_tv.text = "Score: " + QuickMath.instance.getScore()
        total_time_tv.text = "Total Time: " + (elapsed_time / 1000.0) + "s"
        num_questions_tv.text = "Number of Questions: " + QuickMath.instance.getNumQuestions()
        avg_time_tv.text = "Average Time per Question: " + (QuickMath.instance.getAvgTimePerQuestion(elapsed_time) / 1000.0) + "s"
        lives_left_tv.text = "Lives Left: " + QuickMath.instance.getNumLives()
    }

    // TODO: LOCAL PERSISTENT DATA ACCESS
    fun setBestScoreTextField() {
        val prefs = getSharedPreferences("quick_math_prefs", MODE_PRIVATE)
        val key = "best_score_$username"
        val curr = QuickMath.instance.getScore()
        val prev = prefs.getInt(key, -1)

        storedBestScore = if (curr > prev) {
            prefs.edit().putInt(key, curr).apply()
            curr
        } else {
            prev
        }
        best_score_tv.text = "Best Score: $storedBestScore"
    }

    // TODO: REMOTE PERSISTENT DATA ACCESS
    fun setLeaderboardTextFields() {
        val database = FirebaseFirestore.getInstance()
        val leaderboardRef = database.collection("leaderboard")
        val userDoc = leaderboardRef.document(username)

        userDoc.get()
            .continueWithTask { task ->
                val remoteBest = task.result?.getLong("score")?.toInt() ?: -1
                if (storedBestScore > remoteBest) {
                    userDoc.set(hashMapOf("score" to storedBestScore))
                        .continueWithTask {
                            leaderboardRef.orderBy("score", Query.Direction.DESCENDING).limit(5).get()
                        }
                } else {
                    leaderboardRef.orderBy("score", Query.Direction.DESCENDING).limit(5).get()
                }
            }
            .addOnSuccessListener { res -> val nameViews = arrayOf(leaderboard_r1_name_tv, leaderboard_r2_name_tv,
                leaderboard_r3_name_tv,
                leaderboard_r4_name_tv,
                leaderboard_r5_name_tv
            )
                val scoreViews = arrayOf(leaderboard_r1_score_tv, leaderboard_r2_score_tv, 
                    leaderboard_r3_score_tv,
                    leaderboard_r4_score_tv,
                    leaderboard_r5_score_tv
                )
                for (i in 0 until 5) {
                    nameViews[i].text = ""
                    scoreViews[i].text = ""
                }
                for ((idx, doc) in res.withIndex()) {
                    if (idx >= 5) break
                    nameViews[idx].text = doc.id
                    scoreViews[idx].text = doc.getLong("score")?.toString() ?: ""
                }
            }
            .addOnFailureListener { e -> e.printStackTrace() }
    }

    private fun sendResults() {
        val messageComponentViews = listOf(
            username_tv,
            score_tv,
            total_time_tv,
            num_questions_tv,
            avg_time_tv,
            lives_left_tv,
            best_score_tv
        )
        val message = messageComponentViews.joinToString(separator = "\n") { it.text }
        val sendIntent = Intent().apply {
            action = Intent.ACTION_SEND
            putExtra(Intent.EXTRA_TEXT, message)
            putExtra(Intent.EXTRA_SUBJECT, "Quick Math results")
            type = "text/plain"
        }
        val shareIntent = Intent.createChooser(sendIntent, null)
        startActivity(shareIntent)
    }

    fun startMainActivity() {
        var intent : Intent = Intent(this, MainActivity::class.java)
        startActivity(intent)
    }

    fun startQuestionActivity() {
        QuickMath.instance.reset()
        var intent : Intent = Intent(this, QuestionActivity::class.java)
        intent.putExtra("Question Index", 0)
        intent.putExtra("Username", username)
        startActivity(intent)
    }
}
