package com.example.quickmath

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var username_et : EditText
    private lateinit var num_questions_5_rb : RadioButton
    private lateinit var num_questions_10_rb : RadioButton
    private lateinit var num_questions_20_rb : RadioButton
    private lateinit var num_questions_custom_rb : RadioButton
    private lateinit var num_questions_custom_et : EditText
    private lateinit var operator_add : CheckBox
    private lateinit var operator_subtract : CheckBox
    private lateinit var operator_multiply : CheckBox
    private lateinit var operator_divide : CheckBox
    private lateinit var start_b : Button

    private lateinit var qm : QuickMath

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        username_et = findViewById(R.id.username_et)
        num_questions_5_rb = findViewById(R.id.num_questions_5_rb)
        num_questions_10_rb = findViewById(R.id.num_questions_10_rb)
        num_questions_20_rb = findViewById(R.id.num_questions_20_rb)
        num_questions_custom_rb = findViewById(R.id.num_questions_custom_rb)
        num_questions_custom_et = findViewById(R.id.num_questions_custom_et)
        operator_add = findViewById(R.id.operator_add)
        operator_subtract = findViewById(R.id.operator_subtract)
        operator_multiply = findViewById(R.id.operator_multiply)
        operator_divide = findViewById(R.id.operator_divide)
        start_b = findViewById(R.id.start_b)

        start_b.setOnClickListener{ startButtonClicked() }
    }

    fun startButtonClicked() {
        var username : String = username_et.text.toString()
        var custom_num_questions_string : String = num_questions_custom_et.text.toString()
        if (username.isEmpty() || (num_questions_custom_rb.isChecked && custom_num_questions_string.isEmpty())) {
            return
        }
        var num_questions : Int = getNumQuestions()
        var operators : ArrayList<String> = getOperators()

        qm = QuickMath(num_questions, operators)
        var index : Int = 0

        var intent : Intent = Intent(this, QuestionActivity::class.java)
        intent.putExtra("QuickMath", qm)
        intent.putExtra("Question Index", index)
        intent.putExtra("Username", username)

        startActivity(intent)
    }

    fun getNumQuestions() : Int {
        if (num_questions_5_rb.isChecked) return 5
        if (num_questions_10_rb.isChecked) return 10
        if (num_questions_20_rb.isChecked) return 20

        var custom_num_questions_string : String = num_questions_custom_et.text.toString()
        if (num_questions_custom_rb.isChecked && !custom_num_questions_string.isEmpty())
            return custom_num_questions_string.toInt()

        return 10
    }

    fun getOperators() : ArrayList<String> {
        var operators : ArrayList<String> = ArrayList()

        if (operator_add.isChecked) operators.add(QuickMath.ADD)
        if (operator_subtract.isChecked) operators.add(QuickMath.SUBTRACT)
        if (operator_multiply.isChecked) operators.add(QuickMath.MULTIPLY)
        if (operator_divide.isChecked) operators.add(QuickMath.DIVIDE)

        return operators
    }


}