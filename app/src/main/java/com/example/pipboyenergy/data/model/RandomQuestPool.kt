package com.example.pipboyenergy.data.model

import kotlin.random.Random

data class RandomQuestTemplate(
    val category: QuestCategory,
    val titleDe: String,
    val titleEn: String,
    val durationMinutes: Int
)

val RANDOM_QUEST_POOL = listOf(
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "5 Minuten Tisch oder Arbeitsfläche abräumen", "Clear a table or desk surface for 5 minutes", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Müllbeutel zuknoten und rausbringen", "Tie up and take out the trash", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Spülmaschine ausräumen oder 5 Teile spülen", "Unload dishwasher or wash 5 dishes", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Bettwäsche aufschütteln und Bett machen", "Fluff pillows and make the bed", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Einen Raum 10 Minuten querlüften", "Air out one room for 10 minutes", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Schmutzwäsche einsammeln und sortieren", "Gather and sort dirty laundry", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Waschbecken im Bad kurz auswischen", "Quickly wipe down the bathroom sink", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Altpapier oder Pfandflaschen zusammentragen", "Gather waste paper or returnable bottles", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "10 herumliegende Gegenstände an ihren Platz legen", "Put 10 stray items back in their place", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Kurz den Flur oder die Küche fegen/saugen", "Quickly sweep or vacuum the hallway or kitchen", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Zimmerpflanzen prüfen und bei Bedarf gießen", "Check and water houseplants if needed", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Kühlschrank auf abgelaufene Dinge checken", "Check the fridge for expired items", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Küchentücher oder Handtücher wechseln", "Replace kitchen or bathroom towels", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Einen Einkaufszettel für die nächsten Tage schreiben", "Write a grocery list for the next few days", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Spiegel im Bad streifenfrei abwischen", "Wipe down the bathroom mirror", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Schuhregal im Flur ordentlich hinstellen", "Tidy up the shoe rack in the hallway", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Sofakissen aufschütteln und Decke falten", "Fluff couch cushions and fold the blanket", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Poststapel öffnen und Werbung direkt wegwerfen", "Open mail pile and toss junk mail", 10),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Herdplatte oder Arbeitsplatte kurz abwischen", "Wipe down the stovetop or countertop", 5),
    RandomQuestTemplate(QuestCategory.HOUSEHOLD, "Ein Glas Wasser holen und die Flasche auffüllen", "Get a glass of water and refill your bottle", 5),

    RandomQuestTemplate(QuestCategory.WORK, "3 unwichtige E-Mails löschen oder archivieren", "Delete or archive 3 unimportant emails", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Den heutigen Tag in 3 Stichpunkten planen", "Plan today in 3 bullet points", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Desktop oder Downloads-Ordner 5 Min aufräumen", "Tidy up desktop or downloads folder for 5 min", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Eine aufgeschobene Mini-Nachricht beantworten", "Reply to one postponed short message", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Browser-Tabs schließen, die du nicht mehr brauchst", "Close browser tabs you no longer need", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Ein wichtiges Dokument sinnvoll umbenennen/ablegen", "Rename or file one important document properly", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Tastatur und Bildschirm kurz abwischen", "Wipe down your keyboard and screen", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Den nächsten konkreten Mini-Schritt für ein Projekt notieren", "Write down the next tiny step for a project", 5),
    RandomQuestTemplate(QuestCategory.WORK, "10 Minuten ungestört im Fokus-Modus arbeiten", "Work undisturbed in focus mode for 10 minutes", 10),
    RandomQuestTemplate(QuestCategory.WORK, "Kalender für die nächsten 3 Tage kurz checken", "Briefly check your calendar for the next 3 days", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Eine Notiz oder Idee sauber abspeichern", "Save one loose note or idea neatly", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Einen kurzen Backup-Check oder Git-Commit prüfen", "Run a quick backup check or Git commit check", 10),
    RandomQuestTemplate(QuestCategory.WORK, "Offene Rechnungen oder Fristen kurz prüfen", "Quickly check open bills or deadlines", 10),
    RandomQuestTemplate(QuestCategory.WORK, "Handy-Benachrichtigungen für 15 Min stummschalten", "Mute phone notifications for 15 min", 15),
    RandomQuestTemplate(QuestCategory.WORK, "Ein kurzes Update an Team/Kollegen schreiben", "Write a brief update to your team or colleague", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Schreibzeug und Notizbuch auf dem Tisch ordnen", "Organize pens and notebook on your desk", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Ein altes Passwort oder Lesezeichen aufräumen", "Clean up one old password or bookmark", 5),
    RandomQuestTemplate(QuestCategory.WORK, "5 Minuten Fachartikel, Doku oder Code lesen", "Read an article, docs, or code for 5 minutes", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Den Feierabend-Status oder morgigen Start vorbereiten", "Prep your wrap-up or tomorrow's starting point", 5),
    RandomQuestTemplate(QuestCategory.WORK, "Eine offene To-do aus der Liste in 2 Micro-Steps teilen", "Split one open to-do into 2 micro-steps", 5),

    RandomQuestTemplate(QuestCategory.SOCIAL, "Einer engen Person eine kurze liebe Nachricht schicken", "Send a short kind message to someone close", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Jemandem ein ehrliches Kompliment machen", "Give someone a genuine compliment", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Auf eine offene Chat-Nachricht antworten", "Reply to one unanswered chat message", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Ein kurzes Check-in mit Familie oder Freunden machen", "Do a quick check-in with family or a friend", 10),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Ein Foto oder Meme mit jemandem teilen", "Share a photo or meme with someone", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Sich für etwas Kleines ehrlich bedanken", "Sincerely thank someone for something small", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Einen konkreten Termin zum Quatschen/Treffen vorschlagen", "Suggest a concrete time to chat or meet up", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Jemanden kurz anrufen statt zu schreiben", "Give someone a brief call instead of texting", 10),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Eine Geburtstags- oder Erinnerungsnotiz im Kalender prüfen", "Check upcoming birthdays or reminders", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Bewusst 10 Minuten handyfreie Zeit mit Liebsten verbringen", "Spend 10 phone-free minutes with loved ones", 10),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Eine Sprachnachricht unter 1 Minute verschicken", "Send a voice note under 1 minute", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Nachfragen, wie es jemandem wirklich geht", "Ask someone how they are really doing", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Jemandem einen guten Start in den Tag/Abend wünschen", "Wish someone a good start to their day or evening", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Eine nette Erinnerung mit einem Freund aufgreifen", "Bring up a fond memory with a friend", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Bei einer Gruppe/Verein kurz hallo sagen oder mitlesen", "Say hi or check in briefly with a group/club", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Einem Nachbarn oder Kollegen freundlich grüßen/lächeln", "Greet or smile warmly at a neighbor or colleague", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Eine kleine gemeinsame Aktivität planen (z. B. Kaffee/Spaziergang)", "Plan a small shared activity (coffee/walk)", 10),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Etwas Empfohlenes (Song, Video, Buch) weitersenden", "Pass along a recommendation (song, video, book)", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Sich selbst freundlich behandeln – keine Selbstkritik für heute", "Be kind to yourself — zero self-criticism today", 5),
    RandomQuestTemplate(QuestCategory.SOCIAL, "Jemandem Hilfe anbieten (oder selbst kurz um Hilfe bitten)", "Offer someone help (or ask for small help)", 5)
)

fun randomQuestTemplates(category: QuestCategory? = null): List<RandomQuestTemplate> =
    RANDOM_QUEST_POOL.filter { category == null || it.category == category }

fun drawRandomQuestTemplate(
    category: QuestCategory? = null,
    random: Random = Random.Default
): RandomQuestTemplate? = randomQuestTemplates(category).randomOrNull(random)

data class PaidRandomQuestRoll(
    val quest: Quest,
    val remainingCaps: Int
)

fun createPaidRandomQuestRoll(
    caps: Int,
    cost: Int,
    category: QuestCategory?,
    isEnglish: Boolean,
    today: PlannerDay,
    random: Random = Random.Default
): PaidRandomQuestRoll? {
    if (caps < cost) return null
    val template = drawRandomQuestTemplate(category, random) ?: return null
    val duration = template.durationMinutes
    return PaidRandomQuestRoll(
        quest = Quest(
            title = if (isEnglish) template.titleEn else template.titleDe,
            category = template.category,
            targetDays = setOf(today),
            durationMinutes = duration,
            xpReward = duration * 2,
            capsReward = duration
        ),
        remainingCaps = caps - cost
    )
}
