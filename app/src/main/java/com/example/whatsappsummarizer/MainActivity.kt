package com.example.whatsappsummarizer

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Spinner
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var summaryTextView: TextView
    private lateinit var inputEditText: EditText
    private lateinit var languageSpinner: Spinner

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create UI programmatically
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48)
        }

        val inputTextLabel = TextView(this).apply {
            text = "Paste text to summarize:"
            textSize = 16f
        }

        inputEditText = EditText(this).apply {
            hint = "Enter text here"
            textSize = 14f
        }

        val languageLabel = TextView(this).apply {
            text = "Select language:"
            textSize = 16f
            setPadding(0, 32, 0, 0)
        }

        languageSpinner = Spinner(this)
        val languages = arrayOf("English", "Urdu")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, languages)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        languageSpinner.adapter = adapter

        val summarizeButton = Button(this).apply {
            text = "Summarize"
            setOnClickListener {
                val textToSummarize = inputEditText.text.toString()
                val selectedLanguage = languageSpinner.selectedItem.toString()
                val summary = Summarizer.summarizeText(textToSummarize, selectedLanguage)
                summaryTextView.text = summary
            }
        }

        summaryTextView = TextView(this).apply {
            text = "Summary will appear here."
            textSize = 16f
            setPadding(0, 32, 0, 0)
        }

        layout.addView(inputTextLabel)
        layout.addView(inputEditText)
        layout.addView(languageLabel)
        layout.addView(languageSpinner)
        layout.addView(summarizeButton)
        layout.addView(summaryTextView)

        setContentView(layout)
    }
}
