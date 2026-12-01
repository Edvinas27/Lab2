package com.example.lab2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.activity.addCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.OnBackPressedCallback

class SecondActivity : AppCompatActivity() {

    private lateinit var inputText: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_second)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        inputText = findViewById(R.id.inputText)
        val btnSaveText: Button = findViewById(R.id.btnSaveText)

        val existingText = intent.getStringExtra("KEY_EXISTING_TEXT") ?: ""
        inputText.setText(existingText)
        inputText.setSelection(inputText.text.length)

        btnSaveText.setOnClickListener {
            returnTextAndFinish()
        }

        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                returnTextAndFinish()
            }
        })
    }

    private fun returnTextAndFinish() {
        val enteredText = inputText.text.toString()
        val resultIntent = Intent()
        resultIntent.putExtra("KEY_RAW_TEXT", enteredText)
        setResult(Activity.RESULT_OK, resultIntent)
        finish()
    }
}