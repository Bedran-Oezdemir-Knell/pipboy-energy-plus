package com.example.pipboyenergy.data.model

import java.util.UUID

enum class PipboyTab(val label: String, val code: String) {
    STAT("STAT", "STATUS & HP"),
    QUESTS("QUESTS", "TAGESPLANER"),
    DATA("DATA", "LOGBUCH"),
    ITEMS("ITEMS", "SELF-CARE"),
    SETTINGS("SETT", "EINSTELLUNGEN")
}

enum class QuestCategory(val displayNameDe: String, val displayNameEn: String, val baseMultiplier: Float) {
    HOUSEHOLD("HAUSHALT (x0.4)", "HOUSEHOLD (x0.4)", 0.4f),
    WORK("ARBEIT (x0.5)", "WORK (x0.5)", 0.5f),
    SOCIAL("SOZIALES LEBEN", "SOCIAL LIFE", 0.4f);

    fun getDisplayName(isEnglish: Boolean): String = if (isEnglish) displayNameEn else displayNameDe
}

enum class PlannerDay(
    val shortName: String,
    val fullName: String,
    val shortNameEn: String,
    val fullNameEn: String
) {
    MONTAG("MON", "Montag", "MON", "Monday"),
    DIENSTAG("DIE", "Dienstag", "TUE", "Tuesday"),
    MITTWOCH("MIT", "Mittwoch", "WED", "Wednesday"),
    DONNERSTAG("DON", "Donnerstag", "THU", "Thursday"),
    FREITAG("FRE", "Freitag", "FRI", "Friday"),
    SAMSTAG("SAM", "Samstag", "SAT", "Saturday"),
    SONNTAG("SON", "Sonntag", "SUN", "Sunday");

    companion object {
        fun fromDayOfWeek(dayOfWeekInt: Int): PlannerDay {
            return when (dayOfWeekInt) {
                2 -> MONTAG
                3 -> DIENSTAG
                4 -> MITTWOCH
                5 -> DONNERSTAG
                6 -> FREITAG
                7 -> SAMSTAG
                else -> SONNTAG
            }
        }
    }
}

enum class TimeOfDay(val displayNameDe: String, val displayNameEn: String) {
    MORGEN("MORGENS", "MORNING"),
    MITTAG("MITTAGS", "NOON"),
    ABEND("ABENDS", "EVENING"),
    JEDERZEIT("JEDERZEIT", "ANYTIME");

    fun getDisplayName(isEnglish: Boolean): String = if (isEnglish) displayNameEn else displayNameDe
}

data class MicroStep(
    val id: String = UUID.randomUUID().toString(),
    val text: String,
    val isCompleted: Boolean = false
)

data class Quest(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String = "",
    val category: QuestCategory = QuestCategory.HOUSEHOLD,
    val targetDays: Set<PlannerDay> = setOf(PlannerDay.MONTAG),
    val weekInterval: Int = 1,
    val timeOfDay: TimeOfDay = TimeOfDay.JEDERZEIT,
    val durationMinutes: Int = 15,
    val socialMultiplier: Float = 0.4f,
    val isRunning: Boolean = false,
    val startTimeMillis: Long = 0L,
    val baseElapsedSeconds: Long = 0L,
    val lastEffortRating: Int = 0,
    val lastLpDamage: Int = 0,
    val xpReward: Int = 20,
    val capsReward: Int = 15,
    val isCompleted: Boolean = false,
    val lastCompletedDate: String = "",
    val microSteps: List<MicroStep> = emptyList(),
    val isEssentialForLowEnergy: Boolean = true
) {
    // Wall-clock time aware elapsed seconds (survives app backgrounding & phone locking!)
    val elapsedSeconds: Long
        get() = if (isRunning && startTimeMillis > 0L) {
            baseElapsedSeconds + ((System.currentTimeMillis() - startTimeMillis) / 1000L)
        } else {
            baseElapsedSeconds
        }

    val targetDaysText: String
        get() = getTargetDaysText(false)

    fun getTargetDaysText(isEnglish: Boolean): String =
        if (targetDays.size == 7) {
            if (isEnglish) "Daily" else "Täglich"
        } else {
            targetDays.joinToString(", ") { if (isEnglish) it.shortNameEn else it.shortName }
        }

    val intervalText: String
        get() = getIntervalText(false)

    fun getIntervalText(isEnglish: Boolean): String =
        when (weekInterval) {
            1 -> if (isEnglish) "Every Week" else "Jede Woche"
            2 -> if (isEnglish) "Every 2 Weeks" else "Alle 2 Wochen"
            3 -> if (isEnglish) "Every 3 Weeks" else "Alle 3 Wochen"
            else -> if (isEnglish) "Every $weekInterval Weeks" else "Alle $weekInterval Wochen"
        }
}

data class SurvivalHabit(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val lpRestoration: Int = 10,
    val isCompleted: Boolean = false
)

data class MoodLog(
    val id: String = UUID.randomUUID().toString(),
    val timestamp: Long = System.currentTimeMillis(),
    val dateString: String,
    val moodLevel: Int,
    val energyAP: Int,
    val note: String = ""
)

data class JournalEntry(
    val id: String = UUID.randomUUID().toString(),
    val timestamp: Long = System.currentTimeMillis(),
    val title: String = "TERMINAL LOG",
    val text: String
)

data class SelfCareReward(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String = "",
    val durationMinutes: Int = 15,
    val costCaps: Int = 20,
    val isClaimed: Boolean = false,
    val isTimerRunning: Boolean = false,
    val remainingSeconds: Long = 0L
)

enum class VaultBoyStatus(
    val titleDe: String,
    val adviceDe: String,
    val titleEn: String,
    val adviceEn: String,
    val minAp: Int
) {
    CRITICAL(
        "KRITISCHER ZUSTAND",
        "Kritische Belastung! Nur absolute Notfall-Schritte zählen. Du musst heute nichts beweisen.",
        "CRITICAL CONDITION",
        "Critical load! Only essential emergency steps count. You have nothing to prove today.",
        1
    ),
    LOW(
        "STARK ERMÜDET",
        "Hohe Belastung. Mache Sanfte Micro-Steps und regeneriere deine Lebenspunkte.",
        "SEVERELY FATIGUED",
        "High load. Take gentle micro-steps and regenerate your life points.",
        3
    ),
    STABLE(
        "STABIL & FÄHIG",
        "Solides Befinden. Erledige Haushalts- & Tagesaufgaben in deinem Tempo.",
        "STABLE & CAPABLE",
        "Solid wellbeing. Complete daily quests at your own comfortable pace.",
        5
    ),
    GREAT(
        "VOLL REGENERIERTE ENERGIE",
        "Hervorragende Frische! Perfekt für Haushalts-Projekte und Wohlbefinden.",
        "FULLY REGENERATED ENERGY",
        "Outstanding energy! Perfect for household projects and wellbeing.",
        8
    );

    val title: String get() = titleDe
    val advice: String get() = adviceDe

    fun getTitle(isEnglish: Boolean): String = if (isEnglish) titleEn else titleDe
    fun getAdvice(isEnglish: Boolean): String = if (isEnglish) adviceEn else adviceDe

    companion object {
        fun fromAp(ap: Int): VaultBoyStatus = when {
            ap <= 2 -> CRITICAL
            ap <= 4 -> LOW
            ap <= 7 -> STABLE
            else -> GREAT
        }

        fun fromHp(hp: Int): VaultBoyStatus = when {
            hp <= 20 -> CRITICAL
            hp <= 40 -> LOW
            hp <= 70 -> STABLE
            else -> GREAT
        }
    }
}
