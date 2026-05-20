# Installation og fejlfinding

## Forudsætninger

- Android Studio (Flamingo eller nyere)
- JDK 17 (Android Studio inkluderer JBR 17)
- Android SDK 26+

## Åbn projektet

1. Start Android Studio
2. Vælg "Open"
3. Naviger til `WeekNumberAppProject/` og åbn mappen
4. Vent på at Gradle sync er færdig

## Installer på enhed

### Fysisk telefon
1. Aktiver "Udviklerindstillinger" på telefonen (tryk 7 gange på build-nummer)
2. Aktiver "USB-fejlfinding"
3. Tilslut via USB
4. Klik "Run" i Android Studio

### Emulator
1. Åbn "Device Manager" i Android Studio
2. Opret en virtuel enhed med API 26 eller højere
3. Start emulatoren og klik "Run"

## Byg fra kommandolinjen

Se `CLAUDE.md` for den præcise kommando (ingen `gradlew` i projektet).

---

## Fejlfinding

### Gradle sync fejler

**"Unable to find method" eller lignende Gradle-fejl:**

1. File → Invalidate Caches → "Invalidate and Restart"
2. Efter genstart: Build → Clean Project
3. Build → Rebuild Project

**SDK ikke fundet:**

Opret `local.properties` i projektroden med:
```
sdk.dir=/home/BRUGER/Android/Sdk
```
(erstat `BRUGER` med dit brugernavn, eller find stien i Android Studio under Settings → Android SDK)

### Launcher-ikoner mangler

Hvis build fejler med `mipmap/ic_launcher not found`:

Kør dette Python-script fra projektroden for at generere placeholder-ikoner:

```python
from PIL import Image, ImageDraw, ImageFont
import os

base = "app/src/main/res"
sizes = {"mipmap-mdpi": 48, "mipmap-hdpi": 72, "mipmap-xhdpi": 96,
         "mipmap-xxhdpi": 144, "mipmap-xxxhdpi": 192}

for folder, size in sizes.items():
    for name in ["ic_launcher.png", "ic_launcher_round.png"]:
        img = Image.new("RGBA", (size, size), (63, 81, 181, 255))
        img.save(os.path.join(base, folder, name))
```

### "Cannot resolve symbol 'R'"

Build → Clean Project → Rebuild Project

### Widget vises ikke i widget-listen

Afinstaller appen, geninstaller, og genstart telefonen.

### "Manifest merger failed"

Kontroller at `AndroidManifest.xml` ikke har duplikerede `package`-attributter. Attributten i manifest-tagen er forældet — namespace sættes i `build.gradle.kts`.

---

## Projekt-struktur (reference)

```
WeekNumberAppProject/
├── app/
│   ├── build.gradle.kts
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/weeknumberapp/
│       │   ├── MainActivity.kt
│       │   └── WeekNumberWidget.kt
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml
│           │   └── widget_layout.xml
│           ├── mipmap-{mdpi,hdpi,xhdpi,xxhdpi,xxxhdpi}/
│           │   ├── ic_launcher.png
│           │   └── ic_launcher_round.png
│           ├── values/
│           │   ├── strings.xml
│           │   └── themes.xml
│           └── xml/
│               └── widget_info.xml
├── build.gradle.kts
├── gradle.properties
├── gradle/wrapper/gradle-wrapper.properties
└── settings.gradle.kts
```
