# SwipeDE Keyboard – was anders ist

SwipeDE Keyboard ist eine **veränderte Version von [FUTO Keyboard](https://github.com/futo-org/android-keyboard)**
mit dem Ziel, deutsches Wischen (Swipe/Gesture Typing) so gut zu machen wie bei den großen
Tastaturen. Es ist kein Produkt von FUTO und wird von FUTO nicht unterstützt. Fehler bitte hier im
Repository melden, nicht bei FUTO.

Entstanden ist der Fork als Hobby-Projekt mit sehr starker Hilfe eines KI-Assistenten (Claude).

## Änderungen gegenüber FUTO Keyboard

- **Deutsches Kontext-Sprachmodell** (`java/assets/swipede/german_context_lm_v4`): bewertet die
  Kandidaten der Wisch-Erkennung mit den bereits geschriebenen Wörtern. Groß-/Kleinschreibung,
  Satzanfänge, Kommas und Zahlen werden berücksichtigt („Sie“/„sie“, „Essen“/„essen“).
  65.536 Wörter mit eigener Zeile, 1,34 Mio. Wörterbuch-Wörter über Wortendungs-Klassen,
  Tabellen in 16/8 Bit (`tables.bin`, wird direkt aus der Datei gelesen): etwa 20 MB + 61 MB statt 356 MB.
- **Nachkorrektur:** Sobald das nächste Wort gewischt ist, wird das vorige Wort mit diesem rechten
  Kontext noch einmal geprüft und ggf. ausgetauscht (z. B. „an besten“ → „am besten“), solange es
  unverändert vor dem Cursor steht.
- **Unbekannte Wörter** (eigenes Wörterbuch, gelernte Wörter) bekommen eine faire Bewertung relativ
  zum Modell statt einer festen Zahl.
- **Wisch-Engine** (swipe-library, GPLv3): Groß-/Kleinschreibung für Umlaute (Ü/ü wurden byteweise
  verglichen), Unterstützung des neuen Modellformats; Quelltext:
  [jblechert/swipe-library, Zweig `swipede`](https://github.com/jblechert/swipe-library/tree/swipede).
- **Kleinere Fehlerbehebungen:** gewischtes Wort per Rücktaste zurückholen, Großbuchstaben-Umlaute
  auf Layouts mit Umlauttasten, falsche „anstößig“-Markierungen in der deutschen Wortliste.
- **Sonstiges:** Theme „AMOLED Dark Gray“, Transformer-Modell für Tippen auch auf QWERTZ/AZERTY.
- **Umbenennung:** eigener Name, eigenes Icon, eigene Paket-ID (`io.github.jblechert.swipede`, lässt
  sich neben FUTO Keyboard installieren), keine Update-Abfrage bei FUTO, Absturzberichte nicht an FUTO.
  Die Bezahlfunktionen von FUTO Keyboard sind unverändert (so verlangt es die Lizenz).

## Empfohlenes Wörterbuch

Die Messungen beruhen auf dem großen deutschen Wörterbuch `main_de.dict` aus
[Helium314/aosp-dictionaries](https://codeberg.org/Helium314/aosp-dictionaries) (1,34 Mio. Wörter,
Wortlisten CC BY 4.0), das auch über FUTOs Wörterbuchseite (keyboard.futo.tech/dictionaries)
erhältlich ist: Datei herunterladen, mit SwipeDE Keyboard öffnen und den Import bestätigen.

## Messungen

Strikt gezählt: Das richtige Wort muss an erster Stelle stehen, mit richtiger Groß-/Kleinschreibung.
Gemessen auf dem PC mit derselben Wisch-Engine wie in der App, Wörterbuch `main_de` (s. o.).

| Test | ohne deutsches Sprachmodell (wie FUTO Keyboard) | SwipeDE |
|---|---|---|
| swipe-5 (1.399 echte deutsche Wischer, futo-org/swipe.futo.org) | 84,4 % | 89,6 % |
| Chat-Sätze (4.489 Wischer, Forenkommentare ab 2025, nicht im Training) | 91,8 % | 97,2 % |
| vorheriges Wort, ohne → mit Nachkorrektur (1.511 Wortpaare) | – | 96,6 % → 97,0 % |

## Lizenzen und Quellen

- **App-Code:** [FUTO Source First License 1.1](LICENSE.md) – Weitergabe nur kostenlos und
  nicht-kommerziell. Das ist *source-available*, keine Open-Source-Lizenz im Sinne der OSI.
- **Wisch-Engine (swipe-library):** GNU GPL v3, Quelltext siehe oben; die gebaute Bibliothek liegt
  in `libs-swipede/`.
- **FUTO-Wischmodell (Encoder):** FUTO Model Weights License – *Powered by FUTO Swipe*.
- **Deutsches Sprachmodell:** CC BY 4.0 (siehe `java/assets/swipede/german_context_lm_v4/LICENSE.txt`), selbst trainiert
  ([Skripte: jblechert/swipede-lm](https://github.com/jblechert/swipede-lm)) auf
  - Tatoeba (CC BY 2.0 FR, tatoeba.org),
  - Leipzig Corpora Collection, deutsche Satzkorpora news 2023, web 2021, Wikipedia 2021
    (D. Goldhahn, T. Eckart, U. Quasthoff: *Building Large Monolingual Dictionaries at the Leipzig
    Corpora Collection*, LREC 2012),
  - C4 (ODC-BY, allenai/c4) und FineWeb-2 (ODC-BY, HuggingFaceFW/fineweb-2), beide aus Common Crawl;
  - Wörterbuch-Wörter aus Helium314/aosp-dictionaries `main_de` (CC BY 4.0).
- **Testdaten:** swipe-5 aus futo-org/swipe.futo.org (MIT).
