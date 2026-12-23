package com.example.pipboyenergy.data.model

val PIPBOY_PERK_CATALOG = listOf(
    // 1-10
    Perk("first_quest", "ERSTER SCHRITT", "FIRST STEP", "Schließe eine Quest ab.", "Complete a quest.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Stimpak", itemRewardTitleEn = "Stimpak"),
    Perk("daily_checkin", "STATUS GEPRÜFT", "STATUS CHECKED", "Bestätige deinen täglichen Check-in.", "Complete a daily check-in.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Aufbereitetes Wasser", itemRewardTitleEn = "Purified Water"),
    Perk("first_reward", "GUT VERSORGT", "WELL SUPPLIED", "Löse deine erste Belohnung ein.", "Claim your first reward.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Nuka-Cola", itemRewardTitleEn = "Nuka-Cola"),
    Perk("level_five", "ERFAHRENER BEWOHNER", "SEASONED DWELLER", "Erreiche Level 5.", "Reach level 5.", PerkCondition.LEVEL_FIVE_REACHED, itemRewardTitleDe = "Vault-Löffel", itemRewardTitleEn = "Vault Spoon"),
    Perk("str_level_three", "KRAFTPAKET", "POWERHOUSE", "Erreiche STR-Level 3.", "Reach STR level 3.", PerkCondition.STR_LEVEL_THREE, itemRewardTitleDe = "Buffout", itemRewardTitleEn = "Buffout"),
    Perk("int_level_three", "TAKTIKER", "TACTICIAN", "Erreiche INT-Level 3.", "Reach INT level 3.", PerkCondition.INT_LEVEL_THREE, itemRewardTitleDe = "Mentats", itemRewardTitleEn = "Mentats"),
    Perk("cha_level_three", "DIPLOMAT", "DIPLOMAT", "Erreiche CHA-Level 3.", "Reach CHA level 3.", PerkCondition.CHA_LEVEL_THREE, itemRewardTitleDe = "Daytripper", itemRewardTitleEn = "Daytripper"),
    Perk("end_level_three", "ÜBERLEBENSKÜNSTLER", "SURVIVOR", "Erreiche END-Level 3.", "Reach END level 3.", PerkCondition.END_LEVEL_THREE, itemRewardTitleDe = "RadAway", itemRewardTitleEn = "RadAway"),
    Perk("action_boy", "ACTION BOY/GIRL", "ACTION BOY/GIRL", "Erledige 5 Quests.", "Complete 5 quests.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Nuka-Quantum", itemRewardTitleEn = "Nuka-Quantum"),
    Perk("level_ten", "VAULT-LEGENDE", "VAULT LEGEND", "Erreiche Level 10.", "Reach level 10.", PerkCondition.LEVEL_TEN_REACHED, itemRewardTitleDe = "Wackelkopf: Ausdauer", itemRewardTitleEn = "Bobblehead: Endurance"),

    // 11-20
    Perk("caps_collector", "KRONKORKEN-SAMMLER", "CAP COLLECTOR", "Verdiene 100 Kronkorken.", "Earn 100 caps.", PerkCondition.CAPS_EARNED_100, itemRewardTitleDe = "Glückskronkorken", itemRewardTitleEn = "Lucky Cap"),
    Perk("mood_master", "EMOTIONALER KOMPASS", "EMOTIONAL COMPASS", "Erfasse deine Stimmung.", "Log your mood.", PerkCondition.MOOD_LOGGED, itemRewardTitleDe = "Entspannungs-Tee", itemRewardTitleEn = "Relaxing Tea"),
    Perk("logbook_writer", "LOGBUCH-SCHREIBER", "LOGBOOK WRITER", "Schreibe einen Tagebucheintrag.", "Write a journal entry.", PerkCondition.JOURNAL_WRITTEN, itemRewardTitleDe = "Pip-Boy Notizbuch", itemRewardTitleEn = "Pip-Boy Notebook"),
    Perk("stimpak_pro", "SANETÄTER", "MEDIC", "Nutze das Stimpak zur Atemübung.", "Use Stimpak breathing exercise.", PerkCondition.STIMPAK_USED, itemRewardTitleDe = "Erste-Hilfe-Set", itemRewardTitleEn = "First Aid Kit"),
    Perk("radaway_guru", "STRAHLENSCHUTZ", "RADIATION SHIELD", "Nutze RadAway zur Erdung.", "Use RadAway grounding tool.", PerkCondition.RADAWAY_USED, itemRewardTitleDe = "Rad-X", itemRewardTitleEn = "Rad-X"),
    Perk("scrapper", "SCHROTT-SAMMLER", "SCRAPPER", "Führe tägliche Routinen aus.", "Maintain daily routines.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Zahnrad-Sammlung", itemRewardTitleEn = "Gear Collection"),
    Perk("mysterious_stranger", "MYSTERIÖSER FREMDER", "MYSTERIOUS STRANGER", "Erfülle eine zufällige Quest.", "Complete a random quest.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Trenchcoat-Button", itemRewardTitleEn = "Trenchcoat Pin"),
    Perk("local_leader", "ANFÜHRER DER SIEDLUNG", "LOCAL LEADER", "Erreiche CHA-Level 5.", "Reach CHA level 5.", PerkCondition.CHA_LEVEL_THREE, itemRewardTitleDe = "Megafon", itemRewardTitleEn = "Megaphone"),
    Perk("solar_powered", "SOLAR-ENERGIE", "SOLAR POWERED", "Starte den Tag mit 100% LP.", "Start the day with 100% LP.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Solar-Zelle", itemRewardTitleEn = "Solar Cell"),
    Perk("lead_belly", "BLEIMAGEN", "LEAD BELLY", "Regeneriere LP im Überlebens-Tab.", "Regenerate LP in Items tab.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Cram-Konserve", itemRewardTitleEn = "Cram Can"),

    // 21-30
    Perk("iron_fist", "EISERNE FAUST", "IRON FIST", "Trainiere deine Stärke.", "Train your Strength.", PerkCondition.STR_LEVEL_THREE, itemRewardTitleDe = "Hantel-Grip", itemRewardTitleEn = "Dumbbell Grip"),
    Perk("armorer", "RÜSTUNGSBAUER", "ARMORER", "Schütze deine Energie im Low-Energy-Modus.", "Protect energy in Low Energy Mode.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Leder-Brustschutz", itemRewardTitleEn = "Leather Chestpiece"),
    Perk("blacksmith", "SCHMIED", "BLACKSMITH", "Schließe 3 Haushalts-Quests ab.", "Complete 3 household quests.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Werkzeugkasten", itemRewardTitleEn = "Toolbox"),
    Perk("heavy_gunner", "SCHWERES GESCHÜTZ", "HEAVY GUNNER", "Schließe eine lange Quest ab.", "Complete a long quest.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Ölkanne", itemRewardTitleEn = "Oil Can"),
    Perk("science_expert", "WISSENSCHAFTLER", "SCIENCE EXPERT", "Steigere dein INT-Level.", "Increase your INT level.", PerkCondition.INT_LEVEL_THREE, itemRewardTitleDe = "Reagenzglas", itemRewardTitleEn = "Test Tube"),
    Perk("hacker", "TERMINAL-HACKER", "TERMINAL HACKER", "Löse ein Terminal-Minigame.", "Solve a terminal minigame.", PerkCondition.GENERAL_ACHIEVEMENT, itemRewardTitleDe = "Holoband", itemRewardTitleEn = "Holotape"),
    Perk("locksmith", "SCHLOSSKNACKER", "LOCKSMITH", "Schalte ein geheimes Feature frei.", "Unlock a feature.", PerkCondition.LEVEL_FIVE_REACHED, itemRewardTitleDe = "Dietrich-Set", itemRewardTitleEn = "Bobby Pin Set"),
    Perk("demolition_expert", "SPRENGMEISTER", "DEMOLITION EXPERT", "Baue viel Energie ab.", "Release energy built up.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Feuerwerk", itemRewardTitleEn = "Fireworks"),
    Perk("night_person", "NACHTEULE", "NIGHT PERSON", "Erfasse einen Abend-Eintrag.", "Log an evening entry.", PerkCondition.MOOD_LOGGED, itemRewardTitleDe = "Nachtsicht-Brille", itemRewardTitleEn = "Night Vision Goggles"),
    Perk("radiant_dweller", "STRAHLENDER BEWOHNER", "RADIANT DWELLER", "Regeneriere über 50 LP.", "Regenerate over 50 LP.", PerkCondition.RADAWAY_USED, itemRewardTitleDe = "Nuka-Shine", itemRewardTitleEn = "Nuka-Shine"),

    // 31-40
    Perk("fortune_finder", "SCHATZSUCHER", "FORTUNE FINDER", "Sammle 200 Kronkorken.", "Collect 200 caps.", PerkCondition.CAPS_EARNED_100, itemRewardTitleDe = "Kronkorken-Beutel", itemRewardTitleEn = "Cap Pouch"),
    Perk("scrounger", "SPARSCHWEIN-SAMMLER", "SCROUNGER", "Spare Kronkorken an.", "Save up caps.", PerkCondition.CAPS_EARNED_100, itemRewardTitleDe = "Sparschwein", itemRewardTitleEn = "Piggy Bank"),
    Perk("blitz", "BLITZSCHNELLE REAKTION", "BLITZ SPEED", "Schließe eine Quest vorzeitig ab.", "Complete a quest quickly.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Stoppuhr", itemRewardTitleEn = "Stopwatch"),
    Perk("ninja", "NINJA", "NINJA", "Erledige 3 feine Teilschritte.", "Complete 3 micro-steps.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Schatten-Kapuze", itemRewardTitleEn = "Shadow Hood"),
    Perk("mister_sandman", "SANDMANN", "MISTER SANDMAN", "Mache eine Erholungspause.", "Take a restful break.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Kissen-Set", itemRewardTitleEn = "Pillow Set"),
    Perk("moving_target", "BEWEGLICHES ZIEL", "MOVING TARGET", "Halte deine Tages-LP stabil.", "Keep daily LP steady.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Schweißband", itemRewardTitleEn = "Sweatband"),
    Perk("quick_hands", "SCHNELLE HÄNDE", "QUICK HANDS", "Löse eine Belohnung blitzschnell ein.", "Claim a reward instantly.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Fingerlose Handschuhe", itemRewardTitleEn = "Fingerless Gloves"),
    Perk("party_boy", "PARTYLÖWE", "PARTY BOY/GIRL", "Erreiche CHA-Level 4.", "Reach CHA level 4.", PerkCondition.CHA_LEVEL_THREE, itemRewardTitleDe = "Konfetti-Kanone", itemRewardTitleEn = "Confetti Cannon"),
    Perk("lone_wanderer", "EINSAMER WANDERER", "LONE WANDERER", "Schließe eine Fokus-Session ab.", "Complete a focus session.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Wanderstock", itemRewardTitleEn = "Walking Stick"),
    Perk("attack_dog", "TREUER BEGLEITER", "FAITHFUL COMPANION", "Dogmeat hilft im Ödland.", "Dogmeat helps in the wasteland.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Hunde-Bandana", itemRewardTitleEn = "Dog Bandana"),

    // 41-50
    Perk("commando", "KOMMANDO", "COMMANDO", "Erledige 10 Quests.", "Complete 10 quests.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Kommando-Helm", itemRewardTitleEn = "Commando Helmet"),
    Perk("rifleman", "SCHARFSCHÜTZE", "RIFLEMAN", "Fokussiere dich 25 Minuten.", "Focus for 25 minutes.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Fernglas", itemRewardTitleEn = "Binoculars"),
    Perk("gunslinger", "REVOLVERHELD", "GUNSLINGER", "Reagiere schnell auf Aufgaben.", "React quickly to tasks.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Leder-Holster", itemRewardTitleEn = "Leather Holster"),
    Perk("basher", "DURCHSCHLAGEKRAFT", "BASHER", "Erhöhe deine STR auf Level 4.", "Increase Strength to Level 4.", PerkCondition.STR_LEVEL_THREE, itemRewardTitleDe = "Boxhandschuhe", itemRewardTitleEn = "Boxing Gloves"),
    Perk("big_leagues", "PROFI-LIGA", "BIG LEAGUES", "Erreiche Level 7.", "Reach level 7.", PerkCondition.LEVEL_FIVE_REACHED, itemRewardTitleDe = "Baseball-Schläger", itemRewardTitleEn = "Baseball Bat"),
    Perk("toughness", "ABGEHÄRTET", "TOUGHNESS", "Starte 3 Tage in Folge den Check-in.", "Complete 3 daily check-ins.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Kevlar-Weste", itemRewardTitleEn = "Kevlar Vest"),
    Perk("life_giver", "LEBENSBRUNNEN", "LIFE GIVER", "Generiere 100 LP insgesamt.", "Generate 100 LP total.", PerkCondition.STIMPAK_USED, itemRewardTitleDe = "Infusions-Beutel", itemRewardTitleEn = "IV Bag"),
    Perk("chem_resistant", "GIFT-RESISTENZ", "CHEM RESISTANT", "Entschärfe Stress durch Atemübungen.", "De-stress with breathing exercises.", PerkCondition.STIMPAK_USED, itemRewardTitleDe = "Filter-Maske", itemRewardTitleEn = "Filter Mask"),
    Perk("aquaboy", "WASSERRATTE", "AQUABOY/AQUAGIRL", "Trinke genug Wasser heute.", "Drink enough water today.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Vault-Feldflasche", itemRewardTitleEn = "Vault Canteen"),
    Perk("rad_resistance", "STRAHLEN-IMMUNITÄT", "RAD RESISTANCE", "Nutze Erdung bei Stress.", "Use grounding during stress.", PerkCondition.RADAWAY_USED, itemRewardTitleDe = "Geigerzähler", itemRewardTitleEn = "Geiger Counter"),

    // 51-60
    Perk("adamantium_skeleton", "ADAMANTIUM-SKELETT", "ADAMANTIUM SKELETON", "Schütze deine Knochen im Alltag.", "Protect your bones in daily life.", PerkCondition.END_LEVEL_THREE, itemRewardTitleDe = "Calcium-Tabletten", itemRewardTitleEn = "Calcium Tablets"),
    Perk("cannibal", "KULINARIK-MEISTER", "CULINARY MASTER", "Gönne dir ein deftiges Essen.", "Treat yourself to a meal.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Salisbury Steak", itemRewardTitleEn = "Salisbury Steak"),
    Perk("ghoulish", "MUTANTEN-KRAFT", "GHOULISH POWER", "Wandle Stress in Energie um.", "Convert stress into energy.", PerkCondition.RADAWAY_USED, itemRewardTitleDe = "Gamma-Serum", itemRewardTitleEn = "Gamma Serum"),
    Perk("solar_flare", "SONNENSTRAHL", "SOLAR FLARE", "Absolviere den Morgen-Check-in.", "Complete morning check-in.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Sonnenbrille", itemRewardTitleEn = "Sunglasses"),
    Perk("idiot_savant", "INSPIRIERTER INSIDER", "IDIOT SAVANT", "Erhalte zufällige Bonus-XP.", "Gain random bonus XP.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Glücksbringer", itemRewardTitleEn = "Lucky Charm"),
    Perk("cap_collector_ii", "GROSSINVESTOR", "BIG INVESTOR", "Verdiene 300 Kronkorken.", "Earn 300 caps.", PerkCondition.CAPS_EARNED_100, itemRewardTitleDe = "Tresor-Schlüssel", itemRewardTitleEn = "Vault Key"),
    Perk("gourmet", "VAULT-GOURMET", "VAULT GOURMET", "Löse 3 Belohnungen im Shop ein.", "Claim 3 shop rewards.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "BlamCo Mac & Cheese", itemRewardTitleEn = "BlamCo Mac & Cheese"),
    Perk("sugar_rush", "ZUCKER-KICK", "SUGAR RUSH", "Trinke eine leckere Limo.", "Drink a tasty soda.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Sugar Bombs", itemRewardTitleEn = "Sugar Bombs"),
    Perk("zen_master", "ZEN-MEISTER", "ZEN MASTER", "Absolviere 5 Entspannungsübungen.", "Complete 5 relaxation exercises.", PerkCondition.STIMPAK_USED, itemRewardTitleDe = "Räucherstäbchen", itemRewardTitleEn = "Incense Stick"),
    Perk("mindful_dweller", "ACHTSAMER BEWOHNER", "MINDFUL DWELLER", "Führe 5 Stimmungseinträge durch.", "Complete 5 mood logs.", PerkCondition.MOOD_LOGGED, itemRewardTitleDe = "Tagebuch-Schloss", itemRewardTitleEn = "Diary Lock"),

    // 61-70
    Perk("routine_champion", "ROUTINE-CHAMPION", "ROUTINE CHAMPION", "Halte deine Gewohnheiten ein.", "Keep up with habits.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Tagesplaner", itemRewardTitleEn = "Day Planner"),
    Perk("habit_builder", "GEWOHNHEITS-PROFI", "HABIT BUILDER", "Hake 5 Überlebens-Gewohnheiten ab.", "Complete 5 survival habits.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Medaillenset", itemRewardTitleEn = "Medal Set"),
    Perk("energy_shield", "ENERGIESILD", "ENERGY SHIELD", "Aktiviere den Schutzmodus.", "Activate protection mode.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Plasma-Schild", itemRewardTitleEn = "Plasma Shield"),
    Perk("reactor_engineer", "REAKTOR-INGENIEUR", "REACTOR ENGINEER", "Nutze den Reaktor-Timer.", "Use the reactor timer.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Reaktor-Spule", itemRewardTitleEn = "Reactor Coil"),
    Perk("vault_architect", "VAULT-ARCHITEKT", "VAULT ARCHITECT", "Plane 5 strukturierte Quests.", "Plan 5 structured quests.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Bauplan", itemRewardTitleEn = "Blueprint"),
    Perk("overseer_favorite", "LIEBLING DES AUFSEHERS", "OVERSEER'S FAVORITE", "Beweise hervorragenden Fleiß.", "Demonstrate outstanding diligence.", PerkCondition.LEVEL_FIVE_REACHED, itemRewardTitleDe = "Aufseher-Anstecknadel", itemRewardTitleEn = "Overseer Pin"),
    Perk("pipboy_collector", "PIP-BOY SAMMLER", "PIP-BOY COLLECTOR", "Wechsle das Pip-Boy Farbschema.", "Change Pip-Boy color scheme.", PerkCondition.GENERAL_ACHIEVEMENT, itemRewardTitleDe = "Farb-Filter", itemRewardTitleEn = "Color Filter"),
    Perk("bobblehead_master", "WACKELKOPF-PROFI", "BOBBLEHEAD MASTER", "Erreiche Level 8.", "Reach level 8.", PerkCondition.LEVEL_FIVE_REACHED, itemRewardTitleDe = "Wackelkopf: Glück", itemRewardTitleEn = "Bobblehead: Luck"),
    Perk("sunset_sipper", "SUNSET-SARSPARILLA", "SUNSET SARSAPARILLA", "Genieße eine kleine Auszeit.", "Enjoy a quick break.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Sternkronkorken", itemRewardTitleEn = "Star Cap"),
    Perk("fancy_lads_snacker", "FEINER GAUMEN", "FINE PALATE", "Belohne dich im Ödland.", "Reward yourself in the wasteland.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Fancy Lads Snack", itemRewardTitleEn = "Fancy Lads Snack"),

    // 71-80
    Perk("yum_yum_devotee", "YUM YUM TEUFLISCH", "YUM YUM DEVOTEE", "Gönne dir Yum Yum Eier.", "Enjoy Yum Yum Deviled Eggs.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Yum Yum Eier", itemRewardTitleEn = "Yum Yum Deviled Eggs"),
    Perk("nuka_cherry_fan", "NUKA-CHERRY FAN", "NUKA-CHERRY FAN", "Sammle frische Kronkorken.", "Collect fresh caps.", PerkCondition.CAPS_EARNED_100, itemRewardTitleDe = "Nuka-Cherry Flasche", itemRewardTitleEn = "Nuka-Cherry Bottle"),
    Perk("grognak_fan", "GROGNAK LESER", "GROGNAK READER", "Lese ein motivierendes Kapitel.", "Read a motivating chapter.", PerkCondition.JOURNAL_WRITTEN, itemRewardTitleDe = "Grognak Comic", itemRewardTitleEn = "Grognak Comic"),
    Perk("tesla_science", "TESLA-EXPERTE", "TESLA EXPERT", "Steigere INT auf Level 4.", "Raise INT to Level 4.", PerkCondition.INT_LEVEL_THREE, itemRewardTitleDe = "Tesla-Spule", itemRewardTitleEn = "Tesla Coil"),
    Perk("tales_of_june", "ÖDLAND-GESCHICHTEN", "WASTELAND TALES", "Verfasse 3 Logbuch-Einträge.", "Write 3 logbook entries.", PerkCondition.JOURNAL_WRITTEN, itemRewardTitleDe = "Gedichtband", itemRewardTitleEn = "Poetry Book"),
    Perk("wasteland_survival", "SURVIVAL-GUIDE", "SURVIVAL GUIDE", "Lese Moira Browns Überlebenshandbuch.", "Read Moira's survival guide.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Überlebens-Buch", itemRewardTitleEn = "Survival Book"),
    Perk("scout_leader", "PFADFINDER-LEITER", "SCOUT LEADER", "Erledige 15 Quests.", "Complete 15 quests.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Pfadfinder-Abzeichen", itemRewardTitleEn = "Scout Badge"),
    Perk("atom_blessing", "ATOMS SEGEN", "ATOM'S BLESSING", "Nutze das Erdungs-Tool.", "Use the grounding tool.", PerkCondition.RADAWAY_USED, itemRewardTitleDe = "Leucht-Stein", itemRewardTitleEn = "Glowing Ore"),
    Perk("quantum_overcharge", "QUANTUM-OVERCHARGE", "QUANTUM OVERCHARGE", "Erhalte 100 XP im Fokus.", "Earn 100 XP in Focus.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Quantum-Batterie", itemRewardTitleEn = "Quantum Battery"),
    Perk("deep_breather", "TIEFENDURCHATMUNG", "DEEP BREATHER", "Absolviere 3 Stimpak-Atemübungen.", "Complete 3 Stimpak breathing sessions.", PerkCondition.STIMPAK_USED, itemRewardTitleDe = "Aroma-Öl", itemRewardTitleEn = "Aroma Oil"),

    // 81-90
    Perk("grounding_guru", "ERDUNGS-GURU", "GROUNDING GURU", "Absolviere 3 RadAway-Erdungen.", "Complete 3 RadAway grounding sessions.", PerkCondition.RADAWAY_USED, itemRewardTitleDe = "Smooth-Stein", itemRewardTitleEn = "Smooth Pebble"),
    Perk("hydration_hero", "HYDRATISIERUNGS-HELD", "HYDRATION HERO", "Trinke regelmäßig Wasser.", "Drink water regularly.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Feldflasche Deluxe", itemRewardTitleEn = "Deluxe Canteen"),
    Perk("power_nap_pro", "POWER-NAP PROFI", "POWER NAP PRO", "Mache einen 15-Minuten-Erholungsschlaf.", "Take a 15-minute power nap.", PerkCondition.REWARD_CLAIMED, itemRewardTitleDe = "Schlafmaske", itemRewardTitleEn = "Sleep Mask"),
    Perk("morning_glory", "MORGENMUSE", "MORNING GLORY", "Schließe morgens eine Quest ab.", "Complete a morning quest.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Kaffee-Becher", itemRewardTitleEn = "Coffee Mug"),
    Perk("afternoon_flow", "NACHMITTAGS-FLOW", "AFTERNOON FLOW", "Bleibe nachmittags im Flow.", "Stay in the flow during afternoon.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Eistee", itemRewardTitleEn = "Iced Tea"),
    Perk("evening_chill", "ABEND-RUHE", "EVENING CHILL", "Fahre abends deine Energie herunter.", "Wind down in the evening.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Kamillentee", itemRewardTitleEn = "Chamomile Tea"),
    Perk("taskmaster", "TASKMASTER", "TASKMASTER", "Erledige alle Tages-Quests.", "Complete all daily quests.", PerkCondition.QUESTS_FIVE_COMPLETED, itemRewardTitleDe = "Goldener Stift", itemRewardTitleEn = "Golden Pen"),
    Perk("micro_step_master", "MIKRO-SCHRITT MEISTER", "MICRO-STEP MASTER", "Schließe 10 Teilschritte ab.", "Complete 10 micro-steps.", PerkCondition.QUEST_COMPLETED, itemRewardTitleDe = "Lupe", itemRewardTitleEn = "Magnifying Glass"),
    Perk("social_butterfly", "SOZIALER SCHMETTERLING", "SOCIAL BUTTERFLY", "Erledige eine soziale Quest.", "Complete a social quest.", PerkCondition.CHA_LEVEL_THREE, itemRewardTitleDe = "Einladungskarte", itemRewardTitleEn = "Invitation Card"),
    Perk("household_hero", "HAUSHALTS-HELD", "HOUSEHOLD HERO", "Bringe Ordnung in deine Vault.", "Bring order to your vault.", PerkCondition.STR_LEVEL_THREE, itemRewardTitleDe = "Sauberkeits-Orden", itemRewardTitleEn = "Cleanliness Order"),

    // 91-100
    Perk("workplace_wizard", "ARBEITS-GENIE", "WORKPLACE WIZARD", "Meistere eine knifflige Arbeits-Quest.", "Master a tricky work quest.", PerkCondition.INT_LEVEL_THREE, itemRewardTitleDe = "Meister-Klemmbrett", itemRewardTitleEn = "Master Clipboard"),
    Perk("low_energy_champion", "SCHUTZMODUS-MEISTER", "PROTECTION MODE MASTER", "Sichere deine Reserven ab.", "Protect your reserves.", PerkCondition.DAILY_CHECKIN_COMPLETED, itemRewardTitleDe = "Notfall-Decke", itemRewardTitleEn = "Emergency Blanket"),
    Perk("vault_tec_pioneer", "VAULT-TEC PIONIER", "VAULT-TEC PIONEER", "Nutze alle Funktionen des Pip-Boy.", "Use all Pip-Boy features.", PerkCondition.LEVEL_FIVE_REACHED, itemRewardTitleDe = "Pionier-Tasse", itemRewardTitleEn = "Pioneer Cup"),
    Perk("caps_overflow", "REICHES ÖDLAND", "PROSPEROUS WASTELAND", "Häufe 500 Kronkorken an.", "Accumulate 500 caps.", PerkCondition.CAPS_EARNED_100, itemRewardTitleDe = "Schatulle", itemRewardTitleEn = "Lockbox"),
    Perk("xp_overload", "XP-OVERLOAD", "XP OVERLOAD", "Sammle 1000 XP.", "Collect 1000 XP.", PerkCondition.LEVEL_TEN_REACHED, itemRewardTitleDe = "XP-Trophäe", itemRewardTitleEn = "XP Trophy"),
    Perk("vault_boy_smirk", "VAULT BOY LÄCHELN", "VAULT BOY SMILE", "Halte deine Zufriedenheit hoch.", "Keep your happiness high.", PerkCondition.MOOD_LOGGED, itemRewardTitleDe = "Vault Boy Anstecker", itemRewardTitleEn = "Vault Boy Badge"),
    Perk("super_mutant_slayer", "ÖDLAND-SCHÜTZER", "WASTELAND PROTECTOR", "Erreiche STR-Level 5.", "Reach STR level 5.", PerkCondition.STR_LEVEL_THREE, itemRewardTitleDe = "Helden-Umhang", itemRewardTitleEn = "Hero Cape"),
    Perk("tactical_genius", "TAKTIK-GENIE", "TACTICAL GENIUS", "Erreiche INT-Level 5.", "Reach INT level 5.", PerkCondition.INT_LEVEL_THREE, itemRewardTitleDe = "Schach-Set", itemRewardTitleEn = "Chess Set"),
    Perk("charismatic_leader", "CHARISMATISCHER ANFÜHRER", "CHARISMATIC LEADER", "Erreiche CHA-Level 5.", "Reach CHA level 5.", PerkCondition.CHA_LEVEL_THREE, itemRewardTitleDe = "Goldene Uhr", itemRewardTitleEn = "Golden Watch"),
    Perk("ultimate_survivor", "ULTIMATIVER ÜBERLEBENDER", "ULTIMATE SURVIVOR", "Erreiche END-Level 5.", "Reach END level 5.", PerkCondition.END_LEVEL_THREE, itemRewardTitleDe = "Ultimative Überlebens-Medaille", itemRewardTitleEn = "Ultimate Survivor Medal")
)
