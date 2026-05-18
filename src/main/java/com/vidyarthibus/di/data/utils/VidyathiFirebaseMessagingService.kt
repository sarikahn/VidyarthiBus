package com.vidyarthibus.utils
import android.app.*
import android.content.Context
import android.content.Intent
import android.os.Build
import androidx.core.app.NotificationCompat
import com.google.firebase.messaging.*
import com.vidyarthibus.MainActivity

class VidyarthiFirebaseMessagingService : FirebaseMessagingService() {
    override fun onMessageReceived(msg: RemoteMessage) {
        val title = msg.notification?.title ?: "ಬಸ್ ಎಚ್ಚರಿಕೆ"
        val body  = msg.notification?.body  ?: "Alert"
        val intent = PendingIntent.getActivity(this, 0,
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            }, PendingIntent.FLAG_IMMUTABLE)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O)
            (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager)
                .createNotificationChannel(NotificationChannel("vidyarthi_alerts",
                    "Bus Alerts", NotificationManager.IMPORTANCE_HIGH))
        (getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager)
            .notify(System.currentTimeMillis().toInt(),
                NotificationCompat.Builder(this, "vidyarthi_alerts")
                    .setSmallIcon(android.R.drawable.ic_dialog_alert)
                    .setContentTitle(title).setContentText(body)
                    .setPriority(NotificationCompat.PRIORITY_HIGH)
                    .setContentIntent(intent).setAutoCancel(true).build())
    }
    override fun onNewToken(token: String) { /* save token to Firestore if needed */ }
}