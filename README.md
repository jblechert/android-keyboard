# SwipeDE Keyboard

**Inoffizieller Fork von [FUTO Keyboard](https://github.com/futo-org/android-keyboard) mit einem deutschen
Sprachmodell fürs Wischen.**
*Unofficial fork of FUTO Keyboard that adds a German language model to swipe typing.*

> **Hinweis / Notice:** Dies ist eine **veränderte Version** von FUTO Keyboard. Sie ist kein Produkt von FUTO
> und wird nicht von FUTO unterstützt. *This is a modified version of FUTO Keyboard. It is not made, endorsed or
> supported by FUTO.* Wisch-Erkennung: **Powered by FUTO Swipe** (FUTO Model Weights License).

Was anders ist als bei FUTO Keyboard, Messungen, Lizenzen und Quellen: **[SWIPEDE.md](SWIPEDE.md)**.

**Installation:** APK unter [Releases](https://github.com/jblechert/android-keyboard/releases) herunterladen
und installieren (Android 7 oder neuer). Danach das große deutsche Wörterbuch importieren, siehe SWIPEDE.md.

**Fehler und Fragen** bitte [hier melden](https://github.com/jblechert/android-keyboard/issues), **nicht bei FUTO**.
*Please report problems here, not to FUTO.*

## FUTO unterstützen / Support FUTO

SwipeDE ist zum allergrößten Teil die Arbeit von FUTO: Tastatur, Wisch-Erkennung und Wischmodell stammen
von FUTO, SwipeDE ergänzt nur das deutsche Sprachmodell. FUTO Keyboard ist kostenpflichtige Software, die man
auch unbezahlt nutzen darf; FUTO finanziert mit den Zahlungen nach eigener Aussage die weitere Entwicklung von
FUTO Keyboard und anderen FUTO-Projekten.

**Wenn dir SwipeDE gefällt, bezahl bitte FUTO:** in der App unter „Zahlung“ (FUTO Pay). Das Geld geht
vollständig an FUTO. SwipeDE selbst nimmt kein Geld und hat keine Verbindung zu FUTO.

*SwipeDE is almost entirely FUTO's work. If you like it, please pay FUTO via "Payment" in the app (FUTO Pay).
The money goes to FUTO; SwipeDE takes no money and is not affiliated with FUTO.*

## APK-Signatur / APK signing

Die APKs unter Releases sind mit einem eigenen SwipeDE-Schlüssel signiert, **nicht** mit FUTOs Schlüssel.
*Release APKs are signed with SwipeDE's own key, not FUTO's.*

```
SHA-256: B9:AD:86:E5:04:85:42:40:09:94:BC:31:EF:F9:75:5B:19:55:9E:91:72:02:DE:57:06:4E:76:5F:41:A1:28:FF
```

## Selbst bauen / Building

```
git clone --recursive -b swipede https://github.com/jblechert/android-keyboard.git
cd android-keyboard
./gradlew assembleStableRelease
```

Die Wisch-Bibliothek liegt fertig gebaut in `libs-swipede/`; ihr Quelltext (GPLv3) ist der Zweig `swipede` von
[jblechert/swipe-library](https://github.com/jblechert/swipe-library/tree/swipede).

## FUTO Keyboard

SwipeDE beruht auf FUTO Keyboard, einem Fork von LatinIME. Lizenz: [FUTO Source First License 1.1](LICENSE.md).
Das Original-README mit FUTOs Downloads, Signaturen und Beitragsregeln steht im
[FUTO-Repository](https://github.com/futo-org/android-keyboard#readme).
