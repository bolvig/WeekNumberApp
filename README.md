# Ugenummer Widget

En Android hjemmeskærms-widget (2×2) der viser ugenummer og dato.

## Funktioner

- Viser ugenummer (via systemets lokale standard)
- Viser ugedag på dansk
- Viser om det er lige eller ulige uge
- Viser den aktuelle dato (kort format, f.eks. "20. maj")
- Grøn baggrund for lige uger, orange for ulige uger
- Opdaterer automatisk hver time

## Krav

- Android 8.0 (API 26) eller højere
- Android Studio (Flamingo eller nyere anbefales)
- JDK 17

## Byg og kør

### I Android Studio

1. Åbn `WeekNumberAppProject/` i Android Studio
2. Vent på Gradle sync
3. Klik "Run" (grøn play-knap)

### Fra kommandolinjen

Projektet har ingen `gradlew` — se `CLAUDE.md` for den præcise build-kommando.

APK findes efter build i `app/build/outputs/apk/debug/app-debug.apk`.

## Tilføj widget til hjemmeskærmen

1. Installer appen på din enhed eller emulator
2. Tryk og hold på hjemmeskærmen
3. Vælg "Widgets"
4. Find "Ugenummer" og træk den til hjemmeskærmen

Widget'en opdaterer automatisk og kræver ingen yderligere opsætning.

## Projektstruktur

| Fil | Formål |
|-----|--------|
| `MainActivity.kt` | Viser brugsanvisning ved app-åbning |
| `WeekNumberWidget.kt` | Widgetlogik og opdateringsmetode |
| `res/layout/widget_layout.xml` | Widget-layout |
| `res/xml/widget_info.xml` | Widget-metadata (størrelse, opdateringsinterval) |

## Versioner

| Komponent | Version |
|-----------|---------|
| Android Gradle Plugin | 8.2.0 |
| Kotlin | 1.9.20 |
| Gradle | 8.2 |
| minSdk | 26 (Android 8.0) |
| targetSdk | 34 (Android 14) |

## Fejlfinding

Se `INSTALLATION.md` for løsninger på de mest almindelige problemer.
