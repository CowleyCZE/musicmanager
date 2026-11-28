# AI-INSTRUKCE – MusicManager

## 1. O projektu

- Název: MusicManager (název projektu v Gradle; zobrazovaný název `MusicManager`).
- Účel: Android aplikace pro evidenci skladeb s metadaty a URI audio/cover souborů, seznam skladeb, základní přehrávání, playlisty a export skladeb do JSON.
- Kořen projektu: `/home/cowley/Documents/Github/musicmanager`.
- Technologie: Kotlin 1.9.22, Android Gradle Plugin 8.2.2, Android SDK compile/target 34, min SDK 26, JVM 17, Jetpack Compose (Compose BOM 2023.10.01, compiler extension 1.5.8), Material 3, Navigation Compose 2.7.7, Hilt 2.50, Room 2.6.1, Media3 1.2.1, Coil 2.6.0. V repozitáři není README ani samostatný seznam testů. Gradle Wrapper JAR a jeho properties chybí.
- Struktura:
  - `app/src/main/java/com/example/musicmanager/MainActivity.kt`: aktivita a navigace, vstupní bod UI.
  - `MusicManagerApp.kt`: inicializace Hilt aplikace.
  - `data/model/`: Room entity Song, Playlist a vazební tabulka.
  - `data/dao/`, `data/db/`, `data/repository/`: databázový přístup a repository.
  - `di/AppModule.kt`: Room a Hilt poskytovatelé.
  - `ui/screen/`: seznam skladeb, detail, formulář a playlisty.
  - `ui/component/PlayerBar.kt`: ovládání Media3 přehrávače.
  - `ui/theme/`: Compose barevné schéma.
  - `viewmodel/SongViewModel.kt`: stav a akce UI.
  - `util/JsonExporter.kt`: JSON export.
  - `app/src/main/AndroidManifest.xml`, `app/src/main/res/values/`: manifest a Android prostředky.
  - `.github/workflows/android.yml`: sestavení APK v GitHub Actions.
- Neznámé: požadované produktové chování na pozadí, cílové obchody/distribuce, pravidla zálohování a dostupnost připojeného emulátoru nebyly z repozitáře zjištěny.

## 2. Příkazy projektu

Všechny příkazy spouštěj z `/home/cowley/Documents/Github/musicmanager`.

- Instalace závislostí: samostatný příkaz není definován; Gradle načítá závislosti při prvním buildu z Google Maven a Maven Central.
- Spuštění: projekt neobsahuje Gradle task pro instalaci na zařízení ani skript pro spuštění; po úspěšném sestavení lze použít Android Studio/ADB, pokud je zařízení nakonfigurováno.
- Build podle CI: `./gradlew assembleDebug`.
- Unit testy: `./gradlew testDebugUnitTest` (v projektu zatím nejsou testovací zdrojové soubory).
- Instrumentační testy: `./gradlew connectedDebugAndroidTest` (vyžaduje dostupné zařízení/emulátor; testy nejsou přítomny).
- Lint: Android Gradle Plugin poskytuje task `./gradlew lint`; v CI se nespouští a úspěšnost nebyla ověřena.
- Funkčnost: po úspěšném buildu instalovat `app/build/outputs/apk/debug/app-debug.apk`, spustit MusicManager, přidat skladbu přes výběr dokumentu, ověřit seznam/detail/přehrávání, hledání, playlist a vytvořený export JSON.
- Stav tohoto průzkumu: `./gradlew assembleDebug` se nepodařil spustit, protože chybí `gradle/wrapper/gradle-wrapper.jar` a systémový příkaz `gradle` není dostupný. CI předepisuje Gradle 8.5 a JDK 17, ale její běh nebyl v tomto průzkumu ověřen.

## 3. Základní nastavení práce

Pracuj vždy s aktuálními soubory na disku a ověř Git diff před i po změně. Neodvozuj stav kódu ze starších zpráv. Cíl práce je vysoká autonomie a minimum komunikace; poznámky a komunikace piš česky. Nehádej neznámé požadavky: nejdřív prohledej repozitář, README, konfiguraci a existující dokumentaci. Pokud důležitý požadavek nelze zjistit a mění návrh, pokračuj nezávislou prací a polož jednu stručnou otázku.

## 4. Postup práce s `opravy-todo.md`

1. Přečti celý `/home/cowley/Documents/Github/musicmanager/opravy-todo.md`.
2. Najdi nejpozději označený bod `[x]` nebo `[~]` a ověř ho proti současnému kódu a testům; stavu v dokumentu nevěř bez kontroly.
3. Pokud bod není funkční, dokonči ho. Jinak pokračuj prvním `[ ]` podle pořadí, priorit a závislostí.
4. Po dokončení označ bod `[x]`, doplň „Poznámka po dokončení“ o změně a skutečně provedeném ověření a aktualizuj datum.
5. Nový problém přidej jako další bod s prioritou, typem, souborem/funkcí, konkrétním řešením, ověřením, závislostmi a poznámkou. Duplicity slučuj jen po ověření.
6. Pokračuj, dokud existují proveditelné body. Pokud se některý bod nedá provést přímo, použij eskalační šablonu z oddílu 5 a pokračuj dalšími nezávislými body.

## 5. Eskalace úkolů, které AI sama nezvládne

Nezastav se u sdělení, že úkol nelze provést. Zvol cestu podle oddílu 6. Každý prompt či návod přizpůsob konkrétnímu bodu, vlož ho do souboru s TODO a do výstupu vlož jako samostatný kopírovatelný blok. Nikdy nevkládej tajné hodnoty, tokeny ani osobní údaje.

### Šablona pro CLI AI

### PROMPT PRO CLI AI

Pracuj v projektu `/home/cowley/Documents/Github/musicmanager` na bodu TODO: doplň přesné číslo a název bodu. Kontext: MusicManager je Kotlin Android aplikace s Gradle, Jetpack Compose, Room a Hilt. Přečti `AI-INSTRUKCE.md`, `opravy-todo.md` a aktuální dotčené soubory. Proveď pouze konkrétní změnu popsanou v uvedeném bodu, zachovej ostatní změny uživatele a neupravuj nesouvisející kód. Před změnou zkontroluj `git status` a diff. Po změně spusť odpovídající ověření z `AI-INSTRUKCE.md`; pokud chybí wrapper nebo závislosti, uveď přesnou příčinu a žádný úspěch nepředstírej. Zachyť úplný stdout i stderr každého příkazu do přehledu ve své odpovědi a přidej krátké shrnutí změněných souborů, výsledku ověření a nevyřešených rizik. Neprováděj externí zápisy ani destruktivní akce.

### KONEC PROMPTU

Příklad použití: pro bod 2 spusť CLI AI s tímto promptem, kde doplníš „2. Zprovoznit hledání skladeb“ a ověříš, že textové hledání aktualizuje seznam.

### Šablona pro ruční postup

### NÁVOD KROK ZA KROKEM

Úkol: doplň přesný bod TODO.

1. Otevři Android Studio a zvol **Open**. Vyber `/home/cowley/Documents/Github/musicmanager` a potvrď. Počkej na Gradle sync; úspěch poznáš podle dokončené synchronizace bez červené chyby v okně Build. Pokud sync hlásí chybějící Gradle, ověř, zda je dostupný wrapper; nepřepisuj systémovou instalaci bez souhlasu správce.
2. V Project panelu otevři soubor uvedený u TODO bodu a proveď popsanou změnu. Ulož soubory. Po změně v panelu Git zkontroluj, že diff obsahuje jen soubory očekávané pro tento bod.
3. V terminálu Android Studia z kořene projektu spusť přesný příkaz ověření uvedený u TODO bodu. Úspěch znamená exit code 0 a zelený stav tasku. Při chybě zkopíruj celý výstup včetně první příčiny; neopakuj destruktivní kroky.
4. Vrať výsledek včetně bodu TODO, změněných souborů, přesného příkazu a úplného stdout/stderr. Neoznačuj bod jako hotový, pokud ověření neprošlo.

Typické potíže: `gradle: command not found` znamená chybějící systémový Gradle; `SDK location not found` znamená, že Android SDK není nakonfigurováno; chyba stahování závislostí znamená problém s přístupem k Maven repozitáři. Úspěšné otevření projektu samo o sobě nepotvrzuje funkčnost opravy.

### KONEC NÁVODU

Příklad použití: pro bod 7 otevři kořen projektu, spusť `./gradlew --version` a `./gradlew assembleDebug`, pak vrať celý stdout/stderr. Pokud oba příkazy skončí s kódem 0 a vznikne `app/build/outputs/apk/debug/app-debug.apk`, ověření sestavení uspělo.

## 6. Rozhodovací tabulka

| Situace | Postup |
| --- | --- |
| Změna zdrojového kódu, kterou lze provést a ověřit lokálně | Proveď samostatně bez komentáře; dodrž TODO bod. |
| Úkol lze vykonat v terminálu, ale dostupná AI nemá přístup nebo oprávnění | Připrav samostatný prompt pro CLI AI. |
| Úkol vyžaduje Android Studio/GUI, emulátor u uživatele, fyzické zařízení nebo externí službu | Připrav návod pro začátečníka s očekávaným výsledkem a požadavkem na výsledek zpět. |

## 7. Komunikační zásady

Neposílej nevyžádané shrnutí „co jsem udělal“, neomlouvej se a nevypisuj úvahy nahlas. Nehádej kontext; nejdřív hledej v souborech a konfiguraci. Komunikuj česky, stručně a pouze při potřebě vstupu, blokaci nebo dokončení. Prompty a návody vždy vlož do samostatného kopírovatelného bloku. Uváděj skutečně spuštěné příkazy a jejich výsledek; nerozšiřuj dílčí ověření na tvrzení o celkové kvalitě.

## 8. Pravidla kvality

Po každé změně ověř relevantní test, build, lint nebo kontrolu kódu podle dostupného prostředí. Pokud ověření nelze spustit, přesně uveď důvod. Neměň nic mimo rozsah bodu bez nového záznamu v `opravy-todo.md`. Před rozsáhlou či rizikovou změnou udělej Git commit nebo zálohu, aniž bys přepsal cizí změny. Nepoužívej destruktivní migraci Room pro uživatelská data. Nepřidávej oprávnění ani síťové služby bez nutnosti a zdůvodnění. Chraň uložené skladby, playlisty a URI. Přihlašovací údaje nikdy neukládej do repozitáře.

## 9. Specifika projektu

- Primární jazyk je Kotlin; Gradle skripty jsou Groovy. Zachovávej JVM target 17 a aktuální namespace/application ID `com.example.musicmanager`, dokud bod TODO výslovně neřeší jejich změnu.
- Datová vrstva používá Room; změna entity vyžaduje aktualizaci schématu a migrační test. Aktuální databáze má verzi 2.
- DI je přes Hilt; aplikační třída `MusicManagerApp` a `@AndroidEntryPoint` v `MainActivity` jsou součástí startovacího toku.
- Obrazovky jsou Compose a navigují přes `NavHost` v `MainActivity.kt`. Při úpravě navigace aktualizuj route i argumenty.
- Výběr mediálních souborů a jejich URI musí zůstat dostupný po restartu; ověř oprávnění poskytovatele URI.
- `PlayerBar` používá ExoPlayer z Media3; vždy uvolni player a zachovej správné vlastnictví jeho životního cyklu.
- Export je JSON přes Android document picker. Chyby zápisu musí být viditelné a vlastnictví `OutputStream` jednoznačné.
- GitHub Actions sestavuje debug APK; změny build konfigurace ověř v CI-kompatibilním prostředí.
- Zvláštní pozornost zadaná uživatelem: žádná.
- Omezení průzkumu: GitHub konektor vrátil 404 pro `README.md` a nevrátil otevřené issues; lokální checkout je proto primárním zdrojem. README, testy, lint konfigurace, Gradle Wrapper properties/JAR a seznam závislostí testů v checkoutu chybí. Build příkaz selhal ještě před Gradle kvůli chybějícímu systémovému `gradle`; nelze z toho vyvozovat, zda zdrojový kód kompiluje.
