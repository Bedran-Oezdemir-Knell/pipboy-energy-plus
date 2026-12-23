package com.example.pipboyenergy.data.repository

import android.content.ContentValues
import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import android.os.Environment
import android.provider.MediaStore
import com.example.pipboyenergy.data.model.JournalEntry
import com.example.pipboyenergy.data.model.AttributeXp
import com.example.pipboyenergy.data.model.MicroStep
import com.example.pipboyenergy.data.model.MoodLog
import com.example.pipboyenergy.data.model.PlannerDay
import com.example.pipboyenergy.data.model.Quest
import com.example.pipboyenergy.data.model.QuestCategory
import com.example.pipboyenergy.data.model.SelfCareReward
import com.example.pipboyenergy.data.model.SurvivalHabit
import com.example.pipboyenergy.data.model.TimeOfDay
import com.example.pipboyenergy.data.model.QuestTimeSlot
import com.example.pipboyenergy.ui.theme.PipboyThemeStyle
import com.example.pipboyenergy.ui.theme.AppFont
import com.example.pipboyenergy.ui.theme.AppFontScale
import org.json.JSONArray
import org.json.JSONObject
import java.io.File
import java.io.FileOutputStream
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
        private const val KEY_ATTRIBUTE_XP = "key_attribute_xp"
        private const val KEY_UNLOCKED_PERKS = "key_unlocked_perks"
        private const val KEY_LOG_LOCK_ENABLED = "key_log_lock_enabled"
        private const val KEY_LAST_SEEN_VERSION_CODE = "key_last_seen_version_code"
        private const val KEY_HAS_COMPLETED_TUTORIAL = "key_has_completed_tutorial"
        private const val KEY_LAST_CHECKIN_DATE = "key_last_checkin_date"
        private const val KEY_SHOWN_PERK_IDS = "key_shown_perk_ids"
        private const val KEY_CATCH_UP_SHOWN_PERK_IDS = "key_catch_up_shown_perk_ids"
        private const val KEY_DAILY_PERK_IDS = "key_daily_perk_ids"
        private const val KEY_PERK_ROTATION_RANDOM_MODE = "key_perk_rotation_random_mode"
        private const val KEY_LAST_PERK_ROTATION_DATE = "key_last_perk_rotation_date"
        private const val KEY_AUTO_BREAK_ENABLED = "key_auto_break_enabled"
        private const val KEY_APP_FONT = "key_app_font"
        private const val KEY_APP_FONT_SCALE = "key_app_font_scale"
    }

    fun clearAll() {
        prefs.edit().clear().apply()
    }

    var hasCompletedTutorial: Boolean
        get() = prefs.getBoolean(KEY_HAS_COMPLETED_TUTORIAL, false)
        set(value) = prefs.edit().putBoolean(KEY_HAS_COMPLETED_TUTORIAL, value).apply()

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
            root.put(
                "attribute_xp",
                JSONObject().apply {
                    put("str", attributeXp.str)
                    put("int", attributeXp.int)
                    put("cha", attributeXp.cha)
                    put("end", attributeXp.end)
                }
            )
            root.put("unlocked_perk_ids", JSONArray().apply {
                unlockedPerkIds.sorted().forEach(::put)
            })
            root.put("shown_perk_ids", JSONArray().apply {
                shownPerkIds.sorted().forEach(::put)
            })
            root.put("catch_up_shown_perk_ids", JSONArray().apply {
                catchUpShownPerkIds.sorted().forEach(::put)
            })
            root.put("is_perk_random_mode", isPerkRandomMode)
            root.put("auto_break_enabled", autoBreakEnabled)
            root.put("app_font", appFont.name)
            root.put("app_font_scale", appFontScale.name)
            root.toString(2)
        } catch (e: Exception) {
            "{}"
        }
    }

    fun exportBackupToFile(context: Context): String {
        val jsonStr = exportToJson()
        val timestamp = SimpleDateFormat("yyyy-MM-dd_HH-mm", Locale.getDefault()).format(Date())
        val fileName = "pipboy_backup_$timestamp.json"

        val successMessageDe = "Backup gespeichert in Dokumente/PipboyEnergy/$fileName"
        val successMessageEn = "Backup saved to Documents/PipboyEnergy/$fileName"
        val failMessageDe = "Fehler beim Speichern des Backups."
        val failMessageEn = "Error saving backup."

        return try {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
                val resolver = context.contentResolver
                val contentValues = ContentValues().apply {
                    put(MediaStore.MediaColumns.DISPLAY_NAME, fileName)
                    put(MediaStore.MediaColumns.MIME_TYPE, "application/json")
                    put(MediaStore.MediaColumns.RELATIVE_PATH, Environment.DIRECTORY_DOCUMENTS + "/PipboyEnergy")
                }
                val uri = resolver.insert(MediaStore.Files.getContentUri("external"), contentValues)
                if (uri != null) {
                    resolver.openOutputStream(uri)?.use { outputStream ->
                        outputStream.write(jsonStr.toByteArray(Charsets.UTF_8))
                    }
                    if (isEnglish) successMessageEn else successMessageDe
                } else {
                    if (isEnglish) failMessageEn else failMessageDe
                }
            } else {
                val documentsDir = File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DOCUMENTS), "PipboyEnergy")
                if (!documentsDir.exists()) {
                    documentsDir.mkdirs()
                }
                val file = File(documentsDir, fileName)
                FileOutputStream(file).use { fos ->
                    fos.write(jsonStr.toByteArray(Charsets.UTF_8))
                }
                if (isEnglish) successMessageEn else successMessageDe
            }
        } catch (e: Exception) {
            if (isEnglish) failMessageEn else failMessageDe
        }
    }

    fun importFromJson(jsonStr: String): Boolean {
        return try {
            if (jsonStr.toByteArray(Charsets.UTF_8).size > 5 * 1024 * 1024) {
                return false
            }
            val root = JSONObject(jsonStr)
            if (!root.has("user_name") && !root.has("quests")) {
                return false
            }

            userName = root.optString("user_name", userName).takeIf { it.isNotBlank() } ?: userName
            vaultNumber = root.optString("vault_number", vaultNumber).takeIf { it.isNotBlank() } ?: vaultNumber
            caps = root.optInt("caps", caps).coerceAtLeast(0)
            xp = root.optInt("xp", xp).coerceAtLeast(0)
            currentHp = root.optInt("current_hp", currentHp).coerceIn(0, 100)
            maxHp = root.optInt("max_hp", maxHp).coerceIn(1, 100)
            isEnglish = root.optBoolean("is_english", isEnglish)
            selectedCountry = root.optString("selected_country", selectedCountry).takeIf { it in listOf("DE", "US", "UK") } ?: selectedCountry

            root.optString("quests", "[]").let { if (it.isNotEmpty() && it != "[]") { JSONArray(it); prefs.edit().putString(KEY_QUESTS_JSON, it).apply() } }
            root.optString("mood_logs", "[]").let { if (it.isNotEmpty() && it != "[]") { JSONArray(it); prefs.edit().putString(KEY_MOOD_LOGS_JSON, it).apply() } }
            root.optString("journal", "[]").let { if (it.isNotEmpty() && it != "[]") { JSONArray(it); prefs.edit().putString(KEY_JOURNAL_JSON, it).apply() } }
            root.optString("rewards", "[]").let { if (it.isNotEmpty() && it != "[]") { JSONArray(it); prefs.edit().putString(KEY_REWARDS_JSON, it).apply() } }
            root.optString("survival", "[]").let { if (it.isNotEmpty() && it != "[]") { JSONArray(it); prefs.edit().putString(KEY_SURVIVAL_JSON, it).apply() } }

            root.optJSONObject("attribute_xp")?.let { attributeData ->
                attributeXp = AttributeXp(
                    str = attributeData.optInt("str", attributeXp.str).coerceAtLeast(0),
                    int = attributeData.optInt("int", attributeXp.int).coerceAtLeast(0),
                    cha = attributeData.optInt("cha", attributeXp.cha).coerceAtLeast(0),
                    end = attributeData.optInt("end", attributeXp.end).coerceAtLeast(0)
                )
            }
            root.optJSONArray("unlocked_perk_ids")?.let { perkArray ->
                unlockedPerkIds = buildSet {
                    for (index in 0 until perkArray.length()) {
                        perkArray.optString(index).takeIf(String::isNotBlank)?.let(::add)
                    }
                }
            }
            root.optJSONArray("shown_perk_ids")?.let { perkArray ->
                shownPerkIds = buildSet {
                    for (index in 0 until perkArray.length()) {
                        perkArray.optString(index).takeIf(String::isNotBlank)?.let(::add)
                    }
                }
            }
            root.optJSONArray("catch_up_shown_perk_ids")?.let { perkArray ->
                catchUpShownPerkIds = buildSet {
                    for (index in 0 until perkArray.length()) {
                        perkArray.optString(index).takeIf(String::isNotBlank)?.let(::add)
                    }
                }
            }
            if (root.has("is_perk_random_mode")) {
                isPerkRandomMode = root.optBoolean("is_perk_random_mode", false)
            }
            if (root.has("auto_break_enabled")) {
                autoBreakEnabled = root.optBoolean("auto_break_enabled", true)
            }
            if (root.has("app_font")) {
                try {
                    appFont = AppFont.valueOf(root.optString("app_font", AppFont.SYSTEM.name))
                } catch (_: Exception) {}
            }
            if (root.has("app_font_scale")) {
                try {
                    appFontScale = AppFontScale.valueOf(root.optString("app_font_scale", AppFontScale.NORMAL.name))
                } catch (_: Exception) {}
            }
            true
        } catch (e: Exception) {
            false
        }
    }

    // --- State values ---
    var themeStyle: PipboyThemeStyle
        get() = PipboyThemeStyle.valueOf(prefs.getString(KEY_THEME, PipboyThemeStyle.GREEN.name) ?: PipboyThemeStyle.GREEN.name)
        set(value) = prefs.edit().putString(KEY_THEME, value.name).apply()

    var appFont: AppFont
        get() = try {
            AppFont.valueOf(prefs.getString(KEY_APP_FONT, AppFont.SYSTEM.name) ?: AppFont.SYSTEM.name)
        } catch (_: Exception) {
            AppFont.SYSTEM
        }
        set(value) = prefs.edit().putString(KEY_APP_FONT, value.name).apply()

    var appFontScale: AppFontScale
        get() = try {
            AppFontScale.valueOf(prefs.getString(KEY_APP_FONT_SCALE, AppFontScale.NORMAL.name) ?: AppFontScale.NORMAL.name)
        } catch (_: Exception) {
            AppFontScale.NORMAL
        }
        set(value) = prefs.edit().putString(KEY_APP_FONT_SCALE, value.name).apply()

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

    var lastCheckinDate: String
        get() = prefs.getString(KEY_LAST_CHECKIN_DATE, "") ?: ""
        set(value) = prefs.edit().putString(KEY_LAST_CHECKIN_DATE, value).apply()

    var shownPerkIds: Set<String>
        get() = prefs.getStringSet(KEY_SHOWN_PERK_IDS, emptySet())?.toSet() ?: emptySet()
        set(value) = prefs.edit().putStringSet(KEY_SHOWN_PERK_IDS, value.toSet()).apply()

    var catchUpShownPerkIds: Set<String>
        get() = prefs.getStringSet(KEY_CATCH_UP_SHOWN_PERK_IDS, emptySet())?.toSet() ?: emptySet()
        set(value) = prefs.edit().putStringSet(KEY_CATCH_UP_SHOWN_PERK_IDS, value.toSet()).apply()

    var dailyPerkIds: List<String>
        get() {
            val csv = prefs.getString(KEY_DAILY_PERK_IDS, "") ?: ""
            return if (csv.isBlank()) emptyList() else csv.split(",")
        }
        set(value) = prefs.edit().putString(KEY_DAILY_PERK_IDS, value.joinToString(",")).apply()

    var isPerkRandomMode: Boolean
        get() = prefs.getBoolean(KEY_PERK_ROTATION_RANDOM_MODE, false)
        set(value) = prefs.edit().putBoolean(KEY_PERK_ROTATION_RANDOM_MODE, value).apply()

    var lastPerkRotationDate: String
        get() = prefs.getString(KEY_LAST_PERK_ROTATION_DATE, "") ?: ""
        set(value) = prefs.edit().putString(KEY_LAST_PERK_ROTATION_DATE, value).apply()

    fun getOrRotateDailyPerks(todayStr: String): List<String> {
        val currentDaily = dailyPerkIds
        if (lastPerkRotationDate == todayStr && currentDaily.size == 8) {
            return currentDaily
        }

        val catalog = com.example.pipboyenergy.data.model.PIPBOY_PERK_CATALOG
        val selected8 = mutableListOf<String>()

        var phase1Shown = shownPerkIds.toMutableSet()
        var phase2Shown = catchUpShownPerkIds.toMutableSet()
        var randomMode = isPerkRandomMode

        if (!randomMode) {
            // --- PHASE 1: First Pass (Never shown perks) ---
            val phase1Candidates = catalog.filter { it.id !in phase1Shown }
            if (phase1Candidates.isNotEmpty()) {
                val takeCount = minOf(8, phase1Candidates.size)
                val picked = phase1Candidates.take(takeCount).map { it.id }
                selected8.addAll(picked)
                phase1Shown.addAll(picked)
                shownPerkIds = phase1Shown
            }

            // --- PHASE 2: Catch-Up Round (Shown in Phase 1, but NOT completed/unlocked and NOT yet shown in Phase 2) ---
            if (selected8.size < 8) {
                val needed = 8 - selected8.size
                val completed = unlockedPerkIds
                val phase2Candidates = catalog.filter { 
                    it.id in phase1Shown && it.id !in completed && it.id !in phase2Shown && it.id !in selected8 
                }

                if (phase2Candidates.isNotEmpty()) {
                    val takeCount = minOf(needed, phase2Candidates.size)
                    val picked = phase2Candidates.take(takeCount).map { it.id }
                    selected8.addAll(picked)
                    phase2Shown.addAll(picked)
                    catchUpShownPerkIds = phase2Shown
                }

                // Check if Phase 1 and Phase 2 are complete
                val remainingPhase2Candidates = catalog.filter { 
                    it.id in phase1Shown && it.id !in completed && it.id !in phase2Shown && it.id !in selected8 
                }
                if (phase1Shown.size >= catalog.size && remainingPhase2Candidates.isEmpty()) {
                    randomMode = true
                    isPerkRandomMode = true
                }
            }
        }

        // --- PHASE 3: Randomizer (Fill remaining slots randomly from all 100 perks) ---
        if (selected8.size < 8) {
            val needed = 8 - selected8.size
            val randomSeed = todayStr.hashCode().toLong()
            val fillCandidates = catalog.filter { it.id !in selected8 }
            val randomPicked = fillCandidates.shuffled(kotlin.random.Random(randomSeed)).take(needed).map { it.id }
            selected8.addAll(randomPicked)
        }

        dailyPerkIds = selected8
        lastPerkRotationDate = todayStr
        return selected8
    }

    var lowEnergyMode: Boolean
        get() = prefs.getBoolean(KEY_LOW_ENERGY_MODE, false)
        set(value) = prefs.edit().putBoolean(KEY_LOW_ENERGY_MODE, value).apply()

    var autoBreakEnabled: Boolean
        get() = prefs.getBoolean(KEY_AUTO_BREAK_ENABLED, true)
        set(value) = prefs.edit().putBoolean(KEY_AUTO_BREAK_ENABLED, value).apply()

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
        get() = prefs.getInt(KEY_XP, 0).coerceAtLeast(0)
        set(value) = prefs.edit().putInt(KEY_XP, value.coerceAtLeast(0)).apply()

    val level: Int
        get() = (xp / 100) + 1

    var caps: Int
        get() = prefs.getInt(KEY_CAPS, 50)
        set(value) = prefs.edit().putInt(KEY_CAPS, value).apply()

    var attributeXp: AttributeXp
        get() {
            val saved = try {
                JSONObject(prefs.getString(KEY_ATTRIBUTE_XP, "{}") ?: "{}")
            } catch (_: Exception) {
                JSONObject()
            }
            return AttributeXp(
                str = saved.optInt("str", 0).coerceAtLeast(0),
                int = saved.optInt("int", 0).coerceAtLeast(0),
                cha = saved.optInt("cha", 0).coerceAtLeast(0),
                end = saved.optInt("end", 0).coerceAtLeast(0)
            )
        }
        set(value) {
            val saved = JSONObject().apply {
                put("str", value.str.coerceAtLeast(0))
                put("int", value.int.coerceAtLeast(0))
                put("cha", value.cha.coerceAtLeast(0))
                put("end", value.end.coerceAtLeast(0))
            }
            prefs.edit().putString(KEY_ATTRIBUTE_XP, saved.toString()).apply()
        }

    var unlockedPerkIds: Set<String>
        get() = prefs.getStringSet(KEY_UNLOCKED_PERKS, emptySet())?.toSet() ?: emptySet()
        set(value) = prefs.edit().putStringSet(KEY_UNLOCKED_PERKS, value.toSet()).apply()

    var logLockEnabled: Boolean
        get() = prefs.getBoolean(KEY_LOG_LOCK_ENABLED, false)
        set(value) = prefs.edit().putBoolean(KEY_LOG_LOCK_ENABLED, value).apply()

    var lastSeenVersionCode: Int
        get() = prefs.getInt(KEY_LAST_SEEN_VERSION_CODE, 0)
        set(value) = prefs.edit().putInt(KEY_LAST_SEEN_VERSION_CODE, value.coerceAtLeast(0)).apply()

    fun shouldShowWhatsNew(versionCode: Int): Boolean {
        val lastSeen = lastSeenVersionCode
        if (lastSeen == 0) {
            lastSeenVersionCode = versionCode
            return false
        }
        return versionCode > lastSeen
    }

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

                val timeSlotStr = obj.optString("timeSlot", "")
                val timeSlot = try {
                    if (timeSlotStr.isNotEmpty()) QuestTimeSlot.valueOf(timeSlotStr) else QuestTimeSlot.ANYTIME
                } catch (_: Exception) {
                    QuestTimeSlot.ANYTIME
                }
                val scheduledHour = if (obj.has("scheduledHour") && !obj.isNull("scheduledHour")) obj.getInt("scheduledHour") else null

                list.add(
                    Quest(
                        id = obj.getString("id"),
                        title = obj.getString("title"),
                        description = obj.optString("description", ""),
                        category = category,
                        targetDays = if (daysSet.isEmpty()) setOf(PlannerDay.MONTAG) else daysSet,
                        targetDateString = obj.optString("targetDateString", ""),
                        weekInterval = obj.optInt("weekInterval", 1).coerceIn(1, 4),
                        timeOfDay = TimeOfDay.valueOf(obj.optString("timeOfDay", TimeOfDay.JEDERZEIT.name)),
                        timeSlot = timeSlot,
                        scheduledHour = scheduledHour,
                        durationMinutes = obj.optInt("durationMinutes", 15),
                        socialMultiplier = obj.optDouble("socialMultiplier", 0.4).toFloat(),
                        isRunning = obj.optBoolean("isRunning", false),
                        startTimeMillis = obj.optLong("startTimeMillis", 0L),
                        baseElapsedSeconds = obj.optLong("baseElapsedSeconds", 0L),
                        lastEffortRating = obj.optInt("lastEffortRating", 0),
                        lastLpDamage = obj.optInt("lastLpDamage", 0),
                        lastAttributeXp = obj.optInt("lastAttributeXp", 0).coerceAtLeast(0),
                        xpReward = obj.optInt("xpReward", 20),
                        capsReward = obj.optInt("capsReward", 15),
                        isCompleted = obj.optBoolean("isCompleted", false),
                        lastCompletedDate = obj.optString("lastCompletedDate", ""),
                        isPausedToday = obj.optBoolean("isPausedToday", false),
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
            obj.put("targetDateString", q.targetDateString)
            obj.put("weekInterval", q.weekInterval)

            obj.put("timeOfDay", q.timeOfDay.name)
            obj.put("timeSlot", q.timeSlot.name)
            if (q.scheduledHour != null) {
                obj.put("scheduledHour", q.scheduledHour)
            }
            obj.put("durationMinutes", q.durationMinutes)
            obj.put("socialMultiplier", q.socialMultiplier.toDouble())
            obj.put("isRunning", q.isRunning)
            obj.put("startTimeMillis", q.startTimeMillis)
            obj.put("baseElapsedSeconds", q.baseElapsedSeconds)
            obj.put("lastEffortRating", q.lastEffortRating)
            obj.put("lastLpDamage", q.lastLpDamage)
            obj.put("lastAttributeXp", q.lastAttributeXp.coerceAtLeast(0))
            obj.put("xpReward", q.xpReward)
            obj.put("capsReward", q.capsReward)
            obj.put("isCompleted", q.isCompleted)
            obj.put("lastCompletedDate", q.lastCompletedDate)
            obj.put("isPausedToday", q.isPausedToday)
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
                        isCompleted = obj.optBoolean("isCompleted", false),
                        lastEndXpAward = obj.optInt("lastEndXpAward", 0).coerceAtLeast(0),
                        lastGrantedHp = obj.optInt("lastGrantedHp", 0).coerceAtLeast(0)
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
            obj.put("lastEndXpAward", h.lastEndXpAward.coerceAtLeast(0))
            obj.put("lastGrantedHp", h.lastGrantedHp.coerceAtLeast(0))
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
                id = "default-habit-water",
                title = "1 Glas Wasser trinken (+10 LP)",
                description = "Körper rehydrieren - bringt deine Lebensgeister zurück.",
                lpRestoration = 10
            ),
            SurvivalHabit(
                id = "default-habit-air",
                title = "Fenster öffnen & 3x tief atmen (+10 LP)",
                description = "Frische Luft versorgt dein Gehirn mit Sauerstoff.",
                lpRestoration = 10
            ),
            SurvivalHabit(
                id = "default-habit-cold",
                title = "Gesicht mit kaltem Wasser erfrischen (+15 LP)",
                description = "Aktiviert den Parasympathikus & reduziert Stress.",
                lpRestoration = 15
            )
        )
    }

    private fun getDefaultRewards(): List<SelfCareReward> {
        return listOf(
            SelfCareReward(
                id = "default-reward-rest",
                title = "15 Minuten folgenfreies Nichtstun",
                description = "Leg dich hin und entspanne ohne schlechtes Gewissen.",
                durationMinutes = 15,
                costCaps = 15
            ),
            SelfCareReward(
                id = "default-reward-drink",
                title = "Lieblings-Tee / Kaffee genießen",
                description = "Gönne dir ein warmes Wohlfühl-Getränk.",
                durationMinutes = 20,
                costCaps = 25
            ),
            SelfCareReward(
                id = "default-reward-series",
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
