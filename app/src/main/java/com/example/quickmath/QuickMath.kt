package com.example.quickmath

import java.io.Serializable
import kotlin.random.Random

class QuickMath() {

    private var score : Int = 1000
    private var pointLossScaleTime : Int = 5
    private var pointLossScaleIncorrect : Int = 100
    private var lives : Int = MAX_LIVES

    private var amountOfQuestions : Int = 10
    private lateinit var operators : ArrayList<String>

    private var questions : ArrayList<String> = ArrayList()
    private var answers : ArrayList<Int> = ArrayList()

    // assumes operators is valid
    fun initialize(questions : Int, operators : ArrayList<String>) {
        amountOfQuestions = questions
        this.operators = operators
        reset()
    }

    fun reset() {
        questions = ArrayList()
        answers = ArrayList()
        score = 1000
        lives = MAX_LIVES
        generateQuestions()
    }

    fun getScore() : Int {
        return score
    }

    fun getNumQuestions() : Int {
        return amountOfQuestions
    }

    fun getQuestion(i : Int) : String {
        return questions[i]
    }

    fun isLost() : Boolean {
        return score == 0
    }

    fun getNumLives() : Int {
        return lives
    }

    fun getAvgTimePerQuestion(time : Long) : Long {
        return time / amountOfQuestions
    }

    fun deductTimeFromScore(time : Long) {
        var avgTime : Long = (time / amountOfQuestions) / 1000
        score -= ((avgTime - 5) * pointLossScaleTime).toInt()
    }

    fun checkCorrect(i : Int, answer : Int) : Boolean {
        if (answer == answers[i]) {
            return true
        } else {
            lives -= 1
            deductIncorrectFromScore()
            return false
        }
    }

    private fun deductIncorrectFromScore() {
        if (lives == 0) {
            score = 0
        } else {
            score -= (MAX_LIVES - lives) * pointLossScaleIncorrect
        }
    }

    private fun generateQuestions() {
        for (i in 1..amountOfQuestions) {
            var a: Int = generateNumber()
            var b: Int = generateNumber()
            var o: String = operators.random()

            questions.add("" + a + " " + o + " " + b)
            answers.add(solveQuestion(a, b, o))
        }
    }

    private fun generateNumber() : Int {
        return Random.nextInt(0, 100)
    }

    private fun solveQuestion(a : Int, b : Int, o : String) : Int {
        if (o == ADD) {
            return a + b
        } else if (o == SUBTRACT) {
            return a - b
        } else if (o == MULTIPLY) {
            return a * b
        } else {
            return a / b
        }
    }

    companion object {
        const val ADD : String = "+"
        const val SUBTRACT : String = "-"
        const val MULTIPLY : String = "*"
        const val DIVIDE : String = "/"
        const val MAX_LIVES : Int = 3
        val instance = QuickMath()
    }
}