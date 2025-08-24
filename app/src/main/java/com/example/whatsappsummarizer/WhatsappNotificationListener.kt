package com.example.whatsappsummarizer

import android.app.Notification
import android.service.notification.NotificationListenerService
import android.service.notification.StatusBarNotification
import android.util.Log

class WhatsappNotificationListener : NotificationListenerService() {

    private val WHATSAPP_PACKAGE_NAME = "com.whatsapp"

    override fun onNotificationPosted(sbn: StatusBarNotification) {
        if (sbn.packageName == WHATSAPP_PACKAGE_NAME) {
            val notification = sbn.notification
            val extras = notification.extras

            val title = extras.getString(Notification.EXTRA_TITLE)
            val text = extras.getCharSequence(Notification.EXTRA_TEXT)?.toString()

            // Basic check to ignore non-message notifications (e.g., call notifications or "Checking for new messages")
            if (title != null && text != null && !title.lowercase().contains("whatsapp") && !text.lowercase().contains("new messages")) {

                // In a real app, you would store this data in a database or LiveData.
                // For this example, we can just log it to demonstrate it works.
                val logMessage = "From: $title, Message: $text"
                Log.d("WhatsappListener", logMessage)

                // TODO: Add the message to a list for summarization.
            }
        }
    }

    override fun onNotificationRemoved(sbn: StatusBarNotification) {
        // Optional: Can be used to handle message deletion or other events.
    }
}
