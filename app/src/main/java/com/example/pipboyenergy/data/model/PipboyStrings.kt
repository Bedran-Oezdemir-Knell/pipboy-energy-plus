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
    val staticNoiseTitle: String get() = if (isEnglish) "STATIC NOISE" else "FUNK-RAUSCHEN"
    val staticNoiseOff: String get() = if (isEnglish) "OFF" else "AUS"
    val staticNoiseQuiet: String get() = if (isEnglish) "QUIET" else "LEISE"
    val staticNoiseMedium: String get() = if (isEnglish) "MEDIUM" else "MITTEL"
    val staticNoiseUnavailable: String get() = if (isEnglish) "AUDIO OUTPUT UNAVAILABLE" else "AUDIO-AUSGABE NICHT VERFÜGBAR"
    val activateProtection: String get() = if (isEnglish) "ACTIVATE PROTECTION MODE" else "SCHUTZ-MODUS AKTIVIEREN"
    val deactivateProtection: String get() = if (isEnglish) "DEACTIVATE PROTECTION MODE" else "SCHUTZ-MODUS DEAKTIVIEREN"
    val vaultImpulseTitle: String get() = if (isEnglish) "VAULT-TEC DAILY IMPULSE" else "VAULT-TEC TAGES-IMPULS"
    val vaultImpulseText: String
        get() {
            val quotesEn = listOf(
                "\"War. War never changes. And neither does your to-do list.\"",
                "\"Vault-Tec reminder: Ignoring quests does not make them disappear.\"",
                "\"Rise and shine, Vault Dweller. The wasteland won’t clean itself.\"",
                "\"Mandatory productivity check! Have you completed at least one objective today?\"",
                "\"Another settlement needs your help… starting with your own room.\"",
                "\"Status update required. Grab a Stimpak and get moving!\"",
                "\"The Overseer is watching. Just kidding. Or am I?\"",
                "\"You're S.P.E.C.I.A.L. – act like it for the next 5 minutes.\"",
                "\"One small step out of the Vault, one giant leap for your sanity.\"",
                "\"You don’t need a Fat Man for this task. Just start.\"",
                "\"Courage isn't the absence of low LP – it's doing the quest anyway.\"",
                "\"Even a Level 1 Dweller can clear a room one item at a time.\"",
                "\"Low HP detected. Switch to survival basics and conserve your energy.\"",
                "\"Rad levels rising? Pause, hydrate, and come back tomorrow.\"",
                "\"Rest well, Dweller. Tomorrow is another day in the wasteland.\"",
                "\"Taking a break is not failing a quest. It’s smart pacing.\"",
                "\"Quest completed! Here are your bottle caps – spend them wisely.\"",
                "\"Critical hit! That task didn't stand a chance.\"",
                "\"Loot secured. You earned yourself a guilt-free reward.\"",
                "\"Democracy is non-negotiable… and so is taking care of yourself.\""
            )
            val quotesDe = listOf(
                "\"Krieg. Krieg bleibt immer gleich. Und deine To-do-Liste auch.\"",
                "\"Vault-Tec-Erinnerung: Quests zu ignorieren lässt sie nicht verschwinden.\"",
                "\"Aufstehen, Vault-Bewohner. Das Ödland räumt sich nicht von selbst auf.\"",
                "\"Pflicht-Produktivitätsprüfung! Hast du heute schon mindestens ein Ziel erfüllt?\"",
                "\"Eine weitere Siedlung braucht deine Hilfe… angefangen bei deinem eigenen Zimmer.\"",
                "\"Status-Update erforderlich. Schnapp dir ein Stimpak und leg los!\"",
                "\"Der Aufseher schaut zu. Nur Spaß. Oder etwa nicht?\"",
                "\"Du bist S.P.E.C.I.A.L. – benimm dich für die nächsten 5 Minuten auch so.\"",
                "\"Ein kleiner Schritt aus der Vault, ein großer Sprung für deinen Kopf.\"",
                "\"Du brauchst keinen Fat Man für diese Aufgabe. Fang einfach an.\"",
                "\"Mut bedeutet nicht volle LP – sondern die Quest trotzdem zu starten.\"",
                "\"Selbst ein Level-1-Bewohner schafft einen Raum Stück für Stück.\"",
                "\"Niedrige LP erkannt. Wechsel auf Überlebens-Basics und spar deine Energie.\"",
                "\"Strahlung steigt? Kurz pausieren, Wasser trinken und morgen weitermachen.\"",
                "\"Ruh dich aus, Bewohner. Morgen ist ein neuer Tag im Ödland.\"",
                "\"Eine Pause ist keine gescheiterte Quest, sondern kluges Ressourcen-Management.\"",
                "\"Quest abgeschlossen! Hier sind deine Kronkorken – gib sie weise aus.\"",
                "\"Kritischer Treffer! Diese Aufgabe hatte keine Chance.\"",
                "\"Beute gesichert. Du hast dir eine Belohnung ohne schlechtes Gewissen verdient.\"",
                "\"Demokratie ist nicht verhandelbar… und auf dich selbst zu achten auch nicht.\""
            )
            val dayOfYear = java.util.Calendar.getInstance().get(java.util.Calendar.DAY_OF_YEAR)
            val index = kotlin.math.abs(dayOfYear) % quotesEn.size
            return if (isEnglish) quotesEn[index] else quotesDe[index]
        }

    // Quests Screen
    val weeklyPlanner: String get() = if (isEnglish) "> WEEKLY PLANNER:" else "> WOCHENTAGS-PLANER:"
    val allDays: String get() = if (isEnglish) "ALL DAYS" else "ALLE TAGE"
    val allCategories: String get() = if (isEnglish) "ALL CAT." else "ALLE KAT."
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
    val tutorialSkip: String get() = if (isEnglish) "SKIP" else "ÜBERSPRINGEN"
    val tutorialNext: String get() = if (isEnglish) "NEXT" else "WEITER"
    val tutorialFinish: String get() = if (isEnglish) "FINISH" else "FERTIG"
    val tutorialStart: String get() = if (isEnglish) "START TUTORIAL" else "TOUR STARTEN"
    fun tutorialBody(step: Int): String = when (step) {
        0 -> if (isEnglish) {
            "WELCOME, DWELLER! This app helps you manage daily life without pressure — adapted to your energy. Tap NEXT for a quick tour."
        } else {
            "WILLKOMMEN, BEWOHNER! Diese App hilft dir, deinen Alltag ohne Druck zu meistern – angepasst an deine Energie. Tippe auf WEITER für eine kurze Tour."
        }
        1 -> if (isEnglish) {
            "STAT – YOUR HP & PROTECTION MODE: Track your current health points (HP). On tough days, turn on LOW ENERGY MODE so only essential survival quests count."
        } else {
            "STAT – DEINE LP & SCHUTZMODUS: Hier siehst du deine aktuellen Lebenspunkte (LP). Wenn der Tag schwer ist, aktiviere den LOW-ENERGY-MODUS: Dann zählen nur noch die wichtigsten Basis-Quests."
        }
        2 -> if (isEnglish) {
            "REACTOR MODE (FOCUS TIMER): Start a 5, 15, or 25-minute focus block with a built-in break. You can stop anytime — no HP penalty or punishment."
        } else {
            "REAKTOR-MODUS (FOKUS-TIMER): Starte einen 5-, 15- oder 25-Minuten-Fokusblock mit eingebauter Pause. Abbrechen ist jederzeit erlaubt – ohne LP-Abzug und ohne Strafe."
        }
        3 -> if (isEnglish) {
            "S.P.E.C.I.A.L. & PERKS: Every task boosts an attribute (STR = Household, INT = Work, CHA = Social, END = Self-Care). Hit milestones to unlock perks and gentle bonuses."
        } else {
            "S.P.E.C.I.A.L. & PERKS: Jede Aufgabe stärkt ein Attribut (STR = Haushalt, INT = Arbeit, CHA = Soziales, END = Self-Care). Erreiche Meilensteine, um Perks und kleine Boni freizuschalten."
        }
        4 -> if (isEnglish) {
            "QUESTS, MICRO-STEPS & RANDOM QUEST: Break tasks into tiny steps so nothing feels too big. Don't want to choose? Roll a RANDOM QUEST for 5 Bottle Caps!"
        } else {
            "QUESTS, MICRO-STEPS & ZUFALLS-QUEST: Plane Aufgaben mit kleinen Teilschritten, damit nichts zu groß wirkt. Keine Lust auf Entscheidungen? Würfle für 5 Kronkorken eine ZUFALLS-QUEST!"
        }
        5 -> if (isEnglish) {
            "DATA – YOUR LOGBOOK: Track your mood and jot down thoughts. Over time, you'll see what drains you and what restores your energy."
        } else {
            "DATA – DEIN LOGBUCH: Halte deine Stimmung und freie Gedanken fest. So erkennst du mit der Zeit, was dir Energie gibt und was dich kostet."
        }
        6 -> if (isEnglish) {
            "ITEMS – SHOP & FIRST AID: Spend earned Bottle Caps on guilt-free rewards. Feeling overwhelmed? Use the GROUNDING PROTOCOL (breathing + 5-4-3-2-1)."
        } else {
            "ITEMS – SHOP & ERSTE HILFE: Tausche verdiente Kronkorken gegen echte Belohnungen ohne schlechtes Gewissen. Bei Überforderung hilft dir das GROUNDING-PROTOKOLL (Atmen + 5-4-3-2-1)."
        }
        else -> if (isEnglish) {
            "SETT – YOUR TERMINAL: Customize colors, language (DE/EN), alerts (Overseer Protocol), or export a backup. Direct crisis hotlines are also right here. Good luck!"
        } else {
            "SETT – DEIN TERMINAL: Ändere Farbe, Sprache (DE/EN), Benachrichtigungen (Overseer Protocol) oder exportiere ein Backup. In akuten Krisen findest du hier auch direkte Hotlines. Viel Erfolg!"
        }
    }

    // Time Slots & Timeline
    val timeSlotLabel: String get() = if (isEnglish) "TIME OF DAY / SLOT:" else "TAGESZEIT-SLOT:"
    val morningSlot: String get() = if (isEnglish) "MORNING" else "MORGEN"
    val afternoonSlot: String get() = if (isEnglish) "AFTERNOON" else "NACHMITTAG"
    val eveningSlot: String get() = if (isEnglish) "EVENING" else "ABEND"
    val anytimeSlot: String get() = if (isEnglish) "FLEXIBLE" else "FLEXIBEL"

    // Routine Focus Mode
    val startRoutine: String get() = if (isEnglish) "⚡ START ROUTINE" else "⚡ ROUTINE STARTEN"
    val routineTitle: String get() = if (isEnglish) "> ROUTINE FOCUS MODE" else "> ROUTINE FOKUS-MODUS"
    val stepProgress: String get() = if (isEnglish) "STEP" else "SCHRITT"
    val stepDone: String get() = if (isEnglish) "✓ DONE" else "✓ ERLEDIGT"
    val stepSkip: String get() = if (isEnglish) "⏭️ SKIP" else "⏭️ ÜBERSPRINGEN"
    val routineFinished: String get() = if (isEnglish) "ROUTINE FINISHED!" else "ROUTINE BEENDET!"

    // Calendar Heatmap (DATA tab)
    val calendarHeatmap: String get() = if (isEnglish) "HEATMAP" else "HEATMAP"
    val calendarTitle: String get() = if (isEnglish) "> MONTHLY ACTIVITY HEATMAP" else "> MONATS-AKTIVITÄTS-HEATMAP"
    val dayDetailsTitle: String get() = if (isEnglish) "> DAY DETAILS:" else "> TAGES-DETAILS:"
    val noActivityDay: String get() = if (isEnglish) "No recorded activity for this day." else "Keine Aktivitäten für diesen Tag erfasst."
    val addQuestFromHeatmap: String get() = if (isEnglish) "+ PLAN QUEST FOR THIS DAY" else "+ AUFGABE FÜR DIESEN TAG PLANEN"
    val toggleHeatmapWindow: String get() = if (isEnglish) "🗺️ TOGGLE MONTHLY HEATMAP" else "🗺️ MONATS-HEATMAP EIN-/AUSBLENDEN"
    val arschtrittTitle: String get() = if (isEnglish) "VAULT-TEC OVERSEER PROTOCOL" else "VAULT-TEC AUFSEHER-PROTOKOLL"
    val arschtrittDesc: String get() = if (isEnglish) "Activates 3 daily in-game reminders (at 10:00, 15:00, and 18:00) if you still have pending quests." else "Aktiviert 3 tägliche In-Game-Erinnerungen (um 10:00, 15:00 und 18:00 Uhr), falls du noch offene Quests hast."
    val arschtrittEnable: String get() = if (isEnglish) "ENABLE OVERSEER PROTOCOL" else "AUFSEHER-PROTOKOLL AKTIVIEREN"
    val arschtrittDisable: String get() = if (isEnglish) "DISABLE OVERSEER PROTOCOL" else "AUFSEHER-PROTOKOLL DEAKTIVIEREN"
    val slot10Label: String get() = if (isEnglish) "10:00 AM" else "10:00 Uhr"
    val slot15Label: String get() = if (isEnglish) "03:00 PM" else "15:00 Uhr"
    val slot18Label: String get() = if (isEnglish) "06:00 PM" else "18:00 Uhr"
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

    // Reactor Focus Timer
    val reactorTimerTitle: String get() = if (isEnglish) "REACTOR BODY-DOUBLING TIMER" else "REAKTOR FOKUS-TIMER"
    val preset5: String get() = "5 MIN"
    val preset15: String get() = "15 MIN"
    val preset25: String get() = "25 MIN"
    val presetBreak: String get() = if (isEnglish) "5 MIN BREAK" else "5 MIN PAUSE"
    val focusRunning: String get() = if (isEnglish) "REACTOR CORE ACTIVE..." else "REAKTOR KERN AKTIV..."
    val pauseOrCancel: String get() = if (isEnglish) "PAUSE / ABORT (NO PENALTY)" else "PAUSE / ABBRUCH (OHNE STRAFE)"
    val focusCompleted: String get() = if (isEnglish) "REACTOR FOCUS COMPLETED! +10 XP & +5 CAPS" else "REAKTOR-FOKUS BEENDET! +10 XP & +5 KRONKORKEN"

    // Reactor Mode Manual
    val reactorManualTitle: String get() = if (isEnglish) "REACTOR MODE: MANUAL" else "REAKTOR-MODUS: ANLEITUNG"
    val reactorManualContent: String
        get() = if (isEnglish) {
            "What is this mode for?\nReactor Mode helps you break tasks into manageable focus blocks (5, 15, or 25 minutes) — without overwhelm or pressure.\n\nHow it works:\n• Pick a time block (on low energy, start with 5 min).\n• Your active quest stays in view — like a calm co-op partner.\n• Each run is followed by a short break (5 min) to protect your HP.\n• You can abort anytime: Zero HP penalty, zero guilt."
        } else {
            "Wofür ist dieser Modus?\nDer Reaktor-Modus hilft dir, Aufgaben in überschaubare Fokus-Blöcke (5, 15 oder 25 Minuten) aufzuteilen – ohne Überforderung und ohne Druck.\n\nSo funktioniert es:\n• Wähle einen Zeitblock (bei wenig Energie starte mit 5 Min).\n• Die aktive Quest bleibt im Blick – wie ein ruhiger Co-Op-Partner.\n• Nach jedem Lauf folgt eine kurze Pause (5 Min), damit deine LP nicht einbrechen.\n• Abbrechen ist jederzeit erlaubt: Kein LP-Abzug, keine Strafe."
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
}
