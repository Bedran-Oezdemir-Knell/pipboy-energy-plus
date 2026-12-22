package com.example.pipboyenergy.worker

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import com.example.pipboyenergy.R
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.repository.PipboyRepository
import java.util.Calendar

class QuestReminderWorker(
    appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        return try {
            val hour = Calendar.getInstance().get(Calendar.HOUR_OF_DAY)
            if (hour < 8 || hour >= 18) return Result.success()

            val notificationManagerCompat = NotificationManagerCompat.from(applicationContext)
            if (!notificationManagerCompat.areNotificationsEnabled()) return Result.success()

            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                if (ContextCompat.checkSelfPermission(applicationContext, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
                    return Result.success()
                }
            }

            val repository = PipboyRepository(applicationContext)
            val openQuestCount = repository.loadQuests().count { !it.isCompleted && !it.isPausedToday }
            if (openQuestCount <= 0) return Result.success()

            val isEnglish = repository.isEnglish
            val strings = PipboyStrings(isEnglish)
            createNotificationChannel(applicationContext, isEnglish)

            val title = strings.notificationTitle
            val text = strings.notificationText(openQuestCount)

            val notificationManager =
                applicationContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val notification = NotificationCompat.Builder(applicationContext, CHANNEL_ID)
                .setSmallIcon(R.drawable.startbild)
                .setContentTitle(title)
                .setContentText(text)
                .setStyle(NotificationCompat.BigTextStyle().bigText(text))
                .setPriority(NotificationCompat.PRIORITY_DEFAULT)
                .setAutoCancel(true)
                .build()

            notificationManager.notify(NOTIFICATION_ID, notification)
            Result.success()
        } catch (e: Exception) {
            Result.success()
        }
    }

    companion object {
        const val CHANNEL_ID = "quest_reminders"
        const val NOTIFICATION_ID = 4001

        fun createNotificationChannel(context: Context, isEnglish: Boolean = false) {
            try {
                if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                    val name = PipboyStrings(isEnglish).notificationChannelName
                    val channel = NotificationChannel(
                        CHANNEL_ID,
                        name,
                        NotificationManager.IMPORTANCE_DEFAULT
                    )
                    val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                    manager.createNotificationChannel(channel)
                }
            } catch (e: Exception) {
                // Ignore channel creation exceptions
            }
        }
    }
}
