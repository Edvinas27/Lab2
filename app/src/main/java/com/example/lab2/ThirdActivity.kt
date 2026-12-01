package com.example.lab2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.activity.OnBackPressedCallback

class ThirdActivity : AppCompatActivity() {

    private lateinit var tvThirdResult: TextView
    private var receivedText: String = ""
    private var finalResultText: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_third)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        tvThirdResult = findViewById(R.id.tvThirdResult)
        val btnCountWords: Button = findViewById(R.id.btnCountWords)

        readMainActivityIntent()

        btnCountWords.setOnClickListener {
            displayCountedWords()
        }

        // 3. Return the result to MainActivity when pressing Android's Back button (Requirement iv)
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                val resultIntent = Intent()
                resultIntent.putExtra("KEY_FORMATTED_TEXT", finalResultText)
                setResult(Activity.RESULT_OK, resultIntent)
                finish()
            }
        })
    }

    private fun readMainActivityIntent() {
        receivedText = MainActivity.globalIntent.getStringExtra("KEY_TEXT_TO_COUNT") ?: ""
        finalResultText = receivedText
        tvThirdResult.text = receivedText
    }

    private fun displayCountedWords() {
        val wordCount = countWords(receivedText)
        finalResultText = "Sakinyje „$receivedText“ esti $wordCount žodžiai"
        tvThirdResult.text = finalResultText
    }

    private fun countWords(text: String): Int {
        val trimmed = text.trim()
        if (trimmed.isEmpty()) return 0
        return trimmed.split("\\s+".toRegex()).size
    }
}