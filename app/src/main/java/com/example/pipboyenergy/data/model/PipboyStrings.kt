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
    val attributesTitle: String get() = if (isEnglish) "S.P.E.C.I.A.L. ATTRIBUTES" else "S.P.E.C.I.A.L.-ATTRIBUTE"
    val attributeLevel: String get() = "LVL"
    fun endRegenBonusLabel(amount: Int): String =
        if (isEnglish) "+$amount HP REGEN" else "+$amount LP-REGEN"
    fun reactorBonusLabel(amount: Int): String =
        if (isEnglish) "+$amount FOCUS XP / BLOCK" else "+$amount FOKUS-XP / BLOCK"
    val perksTitle: String get() = if (isEnglish) "PERKS & ACHIEVEMENTS" else "PERKS & ERFOLGE"
    val perkUnlocked: String get() = if (isEnglish) "UNLOCKED" else "FREI"
    val perkLocked: String get() = if (isEnglish) "LOCKED" else "GESPERRT"
    val activateProtection: String get() = if (isEnglish) "ACTIVATE PROTECTION MODE" else "SCHUTZ-MODUS AKTIVIEREN"
    val deactivateProtection: String get() = if (isEnglish) "DEACTIVATE PROTECTION MODE" else "SCHUTZ-MODUS DEAKTIVIEREN"
    val vaultImpulseTitle: String get() = if (isEnglish) "VAULT-TEC DAILY IMPULSE" else "VAULT-TEC TAGES-IMPULS"
    val vaultImpulseText: String get() = "\"${VaultQuotes.daily(isEnglish)}\""

    // Energy Check-in & Rewards
    val howMuchEnergyTitle: String get() = if (isEnglish) "HOW MUCH ENERGY DO YOU HAVE TODAY?" else "WIE VIEL ENERGIE HAST DU HEUTE?"
    val dailyCalibration: String get() = if (isEnglish) "> VAULT-TEC DAILY BIO-CALIBRATION" else "> VAULT-TEC TAGES-KALIBRIERUNG"
    val energyCheckinDesc: String get() = if (isEnglish) "Listen to your body. It is completely okay to start today at 25% or 50% LP. Your Pip-Boy will adapt to protect your energy." else "Höre auf deinen Körper. Es ist völlig in Ordnung, heute mit 25% oder 50% LP zu starten. Dein Pip-Boy schützt deine Reserven."
    fun startWithLp(lp: Int): String = if (isEnglish) "⚡ START TODAY WITH $lp LP" else "⚡ HEUTE MIT $lp LP STARTEN"
    val rewardReceivedTitle: String get() = if (isEnglish) "REWARD RECEIVED!" else "BELOHNUNG ERHALTEN!"
    val claimRewardButton: String get() = if (isEnglish) "CLAIM / OK" else "OK / EINSAMMELN"

    // Quests Screen
    val weeklyPlanner: String get() = if (isEnglish) "> WEEKLY PLANNER:" else "> WOCHENTAGS-PLANER:"
    val allDays: String get() = if (isEnglish) "ALL DAYS" else "ALLE TAGE"
    val allCategories: String get() = if (isEnglish) "ALL CATEGORIES" else "ALLE KATEGORIEN"
    val household: String get() = if (isEnglish) "HOUSEHOLD" else "HAUSHALT"
    val work: String get() = if (isEnglish) "WORK" else "ARBEIT"
    val social: String get() = if (isEnglish) "SOCIAL" else "SOZIALES"
    val addTask: String get() = if (isEnglish) "+ TASK" else "+ AUFGABE"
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
    val randomQuest: String get() = if (isEnglish) "🎲 RANDOM QUEST (5 CAPS)" else "🎲 ZUFALLS-QUEST (5 KK)"
    val randomQuestTitle: String get() = if (isEnglish) "> RANDOM SIDEQUEST" else "> ZUFALLS-QUEST"
    val randomQuestAllCategories: String get() = if (isEnglish) "ALL" else "ALLE"
    val randomQuestRoll: String get() = if (isEnglish) "ROLL (5 CAPS)" else "WÜRFELN (5 KK)"
    val randomQuestAccept: String get() = if (isEnglish) "ACCEPT" else "ANNEHMEN"
    val randomQuestReroll: String get() = if (isEnglish) "REROLL (5 CAPS)" else "NEU WÜRFELN (5 KK)"
    val randomQuestClose: String get() = if (isEnglish) "CLOSE" else "SCHLIESSEN"
    val randomQuestEmpty: String get() = if (isEnglish) "Choose a category, then press ROLL to draw a quest." else "Bereich auswählen und dann WÜRFELN drücken, um eine Quest zu ziehen."
    val tutorialTitle: String get() = if (isEnglish) "> PIP-BOY 3000 FIELD GUIDE" else "> PIP-BOY-3000-FELDHANDBUCH"
    val tutorialStepLabel: String get() = if (isEnglish) "STEP" else "SCHRITT"
    val tutorialBack: String get() = if (isEnglish) "BACK" else "ZURÜCK"
    val tutorialNext: String get() = if (isEnglish) "NEXT" else "WEITER"
    val tutorialFinish: String get() = if (isEnglish) "FINISH" else "FERTIG"
    val tutorialStart: String get() = if (isEnglish) "START TUTORIAL" else "TOUR STARTEN"
    val settingsBack: String get() = if (isEnglish) "← BACK" else "← ZURÜCK"
    val settingsGearDescription: String get() = if (isEnglish) "Open settings" else "Einstellungen öffnen"
    fun tutorialBody(step: Int): String = when (step) {
        0 -> if (isEnglish) {
            "WELCOME & BASIC PRINCIPLE: Pipboy Energy+ helps you pace daily life instead of chasing perfect streaks. Low-energy days count too — NEXT starts the tour."
        } else {
            "WILLKOMMEN & GRUNDPINZIP: Pipboy Energy+ hilft dir, deinen Alltag bewusst einzuteilen – statt perfekte Serien erzwingen zu müssen. Auch an schwachen Tagen zählt etwas. Tippe auf WEITER."
        }
        1 -> if (isEnglish) {
            "STAT – TOP BAR: Follow HP/LP and earned Bottle Caps here. The Low-Energy toggle protects your reserves; the gear opens all settings."
        } else {
            "STAT – OBERER KOPFBEREICH: Hier siehst du LP/HP und deine Kronkorken. Mit LOW-ENERGY schützt du deine Reserven; über das Zahnrad öffnest du die Einstellungen."
        }
        2 -> if (isEnglish) {
            "STAT – BODY & LOW-ENERGY MODE: Check your current health and protection status. Turn Low-Energy on when overload starts; only essential survival tasks remain."
        } else {
            "STAT – KÖRPERZUSTAND & LOW-ENERGY-MODUS: Prüfe hier deine aktuellen LP und deinen Schutzstatus. Bei Überforderung zählt nur noch das, was wirklich essenziell ist."
        }
        3 -> if (isEnglish) {
            "FOCUS – REACTOR TIMER: Choose 5, 15, or 25 minutes. It makes time visible and helps with starting paralysis; pause or stop anytime, with no HP penalty."
        } else {
            "FOKUS – REAKTOR-FOKUS-TIMER: Wähle 5, 15 oder 25 Minuten. So wird Zeit sichtbar und der Einstieg leichter; Pause oder Abbruch sind jederzeit ohne LP-Strafe möglich."
        }
        4 -> if (isEnglish) {
            "FOCUS – S.P.E.C.I.A.L. & PERKS: Quests, habits, and check-ins build STR, INT, CHA, or END XP. Milestones unlock perks and useful bonuses."
        } else {
            "FOKUS – S.P.E.C.I.A.L. & PERKS: Quests, Gewohnheiten und Check-ins stärken STR, INT, CHA oder END. Meilensteine schalten Perks und kleine Boni frei."
        }
        5 -> if (isEnglish) {
            "QUESTS – RANDOM QUEST & MOVE ASIDE: Draw a random quest for 5 Caps, or gently move one or all remaining quests to tomorrow."
        } else {
            "QUESTS – ZUFALLS-QUEST & SANFTES VERSCHIEBEN: Würfle eine Zufalls-Quest für 5 Kronkorken oder verschiebe einzelne bzw. alle offenen Aufgaben auf morgen."
        }
        6 -> if (isEnglish) {
            "QUESTS – DAY PLANNER: Plan tasks by day and split them into Micro-Steps. The live timer tracks effort; rating completion adjusts LP cost and fast-completion speed bonus."
        } else {
            "QUESTS – TAGESPLANER: Plane Aufgaben nach Tagen und teile sie in Micro-Steps. Der Live-Timer misst die Zeit; die Anstrengungs-Bewertung beeinflusst LP-Kosten und Tempo-Bonus."
        }
        7 -> if (isEnglish) {
            "DATA – MOOD & JOURNAL: Record mood, thoughts, and energy patterns. The optional log lock protects private entries."
        } else {
            "DATA – STIMMUNG & LOGBUCH: Erfasse Stimmung, Gedanken und Muster deiner Energie. Die optionalen Protokoll-Sperre schützt private Einträge."
        }
        8 -> if (isEnglish) {
            "ITEMS – CARE & REWARD: Survival Habits can regenerate HP/LP. Use breathing or grounding during overload, then spend earned Caps on guilt-free rewards."
        } else {
            "ITEMS – PFLEGE & BELOHNUNG: Überlebens-Gewohnheiten können LP/HP regenerieren. Nutze Atem- oder Erdungs-Hilfe bei Überforderung und tausche Kronkorken gegen Belohnungen."
        }
        9 -> if (isEnglish) {
            "SETTINGS – PERSONALIZE SAFELY: Change theme, language, JSON backup/restore, and crisis hotlines. Everything stays useful without added pressure."
        } else {
            "EINSTELLUNGEN – SICHER ANPASSEN: Wechsle Farben, Sprache, JSON-Backup/Import und Krisen-Hotlines. Alles bleibt ohne zusätzlichen Druck nutzbar."
        }
        10 -> if (isEnglish) {
            "YOU'RE READY: Start with the daily check-in or one tiny quest. You can restart this tour anytime from Settings."
        } else {
            "DU KANNST LOSLEGEN: Starte mit dem täglichen Check-in oder einer kleinen Quest. Diese Tour kannst du jederzeit in den Einstellungen neu starten."
        }
        else -> ""
    }

    // Time Slots & Timeline
    val timeSlotLabel: String get() = if (isEnglish) "TIME OF DAY / SLOT:" else "TAGESZEIT-SLOT:"
    val morningSlot: String get() = if (isEnglish) "MORNING" else "MORGEN"
    val afternoonSlot: String get() = if (isEnglish) "AFTERNOON" else "NACHMITTAG"
    val eveningSlot: String get() = if (isEnglish) "EVENING" else "ABEND"
    val anytimeSlot: String get() = if (isEnglish) "FLEXIBLE" else "FLEXIBEL"

    // Calendar Heatmap (DATA tab)
    val calendarTitle: String get() = if (isEnglish) "> MONTHLY ACTIVITY HEATMAP" else "> MONATS-AKTIVITÄTS-HEATMAP"
    val dayDetailsTitle: String get() = if (isEnglish) "> DAY DETAILS:" else "> TAGES-DETAILS:"
    val noActivityDay: String get() = if (isEnglish) "No recorded activity for this day." else "Keine Aktivitäten für diesen Tag erfasst."
    val addQuestFromHeatmap: String get() = if (isEnglish) "+ PLAN QUEST FOR THIS DAY" else "+ AUFGABE FÜR DIESEN TAG PLANEN"
    val toggleHeatmapWindow: String get() = if (isEnglish) "🗺️ TOGGLE MONTHLY HEATMAP" else "🗺️ MONATS-HEATMAP EIN-/AUSBLENDEN"
    val rescheduleGently: String get() = if (isEnglish) "🌙 MOVE TO TOMORROW" else "🌙 SANFT VERSCHIEBEN"
    val rescheduleAllRemaining: String get() = if (isEnglish) "🌙 MOVE REMAINING TO TOMORROW" else "🌙 REST AUF MORGEN"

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
    val every2Weeks: String get() = if (isEnglish) "Every 2 Weeks" else "Alle 2 Wochen"
    val every3Weeks: String get() = if (isEnglish) "Every 3 Weeks" else "Alle 3 Wochen"
    val every4Weeks: String get() = if (isEnglish) "Every 4 Weeks" else "Alle 4 Wochen"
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
    val completeHabit: String get() = if (isEnglish) "COMPLETE" else "ERLEDIGEN"
    val lpHealingTitle: String get() = if (isEnglish) "LP HEALING" else "LP HEILUNG"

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
    val logLockTitle: String get() = if (isEnglish) "LOG LOCK" else "LOGBUCH-SPERRE"
    val logLockDescription: String get() = if (isEnglish) "Require biometrics or your device PIN/pattern before opening the DATA tab." else "Biometrie oder Geräte-PIN/-Muster zum Öffnen des DATA-Tabs verlangen."
    val logLockEnabled: String get() = if (isEnglish) "ON" else "AN"
    val logLockDisabled: String get() = if (isEnglish) "OFF" else "AUS"
    val logLockPromptTitle: String get() = if (isEnglish) "Unlock Pip-Boy DATA" else "Pip-Boy-DATA entsperren"
    val logLockPromptSubtitle: String get() = if (isEnglish) "Authenticate to view your logbook." else "Zum Öffnen deines Logbuchs authentifizieren."
    val logLockRequired: String get() = if (isEnglish) "LOGBOOK LOCKED" else "LOGBUCH GESPERRT"
    val logLockRequiredDescription: String get() = if (isEnglish) "Authenticate to access private DATA entries." else "Authentifiziere dich, um private DATA-Einträge zu öffnen."
    val unlockLog: String get() = if (isEnglish) "UNLOCK LOGBOOK" else "LOGBUCH ENTSPERREN"
    val whatsNewTitle: String get() = if (isEnglish) "> TERMINAL UPDATE" else "> TERMINAL-UPDATE"
    val whatsNewBody: String get() = if (isEnglish) {
        "New in this version:\n• S.P.E.C.I.A.L. attribute XP and perks\n• Random daily quest and reactor static noise\n• Optional DATA log lock and local changelog"
    } else {
        "Neu in dieser Version:\n• S.P.E.C.I.A.L.-Attribut-XP und Perks\n• Zufalls-Quest und Reaktor-Funkrauschen\n• Optionale DATA-Logbuch-Sperre und lokaler Changelog"
    }
    val whatsNewDismiss: String get() = if (isEnglish) "ACKNOWLEDGE" else "BESTÄTIGEN"
    val rgbSliders: String get() = if (isEnglish) "PIP-BOY RGB COLOR SLIDERS" else "PIP-BOY RGB FARBREGLER"
    val displayColor: String get() = if (isEnglish) "DISPLAY COLOR" else "DISPLAY FARBE"
    val fontTitle: String get() = if (isEnglish) "FONT" else "SCHRIFTART"
    val fontLabel: String get() = if (isEnglish) "FONT" else "SCHRIFTART"
    val fontDescription: String get() = if (isEnglish) "Select terminal font style" else "Terminal-Schriftart auswählen"
    val textSizeTitle: String get() = if (isEnglish) "TEXT SIZE" else "SCHRIFTGRÖSSE"
    val textSizeLabel: String get() = if (isEnglish) "TEXT SIZE" else "SCHRIFTGRÖSSE"
    val textSizeDescription: String get() = if (isEnglish) "Adjust app-wide text scale" else "App-weite Textskalierung anpassen"
    val textSizePreview: String get() = if (isEnglish) "PREVIEW: VAULT-TEC TERMINAL" else "VORSCHAU: VAULT-TEC TERMINAL"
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

    // Settings Sections
    val settingsSectionAppearance: String get() = if (isEnglish) "1. APPEARANCE & READABILITY" else "1. DARSTELLUNG & LESBARKEIT"
    val settingsSectionFocus: String get() = if (isEnglish) "2. FOCUS & GAMIFICATION" else "2. FOKUS & GAMIFICATION"
    val settingsSectionData: String get() = if (isEnglish) "3. DATA & BACKUP" else "3. DATEN & BACKUP"
    val settingsSectionInfo: String get() = if (isEnglish) "4. INFO & SYSTEM" else "4. INFO & SYSTEM"
    val reopenDailyCheckin: String get() = if (isEnglish) "REOPEN DAILY ENERGY CHECK-IN" else "TÄGLICHE ENERGIE-ABFRAGE ÖFFNEN"

    // Reactor Focus Timer
    val reactorTimerTitle: String get() = if (isEnglish) "REACTOR BODY-DOUBLING TIMER" else "REAKTOR FOKUS-TIMER"
    val preset5: String get() = "5 MIN"
    val preset15: String get() = "15 MIN"
    val preset25: String get() = "25 MIN"
    val focusRunning: String get() = if (isEnglish) "REACTOR CORE ACTIVE..." else "REAKTOR KERN AKTIV..."
    val pauseOrCancel: String get() = if (isEnglish) "PAUSE / ABORT (NO PENALTY)" else "PAUSE / ABBRUCH (OHNE STRAFE)"
    val focusCompleted: String get() = if (isEnglish) "REACTOR FOCUS COMPLETED! +10 XP & +5 CAPS" else "REAKTOR-FOKUS BEENDET! +10 XP & +5 KRONKORKEN"
    val cooldownTitle: String get() = if (isEnglish) "COOLDOWN / BREAK" else "ABKÜHLPHASE / PAUSE"
    val cooldownBadge: String get() = if (isEnglish) "COOLDOWN" else "ABKÜHLUNG"
    val cooldownRunning: String get() = if (isEnglish) "COOLDOWN RUNNING..." else "ABKÜHLUNG LÄUFT..."
    val skipBreak: String get() = if (isEnglish) "SKIP BREAK" else "PAUSE ÜBERSPRINGEN"
    val autoBreakLabel: String get() = if (isEnglish) "AUTO-BREAK AFTER FOCUS" else "AUTO-PAUSE NACH FOKUS"
    val autoBreakOn: String get() = if (isEnglish) "ON" else "AN"
    val autoBreakOff: String get() = if (isEnglish) "OFF" else "AUS"

    val hackingCancel: String get() = if (isEnglish) "CANCEL / CLOSE" else "ABBRECHEN / SCHLIESSEN"
    val hackingHowTo: String get() = if (isEnglish)
        "Decode the 3 target words using the revealed letters (~20%) and tap them in the correct order. A wrong word resets the sequence."
    else
        "Entschlüssle die 3 Ziel-Wörter anhand der sichtbaren Buchstaben (ca. 20 %) und tippe sie in der richtigen Reihenfolge an. Ein falsches Wort setzt die Folge zurück."
    val hackingTimeSlow: String get() = if (isEnglish) "TIME SLOW" else "ZEITLUPE"
    val hackingScanShield: String get() = if (isEnglish) "SCANLINE SHIELD" else "SCANLINE-SCHILD"
    val hackingAutoHelp: String get() = if (isEnglish) "AUTO HELP" else "AUTO-HILFE"
    val hackingTimeSlowLegend: String get() = if (isEnglish) "Slows the countdown and grants more wrong attempts." else "Verlangsamt den Countdown und erlaubt mehr Fehlversuche."
    val hackingScanShieldLegend: String get() = if (isEnglish) "Removes symbol noise around the terminal words." else "Blendet das Symbolrauschen um die Terminal-Wörter aus."
    val hackingAutoHelpLegend: String get() = if (isEnglish) "Highlights the word currently needed in the target sequence." else "Hebt das aktuell gesuchte Wort aus der Ziel-Folge hervor."
    val hackingLegendTitle: String get() = if (isEnglish) "HACK LEGEND" else "HACK-LEGENDE"
    val hackingActive: String get() = if (isEnglish) "ACTIVE" else "AKTIV"
    val hackingCost: String get() = if (isEnglish) "Each assist costs 5 Caps." else "Jede Hilfe kostet 5 Kronkorken."
    val hackingTestFree: String get() = if (isEnglish) "TEST MODE: FREE" else "TESTMODUS: GRATIS"
    val terminalHackTesterTitle: String get() = if (isEnglish) "TERMINAL HACK TESTER" else "TERMINAL-HACK-TESTER"
    val terminalHackTesterBadge: String get() = if (isEnglish) "FREE" else "GRATIS"
    val terminalHackTesterDescription: String get() = if (isEnglish)
        "Test the reward timer minigame for free. In normal play, each assist costs 5 Caps."
    else
        "Teste das Belohnungstimer-Minigame kostenlos. Im normalen Spiel kostet jede Hilfe 5 Kronkorken."
    val terminalHackTesterButton: String get() = if (isEnglish) "TEST TERMINAL HACK" else "TERMINAL-HACK TESTEN"

    // Reactor Mode Manual
    val reactorManualTitle: String get() = if (isEnglish) "REACTOR MODE: MANUAL" else "REAKTOR-MODUS: ANLEITUNG"
    val reactorManualContent: String
        get() = if (isEnglish) {
            "What is this mode for?\nReactor Mode helps you start tasks without overwhelm, keep track of time, and protect your energy (especially helpful with ADHD).\n\nHow to use it:\n• Beat starting paralysis (5-minute rule): Pick 5 minutes when a task feels huge. Tell yourself: 'I only have to do 5 minutes — then I can stop.' Often, starting is the hardest part.\n• Fight time blindness: Clear 5, 15, or 25-minute blocks make time visible so you don't get lost.\n• Hyperfocus protection: After every block, take the 5-minute break (stand up, drink water, breathe) so you don't burn out.\n• Low-pressure rule: You can pause or abort anytime. Zero HP penalty, zero guilt."
        } else {
            "Wofür ist dieser Modus?\nDer Reaktor-Modus hilft dir, Aufgaben ohne Überforderung zu starten, die Zeit im Blick zu behalten und deine Energie zu schützen – besonders hilfreich bei ADHS.\n\nSo nutzt du ihn am besten:\n• Anfangs-Blockade lösen (5-Minuten-Regel): Wenn sich etwas riesig anfühlt, starte nur mit 5 Min. Sag dir: 'Ich mache nur 5 Minuten, danach darf ich aufhören.' Oft ist nur der Start schwer.\n• Zeitgefühl stärken: Feste Blöcke (5, 15 oder 25 Min) machen Zeit sichtbar, damit du dich nicht verlierst.\n• Hyperfokus-Schutz: Mach nach jedem Block die 5-Minuten-Pause (kurz aufstehen, Wasser trinken, durchatmen), damit du nicht ausbrennst.\n• Kein Druck: Abbrechen ist jederzeit erlaubt – kein LP-Abzug, kein schlechtes Gewissen."
        }
    val reactorManualGotIt: String get() = if (isEnglish) "GOT IT" else "VERSTANDEN"

    // Grounding Protocol
    val groundingProtocolTitle: String get() = if (isEnglish) "VAULT-TEC GROUNDING PROTOCOL" else "VAULT-TEC ERDUNGS-PROTOKOLL"
    val groundingStep5: String get() = if (isEnglish) "5 THINGS YOU CAN SEE" else "5 DINGE, DIE DU SIEHST"
    val groundingStep4: String get() = if (isEnglish) "4 THINGS YOU CAN TOUCH" else "4 DINGE, DIE DU FÜHLST"
    val groundingStep3: String get() = if (isEnglish) "3 THINGS YOU CAN HEAR" else "3 DINGE, DIE DU HÖRST"
    val groundingStep2: String get() = if (isEnglish) "2 THINGS YOU CAN SMELL" else "2 DINGE, DIE DU RIECHST"
    val groundingStep1: String get() = if (isEnglish) "1 THING YOU CAN TASTE" else "1 DING, DAS DU SCHMECKST"
    val claimStimpakHp: String get() = if (isEnglish) "CLAIM +5 LP (STIMPAK)" else "STIMPAK ANWENDEN (+5 LP)"
    val breathingPhaseInhale: String get() = if (isEnglish) "INHALE (4s)" else "EINATMEN (4s)"
    val breathingPhaseHold: String get() = if (isEnglish) "HOLD (4s)" else "HALTEN (4s)"
    val breathingPhaseExhale: String get() = if (isEnglish) "EXHALE (6s)" else "AUSATMEN (6s)"

    // Backup Import/Export
    val exportJsonButton: String get() = if (isEnglish) "EXPORT & SHARE JSON BACKUP" else "JSON EXPORTIEREN & TEILEN"
    val importJsonButton: String get() = if (isEnglish) "IMPORT JSON BACKUP" else "JSON IMPORTIEREN"
    val importSuccessTitle: String get() = if (isEnglish) "IMPORT SUCCESSFUL" else "IMPORT ERFOLGREICH"
    val importSuccessMessage: String get() = if (isEnglish) "Backup imported successfully!\nQuests: %d\nMood Logs: %d\nJournal Entries: %d" else "Backup erfolgreich importiert!\nQuests: %d\nStimmungs-Einträge: %d\nLogbuch-Einträge: %d"
    val invalidJsonFormat: String get() = if (isEnglish) "INVALID JSON BACKUP FORMAT" else "UNGÜLTIGES JSON-BACKUP FORMAT"

    // Low LP Quick Templates
    val lowLpTemplatesTitle: String get() = if (isEnglish) "SURVIVAL QUICK-TEMPLATES (LOW LP):" else "ÜBERLEBENS-SCHNELLVORLAGEN (NIEDRIGE LP):"
    val templateWater: String get() = if (isEnglish) "Drink a glass of water" else "Ein Glas Wasser trinken"
    val templateAir: String get() = if (isEnglish) "Air out room for 2 minutes" else "Kurz lüften (2 Minuten frische Luft)"
    val templateMeds: String get() = if (isEnglish) "Take medication / eat healthy snack" else "Medikamente / kleinen Snack einnehmen"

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

    // Quest Reminder Notifications
    val notificationTitle: String get() = if (isEnglish) "QUEST REMINDER" else "QUEST-ERINNERUNG"
    val notificationChannelName: String get() = if (isEnglish) "Quest Reminders" else "Quest-Erinnerungen"
    fun notificationText(openQuestCount: Int): String = if (isEnglish) {
        if (openQuestCount == 1) "You still have 1 open quest to complete."
        else "You still have $openQuestCount open quests to complete."
    } else {
        if (openQuestCount == 1) "Du hast noch 1 offene Quest zu erfüllen."
        else "Du hast noch $openQuestCount offene Quests zu erfüllen."
    }
}
