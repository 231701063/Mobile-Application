package com.example.ex1_04

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val editText = findViewById<EditText>(R.id.editTextText3)
        val cel = findViewById<Button>(R.id.button2)
        val far = findViewById<Button>(R.id.button3)
        val clear = findViewById<Button>(R.id.button4)
        val result = findViewById<TextView>(R.id.textView)

        cel.setOnClickListener {
            val input = editText.text.toString()
            if (input.isNotEmpty()) {
                val celsius = input.toDouble()
                val fahrenheit = (celsius * 9 / 5) + 32
                result.text = String.format("Celsius: %.2f", fahrenheit)
            }
            else{
                result.text = "Please Enter Temperature"
            }
        }

        far.setOnClickListener {
            val input = editText.text.toString()
            if (input.isNotEmpty()) {
                val fahrenheit = input.toDouble()
                val celsius = (fahrenheit - 32) * 5 / 9
                result.text = String.format("Fahrenheit : %.2f",celsius)
            }
            else{
                result.text = "Please Enter Temperature"
            }
        }

        clear.setOnClickListener {
            editText.text.clear()
            result.text = ""
        }
    }
}
