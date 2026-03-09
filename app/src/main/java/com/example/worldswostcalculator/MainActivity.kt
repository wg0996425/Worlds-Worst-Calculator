package com.example.worldswostcalculator

import android.content.ContentValues.TAG
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast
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

        validateInput()
    }

    private fun validateInput() {
        val computeButton = findViewById<Button>(R.id.computeButton)
        val numberOneEditText = findViewById<EditText>(R.id.numberOneEditText)
        val radioButtonGroup = findViewById<RadioGroup>(R.id.radioButtonGroup)
        val numberTwoEditText = findViewById<EditText>(R.id.numberTwoEditText)

        val computeButtonListener = object : View.OnClickListener {
            override fun onClick(view: View?) {

                val selectedID = radioButtonGroup.checkedRadioButtonId
                if (selectedID != -1) {
                    computeButton.setOnClickListener {
                        val intent = Intent(this@MainActivity, ResultsScreen::class.java)

                        val numberOne = numberOneEditText.text.toString().toInt()
                        val numberTwo = numberTwoEditText.text.toString().toInt()

                        val calculation = when (selectedID) {
                            R.id.operatorAddition -> (numberOne + numberTwo)
                            R.id.operatorSubtraction -> (numberOne - numberTwo)
                            R.id.operatorMultiplication -> (numberOne * numberTwo)
                            R.id.operatorDivision -> if (numberTwo != 0) (numberOne / numberTwo) else {
                                9090909
                            }
                            else -> 9999999
                        }

                        intent.putExtra("results", calculation)
                        startActivity(intent)
                    }
                }
                else {
                    when (view?.id) {
                        R.id.computeButton -> Toast.makeText(
                            this@MainActivity,
                            "Missing operator!",
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
            }
        }
        computeButton.setOnClickListener(computeButtonListener)
    }

    override fun onStart() {
        super.onStart()
        Log.d(TAG, "onStart")
    }
    override fun onResume() {
        super.onResume()
        Log.d(TAG, "onResume")
    }
    override fun onPause() {
        super.onPause()
        Log.d(TAG, "onPause")
    }
    override fun onStop() {
        super.onStop()
        Log.d(TAG, "onStop")
    }
    override fun onDestroy() {
        super.onDestroy()
        Log.d(TAG, "onDestroy")
    }
}