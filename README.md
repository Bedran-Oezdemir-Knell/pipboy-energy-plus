# Pipboy Energy+ (Pip-Boy 3000) – v1.1

Eine Android-App im retro-futuristischen Pip-Boy-3000-Design (Kotlin & Jetpack Compose), entwickelt für Menschen mit Depressionen und ADHS. Statt starrem Produktivitätsdruck setzt die App auf Energiemanagement, Micro-Steps, einen Low-Energy-Schutzmodus, sanfte Belohnungen und direkt erreichbare Krisenhilfe.

## Features

- **STAT (Status, LP/HP & Reaktor-Fokus):** Übersicht über den aktuellen Zustand, Lebenspunkte (LP/HP), Low-Energy-Schutzmodus, tägliche Impulse sowie den **Reaktor-Fokus-Timer** (5/15/25 Min + Pause, jederzeit abbrechbar ohne LP-Strafe). Dazu das **S.P.E.C.I.A.L.-Attributsystem** (`STR`, `INT`, `CHA`, `END`) mit XP-Balken, sanften Boni und freischaltbaren **Perks & Erfolgen**.
- **QUESTS (Tagesplaner & Zufalls-Quests):** Aufgaben mit Kategorien (`HAUSHALT`, `ARBEIT`, `SOZIALES`), Wochentagen, Wiederholungsintervallen, Timer, Micro-Steps, Anstrengungs-Bewertung (LP-Abzug), Markierung als essenziell für Low-Energy-Tage sowie einem **Zufalls-Quest-Generator** (60+ DE/EN-Vorlagen für 5 Kronkorken gegen Entscheidungsmüdigkeit).
- **DATA (Logbuch):** Stimmungs-Protokoll sowie ein freies Terminal-Logbuch für Gedanken und Notizen.
- **ITEMS (Self-Care, Grounding & Kronkorken-Shop):** Survival-Habits zur LP-Regeneration, interaktives **Grounding-Protokoll** (4-4-6-Atemkreis + 5-4-3-2-1-Übung) und ein Belohnungs-Shop über Kronkorken (Caps).
- **Einstellungen (SETT):** Zweisprachige Oberfläche (Deutsch / Englisch), anpassbare Pip-Boy-RGB-Farben, Bewohner-Profil, **JSON-Backup (Export/Import mit Vorschau)**, **Interaktive App-Tour** mit Spotlight-Hervorhebung, Daten-Reset sowie länderspezifische Krisen-Hotlines (DE, UK, US) und Notruf-Schnellzugriff.
- **Android-Integration:** Statische App-Shortcuts (`QUESTS` & `LOW ENERGY / ITEMS`), Quick-Settings-Kachel (`PipboyQuickTileService`) und täglicher Check-in mit Survival-Vorlagen bei niedrigem LP-Stand (≤ 30).

## Tech Stack

- Kotlin & Jetpack Compose (Material 3, HorizontalPager, StateFlow, Edge-to-Edge)
- Architektur: ViewModel-basierter State (`PipboyViewModel`), Repository (`PipboyRepository`), deklarative Modelle (`PipboyModels.kt`) & Lokalisierung (`PipboyStrings.kt`)
- UI & Styling: Dynamisches Pip-Boy-Theme (inkl. Custom RGB), Scanline-Overlay & Spotlight-Tutorial (`TutorialOverlay.kt`)
- Tests: Unit-Tests in `PipboyViewModelTest.kt`

## Projektstruktur (Auszug)

- `MainActivity.kt` – Compose-Einstieg, Pager-Navigation, dynamisches Theme, Tour-Sync & Dialoge
- `data/model/PipboyModels.kt` – Datenmodelle (`Quest`, `MicroStep`, `MoodLog`, `JournalEntry`, `SelfCareReward`, `VaultBoyStatus`, S.P.E.C.I.A.L./Perks)
- `data/model/PipboyStrings.kt` – DE/EN-Texte und länderspezifische Krisen-Hotlines
- `ui/components/TutorialOverlay.kt` – Schritt-für-Schritt-App-Tour mit Spotlight-Cutout
- `res/xml/shortcuts.xml` – Statische App-Shortcuts
- `res/values/strings.xml` & `res/values/themes.xml` – App-Name (Pipboy Energy+) und Basis-Theme

## Lokales Setup

1. Repository klonen und in Android Studio öffnen.
2. Gradle synchronisieren lassen.
3. Auf Emulator oder Android-Gerät starten (`Run 'app'`).

## Hinweis & Krisenhilfe

Pipboy Energy+ ist ein kostenloses, nicht-kommerzielles Fan- und Portfolio-Projekt zur Alltagsorganisation, Produktivität und Selbsthilfe. Sie ist keine medizinische App, stellt keine Diagnose oder Behandlung bereit und ersetzt weder professionelle Beratung noch Psychotherapie. Die Inhalte sind allgemeine Informationen und keine individuelle medizinische Empfehlung. In akuten Krisen findest du in den App-Einstellungen kostenfreie Hotlines (z. B. Telefonseelsorge in DE: `0800 111 0 111` oder Notruf `112`).

## Text für das Google-Play-Store-Listing

- **Deutsch:** Pipboy Energy+ unterstützt Alltagsorganisation, Produktivität und Selbsthilfe mit Aufgabenplanung, Energie-Check-ins und sanften Erinnerungen. Die App ist kein Medizinprodukt, bietet keine Diagnose oder Behandlung und ersetzt keine professionelle medizinische oder psychotherapeutische Beratung.
- **English:** Pipboy Energy+ supports everyday organization, productivity, and self-help with task planning, energy check-ins, and gentle reminders. It is not a medical app or device, does not provide diagnosis or treatment, and does not replace professional medical or psychotherapeutic care.

## Datenschutzerklärung

Die Privacy Policy ist in `privacy-policy.html` verfügbar. Nach Aktivierung von GitHub Pages für das Repository ist die vorgesehene öffentliche URL: `https://doctorpool274.github.io/pipboy-energy-plus/privacy-policy.html`. Die Veröffentlichung muss in den Repository-Einstellungen aktiviert und anschließend geprüft werden.

## Lizenz

Noch keine Lizenzdatei hinterlegt (bei Bedarf z. B. MIT ergänzen).
