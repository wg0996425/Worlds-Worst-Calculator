package com.example.worldswostcalculator

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class ResultsScreen : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_results_screen)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val resultsText = findViewById<TextView>(R.id.resultsText)
        val results = intent.getIntExtra("results", 0)

        resultsText.text = results.toString()

        val navListener = object : View.OnClickListener {
            override fun onClick(view: View?) {
                when (view?.id) {
                    R.id.backToCalculatorButton -> {
                        val intent = Intent(this@ResultsScreen, MainActivity::class.java)
                        startActivity(intent)
                    }
                }
            }
        }

        val openMain = findViewById<Button>(R.id.backToCalculatorButton)
        openMain.setOnClickListener(navListener)
    }
}