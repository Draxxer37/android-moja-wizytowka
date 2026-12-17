# Etap 2 — Moja klasa

Prosta aplikacja Android napisana w Kotlinie i Jetpack Compose. Pokazuje nazwę szkoły, klasę oraz krótki opis kierunku kształcenia. Ekran zawiera `Column`, odstępy `padding`, teksty o różnych rozmiarach, własny komponent `DirectionCard(description: String)` i podgląd `@Preview`.

## Uruchomienie w Android Studio

1. Otwórz folder `Etap2` jako osobny projekt w Android Studio.
2. Poczekaj na synchronizację Gradle.
3. Wybierz uruchomione urządzenie lub emulator z Androidem API 24+.
4. Wybierz konfigurację `app` i kliknij **Run**.

## Uruchomienie z terminala

W folderze `Etap2` wykonaj:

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

Zrzut uruchomionej aplikacji znajduje się w `screenshots/moja-klasa-emulatol.png`.

Dane szkoły i klasy w ekranie są przykładowe i można je zmienić w `app/src/main/java/pl/draxxer/mojaklasa/MainActivity.kt`.
