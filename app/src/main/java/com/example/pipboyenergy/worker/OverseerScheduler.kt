package com.example.pipboyenergy.worker

import android.content.Context
import androidx.work.ExistingPeriodicWorkPolicy
import androidx.work.PeriodicWorkRequestBuilder
import androidx.work.WorkManager
import java.util.Calendar
import java.util.concurrent.TimeUnit

object OverseerScheduler {

    fun updateSchedules(
        context: Context,
        isMasterEnabled: Boolean,
        slot10: Boolean,
        slot15: Boolean,
        slot18: Boolean
    ) {
        val workManager = WorkManager.getInstance(context)

        scheduleOrCancel(workManager, targetHour = 10, enabled = isMasterEnabled && slot10)
        scheduleOrCancel(workManager, targetHour = 15, enabled = isMasterEnabled && slot15)
        scheduleOrCancel(workManager, targetHour = 18, enabled = isMasterEnabled && slot18)
    }

    private fun scheduleOrCancel(workManager: WorkManager, targetHour: Int, enabled: Boolean) {
        val workName = "overseer_work_$targetHour"

        if (!enabled) {
            workManager.cancelUniqueWork(workName)
            return
        }

        val now = Calendar.getInstance()
        val target = Calendar.getInstance().apply {
            set(Calendar.HOUR_OF_DAY, targetHour)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
            if (before(now)) {
                add(Calendar.DAY_OF_MONTH, 1)
            }
        }

        val initialDelay = target.timeInMillis - now.timeInMillis

        val workRequest = PeriodicWorkRequestBuilder<OverseerNotificationWorker>(24, TimeUnit.HOURS)
            .setInitialDelay(initialDelay, TimeUnit.MILLISECONDS)
            .addTag(workName)
            .build()

        workManager.enqueueUniquePeriodicWork(
            workName,
            ExistingPeriodicWorkPolicy.UPDATE,
            workRequest
        )
    }
}
