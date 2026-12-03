# SwipeDE Keyboard

SwipeDE Keyboard ist eine **inoffizielle, veränderte Version von [FUTO Keyboard](https://github.com/futo-org/android-keyboard)**.
Sie ergänzt FUTOs Wisch-Erkennung um ein deutsches Sprachmodell. Alles andere ist FUTO Keyboard.
SwipeDE ist kein Produkt von FUTO und wird von FUTO nicht unterstützt: Fehler bitte
[hier melden](https://github.com/jblechert/android-keyboard/issues), nicht bei FUTO.

Die eigentliche Wisch-Erkennung, **FUTO Swipe**, stammt unverändert von FUTO. Ohne FUTOs Tastatur und
Wischmodell gäbe es dieses Projekt nicht. Entstanden ist es als Hobby-Projekt mit sehr starker Hilfe
von KI-Assistenten (Claude).

## Unterschiede zu FUTO Keyboard

Basis ist FUTOs `master` vom 2. Dezember 2026 (Commit
[`e9f169b`](https://github.com/futo-org/android-keyboard/commit/e9f169b2b9cb613572224c62608de280b47c55d2)).
Alle Änderungen im Einzelnen:
[Vergleich e9f169b…swipede](https://github.com/jblechert/android-keyboard/compare/e9f169b2b9cb613572224c62608de280b47c55d2...swipede).

| Bereich | FUTO Keyboard | SwipeDE Keyboard |
|---|---|---|
| Wischen auf Deutsch | Wisch-Modell ohne Sprachmodell (FUTO liefert Sprachmodelle nur für Englisch) | zusätzlich ein deutsches Sprachmodell, das die Kandidaten mit den vorher geschriebenen Wörtern bewertet |
| Vorheriges Wort | bleibt, wie es gewischt wurde | wird nach dem nächsten Wischen mit dem neuen Kontext noch einmal geprüft (z. B. „an besten“ → „am besten“), solange es unverändert vor dem Cursor steht |
| Wisch-Engine (swipe-library) | FUTOs Bibliothek aus `libs/` | veränderte Kopie in `libs-swipede/`, Quelltext unten |
| Großbuchstaben-Umlaute beim Wischen | Ä/Ö/Ü werden auf Layouts mit Umlauttasten als A/O/U gesucht | auf die Umlauttasten abgebildet |
| Rücktaste nach dem Wischen | holt das gewischte Wort nicht zur Korrektur zurück | holt es zurück |
| Transformer-Modell fürs Tippen | nur auf QWERTY-Layouts | auch auf QWERTZ und AZERTY |
| Themes | – | zusätzlich „AMOLED Dark Gray“ |
| Name, Icon, Paket-ID | FUTO Keyboard, `org.futo.inputmethod.latin` | SwipeDE Keyboard, `io.github.jblechert.swipede`; lässt sich neben FUTO Keyboard installieren |
| Hilfe, Einrichtung, Absturzberichte | verweisen auf FUTO | verweisen auf dieses Repository; FUTOs Support-Kanäle (E-Mail, Discord, Chat) sind aus der Hilfe entfernt, damit SwipeDE-Fragen nicht bei FUTO landen |
| Update-Prüfung | fragt FUTOs Update-Server | aus (FUTOs Server kennt keine SwipeDE-Versionen) |
| Bezahlen | FUTO Pay | **unverändert FUTO Pay**, siehe unten |

Außerdem enthält der Fork eine korrigierte Quelle der deutschen Wortliste
(`dictionaries/de_wordlist.combined.gz`: falsche „anstößig“-Markierungen entfernt, Abkürzungen
niedriger gewichtet). Das eingebaute Wörterbuch der App wird daraus **nicht** neu gebaut; die Korrektur
wirkt erst, wenn jemand das Wörterbuch aus dieser Quelle neu erzeugt.

Andere Sprachen und Funktionen (Tippen, Spracheingabe, Themes, Wörterbücher) sind FUTO Keyboard. Die
Änderungen an der Wisch-Engine gelten für alle Sprachen, gemessen habe ich nur Deutsch.

### Bezahlen: bitte FUTO unterstützen

FUTO Keyboard ist kostenpflichtige Software, die man auch unbezahlt nutzen darf; FUTO finanziert mit den
Zahlungen nach eigener Aussage die weitere Entwicklung von FUTO Keyboard und anderen FUTO-Projekten. Die
Bezahlfunktion ist in SwipeDE unverändert (das verlangt auch die Lizenz).

SwipeDE ist zum allergrößten Teil FUTOs Arbeit. **Wenn dir SwipeDE gefällt, bezahl bitte FUTO**, in der App
unter „Zahlung“ (FUTO Pay). Das Geld geht vollständig an FUTO; SwipeDE nimmt kein Geld.

## Empfohlenes Wörterbuch

Die Messungen beruhen auf dem großen deutschen Wörterbuch `main_de.dict` aus
[Helium314/aosp-dictionaries](https://codeberg.org/Helium314/aosp-dictionaries) (1,34 Mio. Wörter,
Wortlisten CC BY 4.0), das auch über FUTOs Wörterbuchseite (keyboard.futo.tech/dictionaries)
erhältlich ist: Datei herunterladen, mit SwipeDE Keyboard öffnen und den Import bestätigen.

## Messungen

Strikt gezählt: Das richtige Wort muss an erster Stelle stehen, mit richtiger Groß-/Kleinschreibung.
Gemessen auf dem PC mit derselben Wisch-Engine wie in der App und dem Wörterbuch `main_de`.

| Test | ohne deutsches Sprachmodell | mit (SwipeDE) |
|---|---|---|
| swipe-5: 1.399 echte deutsche Wischer aus [futo-org/swipe.futo.org](https://huggingface.co/datasets/futo-org/swipe.futo.org) | 84,4 % | 89,6 % |
| Chat-Sätze: 4.489 Wischer zu Forenkommentaren ab 2025 (nicht im Training) | 91,8 % | 97,2 % |
| vorheriges Wort ohne → mit Nachkorrektur (1.511 Wortpaare) | – | 96,6 % → 97,0 % |

Die Chat-Sätze sind echte Wisch-Spuren aus swipe-5, neu zu Sätzen zusammengesetzt. Die Gewichte, mit denen
Wisch-Modell und Sprachmodell verrechnet werden, sind auf swipe-5 abgestimmt; die swipe-5-Zahl ist deshalb
eher optimistisch.

Speicher: Das Sprachmodell braucht etwa 20 MB (Netz) und 61 MB Tabellen, die direkt aus der Datei gelesen
werden, sodass nur benutzte Teile im RAM liegen.

## Lizenzen und Quellen

- **App-Code:** [FUTO Source First License 1.1](LICENSE.md): Weitergabe nur kostenlos und
  nicht-kommerziell. Das ist *source-available*, keine Open-Source-Lizenz im Sinne der OSI. Für meine
  eigenen Änderungen gilt: FUTO darf sie ohne Weiteres in FUTO Keyboard übernehmen.
- **Wisch-Engine:** GNU GPL v3. Quelltext: Zweig `swipede` von
  [jblechert/swipe-library](https://github.com/jblechert/swipe-library/tree/swipede), einer veränderten
  Kopie von [FUTOs swipe-library](https://gitlab.futo.org/keyboard/swipe-library). Die gebaute Bibliothek
  liegt in `libs-swipede/`.
- **FUTO-Swipe-Modelle** (`java/assets/futo-swipe`, unverändert): FUTO Model Weights License 1.0,
  *Powered by FUTO Swipe*. `java/assets/swipede/scoring.json` ist FUTOs `scoring.json` mit einem
  **zusätzlichen Eintrag** für das deutsche Sprachmodell (von mir verändert).
- **Deutsches Sprachmodell** (`java/assets/swipede/german_context_lm_v4`): CC BY 4.0, siehe `LICENSE.txt`
  dort. Selbst trainiert ([Skripte: jblechert/swipede-lm](https://github.com/jblechert/swipede-lm)) auf
  - Tatoeba (CC BY 2.0 FR, tatoeba.org),
  - Leipzig Corpora Collection, deutsche Satzkorpora news 2023, web 2021, Wikipedia 2021
    (D. Goldhahn, T. Eckart, U. Quasthoff: *Building Large Monolingual Dictionaries at the Leipzig
    Corpora Collection*, LREC 2012),
  - C4 (ODC-BY, allenai/c4) und FineWeb-2 (ODC-BY, HuggingFaceFW/fineweb-2), beide aus Common Crawl;
  - Wörterbuch-Wörter aus Helium314/aosp-dictionaries `main_de` (CC BY 4.0).

  Ausgaben der FUTO-Swipe-Modelle wurden nicht zum Training des Sprachmodells verwendet.
- **Testdaten:** swipe-5 aus futo-org/swipe.futo.org (MIT).
