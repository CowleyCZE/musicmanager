# MusicManager

> **Stav: pozastavený prototyp** (označeno 26. 12. 2026 podle auditu
> repozitářů). Vznikl jako jednodenní prototyp 30. 4. 2026; aktivní
> vývoj neprobíhá. Známé nedostatky vede `opravy-todo.md`.

Android aplikace pro evidenci vlastní hudby: seznam skladeb, detail,
playlisty, přehrávání a export do JSON. Skladby se přidávají ručním
výběrem souboru (audio + cover) přes systémový výběr dokumentů.

Snímky obrazovky zatím chybí – vyžadují spuštění na zařízení/emulátoru,
což je blokátor z auditu (MUS-01); doplní se při případném oživení.

## Architektura

- **UI**: Jetpack Compose + Material 3, navigace přes Navigation Compose.
  Obrazovky: `SongListScreen` (seznam + hledání + export),
  `SongInputScreen` (přidání/úprava), `SongDetailScreen`,
  `PlaylistScreen`; přehrávací lišta `PlayerBar` (Media3 ExoPlayer).
- **Stav**: `SongViewModel` (StateFlow), injekce přes **Hilt**
  (`MusicManagerApp`, `di/AppModule.kt`).
- **Data**: Room (`MusicDatabase`, DAO pro skladby a playlisty),
  `SongRepository`, export přes `JsonExporter`.
- **Stack**: Kotlin, compile/target SDK 34, min SDK 26, AGP 8.2.2,
  Hilt 2.50, Room 2.6.1, Media3 1.2.1.

## Spuštění a testy

```bash
./gradlew assembleDebug          # sestavení (vyžaduje JDK 17)
./gradlew testDebugUnitTest      # jednotkové testy
./gradlew connectedDebugAndroidTest  # kouřové testy na zařízení/emulátoru
```

Pozor: v repozitáři chybí `gradle/wrapper/gradle-wrapper.jar`, takže
`./gradlew` bez systémového Gradle nefunguje – viz `opravy-todo.md` bod 7.

## MVP a oprávnění

Rozsah MVP a oprávnění k souborům: `docs/MVP-A-OPRAVNENI.md`.
Stručně: aplikace nežádá žádné oprávnění k úložišti, soubory vybírá
uživatel přes systémový picker (SAF).
