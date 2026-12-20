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
import com.example.pipboyenergy.data.repository.PipboyRepository

class OverseerNotificationWorker(
    private val appContext: Context,
    workerParams: WorkerParameters
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): ListenableWorker.Result {
        val repository = PipboyRepository(appContext)
        val strings = PipboyStrings(repository.isEnglish, repository.selectedCountry)

        createNotificationChannel(appContext)

        val quotesEn = listOf(
            "War. War never changes. And neither does your to-do list.",
            "Vault-Tec reminder: Ignoring quests does not make them disappear.",
            "Rise and shine, Vault Dweller. The wasteland won’t clean itself.",
            "Mandatory productivity check! Have you completed at least one objective today?",
            "Another settlement needs your help… starting with your own room.",
            "Status update required. Grab a Stimpak and get moving!",
            "The Overseer is watching. Just kidding. Or am I?",
            "You're S.P.E.C.I.A.L. – act like it for the next 5 minutes.",
            "One small step out of the Vault, one giant leap for your sanity.",
            "You don’t need a Fat Man for this task. Just start.",
            "Courage isn't the absence of low LP – it's doing the quest anyway.",
            "Even a Level 1 Dweller can clear a room one item at a time.",
            "Low HP detected. Switch to survival basics and conserve your energy.",
            "Rad levels rising? Pause, hydrate, and come back tomorrow.",
            "Rest well, Dweller. Tomorrow is another day in the wasteland.",
            "Taking a break is not failing a quest. It’s smart pacing.",
            "Quest completed! Here are your bottle caps – spend them wisely.",
            "Critical hit! That task didn't stand a chance.",
            "Loot secured. You earned yourself a guilt-free reward.",
            "Democracy is non-negotiable… and so is taking care of yourself."
        )

        val quotesDe = listOf(
            "Krieg. Krieg bleibt immer gleich. Und deine To-do-Liste auch.",
            "Vault-Tec-Erinnerung: Quests zu ignorieren lässt sie nicht verschwinden.",
            "Aufstehen, Vault-Bewohner. Das Ödland räumt sich nicht von selbst auf.",
            "Pflicht-Produktivitätsprüfung! Hast du heute schon mindestens ein Ziel erfüllt?",
            "Eine weitere Siedlung braucht deine Hilfe… angefangen bei deinem eigenen Zimmer.",
            "Status-Update erforderlich. Schnapp dir ein Stimpak und leg los!",
            "Der Aufseher schaut zu. Nur Spaß. Oder etwa nicht?",
            "Du bist S.P.E.C.I.A.L. – benimm dich für die nächsten 5 Minuten auch so.",
            "Ein kleiner Schritt aus der Vault, ein großer Sprung für deinen Kopf.",
            "Du brauchst keinen Fat Man für diese Aufgabe. Fang einfach an.",
            "Mut bedeutet nicht volle LP – sondern die Quest trotzdem zu starten.",
            "Selbst ein Level-1-Bewohner schafft einen Raum Stück für Stück.",
            "Niedrige LP erkannt. Wechsel auf Überlebens-Basics und spar deine Energie.",
            "Strahlung steigt? Kurz pausieren, Wasser trinken und morgen weitermachen.",
            "Ruh dich aus, Bewohner. Morgen ist ein neuer Tag im Ödland.",
            "Eine Pause ist keine gescheiterte Quest, sondern kluges Ressourcen-Management.",
            "Quest abgeschlossen! Hier sind deine Kronkorken – gib sie weise aus.",
            "Kritischer Treffer! Diese Aufgabe hatte keine Chance.",
            "Beute gesichert. Du hast dir eine Belohnung ohne schlechtes Gewissen verdient.",
            "Demokratie ist nicht verhandelbar… und auf dich selbst zu achten auch nicht."
        )

        val quotes = if (repository.isEnglish) quotesEn else quotesDe
        val randomQuote = quotes.random()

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
