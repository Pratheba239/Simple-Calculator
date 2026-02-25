package com.example.simplecalculator

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val num1 = findViewById<EditText>(R.id.etNumber1)
        val num2 = findViewById<EditText>(R.id.etNumber2)
        val result = findViewById<TextView>(R.id.tvResult)

        val add = findViewById<Button>(R.id.btnAdd)
        val sub = findViewById<Button>(R.id.btnSub)
        val mul = findViewById<Button>(R.id.btnMul)
        val div = findViewById<Button>(R.id.btnDiv)

        add.setOnClickListener {
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()
            result.text = "Result: ${n1 + n2}"
        }

        sub.setOnClickListener {
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()
            result.text = "Result: ${n1 - n2}"
        }

        mul.setOnClickListener {
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()
            result.text = "Result: ${n1 * n2}"
        }

        div.setOnClickListener {
            val n1 = num1.text.toString().toDouble()
            val n2 = num2.text.toString().toDouble()

            if (n2 != 0.0)
                result.text = "Result: ${n1 / n2}"
            else
                result.text = "Cannot divide by zero"
        }
    }
}