# AGENTS.md – musicmanager

> Stav: **pozastavený prototyp** (audit 26. 12. 2026). Jen minimální
> hygiena; známé chyby a návrhy jsou v `opravy-todo.md`, rozsah MVP
> v `docs/MVP-A-OPRAVNENI.md`.

Android (Kotlin, Jetpack Compose, Hilt, Room, Media3), SDK 26–34,
AGP 8.2.2, JDK 17.

## Příkazy

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew connectedDebugAndroidTest   # kouřové testy, nutné zařízení/emulátor
```

V repozitáři chybí `gradle/wrapper/gradle-wrapper.jar` – bez systémového
Gradle build lokálně neprojde (`opravy-todo.md` bod 7). CI používá
`gradle/gradle-build-action`.

## Pravidla

- Žádná oprávnění k úložišti v manifestu; soubory jen přes SAF picker
  (`OpenDocument` + trvalé oprávnění k URI).
- Kouřové testy jsou v `app/src/androidTest/` (Hilt + Compose test);
  neoznačovat je za ověřené bez běhu na emulátoru/zařízení.
- `fallbackToDestructiveMigration()` v `AppModule` může smazat data –
  známý bod 1 v `opravy-todo.md`, neopravovat mimo schválený rozsah.
