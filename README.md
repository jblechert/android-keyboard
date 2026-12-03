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
