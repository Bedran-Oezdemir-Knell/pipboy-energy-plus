package com.example.pipboyenergy.data.repository

import android.content.Context
import android.content.SharedPreferences
import com.example.pipboyenergy.data.model.JournalEntry
import com.example.pipboyenergy.data.model.MicroStep
import com.example.pipboyenergy.data.model.MoodLog
import com.example.pipboyenergy.data.model.PlannerDay
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestCategory
import com.example.pipboyenergy.data.model.SelfCareReward
import com.example.pipboyenergy.data.model.SurvivalHabit
import com.example.pipboyenergy.data.model.TimeOfDay
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

class PipboyRepository(context: Context) {

    private val prefs: SharedPreferences =
        context.getSharedPreferences("pipboy_planner_prefs", Context.MODE_PRIVATE)

    companion object {
        private const val KEY_THEME = "key_theme"
        private const val KEY_LOW_ENERGY_MODE = "key_low_energy_mode"
        private const val KEY_HP_CURRENT = "key_hp_current"
        private const val KEY_HP_MAX = "key_hp_max"
        private const val KEY_AP_CURRENT = "key_ap_current"
        private const val KEY_AP_MAX = "key_ap_max"
        private const val KEY_XP = "key_xp"
        private const val KEY_LEVEL = "key_level"
        private const val KEY_CAPS = "key_caps"
        private const val KEY_USER_NAME = "key_user_name"
        private const val KEY_VAULT_NUMBER = "key_vault_number"
        private const val KEY_IS_LOGGED_IN = "key_is_logged_in"
        private const val KEY_LAST_LOGIN_DATE = "key_last_login_date"
        private const val KEY_IS_ENGLISH = "key_is_english"
        private const val KEY_SELECTED_COUNTRY = "key_selected_country"
        private const val KEY_CUSTOM_R = "key_custom_r"
        private const val KEY_CUSTOM_G = "key_custom_g"
        private const val KEY_CUSTOM_B = "key_custom_b"
        private const val KEY_QUESTS_JSON = "key_quests_json"
        private const val KEY_MOOD_LOGS_JSON = "key_mood_logs_json"
        private const val KEY_JOURNAL_JSON = "key_journal_json"
        private const val KEY_REWARDS_JSON = "key_rewards_json"
        private const val KEY_SURVIVAL_JSON = "key_survival_json"
    }

    fun clearAll() {
        prefs.edit().clear().apply()
    }

    // --- JSON Backup Export & Import ---
    fun exportToJson(): String {
        return try {
            val root = JSONObject()
            root.put("user_name", userName)
            root.put("vault_number", vaultNumber)
            root.put("caps", caps)
            root.put("level", level)
            root.put("xp", xp)
            root.put("current_hp", currentHp)
            root.put("max_hp", maxHp)
            root.put("is_english", isEnglish)
            root.put("selected_country", selectedCountry)
            root.put("quests", prefs.getString(KEY_QUESTS_JSON, "[]"))
            root.put("mood_logs", prefs.getString(KEY_MOOD_LOGS_JSON, "[]"))
            root.put("journal", prefs.getString(KEY_JOURNAL_JSON, "[]"))
            root.put("rewards", prefs.getString(KEY_REWARDS_JSON, "[]"))
            root.put("survival", prefs.getString(KEY_SURVIVAL_JSON, "[]"))
            root.toString(2)
        } catch (e: Exception) {
            "{}"
        }
    }

    fun importFromJson(jsonStr: String): Boolean {
        return try {
            val root = JSONObject(jsonStr)
            userName = root.optString("user_name", userName)
            vaultNumber = root.optString("vault_number", vaultNumber)
            caps = root.optInt("caps", caps)
            level = root.optInt("level", level)
            xp = root.optInt("xp", xp)
            currentHp = root.optInt("current_hp", currentHp)
            maxHp = root.optInt("max_hp", maxHp)
            isEnglish = root.optBoolean("is_english", isEnglish)
            selectedCountry = root.optString("selected_country", selectedCountry)

            root.optString("quests").let { if (it.isNotEmpty()) prefs.edit().putString(KEY_QUESTS_JSON, it).apply() }
            root.optString("mood_logs").let { if (it.isNotEmpty()) prefs.edit().putString(KEY_MOOD_LOGS_JSON, it).apply() }
            root.optString("journal").let { if (it.isNotEmpty()) prefs.edit().putString(KEY_JOURNAL_JSON, it).apply() }
            root.optString("rewards").let { if (it.isNotEmpty()) prefs.edit().putString(KEY_REWARDS_JSON, it).apply() }
            root.optString("survival").let { if (it.isNotEmpty()) prefs.edit().putString(KEY_SURVIVAL_JSON, it).apply() }
            true
        } catch (e: Exception) {
            false
        }
    }

    // --- State values ---
    var themeStyle: PipboyThemeStyle
        get() = PipboyThemeStyle.valueOf(prefs.getString(KEY_THEME, PipboyThemeStyle.GREEN.name) ?: PipboyThemeStyle.GREEN.name)
        set(value) = prefs.edit().putString(KEY_THEME, value.name).apply()

    var isEnglish: Boolean
        get() = prefs.getBoolean(KEY_IS_ENGLISH, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_ENGLISH, value).apply()

    var selectedCountry: String
        get() = prefs.getString(KEY_SELECTED_COUNTRY, "DE") ?: "DE"
        set(value) = prefs.edit().putString(KEY_SELECTED_COUNTRY, value).apply()

    var customR: Int
        get() = prefs.getInt(KEY_CUSTOM_R, 0)
        set(value) = prefs.edit().putInt(KEY_CUSTOM_R, value.coerceIn(0, 255)).apply()

    var customG: Int
        get() = prefs.getInt(KEY_CUSTOM_G, 255)
        set(value) = prefs.edit().putInt(KEY_CUSTOM_G, value.coerceIn(0, 255)).apply()

    var customB: Int
        get() = prefs.getInt(KEY_CUSTOM_B, 102)
        set(value) = prefs.edit().putInt(KEY_CUSTOM_B, value.coerceIn(0, 255)).apply()

    var userName: String
        get() = prefs.getString(KEY_USER_NAME, "Vault-Bewohner") ?: "Vault-Bewohner"
        set(value) = prefs.edit().putString(KEY_USER_NAME, value).apply()

    var vaultNumber: String
        get() = prefs.getString(KEY_VAULT_NUMBER, "Vault 101") ?: "Vault 101"
        set(value) = prefs.edit().putString(KEY_VAULT_NUMBER, value).apply()

    var isLoggedIn: Boolean
        get() = prefs.getBoolean(KEY_IS_LOGGED_IN, false)
        set(value) = prefs.edit().putBoolean(KEY_IS_LOGGED_IN, value).apply()

    var lastLoginDate: String
        get() = prefs.getString(KEY_LAST_LOGIN_DATE, "") ?: ""
        set(value) = prefs.edit().putString(KEY_LAST_LOGIN_DATE, value).apply()

    var lowEnergyMode: Boolean
        get() = prefs.getBoolean(KEY_LOW_ENERGY_MODE, false)
        set(value) = prefs.edit().putBoolean(KEY_LOW_ENERGY_MODE, value).apply()

    var currentHp: Int
        get() = prefs.getInt(KEY_HP_CURRENT, 80)
        set(value) = prefs.edit().putInt(KEY_HP_CURRENT, value.coerceIn(0, maxHp)).apply()

    var maxHp: Int
        get() = prefs.getInt(KEY_HP_MAX, 100)
        set(value) = prefs.edit().putInt(KEY_HP_MAX, value).apply()

    var currentAp: Int
        get() = prefs.getInt(KEY_AP_CURRENT, 5)
        set(value) = prefs.edit().putInt(KEY_AP_CURRENT, value.coerceIn(0, maxAp)).apply()

    var maxAp: Int
        get() = prefs.getInt(KEY_AP_MAX, 10)
        set(value) = prefs.edit().putInt(KEY_AP_MAX, value).apply()

    var xp: Int
        get() = prefs.getInt(KEY_XP, 0)
        set(value) = prefs.edit().putInt(KEY_XP, value).apply()

    var level: Int
        get() = prefs.getInt(KEY_LEVEL, 1)
        set(value) = prefs.edit().putInt(KEY_LEVEL, value).apply()

    var caps: Int
        get() = prefs.getInt(KEY_CAPS, 50)
        set(value) = prefs.edit().putInt(KEY_CAPS, value).apply()

    // --- Quests ---
    fun loadQuests(): List<Quest> {
        val jsonString = prefs.getString(KEY_QUESTS_JSON, null)
        if (jsonString.isNullOrEmpty()) {
            val defaultList = getDefaultQuests()
            saveQuests(defaultList)
            return defaultList
        }
        return try {
            val array = JSONArray(jsonString)
            val list = mutableListOf<Quest>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)

                val daysSet = mutableSetOf<PlannerDay>()
                val daysArr = obj.optJSONArray("targetDays")
                if (daysArr != null && daysArr.length() > 0) {
                    for (d in 0 until daysArr.length()) {
                        try {
                            daysSet.add(PlannerDay.valueOf(daysArr.getString(d)))
                        } catch (_: Exception) {}
                    }
                } else {
                    val singleDayStr = obj.optString("assignedDay", PlannerDay.MONTAG.name)
                    if (singleDayStr == "TAGLICH") {
                        daysSet.addAll(PlannerDay.entries)
                    } else {
                        try {
                            daysSet.add(PlannerDay.valueOf(singleDayStr))
                        } catch (_: Exception) {
                            daysSet.add(PlannerDay.MONTAG)
                        }
                    }
                }

                val microStepsArray = obj.optJSONArray("microSteps") ?: JSONArray()
                val microSteps = mutableListOf<MicroStep>()
                for (j in 0 until microStepsArray.length()) {
                    val mObj = microStepsArray.getJSONObject(j)
                    microSteps.add(
                        MicroStep(
                            id = mObj.getString("id"),
                            text = mObj.getString("text"),
                            isCompleted = mObj.optBoolean("isCompleted", false)
                        )
                    )
                }

                val category = try {
                    QuestCategory.valueOf(obj.optString("category", QuestCategory.HOUSEHOLD.name))
                } catch (_: Exception) {
                    QuestCategory.HOUSEHOLD
                }

                list.add(
                    Quest(
                        id = obj.getString("id"),
                        title = obj.getString("title"),
                        description = obj.optString("description", ""),
                        category = category,
                        targetDays = if (daysSet.isEmpty()) setOf(PlannerDay.MONTAG) else daysSet,
                        weekInterval = obj.optInt("weekInterval", 1).coerceIn(1, 4),
                        timeOfDay = TimeOfDay.valueOf(obj.optString("timeOfDay", TimeOfDay.JEDERZEIT.name)),
                        durationMinutes = obj.optInt("durationMinutes", 15),
                        socialMultiplier = obj.optDouble("socialMultiplier", 0.4).toFloat(),
                        isRunning = obj.optBoolean("isRunning", false),
                        startTimeMillis = obj.optLong("startTimeMillis", 0L),
                        baseElapsedSeconds = obj.optLong("baseElapsedSeconds", 0L),
                        lastEffortRating = obj.optInt("lastEffortRating", 0),
                        lastLpDamage = obj.optInt("lastLpDamage", 0),
                        xpReward = obj.optInt("xpReward", 20),
                        capsReward = obj.optInt("capsReward", 15),
                        isCompleted = obj.optBoolean("isCompleted", false),
                        lastCompletedDate = obj.optString("lastCompletedDate", ""),
                        microSteps = microSteps,
                        isEssentialForLowEnergy = obj.optBoolean("isEssentialForLowEnergy", true)
                    )
                )
            }
            list
        } catch (e: Exception) {
            getDefaultQuests()
        }
    }

    fun saveQuests(quests: List<Quest>) {
        val array = JSONArray()
        for (q in quests) {
            val obj = JSONObject()
            obj.put("id", q.id)
            obj.put("title", q.title)
            obj.put("description", q.description)
            obj.put("category", q.category.name)

            val daysArr = JSONArray()
            for (day in q.targetDays) {
                daysArr.put(day.name)
            }
            obj.put("targetDays", daysArr)
            obj.put("weekInterval", q.weekInterval)

            obj.put("timeOfDay", q.timeOfDay.name)
            obj.put("durationMinutes", q.durationMinutes)
            obj.put("socialMultiplier", q.socialMultiplier.toDouble())
            obj.put("isRunning", q.isRunning)
            obj.put("startTimeMillis", q.startTimeMillis)
            obj.put("baseElapsedSeconds", q.baseElapsedSeconds)
            obj.put("lastEffortRating", q.lastEffortRating)
            obj.put("lastLpDamage", q.lastLpDamage)
            obj.put("xpReward", q.xpReward)
            obj.put("capsReward", q.capsReward)
            obj.put("isCompleted", q.isCompleted)
            obj.put("lastCompletedDate", q.lastCompletedDate)
            obj.put("isEssentialForLowEnergy", q.isEssentialForLowEnergy)

            val mArray = JSONArray()
            for (m in q.microSteps) {
                val mObj = JSONObject()
                mObj.put("id", m.id)
                mObj.put("text", m.text)
                mObj.put("isCompleted", m.isCompleted)
                mArray.put(mObj)
            }
            obj.put("microSteps", mArray)
            array.put(obj)
        }
        prefs.edit().putString(KEY_QUESTS_JSON, array.toString()).apply()
    }

    // --- Survival Habits (In ITEMS Tab) ---
    fun loadSurvivalHabits(): List<SurvivalHabit> {
        val jsonString = prefs.getString(KEY_SURVIVAL_JSON, null)
        if (jsonString.isNullOrEmpty()) {
            val defaults = getDefaultSurvivalHabits()
            saveSurvivalHabits(defaults)
            return defaults
        }
        return try {
            val array = JSONArray(jsonString)
            val list = mutableListOf<SurvivalHabit>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                list.add(
                    SurvivalHabit(
                        id = obj.getString("id"),
                        title = obj.getString("title"),
                        description = obj.optString("description", ""),
                        lpRestoration = obj.optInt("lpRestoration", 10),
                        isCompleted = obj.optBoolean("isCompleted", false)
                    )
                )
            }
            list
        } catch (e: Exception) {
            getDefaultSurvivalHabits()
        }
    }

    fun saveSurvivalHabits(habits: List<SurvivalHabit>) {
        val array = JSONArray()
        for (h in habits) {
            val obj = JSONObject()
            obj.put("id", h.id)
            obj.put("title", h.title)
            obj.put("description", h.description)
            obj.put("lpRestoration", h.lpRestoration)
            obj.put("isCompleted", h.isCompleted)
            array.put(obj)
        }
        prefs.edit().putString(KEY_SURVIVAL_JSON, array.toString()).apply()
    }

    // --- Mood Logs ---
    fun loadMoodLogs(): List<MoodLog> {
        val jsonString = prefs.getString(KEY_MOOD_LOGS_JSON, null)
        if (jsonString.isNullOrEmpty()) return getInitialMoodLogs()
        return try {
            val array = JSONArray(jsonString)
            val list = mutableListOf<MoodLog>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                list.add(
                    MoodLog(
                        id = obj.getString("id"),
                        timestamp = obj.optLong("timestamp", System.currentTimeMillis()),
                        dateString = obj.optString("dateString", ""),
                        moodLevel = obj.optInt("moodLevel", 3),
                        energyAP = obj.optInt("energyAP", 5),
                        note = obj.optString("note", "")
                    )
                )
            }
            list
        } catch (e: Exception) {
            getInitialMoodLogs()
        }
    }

    fun saveMoodLogs(logs: List<MoodLog>) {
        val array = JSONArray()
        for (l in logs) {
            val obj = JSONObject()
            obj.put("id", l.id)
            obj.put("timestamp", l.timestamp)
            obj.put("dateString", l.dateString)
            obj.put("moodLevel", l.moodLevel)
            obj.put("energyAP", l.energyAP)
            obj.put("note", l.note)
            array.put(obj)
        }
        prefs.edit().putString(KEY_MOOD_LOGS_JSON, array.toString()).apply()
    }

    // --- Journal ---
    fun loadJournalEntries(): List<JournalEntry> {
        val jsonString = prefs.getString(KEY_JOURNAL_JSON, null)
        if (jsonString.isNullOrEmpty()) return getInitialJournal()
        return try {
            val array = JSONArray(jsonString)
            val list = mutableListOf<JournalEntry>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                list.add(
                    JournalEntry(
                        id = obj.getString("id"),
                        timestamp = obj.optLong("timestamp", System.currentTimeMillis()),
                        title = obj.optString("title", "TERMINAL LOG"),
                        text = obj.optString("text", "")
                    )
                )
            }
            list
        } catch (e: Exception) {
            getInitialJournal()
        }
    }

    fun saveJournalEntries(entries: List<JournalEntry>) {
        val array = JSONArray()
        for (j in entries) {
            val obj = JSONObject()
            obj.put("id", j.id)
            obj.put("timestamp", j.timestamp)
            obj.put("title", j.title)
            obj.put("text", j.text)
            array.put(obj)
        }
        prefs.edit().putString(KEY_JOURNAL_JSON, array.toString()).apply()
    }

    // --- Self Care Rewards ---
    fun loadRewards(): List<SelfCareReward> {
        val jsonString = prefs.getString(KEY_REWARDS_JSON, null)
        if (jsonString.isNullOrEmpty()) {
            val defaults = getDefaultRewards()
            saveRewards(defaults)
            return defaults
        }
        return try {
            val array = JSONArray(jsonString)
            val list = mutableListOf<SelfCareReward>()
            for (i in 0 until array.length()) {
                val obj = array.getJSONObject(i)
                list.add(
                    SelfCareReward(
                        id = obj.getString("id"),
                        title = obj.getString("title"),
                        description = obj.optString("description", ""),
                        durationMinutes = obj.optInt("durationMinutes", 15),
                        costCaps = obj.optInt("costCaps", 20),
                        isClaimed = obj.optBoolean("isClaimed", false),
                        isTimerRunning = obj.optBoolean("isTimerRunning", false),
                        remainingSeconds = obj.optLong("remainingSeconds", 0L)
                    )
                )
            }
            list
        } catch (e: Exception) {
            getDefaultRewards()
        }
    }

    fun saveRewards(rewards: List<SelfCareReward>) {
        val array = JSONArray()
        for (r in rewards) {
            val obj = JSONObject()
            obj.put("id", r.id)
            obj.put("title", r.title)
            obj.put("description", r.description)
            obj.put("durationMinutes", r.durationMinutes)
            obj.put("costCaps", r.costCaps)
            obj.put("isClaimed", r.isClaimed)
            obj.put("isTimerRunning", r.isTimerRunning)
            obj.put("remainingSeconds", r.remainingSeconds)
            array.put(obj)
        }
        prefs.edit().putString(KEY_REWARDS_JSON, array.toString()).apply()
    }

    // --- Default Initial Data ---
    private fun getDefaultQuests(): List<Quest> {
        return listOf(
            Quest(
                title = "Bettwäsche waschen & wechseln",
                description = "Frische Bezüge aufziehen.",
                category = QuestCategory.HOUSEHOLD,
                targetDays = setOf(PlannerDay.MONTAG),
                weekInterval = 2,
                timeOfDay = TimeOfDay.MORGEN,
                durationMinutes = 120,
                xpReward = 50,
                capsReward = 30,
                microSteps = listOf(
                    MicroStep(text = "Alte Bezüge abziehen & Waschmaschine starten (2h)"),
                    MicroStep(text = "Trocknen & aufziehen")
                )
            ),
            Quest(
                title = "Böden staubsaugen",
                description = "Wohnzimmer & Schlafzimmer saugen.",
                category = QuestCategory.HOUSEHOLD,
                targetDays = setOf(PlannerDay.DIENSTAG, PlannerDay.FREITAG),
                weekInterval = 1,
                timeOfDay = TimeOfDay.MITTAG,
                durationMinutes = 25,
                xpReward = 40,
                capsReward = 25
            ),
            Quest(
                title = "Müll & Papier rausbringen",
                description = "Altlasten entfernen.",
                category = QuestCategory.HOUSEHOLD,
                targetDays = setOf(PlannerDay.MONTAG, PlannerDay.DONNERSTAG),
                weekInterval = 1,
                timeOfDay = TimeOfDay.MITTAG,
                durationMinutes = 10,
                xpReward = 20,
                capsReward = 15
            ),
            Quest(
                title = "Wichtige Mails / Arbeitsaufgaben bearbeiten",
                description = "Fokus-Blöcke bei der Arbeit abarbeiten.",
                category = QuestCategory.WORK,
                targetDays = setOf(PlannerDay.DIENSTAG),
                weekInterval = 1,
                timeOfDay = TimeOfDay.MORGEN,
                durationMinutes = 30,
                xpReward = 50,
                capsReward = 30
            ),
            Quest(
                title = "Geschirr spülen / Spülmaschine ausräumen",
                description = "Küche ordnen.",
                category = QuestCategory.HOUSEHOLD,
                targetDays = PlannerDay.entries.toSet(),
                weekInterval = 1,
                timeOfDay = TimeOfDay.MITTAG,
                durationMinutes = 15,
                xpReward = 25,
                capsReward = 15
            )
        )
    }

    private fun getDefaultSurvivalHabits(): List<SurvivalHabit> {
        return listOf(
            SurvivalHabit(
                title = "1 Glas Wasser trinken (+10 LP)",
                description = "Körper rehydrieren - bringt deine Lebensgeister zurück.",
                lpRestoration = 10
            ),
            SurvivalHabit(
                title = "Fenster öffnen & 3x tief atmen (+10 LP)",
                description = "Frische Luft versorgt dein Gehirn mit Sauerstoff.",
                lpRestoration = 10
            ),
            SurvivalHabit(
                title = "Gesicht mit kaltem Wasser erfrischen (+15 LP)",
                description = "Aktiviert den Parasympathikus & reduziert Stress.",
                lpRestoration = 15
            )
        )
    }

    private fun getDefaultRewards(): List<SelfCareReward> {
        return listOf(
            SelfCareReward(
                title = "15 Minuten folgenfreies Nichtstun",
                description = "Leg dich hin und entspanne ohne schlechtes Gewissen.",
                durationMinutes = 15,
                costCaps = 15
            ),
            SelfCareReward(
                title = "Lieblings-Tee / Kaffee genießen",
                description = "Gönne dir ein warmes Wohlfühl-Getränk.",
                durationMinutes = 20,
                costCaps = 25
            ),
            SelfCareReward(
                title = "Lieblings-Serie / YouTube Video schauen",
                description = "1 Folge vollkommen entspannt anschauen.",
                durationMinutes = 45,
                costCaps = 35
            )
        )
    }

    private fun getInitialMoodLogs(): List<MoodLog> {
        val sdf = SimpleDateFormat("dd.MM.yyyy", Locale.getDefault())
        val today = sdf.format(Date())
        return listOf(
            MoodLog(
                dateString = today,
                moodLevel = 3,
                energyAP = 5,
                note = "Pip-Boy System aktiviert. Erster Schritt zur Tagesstruktur gemacht."
            )
        )
    }

    private fun getInitialJournal(): List<JournalEntry> {
        return listOf(
            JournalEntry(
                title = "VAULT-TEC PROTOKOLL #01",
                text = "Willkommen im Pip-Boy 3000 Tagesplaner! Erinnere dich daran: Jeder noch so kleine Schritt ist ein echter Sieg. Wenn du wenig Energie hast, schalte oben einfach den LOW ENERGY MODUS ein."
            )
        )
    }
}
