# Opravy a vylepšení – MusicManager
Poslední aktualizace: 2026-11-28
Legenda: [ ] nehotovo | [~] rozpracováno | [x] hotovo
Priority: P1 kritické | P2 důležité | P3 vylepšení

## Souhrn
MusicManager je raná Android aplikace v Kotlinu a Jetpack Compose pro evidenci skladeb, jejich přehrávání, playlisty a export JSON. Základní obrazovky a Room/Hilt vrstva existují, ale hledání je nefunkční, ukládání URI vybraných souborů nepersistuje přístup a změna schématu databáze může smazat veškerá uživatelská data. Playlisty nemají dokončený uživatelský tok; chybějí testy a lokální build nelze ověřit, protože chybí Gradle i wrapper JAR.

## Body
### 1. [ ] Zachovat data při migraci Room (P1, typ: chyba kódu)
- Soubor/funkce: `app/src/main/java/com/example/musicmanager/di/AppModule.kt:27-32`; `app/src/main/java/com/example/musicmanager/data/db/MusicDatabase.kt:12`
- Popis problému: `fallbackToDestructiveMigration()` při chybějící migraci smaže databázi; současná verze schématu je 2 a žádná migrace ani export schématu v repozitáři není.
- Navržené řešení: odstranit destruktivní fallback, zapnout export schématu Room a přidat verzované migrace pro každou změnu schématu. Uživatelům bez dostupné migrace zobrazit obnovitelnou chybu a nabídnout zálohu dat před upgradem.
- Ověření: instrumentační test vytvoří databázi na starém schématu s písní a playlistem, provede migraci a ověří zachování všech záznamů; ověřit také čistou instalaci.
- Závislosti: žádné
- Poznámka po dokončení: vyplní se po dokončení

### 2. [ ] Zprovoznit hledání skladeb (P1, typ: chyba funkce)
- Soubor/funkce: `app/src/main/java/com/example/musicmanager/viewmodel/SongViewModel.kt:32-34`; `app/src/main/java/com/example/musicmanager/data/repository/SongRepository.kt:23`; `app/src/main/java/com/example/musicmanager/ui/screen/SongListScreen.kt:54-57`
- Popis problému: UI volá `viewModel.search(query)`, ale tělo funkce nic neudělá; `songs` stále odebírá pouze `getAllSongs()`, takže seznam nereaguje na hledaný text. Repository již má `searchSongs`, ale není zapojené.
- Navržené řešení: vystavit ve ViewModelu stav dotazu a odvozený `Flow` přes `flatMapLatest` mezi `getAllSongs()` a `searchSongs(query)`; při prázdném dotazu zobrazit všechny skladby. Zrušit starší dotazy a případně omezit rychlé změny pomocí debounce.
- Ověření: test ViewModelu/DAO vloží dvě skladby a ověří prázdný dotaz, částečnou shodu, žádnou shodu a rychlou změnu dotazu; ručně potvrdit aktualizaci seznamu.
- Závislosti: žádné
- Poznámka po dokončení: vyplní se po dokončení

### 3. [ ] Udržet přístup k vybraným audio a cover souborům (P1, typ: chyba funkce)
- Soubor/funkce: `app/src/main/java/com/example/musicmanager/ui/screen/SongInputScreen.kt:55-62`; `app/src/main/AndroidManifest.xml:3-5`; `app/src/main/java/com/example/musicmanager/data/model/Song.kt:9-10`
- Popis problému: `GetContent` vrací URI, jehož oprávnění není trvale převzato. Aplikace ukládá URI do Room a používá jej po opětovném spuštění, kdy poskytovatel může přístup odmítnout. Pro systémový výběr dokumentu nejsou přitom deklarovaná oprávnění k celému úložišti potřeba.
- Navržené řešení: použít `OpenDocument` pro audio i obrázek a po výběru převzít `FLAG_GRANT_READ_URI_PERMISSION` přes `ContentResolver.takePersistableUriPermission`; ošetřit URI, jejichž poskytovatel trvalé oprávnění nepodporuje, bezpečným kopírováním do interního úložiště. Přístup při smazání skladby uvolnit, pokud už na URI nic neodkazuje.
- Ověření: vybrat audio a cover, aplikaci ukončit a znovu spustit, ověřit přehrání i načtení obrázku; testovat také odebrané nebo neplatné URI.
- Závislosti: žádné
- Poznámka po dokončení: vyplní se po dokončení

### 4. [ ] Dokončit přidávání skladeb do playlistu (P2, typ: chybějící funkce)
- Soubor/funkce: `app/src/main/java/com/example/musicmanager/ui/screen/PlaylistScreen.kt:45-47`; `app/src/main/java/com/example/musicmanager/viewmodel/SongViewModel.kt:51-55`; `app/src/main/java/com/example/musicmanager/data/dao/PlaylistDao.kt`
- Popis problému: playlist lze vytvořit a zobrazit, ale klepnutí na řádek nedělá nic. Neexistuje obrazovka detailu playlistu ani UI pro vložení skladby, ačkoli DAO i ViewModel mají vložení vazby a čtení skladeb.
- Navržené řešení: doplnit navigační cíl s ID playlistu, zobrazit jeho skladby a prázdný stav, přidat akci pro výběr skladeb a propojit ji s `addSongToPlaylist`. Ošetřit duplicitní vložení a neplatná ID.
- Ověření: UI/instrumentační test vytvoří playlist, přidá skladbu, otevře jeho detail, zkontroluje obsah po restartu a ověří duplicitní přidání.
- Závislosti: žádné
- Poznámka po dokončení: vyplní se po dokončení

### 5. [ ] Zajistit konzistentní export a zobrazit chyby (P2, typ: chyba logiky)
- Soubor/funkce: `app/src/main/java/com/example/musicmanager/viewmodel/SongViewModel.kt:58-63`; `app/src/main/java/com/example/musicmanager/ui/screen/SongListScreen.kt:37-43`; `app/src/main/java/com/example/musicmanager/util/JsonExporter.kt:11-29`
- Popis problému: export běží asynchronně bez výsledku pro UI, čte momentální `songs.value` a potlačí chybové stavy vůči uživateli. Při selhání otevření výstupu se akce tiše neprovede. Exportér navíc zavírá stream předaný volajícímu a argument `Context` nepoužívá.
- Navržené řešení: změnit export na suspend funkci vracející výsledek, načíst aktuální kompletní data z DAO/repository v okamžiku exportu, bezpečně zapisovat přes `use` na straně vlastníka streamu, nezavírat cizí stream uvnitř exporteru a v UI zobrazit průběh, úspěch i chybu. Odstranit nepoužívaný parametr Context.
- Ověření: test exportu porovná JSON se všemi poli včetně null hodnot a diakritiky; test streamu vyvolá chybu zápisu; ručně ověřit export prázdné databáze a chybovou hlášku.
- Závislosti: žádné
- Poznámka po dokončení: vyplní se po dokončení

### 6. [ ] Přidat automatické testy datové a uživatelské logiky (P2, typ: chybějící funkce)
- Soubor/funkce: chybí `app/src/test/` a `app/src/androidTest/`; konfigurace `app/build.gradle`
- Popis problému: repozitář neobsahuje testovací zdrojové soubory ani závislosti pro JUnit/AndroidX testy. Hledání, databáze, export a navigační akce proto nemají automatickou regresní kontrolu.
- Navržené řešení: doplnit odpovídající testovací závislosti a testy pro DAO/repository, hledání ve ViewModelu, JSON export, migrace Room a hlavní tok vytvoření a úpravy skladby. Do CI přidat spuštění `testDebugUnitTest` a případně instrumentačních testů na emulátoru.
- Ověření: všechny nově přidané testy projdou lokálně a v GitHub Actions; neoznačovat instrumentační pokrytí za ověřené bez běhu na emulátoru.
- Závislosti: 1, 2, 5
- Poznámka po dokončení: vyplní se po dokončení

### 7. [ ] Doplnit ověřitelný Gradle Wrapper a zprovoznit build CI (P2, typ: vylepšení)
- Soubor/funkce: `gradlew:1-11`; chybí `gradle/wrapper/gradle-wrapper.jar` a `gradle/wrapper/gradle-wrapper.properties`; `.github/workflows/android.yml:20-25`
- Popis problému: skript `gradlew` při chybějícím JAR přechází na systémový `gradle`, který v tomto prostředí není nainstalovaný (`./gradlew assembleDebug` skončil chybou `gradle: command not found`). V CI se používá `gradle/gradle-build-action@v2` s Gradle 8.5, ale reprodukovatelný wrapper chybí.
- Navržené řešení: vygenerovat standardní Gradle Wrapper s kompatibilní verzí 8.2 nebo ověřenou verzí pro Android Gradle Plugin 8.2.2, přidat wrapper properties/JAR a používat wrapper také v CI. Ověřit kompatibilitu běhového prostředí JDK 17 a verzí pluginů.
- Ověření: na čistém prostředí bez globální instalace Gradle spustit `./gradlew --version` a `./gradlew assembleDebug`; stejný příkaz projde v CI a APK se vytvoří jako artefakt.
- Závislosti: žádné
- Poznámka po dokončení: vyplní se po dokončení

### 8. [ ] Zpřístupnit přehrávání a stav při nedostupném médiu (P2, typ: chyba funkce)
- Soubor/funkce: `app/src/main/java/com/example/musicmanager/ui/component/PlayerBar.kt:18-79`; `app/src/main/java/com/example/musicmanager/ui/screen/SongDetailScreen.kt:34-54`; `app/src/main/AndroidManifest.xml`
- Popis problému: ovládací prvky neukazují chybu načtení ani stav bufferování. Hledání skladby podle neplatného ID tiše zobrazí prázdný detail. Manifest deklaruje oprávnění foreground service, ale není zaregistrována služba přehrávání; po opuštění obrazovky se player uvolní, takže přehrávání na pozadí není podporováno.
- Navržené řešení: sledovat Media3 stav a chyby přehrávače a zobrazit srozumitelný stav v UI; při neexistující skladbě zobrazit prázdný stav a návrat. Rozhodnout, zda je přehrávání na pozadí součástí požadovaného chování; pokud ano, přesunout player do MediaSessionService a správně deklarovat service/foreground service typ i notifikaci; jinak odstranit nepoužívané oprávnění.
- Ověření: testovat platné, chybné a nedostupné audio URI, chybu načítání, opuštění detailu a přehrávání při zhasnutém displeji podle zvolené podpory.
- Závislosti: 3
- Poznámka po dokončení: vyplní se po dokončení

### 9. [ ] Zpřesnit vlastnictví exportního streamu a odstranit mrtvý kód (P3, typ: vylepšení)
- Soubor/funkce: `app/src/main/java/com/example/musicmanager/util/JsonExporter.kt:3-4,11`; `app/src/main/java/com/example/musicmanager/ui/screen/SongListScreen.kt:6,9`
- Popis problému: `JsonExporter` importuje a přijímá nepoužité `Uri`/`Context`; `SongListScreen` importuje nepoužité `PlayArrow`. To zhoršuje čitelnost a může skrýt skutečně potřebné závislosti.
- Navržené řešení: odstranit nepoužité importy a zjednodušit signaturu exporteru; výslovně dokumentovat, která vrstva vlastní a zavírá stream.
- Ověření: spustit Kotlin/Android lint nebo kompilaci a zkontrolovat, že exportní testy z bodu 5 zůstávají zelené.
- Závislosti: 5
- Poznámka po dokončení: vyplní se po dokončení
