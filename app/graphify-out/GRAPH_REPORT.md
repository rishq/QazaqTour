# Graph Report - app  (2026-11-28)

## Corpus Check
- 109 files · ~67,010 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 361 file(s) not represented in the graph (top: .pbf 336, .xml 12, .gpx 12)
- WARNING: 361 of 471 files seen (77%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1688 nodes · 4860 edges · 107 communities (43 shown, 64 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 58 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `258ff26f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- UnitFormatter
- TrailDetailScreen
- Query
- EditProfileViewModel.kt
- ProfileRepositoriesImpl.kt
- ProfileScreen.kt
- UnitSystem
- ReviewsRepositoryImpl
- CommonComponents.kt
- EditProfileScreen.kt
- MapViewModel
- ProfileViewModel
- ProfileRepositoriesImpl.kt
- Daos.kt
- ActivityRepositoryImpl
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- TrackMetricsCalculatorTest
- AchievementProgress
- UserPhoto
- MapScreen
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- Trail
- Difficulty
- NavigationScreen
- NavigationViewModel
- TrailPresentation.kt
- ProfileRepositoryInterfaces.kt
- RoutePoint
- QazaqTourDatabase
- GpxExporter
- QazaqTourDatabase
- QazaqTourAppNavigation
- CompletionsRepository
- CatalogViewModel
- PlaceCategory
- OverpassApi.kt
- QazaqTourApp.kt
- WeatherApi.kt
- TrackingSessionStore.kt
- Region
- TrackingSessionStore.kt
- asserttrue
- AppLanguage
- MainActivity.kt
- ExternalMapsRow
- ActivityMetricsCalculatorTest
- TrailMatcherTest.kt
- .assertTrue
- FavoritesViewModel
- ImageProcessor.kt
- RoutingApi.kt
- ExportDtos.kt
- TravelMode
- AuthViewModel
- .haversineMeters
- SettingsRepositoryImpl
- MigrationTest.kt
- ListsRepositoryImpl
- SecurityAndAuditTest.kt
- ActivityRepository
- UiText.kt
- UiState
- Theme.kt
- .recompute
- TrailDao
- WeatherWidget
- StringResourcesParityTest
- LocationCallback
- StandaloneTestRunner
- ReviewEditorSheet
- VoiceGuide
- SelectableDates
- TrailPresentation.kt
- SettingsScreen
- TrackingForegroundService
- .`no hardcoded cyrillic string literals in main source set except allowlist`
- ReviewSeed

## God Nodes (most connected - your core abstractions)
1. `GeoPoint` - 68 edges
2. `Trail` - 48 edges
3. `ProfileViewModel` - 42 edges
4. `ActivityDetailViewModel` - 38 edges
5. `TrailRepository` - 36 edges
6. `Difficulty` - 35 edges
7. `MapViewModel` - 33 edges
8. `Region` - 32 edges
9. `TrackDao` - 29 edges
10. `TrailDetailScreen()` - 29 edges

## Surprising Connections (you probably didn't know these)
- `MapScreen()` --calls--> `Viewport`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/map/MapScreen.kt → app/src/main/java/com/qazaqtour/app/feature/map/MapModels.kt
- `ActivityMetricsCalculatorTest` --calls--> `ActivityMetricsCalculator`  [INFERRED]
  app/src/test/java/com/qazaqtour/app/core/domain/util/ActivityMetricsCalculatorTest.kt → app/src/main/java/com/qazaqtour/app/core/domain/util/ActivityMetricsCalculator.kt
- `ElevationProfileChart()` --calls--> `formatDistanceKm()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/ElevationProfileChart.kt → app/src/main/java/com/qazaqtour/app/core/ui/components/UnitPresentation.kt
- `ElevationProfileChart()` --calls--> `formatElevationMeters()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/ElevationProfileChart.kt → app/src/main/java/com/qazaqtour/app/core/ui/components/UnitPresentation.kt
- `TrailCard()` --calls--> `formatDistanceKm()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/CommonComponents.kt → app/src/main/java/com/qazaqtour/app/core/ui/components/UnitPresentation.kt

## Import Cycles
- None detected.

## Communities (107 total, 64 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.07
Nodes (29): FormattedDuration, FormattedValue, UnitFormatter, UnitType, FT, H_MIN, KM, KMH (+21 more)

### Community 5 - "Query"
Cohesion: 0.09
Nodes (3): TrackDao, TrailListDao, TrailReviewDao

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.12
Nodes (5): ProfileData, ProfileRepository, EditProfileScreen(), EditProfileUiState, EditProfileViewModel

### Community 7 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.12
Nodes (4): AchievementDao, ActivitySummary, UnlockedAchievementEntity, AchievementsRepositoryImpl

### Community 9 - "UnitSystem"
Cohesion: 0.15
Nodes (5): SettingsRepository, UnitSystem, IMPERIAL, METRIC, SettingsViewModel

### Community 10 - "ReviewsRepositoryImpl"
Cohesion: 0.13
Nodes (5): ReviewsRepositoryImpl, CompletionWithTrail, Review, ReviewWithTrail, ReviewsRepository

### Community 11 - "CommonComponents.kt"
Cohesion: 0.08
Nodes (4): ElevationPoint, ElevationProfileChart(), generateElevationProfile(), TrailPhotoGallery()

### Community 15 - "ProfileViewModel"
Cohesion: 0.09
Nodes (9): StatsRepositoryImpl, ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, StatsRepository, ProfileUiState (+1 more)

### Community 17 - "Daos.kt"
Cohesion: 0.14
Nodes (4): EcoReportDao, TrailRatingStats, UserPhotoDao, UserProfileDao

### Community 18 - "ActivityRepositoryImpl"
Cohesion: 0.21
Nodes (3): ActivityRepositoryImpl, ActivityDetail, ActivityDetailUiState

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.05
Nodes (27): ListWithCount, ListNameValidationResult, Duplicate, Empty, TooLong, Valid, ListNameValidator, ProfileValidationResult (+19 more)

### Community 23 - "TrackMetricsCalculatorTest"
Cohesion: 0.21
Nodes (4): GeoPoint, TrackSimplifier, TrackMapView(), TrackMetricsCalculatorTest

### Community 24 - "AchievementProgress"
Cohesion: 0.18
Nodes (7): AchievementEngine, AchievementProgress, AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint(), AchievementsViewModel

### Community 25 - "UserPhoto"
Cohesion: 0.20
Nodes (3): PhotosRepositoryImpl, ProfileRepositoryImpl, UserPhoto

### Community 26 - "MapScreen"
Cohesion: 0.14
Nodes (18): buildRouteGeoJson(), buildUserGeoJson(), CategoryChip(), categoryIcon(), createMarkerBitmap(), emptyFeatureCollection(), formatDistanceMeters(), formatDuration() (+10 more)

### Community 27 - "TrackerViewModel"
Cohesion: 0.16
Nodes (5): TrackMetrics, TrackMetricsCalculator, TrackerScreen(), TrackerUiState, TrackerViewModel

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 30 - "Trail"
Cohesion: 0.18
Nodes (5): OverpassApi, TrackingRepository, TrailI18nEntry, TrailRepository, Trail

### Community 31 - "Difficulty"
Cohesion: 0.16
Nodes (8): Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure, CatalogFilterTest

### Community 32 - "NavigationScreen"
Cohesion: 0.11
Nodes (14): MapStyles, buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance(), formatPace() (+6 more)

### Community 35 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.10
Nodes (4): AchievementUnlocked, AchievementsRepository, ListsRepository, PhotosRepository

### Community 36 - "RoutePoint"
Cohesion: 0.34
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 39 - "QazaqTourDatabase"
Cohesion: 0.13
Nodes (9): EcoReportEntity, RecordedTrackEntity, TrailCompletionEntity, TrailListEntity, TrailListItemEntity, TrailReviewEntity, UserPhotoEntity, UserProfileEntity (+1 more)

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.15
Nodes (6): HelpScreen(), OnboardingScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 42 - "CatalogViewModel"
Cohesion: 0.16
Nodes (7): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard(), CatalogScreen(), CatalogViewModel

### Community 43 - "PlaceCategory"
Cohesion: 0.15
Nodes (15): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+7 more)

### Community 44 - "OverpassApi.kt"
Cohesion: 0.07
Nodes (17): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse, NominatimPlace, OverpassElement (+9 more)

### Community 46 - "WeatherApi.kt"
Cohesion: 0.46
Nodes (3): CurrentWeatherDto, OpenMeteoResponse, WeatherApi

### Community 49 - "Region"
Cohesion: 0.18
Nodes (12): Region, ALMATY, BURABAY, EAST_KZ, KOLSAY, MANGYSTAU, SOUTH_KZ, CatalogUiState (+4 more)

### Community 53 - "asserttrue"
Cohesion: 0.11
Nodes (4): TrailModelTest, TrailI18nTest, SeedTrail, TrailI18nData

### Community 54 - "AppLanguage"
Cohesion: 0.20
Nodes (4): AppLanguage, EN, KK, RU

### Community 56 - "ExternalMapsRow"
Cohesion: 0.20
Nodes (6): ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap()

### Community 59 - ".assertTrue"
Cohesion: 0.18
Nodes (5): AchievementSnapshot, AchievementEngineAndSeedTest, SeedTrail, TrailI18nEntry, AchievementEngineTest

### Community 62 - "RoutingApi.kt"
Cohesion: 0.36
Nodes (5): ElevationResponse, OsrmGeometry, OsrmResponse, OsrmRoute, RoutingApi

### Community 63 - "ExportDtos.kt"
Cohesion: 0.49
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 64 - "TravelMode"
Cohesion: 0.13
Nodes (8): RoutingRepository, RoutePlan, TravelMode, BIKE, CAR, WALK, NavigationArgs, NavigationUiState

### Community 65 - "AuthViewModel"
Cohesion: 0.22
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 66 - ".haversineMeters"
Cohesion: 0.21
Nodes (3): ActivityMetrics, ActivityMetricsCalculator, GeoMathAndSimplifierTest

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

### Community 73 - "UiState"
Cohesion: 0.25
Nodes (6): UiState, Empty, Error, Loading, Success, TrailDetailUiState

### Community 78 - "WeatherWidget"
Cohesion: 0.32
Nodes (5): buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 93 - "SettingsScreen"
Cohesion: 0.47
Nodes (3): SettingsRadioItem(), SettingsScreen(), SettingsSection()

## Knowledge Gaps
- **70 isolated node(s):** `InvalidRating`, `TextTooLong`, `Valid`, `Achievements`, `Auth` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 424 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **64 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `TrackMetricsCalculatorTest` to `MapScreen.kt`, `ProfileRepositoriesImpl.kt`, `TrackingForegroundService.kt`, `ActivityRepositoryImpl`, `TrackerViewModel`, `Trail`, `Difficulty`, `ProfileRepositoryInterfaces.kt`, `QazaqTourDatabase`, `GpxExporter`, `ActivityDetailViewModel.kt`, `TrackingSessionStore.kt`, `TrackingSessionStore.kt`, `CatalogScreen.kt`, `asserttrue`, `ActivityMetricsCalculatorTest`, `.haversineMeters`, `SecurityAndAuditTest.kt`, `ActivityRepository`, `.recompute`, `TrailPresentation.kt`, `TrackingForegroundService`, `.addFix`?**
  _High betweenness centrality (0.114) - this node is a cross-community bridge._
- **What connects `InvalidRating`, `TextTooLong`, `Valid` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05267778753292362 - nodes in this community are weakly interconnected._
- **Why does `TrailRepository` connect `Trail` to `TrailDetailScreen.kt`, `TrailDetailScreen`, `CatalogViewModel`, `OverpassApi.kt`, `TrailDao`, `MapViewModel`, `ActivityDetailViewModel.kt`, `ProfileViewModel`, `QazaqTourApp.kt`, `AppModule.kt`, `ActivityDetailViewModel`, `CatalogScreen.kt`, `TrailListDetailViewModel.kt`, `TrackerViewModel`, `FavoritesViewModel`, `UserPreferencesDataStore`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._
- **Should `TrailDetailScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.09971509971509972 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Trail` to `TrailDetailScreen.kt`, `TrailDetailScreen`, `ProfileScreen.kt`, `ReviewsRepositoryImpl`, `CommonComponents.kt`, `ActivityRepositoryImpl`, `TrailListDetailViewModel.kt`, `Difficulty`, `TrailPresentation.kt`, `RoutePoint`, `QazaqTourDatabase`, `CatalogViewModel`, `PlaceCategory`, `OverpassApi.kt`, `ActivityDetailViewModel.kt`, `Region`, `CatalogScreen.kt`, `asserttrue`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `UiState`, `TrailPresentation.kt`?**
  _High betweenness centrality (0.043) - this node is a cross-community bridge._
- **Should `UnitFormatter` be split into smaller, more focused modules?**
  _Cohesion score 0.07039187227866474 - nodes in this community are weakly interconnected._