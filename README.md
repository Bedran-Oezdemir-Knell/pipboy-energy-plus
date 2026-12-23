# ☢️ Pipboy Energy+ (v1.2)

Eine im *Fallout*-Pip-Boy-Stil gehaltene Android-App (Jetpack Compose) für tägliches **Energie-Pacing, Aufgabenplanung, Fokus-Timer und RPG-Gamification**. Entwickelt für maximale Lesbarkeit, Offline-Sicherheit und Spaß im Alltag.

---

## ✨ Was kann Version 1.2?

### ⚡ Tägliches Energie-Management
- **Automatischer Energie-Check-in:** Fragt zu Beginn jedes neuen Tages (und beim allerersten Start *nach* der Onboarding-Tour) nach deinem aktuellen Energie-Level.
- **Persistent gespeichert:** Das Check-in-Datum wird lokal gesichert, sodass die Abfrage am selben Tag nicht erneut aufpoppt.
- **Energie-Heatmap & Kalender:** Visuelle Übersicht über vergangene, aktuelle und geplante Tage. Tippe einen Tag an, um die zugehörigen Details (offene & abgeschlossene Quests) zu sehen oder direkt eine neue Quest für genau dieses Datum zu planen.

### 🧭 Quests & Dynamische Aufgabenplanung
- **Wiederkehrend & Einmalig:** Erstelle Aufgaben mit wöchentlichen Intervallen (`1x/Woche`, alle 2–4 Wochen) oder als **einmalige Quests** (`Einmalig` / `One-time`), die nach dem Erledigen nicht wieder eingeplant werden.
- **Dynamische Micro-Steps:** Optionale Teilschritte erweitern sich beim Ausfüllen automatisch (`Schritt 1` → `Schritt 2` → `Schritt 3` …) – so bleibst du aufgeräumt, egal wie klein oder groß die Aufgabe ist.
- **API-24-kompatible Datumslogik:** Saubere Datums-Normalisierung ohne Absturzrisiko auf älteren Android-Versionen.

### ⏱️ Reaktor-Fokus (Pomodoro)
- **Automatische Abkühlphase:** Läuft ein Fokus-Timer bei `00:00` ab, startet **automatisch** eine 5-minütige Pause (`ABKÜHLPHASE / PAUSE`) – ohne extra Button.
- **Steuerung & Feedback:** Optionales `Auto-Pause`-Toggle, Haptik-/Vibrationsfeedback beim Phasenwechsel und ein direkter Button zum Überspringen der Pause (`Pause überspringen`), falls du im Flow bleiben willst.

### 🏆 RPG-Progression: 100 Perks & Item-Belohnungen
- **100 einzigartige Perks:** Großer Perk-Pool (vollständig DE & EN) mit fairem **3-Phasen-Rotationssystem**:
  1. **Erster Durchlauf:** Nur Perks, die noch nie dran waren.
  2. **Nachhol-Runde:** Sobald alle 100 einmal dran waren, kommen unerledigte Perks noch einmal an die Reihe.
  3. **Randomizer:** Erst danach wird täglich zufällig gemischt.
- **Item-Belohnungen:** Erfolge und Perks schalten Items aus dem Inventar-System frei (inkl. Benachrichtigung).

### 🎨 Darstellung, Fonts & Barrierefreiheit
- **Eigene Pip-Boy-Schriftarten:** Auswahl direkt im Dropdown-Menü in den Einstellungen (inkl. Live-Vorschau):
  - *System / Standard*
  - *Share Tech Mono*
  - *IBM Plex Mono* (Regular & Bold)
  - *Space Mono*
  - *Fira Code*
  - *VT323*
- **Dynamische Schriftgröße:** Einstellbare Skalierung (*Klein, Normal, Groß, Sehr groß* bzw. Systemgröße) – Kästchen, Buttons, Chips und Dialoge wachsen sauber mit, ohne dass Scrollen oder Layouts brechen.
- **Zweisprachig:** Komplett lokalisiert auf **Deutsch (DE)** und **Englisch (EN)**.

### ⚙️ Strukturierte Einstellungen & Backup
- **Klar gruppiert:** *Darstellung & Lesbarkeit*, *Fokus & Gamification*, *Daten & Backup* sowie *Info & System*.
- **Lokales JSON-Backup:** Export und Import aller relevanten App-Daten (Quests, Energie-Historie, Perk-Zyklus, Schriftart/-größe, Timer-Einstellungen).

---

## 🛠️ Tech-Stack
- **Sprache:** Kotlin
- **UI:** Jetpack Compose (Material 3, `PipboyEnergyTheme`)
- **Architektur:** MVVM mit lokaler Persistenz (SharedPreferences / DataStore & JSON)
- **Kompatibilität:** Android ab API 24 (Android 7.0+)

---

## 📦 Installation / Build
1. Repository klonen:
   ```bash
   git clone <DEINE-REPO-URL>
