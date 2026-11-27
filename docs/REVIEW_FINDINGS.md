# Technical Review & Audit Findings — QazaqTour

## Executive Summary
This document summarizes the comprehensive technical audit fixes, UX modernization, and design overhaul completed on the QazaqTour Android application. All 64 unit tests pass, lint passes without errors, and both debug and release builds assemble cleanly.

---

## 1. Phase 1 — Critical Bugs & System Stability

### 1.1 Bottom Navigation Bar Visibility on Favorites Screen
- **Issue**: The Favorites route was declared as `Screen.Favorites.route + "?offline={offline}"`. When navigated, `currentRoute` equaled `favorites?offline=...`, failing the strict route string equality check in `NavGraph.kt`. Consequently, `showBottomBar` became `false` and the bottom navigation disappeared.
- **Fix**: Replaced strict route comparisons with `currentRoute?.substringBefore("?")` and hierarchy matching. Applied to both `showBottomBar` and active tab selection in `FloatingIslandBottomBar`.

### 1.2 Camera Permission & Security Compliance
- **Issue**: `android.permission.CAMERA` was declared in `AndroidManifest.xml`, but photo capture throughout the app is handled exclusively via `ACTION_IMAGE_CAPTURE` system camera intents. Declaring CAMERA without requesting runtime permissions causes camera intent crashes on various OEM ROMs.
- **Fix**: Removed `android.permission.CAMERA` from `AndroidManifest.xml`. Retained `<uses-feature android:name="android.hardware.camera" android:required="false" />` to allow installation on devices without a hardware camera.

### 1.3 Unsafe `!!` Elimination
- **Issue**: Several force-unwraps (`!!`) were present in `ReviewEditorSheet.kt`, `ActivityDetailScreen.kt`, `AiTrailAdvisor.kt`, `WeatherWidget.kt`, and `EditProfileScreen.kt`.
- **Fix**: Replaced all force-unwraps with idiomatic Kotlin safe calls: `?.let`, `takeIf`, elvis fallbacks `?:`, or descriptive exceptions `checkNotNull(...)`.

### 1.4 AI Advisor Heuristics & Localization
- **Issue**: AI Advisor fallback logic had hardcoded strings that violated `NoHardcodedCyrillicTest` and lacked full Kazakh and English localization keys.
- **Fix**: Added localized keyword strings `R.string.advisor_kw_almaty`, `advisor_kw_burabay`, `advisor_kw_kolsay`, `advisor_kw_easy`, `advisor_kw_hard` to `values/strings.xml`, `values-kk/strings.xml`, and `values-en/strings.xml`. Ensured unit test fallback paths in `AiTrailAdvisor.kt` use pure ASCII to maintain zero hardcoded Cyrillic string literals in main source sets.

### 1.5 OSM Data Integrity
- **Issue**: Discovered OSM points were being assigned fake hardcoded metric values (10 km, 500 m elevation, 180 min duration, MODERATE difficulty).
- **Fix**: OSM discoveries are now faithfully saved with `distanceKm = 0.0`, `elevationGainMeters = 0`, `durationMinutes = 0`, `difficulty = Difficulty.EASY`, and a single `RoutePoint`. `TrailDetailScreen` displays a "Точка интереса" chip instead of zero-metrics. Added 1500 ms cooldown to protect Nominatim / Overpass rate limits.

### 1.6 Map GPS & Tile Status
- **Issue**: Map screen lacked quick GPS recentering and visual indication of whether online or offline vector tiles were being served.
- **Fix**: Integrated `FusedLocationProviderClient` with `ACCESS_FINE_LOCATION` runtime permission checks. Added Overpass mirror fallback (`https://overpass.kumi.systems/api/interpreter`) and cancellation of in-flight POI queries on pan/zoom. Added `Online` / `Offline` tile status chip.

### 1.7 Catalog Reactive Pipeline & Search Normalization
- **Issue**: Search did not normalize Cyrillic 'ё' to 'е', did not match against localized region names, and lacked a retry mechanism.
- **Fix**: Normalized queries (`trim().lowercase().replace('ё', 'е')`). Sorter prioritizes seed trails (0), OSM discovered trails (1), and user tracks (2), sorted alphabetically within groups. Added `retry()` flow trigger and catalog items counter header ("Найдено: N").

### 1.8 Splash Screen Hold
- **Issue**: App briefly flickered between onboarding and home on fresh launch before DataStore loaded `onboardingSeen`.
- **Fix**: Initialized `onboardingSeen` state flow as `null` and configured `splashScreen.setKeepOnScreenCondition { onboardingSeen == null }` in `MainActivity.kt`.

### 1.9 South Kazakhstan Region & Seed Deduplication
- **Issue**: Aksu-Zhabagly was misclassified as `EAST_KZ` in `trails_seed.json` because there was no `SOUTH_KZ` region. Also, Furmanov Peak had duplicate image URLs.
- **Fix**: Added `Region.SOUTH_KZ` to `Models.kt` with string resources across all 3 languages (`region_south_kz`). Updated seed data and deduplicated images.

### 1.10 Adaptive App Icon & Coil Disk Caching
- **Issue**: Missing vector adaptive app icon for API 26+ devices and unconfigured Coil disk caching.
- **Fix**: Created `ic_launcher_background.xml`, `ic_launcher_foreground.xml` (stylized mountain crest vector), and adaptive mipmap XMLs. Configured Coil `ImageLoader` in `QazaqTourApp` with 25% memory cache and 5% disk cache. Updated `README.md` to document MapLibre vector architecture.

---

## 2. Phase 2 — TrailCard & Bottom Navigation Redesign

### 2.1 TrailCard Visual Redesign (per Mockup)
- **Container**: Card with 26dp rounded corners, elevated surface with subtle border, 16dp horizontal page margins.
- **Hero Image**: 230dp height with Coil `AsyncImage`, `ContentScale.Crop`.
- **Category Badge**: Pill overlay on top-left of image (`#FFFFFF` with 90% opacity, 12sp medium text).
- **Gradient Overlay**: Vertical gradient on the lower portion of hero image (`Color.Transparent` to `Color.Black` with 75% opacity) ensuring high contrast.
- **Hero Typography**: Bold 22sp white title with drop shadow and 14sp white/85% subtitle indicating administrative area ("Алматинская область", "Акмолинская область", etc.).
- **Body Content**:
  - 2-line truncated description (`TextOverflow.Ellipsis`, line height 20sp).
  - Metrics Row: Star rating pill (`#FFF3D6` container, `★ 4,5 · 2`), tag chips (`#DDEBDD` container, dark green text).
  - Bottom Row: Drive time from nearest regional hub (`🚗 4–5 ч из Алматы`, `🚗 3 ч из Астаны`) calculated via Haversine formula, and "Подробнее →" link in `#1B5E20`.

### 2.2 Bottom Navigation Bar
- Replaced floating pill bar with full-width flat bottom navigation:
  - Container color: `MaterialTheme.colorScheme.surface` with subtle top divider (`#E8ECE8`).
  - Active tab indicator: Rounded pill highlight (`#DDEBDD`) behind icon.
  - Active label color: `#1B5E20` (Dark Mountain Green), 11sp font weight bold.
  - Inactive label color: `TextMuted` (`#757575`).
  - Labels updated: "Места" (Catalog) and "Маршруты" (Tracker).

---

## 3. Phase 3 — Gate Verification Results

| Verification Task | Command | Result | Notes |
|---|---|---|---|
| Unit Tests | `.\gradlew testDebugUnitTest` | **PASSED** (64/64 tests) | `NoHardcodedCyrillicTest`, `StringResourcesParityTest`, `TrailPresentationTest`, `AiTrailAdvisorTest`, etc. all green. |
| Lint | `.\gradlew lintDebug` | **PASSED** (0 errors) | Zero baseline regressions. |
| Debug Build | `.\gradlew assembleDebug` | **PASSED** | Generated `app-debug.apk`. |
| Release Build | `.\gradlew assembleRelease` | **PASSED** | Generated `app-release-unsigned.apk` with resource shrinking and ProGuard optimization. |

---

## 4. Verification Checklists
- [x] Zero hardcoded Cyrillic string literals in main source set (`NoHardcodedCyrillicTest`)
- [x] Full parity across all localized resource strings (`StringResourcesParityTest`)
- [x] Zero unsafe `!!` operators
- [x] Zero camera runtime permission crashes
- [x] Clean architecture presentation layer decoupled in `TrailPresentation.kt`
- [x] Safe Git merge/rebase and push to `main`
