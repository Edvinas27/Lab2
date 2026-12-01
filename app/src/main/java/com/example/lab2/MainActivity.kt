package com.example.lab2

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContract
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    private lateinit var topText: TextView

    private var originalText: String = ""
    private var currentText: String = ""

    companion object {
        var globalIntent: Intent = Intent()
    }

    private val activityResultLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            val data: Intent? = result.data

            val returnedRawText = data?.getStringExtra("KEY_RAW_TEXT")
            if (returnedRawText != null) {
                originalText = returnedRawText
                currentText = originalText
                topText.text = currentText
            }

            val returnedFormattedText = data?.getStringExtra("KEY_FORMATTED_TEXT")
            if (returnedFormattedText != null) {
                currentText = returnedFormattedText
                topText.text = currentText
            }
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        topText = findViewById(R.id.topText)
        val btnInsertText: Button = findViewById(R.id.btnInsertText)
        val btnMoveCountWords: Button = findViewById(R.id.btnMoveCountWords)
        val btnSendText: Button = findViewById(R.id.btnSendText)

        val incomingIntent = intent

        // Check if app opened from share menu
        if (incomingIntent?.action == Intent.ACTION_SEND && incomingIntent.type == "text/plain") {
            val sharedText = incomingIntent.getStringExtra(Intent.EXTRA_TEXT)
            if (!sharedText.isNullOrEmpty()) {
                originalText = sharedText
                currentText = sharedText
                topText.text = currentText
            }
        }

        btnInsertText.setOnClickListener {
            openSecondActivity()
        }

        btnMoveCountWords.setOnClickListener {
            openThirdActivity()
        }

        btnSendText.setOnClickListener {
            openShareMenu()
        }
    }

        private fun openSecondActivity() {
            val intent = Intent(this, SecondActivity::class.java)
            intent.putExtra("KEY_EXISTING_TEXT", originalText)
            activityResultLauncher.launch(intent)
        }

        private fun openThirdActivity() {
            globalIntent = Intent(this, ThirdActivity::class.java)
            globalIntent.putExtra("KEY_TEXT_TO_COUNT", originalText)
            activityResultLauncher.launch(globalIntent)
        }

        private fun openShareMenu() {
            val sendIntent = Intent().apply {
                action = Intent.ACTION_SEND
                putExtra(Intent.EXTRA_TEXT, currentText)
                type = "text/plain"
            }
            val shareIntent = Intent.createChooser(sendIntent, "Pasirinkite programą siuntimui:")
            startActivity(shareIntent)
        }
}