# itmeteam · Órleu Hack 2026

[Русский](README.md) | [Қазақша](README.kk.md) | **English**

Repository of the "itmeteam" team at the Órleu Hack 2026 hackathon ([hackathon.kz](https://hackathon.kz)). The solution is judged by the last commit at the deadline.

## About the project

QazaqTour helps hikers and tourists in Kazakhstan pick a route and stay on it where there is no signal: the gorges of the Trans-Ili Alatau, Kolsai, Charyn. The Android app already has a trail catalog with signal, water and eco-fee information, a map with navigation, a GPS tracker and an AI guide. User data stays on the phone, with no sign-up and no server of our own.

What works:

- 12 built-in routes with GPX tracks and elevation profiles, with more places loaded from OpenStreetMap
- difficulty and region filters, favorites, custom lists and reviews
- a map with place search, routing and voice prompts
- background hike recording and GPX export
- an AI guide on Gemini that picks a route locally when there is no key or internet
- a notification and animation when you unlock an achievement
- eco-signal (a marker for litter or damage, stored on the device for now), help and SOS screen, achievements
- Russian, Kazakh and English, light and dark themes

The catalog, tracks, hike recording and an overview map work offline. Search, routing, weather and photos need a connection.

## Demo

[Project presentation (PPTX, in Russian)](docs/presentation/QazaqTour.pptx)

[GitHub Actions](https://github.com/rishq/QazaqTour/actions) builds a debug APK on every push to `main` (artifact `qazaqtour-debug-apk`).

| Catalog | Route | Map | Tracker | AI guide |
|---|---|---|---|---|
| ![Catalog](docs/presentation/img/catalog.jpg) | ![Route](docs/presentation/img/detail.jpg) | ![Map](docs/presentation/img/map.jpg) | ![Tracker](docs/presentation/img/tracker.jpg) | ![AI guide](docs/presentation/img/advisor.jpg) |

## Stack

- Language and UI: Kotlin 2.0, Jetpack Compose, Material 3, Navigation Compose
- Architecture: ViewModel with unidirectional data flow, Coroutines, StateFlow, Koin
- Storage: Room, Preferences DataStore
- Networking: Retrofit, OkHttp, Kotlinx Serialization
- Maps and location: MapLibre Android SDK, Google Play Services Location
- External APIs: Google Gemini, Open-Meteo, OpenStreetMap (Overpass, Nominatim, routing.openstreetmap.de), Terrarium elevation tiles
- Checks: JUnit, Android Lint, GitHub Actions

## How to run

You need JDK 17, Android SDK 35 and a phone or emulator with Android 8.0 (API 26) or newer.

```bash
git clone https://github.com/rishq/QazaqTour.git
cd QazaqTour
cp .env.example .env    # add your Gemini key, or leave it empty
./gradlew assembleDebug # APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug  # install on a connected device
```

Set the Android SDK path with `ANDROID_HOME` or the `sdk.dir` line in `local.properties` (Android Studio creates it). `JAVA_HOME` must point to the JDK root, not its `bin` folder. On Windows use `.\gradlew.bat` instead of `./gradlew`.

Tests: `./gradlew testDebugUnitTest`.

## Environment variables

| Variable | Required | Purpose |
|---|---|---|
| `GEMINI_API_KEY` | no | AI guide answers through Google Gemini |

The guide works offline by default. For private debugging only, run `./gradlew assembleDebug -PlocalGemini=true`. Keep that APK private because it contains the key. Release builds omit the key.

All variables are listed in `.env.example` without real values. The `.env` file with keys is not committed: it is in `.gitignore`.

## Project structure

```
app/src/main/java/com/qazaqtour/app/
  core/data        Room, networking, repositories
  core/domain      models, repository interfaces, calculations
  core/di          Koin module
  core/ui          shared components and theme
  feature/         screens: catalog, map, tracker, profile and others
  navigation/      navigation graph
app/src/main/assets/   routes (JSON), GPX tracks, offline map
app/src/main/res/      resources and translations (values, values-kk, values-en)
app/src/test/          unit tests
docs/presentation/     presentation and its source
.github/workflows/     CI
```

## Team

| Member | Role |
|---|---|
| [rishq](https://github.com/rishq) | Android development: data, maps, GPS tracker, API integrations, CI |
| [wataee](https://github.com/wataee) | UI/UX: Compose screen design, localization, testing, presentation |
