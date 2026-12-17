# Etap 3 — Moje zainteresowania

Prosta aplikacja Android napisana w Kotlinie i Jetpack Compose. Ekran zawiera nagłówek, opis, grafikę z zasobów aplikacji oraz dwa pola umiejętności ułożone obok siebie z użyciem `Column`, `Row` i `Modifier`.

## Uruchomienie w Android Studio

1. Otwórz folder `Etap3` jako osobny projekt w Android Studio.
2. Poczekaj na synchronizację Gradle.
3. Wybierz uruchomione urządzenie lub emulator z Androidem API 24+.
4. Wybierz konfigurację `app` i kliknij **Run**.

## Uruchomienie z terminala

W folderze `Etap3` wykonaj:

```shell
./gradlew installDebug
adb shell am start -n pl.draxxer.mojaklasa/.MainActivity
```

Aby tylko zbudować APK:

```shell
./gradlew assembleDebug
```

Wymagany jest Android SDK; w razie potrzeby wskaż jego lokalizację w `local.properties` jako `sdk.dir=...`.

## Zrzut ekranu

Zrzut uruchomionej aplikacji znajduje się w `screenshots/moje-zainteresowania-emulator.png`.

Dane zainteresowań i umiejętności można zmienić w `app/src/main/java/pl/draxxer/mojaklasa/MainActivity.kt`.
