package com.example.calculatorapp

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.widget.Button
import android.widget.TextView

class MainActivity : AppCompatActivity() {

    lateinit var resultText: TextView

    var currentNumber = ""
    var operator = ""
    var firstNumber = 0.0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        resultText = findViewById(R.id.resultText)

        val btn1 = findViewById<Button>(R.id.btn1)
        val btn2 = findViewById<Button>(R.id.btn2)
        val btn3 = findViewById<Button>(R.id.btn3)
        val btn4 = findViewById<Button>(R.id.btn4)
        val btn5 = findViewById<Button>(R.id.btn5)
        val btn6 = findViewById<Button>(R.id.btn6)
        val btn7 = findViewById<Button>(R.id.btn7)
        val btn8 = findViewById<Button>(R.id.btn8)
        val btn9 = findViewById<Button>(R.id.btn9)
        val btn0 = findViewById<Button>(R.id.btn0)

        btn1.setOnClickListener { numberClick("1") }
        btn2.setOnClickListener { numberClick("2") }
        btn3.setOnClickListener { numberClick("3") }
        btn4.setOnClickListener { numberClick("4") }
        btn5.setOnClickListener { numberClick("5") }
        btn6.setOnClickListener { numberClick("6") }
        btn7.setOnClickListener { numberClick("7") }
        btn8.setOnClickListener { numberClick("8") }
        btn9.setOnClickListener { numberClick("9") }
        btn0.setOnClickListener { numberClick("0") }

        findViewById<Button>(R.id.btnAdd).setOnClickListener { operatorClick("+") }
        findViewById<Button>(R.id.btnSub).setOnClickListener { operatorClick("-") }
        findViewById<Button>(R.id.btnMul).setOnClickListener { operatorClick("*") }
        findViewById<Button>(R.id.btnDiv).setOnClickListener { operatorClick("/") }

        findViewById<Button>(R.id.btnEquals).setOnClickListener { calculate() }

        findViewById<Button>(R.id.btnClear).setOnClickListener {

            currentNumber = ""
            operator = ""
            firstNumber = 0.0
            resultText.text = "0"
        }
    }

    fun numberClick(value: String) {

        currentNumber += value
        resultText.text = currentNumber
    }

    fun operatorClick(op: String) {

        if (currentNumber.isNotEmpty()) {
            firstNumber = currentNumber.toDouble()
            operator = op
            currentNumber = ""
        }
    }

    fun calculate() {

        if (currentNumber.isNotEmpty()) {

            val secondNumber = currentNumber.toDouble()

            val result = when (operator) {

                "+" -> firstNumber + secondNumber
                "-" -> firstNumber - secondNumber
                "*" -> firstNumber * secondNumber
                "/" -> firstNumber / secondNumber

                else -> 0.0
            }

            resultText.text = result.toString()
            currentNumber = result.toString()
        }
    }
}