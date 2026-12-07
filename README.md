# KU3 – Složení analogových hodin

Java aplikace pro složení výsledného obrázku analogových hodin zobrazujících čas **08:18:35** z dodaných rastrových vrstev (`imgs_hodiny/`).

## Požadavky

- **Java:** JDK 25 (`maven.compiler.source` / `target` = `25` v `pom.xml`)
- **Maven:** Apache Maven 3.x

## Struktura projektu

- `src/main/java/cz/osu/Main.java` – vstupní bod aplikace; spočítá úhly pro `08:18:35`, vykreslí hodiny, uloží `clock_081835.png` a zobrazí okno Swing (`MainWindow`).
- `src/main/java/cz/osu/ClockAngles.java` – výpočet úhlů hodinové, minutové a sekundové ručičky včetně plynulého posunu minutové a hodinové ručičky.
- `src/main/java/cz/osu/ClockRenderer.java` – načtení průhledných obrázků (`cifernik.png`, `hodinovka.png`, `minutovka.png`, `sekundovka.png`), rotace kolem středu pomocí `AffineTransform` a složení vrstev na bílé pozadí.
- `src/main/java/cz/osu/MainWindow.java` a `src/main/java/cz/osu/ImagePanel.java` – okno Swing pro zobrazení výsledného obrázku.
- `src/test/java/cz/osu/ClockRendererTest.java` – ověření výpočtu úhlů, plynulého posunu, validace vstupů, rotace a pořadí vrstev.
- `imgs_hodiny/` – zdrojové obrázky ciferníku a ručiček (průhledné varianty i varianty s bílým pozadím `B`).
- `PROTOKOL.md` – protokol řešení dle zadání v `KU3.pdf`.

## Sestavení a spuštění

### Kompilace

```powershell
mvn test-compile
```

### Spuštění aplikace

S otevřením okna Swing a uložením souboru `clock_081835.png`:

```powershell
java -cp target/classes cz.osu.Main
```

V headless režimu (pouze vygenerování `clock_081835.png`):

```powershell
java "-Djava.awt.headless=true" -cp target/classes cz.osu.Main
```

### Spuštění testů

```powershell
java -cp "target/classes;target/test-classes" cz.osu.ClockRendererTest
```
