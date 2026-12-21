package com.example.pipboyenergy.data.model

import java.util.UUID

enum class PipboyTab(val label: String, val code: String) {
    STAT("STAT", "STATUS & HP"),
    FOCUS("FOKUS", "FOKUS & SKILLS"),
    QUESTS("QUESTS", "TAGESPLANER"),
    DATA("DATA", "LOGBUCH"),
    ITEMS("ITEMS", "SELF-CARE")
}

const val TUTORIAL_STEP_COUNT = 11

fun tutorialTabForStep(step: Int): PipboyTab = when (step.coerceIn(0, TUTORIAL_STEP_COUNT - 1)) {
    0, 1, 2, 9, 10 -> PipboyTab.STAT
    3, 4 -> PipboyTab.FOCUS
    5, 6 -> PipboyTab.QUESTS
    7 -> PipboyTab.DATA
    8 -> PipboyTab.ITEMS
    else -> PipboyTab.STAT
}

enum class QuestCategory(val displayNameDe: String, val displayNameEn: String, val baseMultiplier: Float) {
    HOUSEHOLD("HAUSHALT (x0.4)", "HOUSEHOLD (x0.4)", 0.4f),
    WORK("ARBEIT (x0.5)", "WORK (x0.5)", 0.5f),
    SOCIAL("SOZIALES LEBEN", "SOCIAL LIFE", 0.4f);

    fun getDisplayName(isEnglish: Boolean): String = if (isEnglish) displayNameEn else displayNameDe
}

enum class SpecialAttribute(val code: String, val nameDe: String, val nameEn: String) {
    STR("STR", "STÄRKE", "STRENGTH"),
    INT("INT", "INTELLIGENZ", "INTELLIGENCE"),
    CHA("CHA", "CHARISMA", "CHARISMA"),
    END("END", "AUSDAUER", "ENDURANCE")
}

data class AttributeXp(
    val str: Int = 0,
    val int: Int = 0,
    val cha: Int = 0,
    val end: Int = 0
) {
    fun xpFor(attribute: SpecialAttribute): Int = when (attribute) {
        SpecialAttribute.STR -> str
        SpecialAttribute.INT -> int
        SpecialAttribute.CHA -> cha
        SpecialAttribute.END -> end
    }

    fun levelFor(attribute: SpecialAttribute): Int =
        ((xpFor(attribute) / XP_PER_ATTRIBUTE_LEVEL) + 1).coerceAtMost(MAX_ATTRIBUTE_LEVEL)

    fun progressFor(attribute: SpecialAttribute): Float =
        (xpFor(attribute) % XP_PER_ATTRIBUTE_LEVEL).toFloat() / XP_PER_ATTRIBUTE_LEVEL

    fun add(attribute: SpecialAttribute, amount: Int): AttributeXp {
        val earned = amount.coerceAtLeast(0)
        return when (attribute) {
            SpecialAttribute.STR -> copy(str = str + earned)
            SpecialAttribute.INT -> copy(int = int + earned)
            SpecialAttribute.CHA -> copy(cha = cha + earned)
            SpecialAttribute.END -> copy(end = end + earned)
        }
    }

    fun subtract(attribute: SpecialAttribute, amount: Int): AttributeXp {
        val remaining = (xpFor(attribute) - amount.coerceAtLeast(0)).coerceAtLeast(0)
        return when (attribute) {
            SpecialAttribute.STR -> copy(str = remaining)
            SpecialAttribute.INT -> copy(int = remaining)
            SpecialAttribute.CHA -> copy(cha = remaining)
            SpecialAttribute.END -> copy(end = remaining)
        }
    }

    companion object {
        const val XP_PER_ATTRIBUTE_LEVEL = 100
        const val MAX_ATTRIBUTE_LEVEL = 10
    }
}

fun AttributeXp.endRegenerationBonus(): Int =
    (levelFor(SpecialAttribute.END) - 1).coerceAtLeast(0)

fun AttributeXp.reactorXpBonus(): Int =
    (levelFor(SpecialAttribute.INT) - 1).coerceAtLeast(0) * 2

fun QuestCategory.specialAttribute(): SpecialAttribute = when (this) {
    QuestCategory.HOUSEHOLD -> SpecialAttribute.STR
    QuestCategory.WORK -> SpecialAttribute.INT
    QuestCategory.SOCIAL -> SpecialAttribute.CHA
}

enum class PerkCondition {
    QUEST_COMPLETED,
    DAILY_CHECKIN_COMPLETED,
    REWARD_CLAIMED,
    LEVEL_FIVE_REACHED,
    STR_LEVEL_THREE,
    INT_LEVEL_THREE,
    CHA_LEVEL_THREE,
    END_LEVEL_THREE
}

data class Perk(
    val id: String,
    val titleDe: String,
    val titleEn: String,
    val descriptionDe: String,
    val descriptionEn: String,
    val condition: PerkCondition,
    val isUnlocked: Boolean = false
)

val PIPBOY_PERK_CATALOG = listOf(
    Perk(
        id = "first_quest",
        titleDe = "ERSTER SCHRITT",
        titleEn = "FIRST STEP",
        descriptionDe = "Schließe eine Quest ab.",
        descriptionEn = "Complete a quest.",
        condition = PerkCondition.QUEST_COMPLETED
    ),
    Perk(
        id = "daily_checkin",
        titleDe = "STATUS GEPRÜFT",
        titleEn = "STATUS CHECKED",
        descriptionDe = "Bestätige deinen täglichen Check-in.",
        descriptionEn = "Complete a daily check-in.",
        condition = PerkCondition.DAILY_CHECKIN_COMPLETED
    ),
    Perk(
        id = "first_reward",
        titleDe = "GUT VERSORGT",
        titleEn = "WELL SUPPLIED",
        descriptionDe = "Löse deine erste Belohnung ein.",
        descriptionEn = "Claim your first reward.",
        condition = PerkCondition.REWARD_CLAIMED
    ),
    Perk(
        id = "level_five",
        titleDe = "ERFAHRENER BEWOHNER",
        titleEn = "SEASONED DWELLER",
        descriptionDe = "Erreiche Level 5.",
        descriptionEn = "Reach level 5.",
        condition = PerkCondition.LEVEL_FIVE_REACHED
    ),
    Perk(
        id = "str_level_three",
        titleDe = "KRAFTPAKET",
        titleEn = "POWERHOUSE",
        descriptionDe = "Erreiche STR-Level 3.",
        descriptionEn = "Reach STR level 3.",
        condition = PerkCondition.STR_LEVEL_THREE
    ),
    Perk(
        id = "int_level_three",
        titleDe = "TAKTIKER",
        titleEn = "TACTICIAN",
        descriptionDe = "Erreiche INT-Level 3.",
        descriptionEn = "Reach INT level 3.",
        condition = PerkCondition.INT_LEVEL_THREE
    ),
    Perk(
        id = "cha_level_three",
        titleDe = "DIPLOMAT",
        titleEn = "DIPLOMAT",
        descriptionDe = "Erreiche CHA-Level 3.",
        descriptionEn = "Reach CHA level 3.",
        condition = PerkCondition.CHA_LEVEL_THREE
    ),
    Perk(
        id = "end_level_three",
        titleDe = "ÜBERLEBENSKÜNSTLER",
        titleEn = "SURVIVOR",
        descriptionDe = "Erreiche END-Level 3.",
        descriptionEn = "Reach END level 3.",
        condition = PerkCondition.END_LEVEL_THREE
    )
)

fun buildPerkList(unlockedIds: Set<String>): List<Perk> =
    PIPBOY_PERK_CATALOG.map { it.copy(isUnlocked = it.id in unlockedIds) }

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

enum class QuestTimeSlot(val displayNameDe: String, val displayNameEn: String) {
    MORNING("MORGEN", "MORNING"),
    AFTERNOON("NACHMITTAG", "AFTERNOON"),
    EVENING("ABEND", "EVENING"),
    ANYTIME("FLEXIBEL", "ANYTIME");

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
    val timeSlot: QuestTimeSlot = QuestTimeSlot.ANYTIME,
    val scheduledHour: Int? = null,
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
    val isPausedToday: Boolean = false,
    val microSteps: List<MicroStep> = emptyList(),
    val isEssentialForLowEnergy: Boolean = true,
    val lastAttributeXp: Int = 0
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

fun questAttributeXpAward(earnedGlobalXp: Int): Int = earnedGlobalXp.coerceIn(10, 25)

fun refundQuestAttributeXp(current: AttributeXp, quest: Quest): AttributeXp {
    val awardedXp = quest.lastAttributeXp.takeIf { it > 0 } ?: 5
    return current.subtract(quest.category.specialAttribute(), awardedXp)
}

fun questsAvailableForRandomPick(
    quests: List<Quest>,
    today: PlannerDay,
    lowEnergyMode: Boolean
): List<Quest> = quests.filter { quest ->
    !quest.isCompleted &&
        !quest.isRunning &&
        !quest.isPausedToday &&
        today in quest.targetDays &&
        (!lowEnergyMode || quest.isEssentialForLowEnergy)
}

fun chooseRandomQuest(
    quests: List<Quest>,
    today: PlannerDay,
    lowEnergyMode: Boolean,
    excludedQuestId: String? = null,
    random: kotlin.random.Random = kotlin.random.Random.Default
): Quest? {
    val candidates = questsAvailableForRandomPick(quests, today, lowEnergyMode)
    val rerollCandidates = candidates.filterNot { it.id == excludedQuestId }
    return (if (rerollCandidates.isNotEmpty()) rerollCandidates else candidates).randomOrNull(random)
}

data class SurvivalHabit(
    val id: String = UUID.randomUUID().toString(),
    val title: String,
    val description: String,
    val lpRestoration: Int = 10,
    val isCompleted: Boolean = false,
    val lastEndXpAward: Int = 0,
    val lastGrantedHp: Int = 0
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
