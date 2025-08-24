package com.example.whatsappsummarizer

import android.content.Intent
import android.os.Bundle
import android.provider.Settings
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.NotificationManagerCompat

class MainActivity : AppCompatActivity() {

    private lateinit var summaryTextView: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Create UI programmatically since we can't use XML layouts here
        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(48, 48, 48, 48) // A bit of padding
        }

        val permissionButton = Button(this).apply {
            text = "Grant Notification Access"
            setOnClickListener {
                startActivity(Intent(Settings.ACTION_NOTIFICATION_LISTENER_SETTINGS))
            }
        }

        val checkPermissionButton = Button(this).apply {
            text = "Check Permission Status"
            setOnClickListener {
                val status = if (isNotificationServiceEnabled()) {
                    "Notification Listener Permission: ENABLED"
                } else {
                    "Notification Listener Permission: DISABLED"
                }
                summaryTextView.text = status
            }
        }

        val summarizeButton = Button(this).apply {
            text = "Generate Dummy Summary"
            setOnClickListener {
                // In a real app, you would get these messages from your listener/database.
                // This is just a sample to show the summarizer in action.
                val dummyMessages = listOf(
                    Message("Alice", "Hey, how's it going?", System.currentTimeMillis(), "Project Group"),
                    Message("Bob", "Meeting at 5.", System.currentTimeMillis(), "Project Group"),
                    Message("Alice", "Don't forget the documents!", System.currentTimeMillis(), "Project Group"),
                    Message("Charlie", "I'll be a bit late.", System.currentTimeMillis(), "Project Group")
                )
                val summary = Summarizer.summarizeMessages(dummyMessages)
                summaryTextView.text = summary
            }
        }

        summaryTextView = TextView(this).apply {
            text = "Press a button to start."
            textSize = 16f
            setPadding(0, 32, 0, 0) // Padding on top
        }

        layout.addView(permissionButton)
        layout.addView(checkPermissionButton)
        layout.addView(summarizeButton)
        layout.addView(summaryTextView)

        setContentView(layout)
    }

    private fun isNotificationServiceEnabled(): Boolean {
        // Check if the notification listener service is enabled for this app
        return NotificationManagerCompat.getEnabledListenerPackages(this).contains(packageName)
    }
}
