package com.example.quickmath

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.CheckBox
import android.widget.CompoundButton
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

    private var list_of_operators : ArrayList<String> = ArrayList()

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

        list_of_operators.add(QuickMath.ADD)
        list_of_operators.add(QuickMath.SUBTRACT)
        list_of_operators.add(QuickMath.MULTIPLY)
        list_of_operators.add(QuickMath.DIVIDE)

        start_b.setOnClickListener{ startButtonClicked() }

        var check_box_handler : CheckBoxHandler = CheckBoxHandler()
        operator_add.setOnCheckedChangeListener(check_box_handler)
        operator_subtract.setOnCheckedChangeListener(check_box_handler)
        operator_multiply.setOnCheckedChangeListener(check_box_handler)
        operator_divide.setOnCheckedChangeListener(check_box_handler)
    }

    fun startButtonClicked() {
        var username : String = username_et.text.toString()
        var custom_num_questions_string : String = num_questions_custom_et.text.toString()
        if (username.isEmpty()
            || (num_questions_custom_rb.isChecked && custom_num_questions_string.isEmpty())
            || list_of_operators.isEmpty())
            return

        var num_questions : Int = getNumQuestions()

        Log.w("MainActivity", "Final Operators: " + list_of_operators.toString())
        QuickMath.instance.initialize(num_questions, list_of_operators)
        var index : Int = 0

        var intent : Intent = Intent(this, QuestionActivity::class.java)
        intent.putExtra("Question Index", index)
        intent.putExtra("Username", username)
        intent.putExtra("Time", 0)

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

    inner class CheckBoxHandler : CompoundButton.OnCheckedChangeListener {
        override fun onCheckedChanged(button: CompoundButton, isChecked: Boolean) {
            if (isChecked) {
                if (button.id == R.id.operator_add) {
                    if (!list_of_operators.contains(QuickMath.ADD)) {
                        list_of_operators.add(QuickMath.ADD)
                    }
                } else if (button.id == R.id.operator_subtract) {
                    if (!list_of_operators.contains(QuickMath.SUBTRACT)) {
                        list_of_operators.add(QuickMath.SUBTRACT)
                    }
                } else if (button.id == R.id.operator_multiply) {
                    if (!list_of_operators.contains(QuickMath.MULTIPLY)) {
                        list_of_operators.add(QuickMath.MULTIPLY)
                    }
                } else if (button.id == R.id.operator_divide) {
                    if (!list_of_operators.contains(QuickMath.DIVIDE)) {
                        list_of_operators.add(QuickMath.DIVIDE)
                    }
                }
            } else {
                if (button.id == R.id.operator_add) {
                    if (list_of_operators.contains(QuickMath.ADD)) {
                        list_of_operators.remove(QuickMath.ADD)
                    }
                } else if (button.id == R.id.operator_subtract) {
                    if (list_of_operators.contains(QuickMath.SUBTRACT)) {
                        list_of_operators.remove(QuickMath.SUBTRACT)
                    }
                } else if (button.id == R.id.operator_multiply) {
                    if (list_of_operators.contains(QuickMath.MULTIPLY)) {
                        list_of_operators.remove(QuickMath.MULTIPLY)
                    }
                } else if (button.id == R.id.operator_divide) {
                    if (list_of_operators.contains(QuickMath.DIVIDE)) {
                        list_of_operators.remove(QuickMath.DIVIDE)
                    }
                }
            }
        }

    }


}