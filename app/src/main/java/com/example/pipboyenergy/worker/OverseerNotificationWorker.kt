package com.example.pipboyenergy.worker

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.work.CoroutineWorker
import androidx.work.ListenableWorker
import androidx.work.WorkerParameters
import com.example.pipboyenergy.R
import com.example.pipboyenergy.data.model.PipboyStrings
import com.example.pipboyenergy.data.model.VaultQuotes
import com.example.pipboyenergy.data.repository.PipboyRepository

class OverseerNotificationWorker(
    private val appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): ListenableWorker.Result {
        val repository = PipboyRepository(appContext)
        val strings = PipboyStrings(repository.isEnglish, repository.selectedCountry)

        createNotificationChannel(appContext)

        val randomQuote = VaultQuotes.random(repository.isEnglish)

        val notificationManager = appContext.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager

        val notification = NotificationCompat.Builder(appContext, CHANNEL_ID)
            .setSmallIcon(R.drawable.startbild)
            .setContentTitle(strings.arschtrittTitle)
            .setContentText(randomQuote)
            .setStyle(NotificationCompat.BigTextStyle().bigText(randomQuote))
            .setPriority(NotificationCompat.PRIORITY_HIGH)
            .setAutoCancel(true)
            .build()

        notificationManager.notify(NOTIFICATION_ID, notification)

        return ListenableWorker.Result.success()
    }

    companion object {
        const val CHANNEL_ID = "overseer_protocol"
        const val NOTIFICATION_ID = 3001

        fun createNotificationChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val name = "Vault-Tec Overseer Protocol"
                val descriptionText = "Daily Overseer Protocol reminders for Vault Dwellers"
                val importance = NotificationManager.IMPORTANCE_HIGH
                val channel = NotificationChannel(CHANNEL_ID, name, importance).apply {
                    description = descriptionText
                }
                val notificationManager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                notificationManager.createNotificationChannel(channel)
            }
        }
    }
}
