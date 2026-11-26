# QazaqTour

Offline-first Android guide to Kazakhstan trails: MapLibre vector map with bundled tiles, six hiking routes with GPS tracking and voice prompts, and rich place cards. Russian UI.

## Structure

- `client/` — Android app (Kotlin, Jetpack Compose, Material 3)
- `download_tiles.py` — fetches the bundled OpenFreeMap vector tiles
- `download_photos.py` — fetches place photos from Wikimedia Commons
- `photo_credits.json` — photo sources and licenses

## Build

Requirements: JDK 17 and Android SDK 36.

```powershell
cd client
.\gradlew.bat :app:testDebugUnitTest :app:assembleDebug
```

APK: `client/app/build/outputs/apk/debug/app-debug.apk`.

## CI

`.github/workflows/android.yml` runs unit tests and builds the debug APK on every push and pull request.
