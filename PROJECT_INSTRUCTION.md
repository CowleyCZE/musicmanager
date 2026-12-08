# PROJECT INSTRUCTION — musicmanager

==================================================
0. HLAVIČKA
==================================================
Tento soubor je hlavní autoritou pro práci na projektu musicmanager. AI se jím musí řídit ve všech úkolech. Doporučuje se ho načíst na začátku každé nové session.
Doplňkový soubor AI-INSTRUKCE.md zůstává platný jako rozšiřující dokumentace — nikdy ho nepřepisovat ani nemaž.
Komunikace vždy v češtině, včetně commit zpráv.

==================================================
1. START NOVÉ SESSION
==================================================
Na začátku session si AI načte a ověří:
1. PROJECT_INSTRUCTION.md (tento soubor) a AI-INSTRUKCE.md.
2. opravy-todo.md — seznam známých problémů a rozpracovaných úkolů.
3. app/build.gradle a build.gradle (root) — aktuální konfigurace, verze Room DB.
4. Strukturu modulu: app/src/main/java/... (Compose UI, Room, Hilt, přehrávání přes Media3).
Práce se provádí přímo na větvi main. Bez souhlasu uživatele nevytvářet nové větve ani PR.

==================================================
2. POSTUP PRÁCE A GIT
==================================================
1. Před úpravou si přečti relevantní soubory a opravy-todo.md.
2. Menší změny Commituj přímo do main, zprávy v češtině, bez `--force`.
3. Před každým commitem spusť ověření (sekce 3). Nesplněný build/test = nejdřív opravit.
4. Rozpracovanou práci popis v opravy-todo.md, aby ji příští session mohla navázat.
5. Nikdy neměň verzi Room databáze bez migrace a bez souhlasu uživatele.
6. CI: android.yml (Gradle 8.5, JDK 17, `./gradlew assembleDebug`).

==================================================
3. PŘÍKAZY
==================================================
Ověření buildu (hlavní brána):
- `./gradlew assembleDebug`
Testy jednotek:
- `./gradlew testDebugUnitTest`
Lint:
- `./gradlew lint`
POZOR — ZNÁMÝ PROBLÉM: soubor `gradle/wrapper/gradle-wrapper.jar` chybí, takže `./gradlew` lokálně selhává („Wrapper" chyba). Před prvním spuštěním je potřeba wrapper opravit (např. `gradle wrapper --gradle-version 8.5` z lokální instalace Gradle). Než to uživatel schválí, uveduj tuto skutečnost v každém výpisu příkazů.

==================================================
4. ZNÁMÉ PRE-EXISTING PROBLÉMY
==================================================
- Chybí `gradle/wrapper/gradle-wrapper.jar` → lokální Gradle buildy selhávají; CI to může mít řešené jinak. Řešení vyžaduje rozhodnutí uživatele.
- Room DB je ve verzi 2 — jakákoli změna schématu vyžaduje migraci, jinak padá běhová chyba.
- TODO/rozpracované body se sledují v opravy-todo.md.

==================================================
5. BODY VYŽADUJÍCÍ ROZHODNUTÍ UŽIVATELE
==================================================
- Změna verze Room DB a psaní migrací.
- Zásah do oprávnění (READ_MEDIA_AUDIO apod.) v AndroidManifestu.
- Změna minSdk/targetSdk.
- Oprava Gradle wrapperu.
- Jakákoli změna publikace (release, signing config).

==================================================
6. BODY PRO AI V CLI
==================================================
- Nikdy nespouštěj `./gradlew` bez upozornění, že wrapper.jar chybí.
- Nemaž ani nepřejmenovávej soubory v app/src/main/ bez souhlasu.
- Nemeduj CI workflow android.yml.
- Neuváděj falešné výsledky testů — pokud testy nemohou běžet, napiš to.

==================================================
7. ŽÁDOST O INFORMACE PŘES AI V CLI
==================================================
Pokud AI potřebuje informaci od uživatele (rozhodnutí, přístup, chybějící detail), zeptá se ho jasně a konkrétně přímo v CLI (v češtině) a čeká na odpověď. Nepředpokládej.

==================================================
8. TECHNICKÉ ZVYKY
==================================================
- Kotlin 1.9.22, Compose, Hilt, Room, Media3.
- Idiomatický Kotlin, nullable typy ošetřovat explicitně.
- Commit zprávy krátké a v češtině.
- Většina zásuvných modulů je definovaná v root build.gradle; neměň verzování knihoven bez nutnosti.

==================================================
9. DOKUMENTACE
==================================================
- PROJECT_INSTRUCTION.md — hlavní autorita (tento soubor).
- AI-INSTRUKCE.md — rozšiřující instrukce pro AI.
- opravy-todo.md — aktuální TODO a známé chyby.
- CI: android.yml.
