# Pipboy Energy+ (Pip-Boy 3000)

Eine Android-App im retro-futuristischen **Pip-Boy-3000-Design** (Kotlin & Jetpack Compose), entwickelt für Menschen mit **Depressionen** und **ADHS**. Statt starrem Produktivitätsdruck setzt die App auf Energiemanagement, Micro-Steps, einen Low-Energy-Schutzmodus, sanfte Belohnungen und direkt erreichbare Krisenhilfe.

## Features

- **STAT (Status & LP/HP):** Übersicht über den aktuellen Zustand, Lebenspunkte (LP/HP), Low-Energy-Schutzmodus und tägliche Impulse.
- **QUESTS (Tagesplaner):** Aufgaben mit Kategorien (`HAUSHALT`, `ARBEIT`, `SOZIALES`), Wochentagen, Wiederholungsintervallen, Timer, Micro-Steps, Anstrengungs-Bewertung (LP-Abzug) und Markierung als essenziell für Low-Energy-Tage.
- **DATA (Logbuch):** Stimmungs-Protokoll sowie ein freies Terminal-Logbuch für Gedanken und Notizen.
- **ITEMS (Self-Care & Kronkorken-Shop):** Survival-Habits zur LP-Regeneration, Beruhigungs-/Erdungshilfen und ein Belohnungs-Shop über Kronkorken (Caps).
- **Einstellungen (SETT):** Zweisprachige Oberfläche (Deutsch / Englisch), anpassbare Pip-Boy-RGB-Farben, Bewohner-Profil, Daten-Reset sowie länderspezifische Krisen-Hotlines (DE, UK, US) und Notruf-Schnellzugriff.

## Tech Stack

- **Kotlin** & **Jetpack Compose** (Material 3, `HorizontalPager`, `StateFlow`)
- **Architektur:** ViewModel-basierter State (`PipboyViewModel`), deklarative Modelle (`PipboyModels.kt`) & Lokalisierung (`PipboyStrings.kt`)
- **UI & Styling:** Dynamisches Pip-Boy-Theme (inkl. Custom RGB) & Scanline-Overlay

## Projektstruktur (Auszug)

- `MainActivity.kt` – Compose-Einstieg, Pager-Navigation, dynamisches Theme & Dialoge
- `data/model/PipboyModels.kt` – Datenmodelle (`Quest`, `MicroStep`, `MoodLog`, `JournalEntry`, `SelfCareReward`, `VaultBoyStatus`)
- `data/model/PipboyStrings.kt` – DE/EN-Texte und länderspezifische Krisen-Hotlines
- `res/values/strings.xml` & `res/values/themes.xml` – App-Name (`Pipboy Energy+`) und Basis-Theme

## Lokales Setup

1. Repository klonen und in **Android Studio** öffnen.
2. Gradle synchronisieren lassen.
3. Auf Emulator oder Android-Gerät starten (`Run 'app'`).

## Hinweis & Krisenhilfe

Pipboy Energy+ ist eine App zur **Alltagsorganisation, Produktivität und Selbsthilfe**. Sie ist keine medizinische App, stellt keine Diagnose oder Behandlung bereit und ersetzt weder professionelle Beratung noch Psychotherapie. Die Inhalte sind allgemeine Informationen und keine individuelle medizinische Empfehlung. In akuten Krisen findest du in den App-Einstellungen kostenfreie Hotlines (z. B. Telefonseelsorge in DE: `0800 111 0 111` oder Notruf `112`).

### Text für das Google-Play-Store-Listing

**Deutsch:** Pipboy Energy+ unterstützt Alltagsorganisation, Produktivität und Selbsthilfe mit Aufgabenplanung, Energie-Check-ins und sanften Erinnerungen. Die App ist kein Medizinprodukt, bietet keine Diagnose oder Behandlung und ersetzt keine professionelle medizinische oder psychotherapeutische Beratung.

**English:** Pipboy Energy+ supports everyday organization, productivity, and self-help with task planning, energy check-ins, and gentle reminders. It is not a medical app or device, does not provide diagnosis or treatment, and does not replace professional medical or psychotherapeutic care.

## Datenschutzerklärung

Die Privacy Policy ist in [`privacy-policy.html`](privacy-policy.html) verfügbar. Nach Aktivierung von GitHub Pages für das Repository ist die vorgesehene öffentliche URL `https://doctorpool274.github.io/pipboy-energy-plus/privacy-policy.html`. Die Veröffentlichung muss in den Repository-Einstellungen aktiviert und anschließend geprüft werden.

## Lizenz

Noch keine Lizenzdatei hinterlegt (bei Bedarf z. B. MIT ergänzen).
