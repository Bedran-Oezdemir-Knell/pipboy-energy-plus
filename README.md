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

Diese App ersetzt **keine** medizinische oder psychotherapeutische Behandlung. In akuten Krisen findest du in den App-Einstellungen kostenfreie Hotlines (z. B. Telefonseelsorge in DE: `0800 111 0 111` oder Notruf `112`).

## Lizenz

Noch keine Lizenzdatei hinterlegt (bei Bedarf z. B. MIT ergänzen).
