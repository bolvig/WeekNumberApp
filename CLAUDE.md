# CLAUDE.md — WeekNumberApp

## Byg

Projektet har ingen `gradlew` — brug gradle-binæren direkte:

```bash
cd /home/cp/AndroidStudioProjects/WeekNumberApp/WeekNumberAppProject
JAVA_HOME=/home/cp/.jdks/jbr-17.0.14 \
ANDROID_HOME=/home/cp/Android/Sdk \
~/.gradle/wrapper/dists/gradle-8.2-bin/bbg7u40eoinfdyxsxr3z4i7ta/gradle-8.2/bin/gradle assembleDebug
```

APK output: `app/build/outputs/apk/debug/app-debug.apk`

## Projekt struktur

```
WeekNumberAppProject/
├── app/
│   ├── build.gradle.kts          # AGP 8.2.0, minSdk 26, targetSdk 34, Java 17
│   └── src/main/
│       ├── AndroidManifest.xml
│       ├── java/com/example/weeknumberapp/
│       │   ├── MainActivity.kt   # Viser brugsanvisning
│       │   └── WeekNumberWidget.kt  # AppWidgetProvider + updateAppWidget()
│       └── res/
│           ├── layout/
│           │   ├── activity_main.xml
│           │   └── widget_layout.xml
│           ├── mipmap-*/         # ic_launcher + ic_launcher_round (alle densiteter)
│           ├── values/
│           │   ├── strings.xml
│           │   └── themes.xml
│           └── xml/
│               └── widget_info.xml   # updatePeriodMillis=3600000 (hver time)
├── build.gradle.kts              # Kotlin 1.9.20
├── gradle.properties
├── gradle/wrapper/gradle-wrapper.properties  # Gradle 8.2
└── settings.gradle.kts
```

## Nøgle-tekniske detaljer

- Widget opdaterer hver time via `updatePeriodMillis`
- Ugenummer beregnes med `WeekFields.of(Locale.getDefault())`
- Danske ugedagsnavne via `Locale("da", "DK")`
- Grøn baggrund = lige uge, orange = ulige uge
- Widget størrelse: 2×2 (110dp × 110dp minimum)

## Versioner

| Komponent | Version |
|-----------|---------|
| AGP | 8.2.0 |
| Kotlin | 1.9.20 |
| Gradle | 8.2 |
| Java | 17 (JBR) |
| minSdk | 26 (Android 8.0) |
| targetSdk | 34 (Android 14) |
