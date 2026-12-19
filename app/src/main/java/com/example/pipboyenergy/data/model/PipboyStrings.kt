package com.example.pipboyenergy.data.model

data class PipboyStrings(val isEnglish: Boolean, val country: String = "DE") {
    // Header & Tabs
    val pipboyTitle: String get() = "PIP-BOY 3000"
    val lowEnergyOn: String get() = if (isEnglish) "⚡ LOW ENERGY: ON" else "⚡ LOW ENERGY: AN"
    val lowEnergyOff: String get() = if (isEnglish) "⚡ LOW ENERGY: OFF" else "⚡ LOW ENERGY: AUS"
    val lowEnergyNotice: String get() = if (isEnglish) "⚡ LOW ENERGY MODE: Only essential emergency steps are shown. Take it easy!" else "⚡ LOW ENERGY MODUS: Es werden nur essenzielle Notfall-Schritte angezeigt. Keine Hektik!"
    val hp: String get() = "HP"
    val ap: String get() = "AP"
    val lvlLabel: String get() = "XP"
    val capsHeader: String get() = if (isEnglish) "CAPS" else "KRONKORKEN"
    val capsUnit: String get() = if (isEnglish) "CAPS" else "KRONKORKEN"

    val tabStat: String get() = "STAT"
    val tabQuests: String get() = "QUESTS"
    val tabData: String get() = "DATA"
    val tabItems: String get() = "ITEMS"
    val tabSettings: String get() = if (isEnglish) "SETT" else "EINST"

    val hpLabel: String get() = if (isEnglish) "HP" else "LP"
    val apLabel: String get() = "AP"
    val lvl: String get() = "LVL"

    // Stat Screen
    val bodyCondition: String get() = if (isEnglish) "BODY CONDITION" else "KÖRPER ZUSTAND"
    val lifePointsTitle: String get() = if (isEnglish) "LIFE POINTS" else "LEBENSPUNKTE"
    val lifePointsDesc: String get() = if (isEnglish) "Your life points (LP) decrease automatically when you complete tasks. They reset to 100% automatically each new day or can be regenerated in the ITEMS tab." else "Deine Lebenspunkte (LP) sinken automatisch, wenn du Aufgaben erledigst. Sie werden an jedem neuen Tag automatisch auf 100% zurückgesetzt oder über den ITEMS-Tab regeneriert."
    val lowEnergyTitle: String get() = if (isEnglish) "LOW ENERGY MODE" else "LOW ENERGY MODUS"
    val lowEnergyDesc: String get() = if (isEnglish) "During high overload, this mode protects your reserves by hiding non-essential tasks and focusing only on survival steps." else "Bei hoher Überforderung schützt dieser Modus deine Reserven. Er blendet nicht-essenzielle Aufgaben aus und fokussiert dich auf reine Überlebens-Schritte."
    val activateProtection: String get() = if (isEnglish) "ACTIVATE PROTECTION MODE" else "SCHUTZ-MODUS AKTIVIEREN"
    val deactivateProtection: String get() = if (isEnglish) "DEACTIVATE PROTECTION MODE" else "SCHUTZ-MODUS DEAKTIVIEREN"
    val vaultImpulseTitle: String get() = if (isEnglish) "VAULT-TEC DAILY IMPULSE" else "VAULT-TEC TAGES-IMPULS"
    val vaultImpulseText: String get() = if (isEnglish) "\"A small step today is more valuable than ten steps you forced yourself to take. You are safe, you are good enough, and your Pip-Boy is with you.\"" else "\"Ein kleiner Schritt heute ist wertvoller als zehn Schritte, die du dir erzwungen hättest. Du bist sicher, du bist gut genug, und dein Pip-Boy begleitet dich.\""

    // Quests Screen
    val weeklyPlanner: String get() = if (isEnglish) "> WEEKLY PLANNER:" else "> WOCHENTAGS-PLANER:"
    val allDays: String get() = if (isEnglish) "ALL DAYS" else "ALLE TAGE"
    val allCategories: String get() = if (isEnglish) "ALL CAT." else "ALLE KAT."
    val household: String get() = if (isEnglish) "HOUSEHOLD" else "HAUSHALT"
    val work: String get() = if (isEnglish) "WORK" else "ARBEIT"
    val social: String get() = if (isEnglish) "SOCIAL" else "SOZIALES"
    val addTask: String get() = "+ TASK"
    val startTimer: String get() = if (isEnglish) "START TIMER" else "TIMER STARTEN"
    val stopTimer: String get() = if (isEnglish) "STOPP" else "STOPP"
    val pause: String get() = if (isEnglish) "PAUSE" else "PAUSE"
    val resume: String get() = if (isEnglish) "RESUME" else "FORTSETZEN"
    val completed: String get() = if (isEnglish) "✓ COMPLETED" else "✓ ERLEDIGT"
    val delete: String get() = if (isEnglish) "[ DELETE ]" else "[ LÖSCHEN ]"
    val showMicroSteps: String get() = if (isEnglish) "SHOW MICRO-STEPS" else "TEILSCHRITTE ANZEIGEN"
    val hideCompleted: String get() = if (isEnglish) "COMPLETED HIDDEN" else "ERLEDIGTE VERSTECKT"
    val showCompleted: String get() = if (isEnglish) "✓ COMPLETED" else "✓ ERLEDIGTE"
    val noQuestsFilter: String get() = if (isEnglish) "No quests found for this filter." else "Keine Aufgaben für diesen Filter vorhanden."
    val allQuestsDone: String get() = if (isEnglish) "All planned quests completed! Completed ones are hidden." else "Alle geplanten Aufgaben erledigt! Erledigte sind ausgeblendet."

    // Effort Rating Dialog
    val rateEffortTitle: String get() = if (isEnglish) "> RATE EFFORT" else "> ANSTRENGUNG BEWERTEN"
    val rateEffortPrompt: String get() = if (isEnglish) "How strenuous was this for you?" else "Wie anstrengend war es für dich?"
    val calculatedLpDamage: String get() = if (isEnglish) "CALCULATED LP DAMAGE" else "BERECHNETER LP-ABZUG"
    val rewardEarned: String get() = if (isEnglish) "REWARD" else "GEWINN"
    val cancel: String get() = if (isEnglish) "CANCEL" else "ABBRECHEN"
    val finishAndEarn: String get() = if (isEnglish) "COMPLETE & EARN" else "ABSCHLIESSEN"

    // Add Quest Dialog
    val addNewQuestTitle: String get() = if (isEnglish) "> PLAN NEW QUEST" else "> NEUE AUFGABE PLANEN"
    val titleLabel: String get() = if (isEnglish) "Title (e.g. Vacuum / Mails)" else "Titel (z.B. Staubsaugen / Mails)"
    val descLabel: String get() = if (isEnglish) "Description (optional)" else "Beschreibung (optional)"
    val durationLabel: String get() = if (isEnglish) "Duration in minutes (e.g. 15, 120)" else "Geplante Dauer in Minuten (z.B. 15, 120)"
    val categoryLabel: String get() = if (isEnglish) "CATEGORY:" else "KATEGORIE:"
    val socialFactor: String get() = if (isEnglish) "SOCIAL FACTOR" else "SOZIALER FAKTOR"
    val daysLabel: String get() = if (isEnglish) "DAYS OF WEEK (MULTI-SELECT):" else "WOCHENTAGE (MULTI-SELECT):"
    val daily: String get() = if (isEnglish) "DAILY" else "TÄGLICH"
    val intervalLabel: String get() = if (isEnglish) "REPEAT INTERVAL:" else "WIEDERHOLUNGS-INTERVALL:"
    val everyWeek: String get() = if (isEnglish) "1x Week" else "1x Woche"
    val every2Weeks: String get() = if (isEnglish) "Every 2 w" else "Alle 2 w"
    val every3Weeks: String get() = if (isEnglish) "Every 3 w" else "Alle 3 w"
    val every4Weeks: String get() = if (isEnglish) "Every 4 w" else "Alle 4 w"
    val protectionModeStatus: String get() = if (isEnglish) "PROTECTION MODE / LOW-ENERGY STATUS:" else "SCHUTZ-MODUS / LOW-ENERGY STATUS:"
    val essentialBadge: String get() = if (isEnglish) "ESSENTIAL (Visible in Protection Mode)" else "ESSENZIELL (Bleibt im Schutz-Modus sichtbar)"
    val optionalBadge: String get() = if (isEnglish) "OPTIONAL (Hidden in Protection Mode)" else "OPTIONAL (Wird im Schutz-Modus ausgeblendet)"
    val microStepsLabel: String get() = if (isEnglish) "MICRO-STEPS (SUB-STEPS):" else "MICRO-STEPS (TEILSCHRITTE):"
    val step1: String get() = if (isEnglish) "Step 1 (optional)" else "Schritt 1 (optional)"
    val step2: String get() = if (isEnglish) "Step 2 (optional)" else "Schritt 2 (optional)"
    val save: String get() = if (isEnglish) "SAVE" else "SPEICHERN"

    // Data Screen
    val moodProtocol: String get() = if (isEnglish) "MOOD PROTOCOL" else "STIMMUNGS-PROTOKOLL"
    val terminalLog: String get() = if (isEnglish) "TERMINAL LOG" else "TERMINAL LOGBUCH"
    val recordWellbeing: String get() = if (isEnglish) "RECORD TODAY'S WELLBEING" else "HEUTIGES BEFINDEN PROTOKOLLIEREN"
    val selectStatePrompt: String get() = if (isEnglish) "Select your perceived state for the Vault protocol:" else "Wähle deinen gefühlten Zustand für das Vault-Protokoll:"
    val shortNote: String get() = if (isEnglish) "Short note (optional)" else "Kurze Notiz (optional)"
    val saveEntry: String get() = if (isEnglish) "SAVE ENTRY" else "EINTRAG SPEICHERN"
    val pastProtocols: String get() = if (isEnglish) "> PAST PROTOCOLS:" else "> VERGANGENE PROTOKOLLE:"
    val wellbeingState: String get() = if (isEnglish) "State" else "Zustand"
    val terminalThoughts: String get() = if (isEnglish) "TERMINAL THOUGHTS LOG" else "TERMINAL GEDANKEN-LOG"
    val journalPlaceholder: String get() = if (isEnglish) "Write down free thoughts, worries or gratitude..." else "Freie Gedanken, Sorgen oder Dankbarkeit aufschreiben..."
    val saveJournal: String get() = if (isEnglish) "SAVE JOURNAL ENTRY" else "LOGBUCH-EINTRAG SPEICHERN"

    // Items Screen
    val survivalAndRelief: String get() = if (isEnglish) "SURVIVAL & RELIEF" else "ÜBERLEBEN & ENTLASTUNG"
    val shopTab: String get() = if (isEnglish) "CAPS SHOP" else "KRONKORKEN SHOP"
    val survivalHabitsTitle: String get() = if (isEnglish) "SURVIVAL HABITS:" else "ÜBERLEBENS-GEWOHNHEITEN:"
    val healthBadge: String get() = if (isEnglish) "HEALTH" else "GESUNDHEIT"
    val addHabit: String get() = if (isEnglish) "+ HABIT" else "+ GEWOHNHEIT"
    val survivalHabitsDesc: String get() = if (isEnglish) "These small basic needs do your body good and regenerate your life points (LP):" else "Diese kleinen Grundbedürfnisse tun deinem Körper gut und regenerieren deine Lebenspunkte (LP):"
    val stimpakBreathing: String get() = if (isEnglish) "STIMPAK: BREATHING GUIDE" else "STIMPAK: ATEM-ÜBUNG"
    val sosRelief: String get() = if (isEnglish) "SOS RELIEF" else "SOS ENTLASTUNG"
    val radawayGrounding: String get() = if (isEnglish) "RADAWAY: 5-4-3-2-1 GROUNDING" else "RADAWAY: 5-4-3-2-1 ERDUNG"
    val antiPanic: String get() = if (isEnglish) "ANTI-PANIC" else "ANTI-PANIK"
    val capsAccount: String get() = if (isEnglish) "CAPS ACCOUNT" else "KRONKORKEN KONTO"
    val capsShopDesc: String get() = if (isEnglish) "Reward yourself for holding through! Exchange your earned caps for small self-care rewards." else "Belohne dich für dein Durchhalten! Tausche deine verdienten Kronkorken gegen kleine Wohlfühl-Belohnungen ein."
    val addReward: String get() = if (isEnglish) "+ REWARD" else "+ BELOHNUNG"
    val rewardDuration: String get() = if (isEnglish) "Reward duration:" else "Belohnungs-Dauer:"
    val redeemFor: String get() = if (isEnglish) "REDEEM FOR" else "FÜR"
    val notEnoughCaps: String get() = if (isEnglish) "NOT ENOUGH CAPS" else "NICHT GENUG KRONKORKEN"
    val redeemed: String get() = if (isEnglish) "✓ REDEEMED" else "✓ EINGELÖST"

    // Add Habit / Reward Dialogs
    val newHabitTitle: String get() = if (isEnglish) "> CREATE NEW HABIT" else "> NEUE GEWOHNHEIT ERSTELLEN"
    val habitName: String get() = if (isEnglish) "Habit (e.g. Take a walk)" else "Gewohnheit (z.B. Spazieren gehen)"
    val lpRegenLabel: String get() = if (isEnglish) "LP Regeneration (e.g. 15)" else "LP Regeneration (z.B. 15)"
    val newRewardTitle: String get() = if (isEnglish) "> CREATE NEW REWARD" else "> NEUE BELOHNUNG ERSTELLEN"
    val rewardName: String get() = if (isEnglish) "Reward (e.g. Favorite snack)" else "Belohnung (z.B. Lieblingssnack)"
    val rewardDurationMin: String get() = if (isEnglish) "Duration in minutes (e.g. 5, 26, 54)" else "Dauer in Minuten (z.B. 5, 26, 54)"
    val capsCost: String get() = if (isEnglish) "Caps Cost (e.g. 25)" else "Kronkorken Kosten (z.B. 25)"

    // Settings Screen
    val languageToggle: String get() = if (isEnglish) "LANGUAGE: ENGLISH 🇬🇧" else "SPRACHE: DEUTSCH 🇩🇪"
    val rgbSliders: String get() = if (isEnglish) "PIP-BOY RGB COLOR SLIDERS" else "PIP-BOY RGB FARBREGLER"
    val displayColor: String get() = if (isEnglish) "DISPLAY COLOR" else "DISPLAY FARBE"
    val rgbDesc: String get() = if (isEnglish) "Green is the standard color. You can set your own Pip-Boy phosphor color using the RGB sliders and save it here:" else "Grün ist die Standard-Farbe. Du kannst deine eigene Pip-Boy Phosphor-Farbe über die RGB-Regler einstellen und hier speichern:"
    val colorPreview: String get() = if (isEnglish) "COLOR PREVIEW" else "FARB-VORSCHAU"
    val redColor: String get() = if (isEnglish) "RED (R):" else "ROT (R):"
    val greenColor: String get() = if (isEnglish) "GREEN (G):" else "GRÜN (G):"
    val blueColor: String get() = if (isEnglish) "BLUE (B):" else "BLAU (B):"
    val saveColor: String get() = if (isEnglish) "SAVE COLOR" else "FARBE SPEICHERN"
    val standards: String get() = if (isEnglish) "STANDARDS" else "STANDARDS"
    val profileTitle: String get() = if (isEnglish) "VAULT DWELLER PROFILE" else "VAULT-BEWOHNER PROFIL"
    val userBadge: String get() = if (isEnglish) "USER" else "BENUTZER"
    val userNameLabel: String get() = if (isEnglish) "Your Name / Alias" else "Dein Name / Alias"
    val vaultNumLabel: String get() = if (isEnglish) "Your Vault Number (e.g. Vault 101)" else "Deine Vault Nummer (z.B. Vault 101)"
    val emergencyHotlines: String get() = if (isEnglish) "CRISIS HELP & DEPRESSION HOTLINES" else "KRISENHILFE & DEPRESSIONS-HOTLINES"
    val free247: String get() = if (isEnglish) "24/7 FREE" else "24/7 KOSTENFREI"
    val emergencyDesc: String get() = if (isEnglish) "You are not alone. If the pressure gets too high or you need someone to talk to, tap a number to call directly:" else "Du bist nicht allein. Wenn der Druck zu groß wird oder du jemanden zum Reden brauchst, klicke auf eine Nummer, um direkt anzurufen:"
    val logoutButton: String get() = if (isEnglish) "LOGOUT (TO LOGIN)" else "ABMELDEN (ZUM LOGIN)"
    val clearDataButton: String get() = if (isEnglish) "⚠️ DELETE ALL DATA & RESET" else "⚠️ ALLE DATEN LÖSCHEN & RESET"

    // Country Specific Hotlines
    val hotline1Name: String
        get() = when (country) {
            "UK" -> "Samaritans"
            "US" -> "Suicide & Crisis Lifeline"
            else -> "Telefonseelsorge"
        }
    val hotline1Display: String
        get() = when (country) {
            "UK" -> "SAMARITANS (116 123)"
            "US" -> "SUICIDE & CRISIS LIFELINE (988)"
            else -> "TELEFONSEELSORGE (0800 111 0 111)"
        }
    val hotline1Number: String
        get() = when (country) {
            "UK" -> "116123"
            "US" -> "988"
            else -> "08001110111"
        }

    val hotline2Name: String
        get() = when (country) {
            "UK" -> "NHS Mental Health"
            "US" -> "Crisis Text Line"
            else -> "Info-Telefon Depression"
        }
    val hotline2Display: String
        get() = when (country) {
            "UK" -> "NHS MENTAL HEALTH (111)"
            "US" -> "CRISIS TEXT LINE (TEXT HOME TO 741741)"
            else -> "INFO-TELEFON DEPRESSION (0800 33 44 533)"
        }
    val hotline2Number: String
        get() = when (country) {
            "UK" -> "111"
            "US" -> "741741"
            else -> "08003344533"
        }

    val hotline3Name: String
        get() = when (country) {
            "UK" -> "Childline"
            "US" -> "Veterans Crisis Line"
            else -> "Nummer gegen Kummer"
        }
    val hotline3Display: String
        get() = when (country) {
            "UK" -> "CHILDLINE (0800 1111)"
            "US" -> "VETERANS CRISIS LINE (988 PRESS 1)"
            else -> "NUMMER GEGEN KUMMER (116 111)"
        }
    val hotline3Number: String
        get() = when (country) {
            "UK" -> "08001111"
            "US" -> "988"
            else -> "116111"
        }

    val emergencyDisplay: String
        get() = when (country) {
            "UK" -> "🚨 EMERGENCY (999)"
            "US" -> "🚨 EMERGENCY (911)"
            else -> "🚨 NOTRUF ANRUFEN (112)"
        }
    val emergencyNumber: String
        get() = when (country) {
            "UK" -> "999"
            "US" -> "911"
            else -> "112"
        }

    // Login Dialog
    val loginTitle: String get() = if (isEnglish) "> VAULT-TEC TERMINAL LOGIN" else "> VAULT-TEC TERMINAL LOGIN"
    val loginDesc: String get() = if (isEnglish) "Welcome to Pip-Boy 3000! Log in with your resident name, vault number, and region to start your survival system." else "Willkommen im Pip-Boy 3000! Melde dich mit deinem Bewohner-Namen, deiner Vault-Nummer und deinem Land an, um dein Überlebens-System zu starten."
    val loginButton: String get() = if (isEnglish) "INITIALIZE SYSTEM & LOGIN" else "SYSTEM INITIALISIEREN & ANMELDEN"
}
