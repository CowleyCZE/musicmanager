# Vymezení MVP a oprávnění k souborům (MUS-02)

Rozhodnutí z auditu 26. 12. 2026; projekt je pozastavený, tohle je
zapsaný rozsah pro případné oživení.

## MVP zahrnuje

- Ruční evidenci skladeb: název, text, popis stylu, zdroj, poznámka,
  audio soubor a cover vybrané uživatelem.
- Seznam, detail, playlisty, přehrávání vybrané skladby v aplikaci.
- Export evidence do JSON přes systémový dialog uložení.

## MVP nezahrnuje

- Automatické skenování úložiště / MediaStore knihovnu.
- Přehrávání na pozadí (foreground service), notifikace, widgety.
- Synchronizaci, účty, sdílení, úpravu metadat souborů.

## Oprávnění

- **Žádné oprávnění k úložišti.** Původní manifest deklaroval
  `READ_EXTERNAL_STORAGE`, `READ_MEDIA_AUDIO` a `FOREGROUND_SERVICE`,
  ale kód je nepoužíval: soubory se vybírají přes systémový picker a
  export přes `CreateDocument`. Deklarace byly odstraněny – aplikace
  tak při instalaci ani běhu nic nežádá a odpadá ošetření zamítnutí.
- Výběr souborů používá `OpenDocument` a po výběru se přebírá trvalé
  oprávnění k URI (`takePersistableUriPermission`), aby skladba šla
  přehrát i po restartu aplikace. Když poskytovatel trvalé oprávnění
  nepodporuje, URI může po restartu přestat fungovat – známé omezení
  prototypu (`opravy-todo.md` bod 3), řešením by bylo kopírování do
  interního úložiště.
- Pokud by se MVP někdy rozšířilo o skenování knihovny, bude potřeba
  `READ_MEDIA_AUDIO` (Android 13+) jako runtime oprávnění včetně
  ošetření zamítnutí – to je vědomě mimo současný rozsah.
