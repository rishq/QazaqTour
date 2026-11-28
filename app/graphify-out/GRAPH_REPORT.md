# Graph Report - app  (2026-11-28)

## Corpus Check
- 122 files · ~76,889 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 362 file(s) not represented in the graph (top: .pbf 336, .xml 13, .gpx 12)
- WARNING: 362 of 490 files seen (74%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1927 nodes · 5659 edges · 124 communities (56 shown, 68 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 130 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `aa0e69be`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ActivityDetailScreen.kt
- UnitFormatter
- TrailDetailScreen
- Query
- EditProfileViewModel.kt
- Entities.kt
- AppLanguage
- DeviceLocation.kt
- TrailCard
- Text
- MapViewModel
- ProfileViewModel
- ProfileRepositoriesImpl.kt
- FloatingIsland.kt
- ActivityRepository
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- TrailDetailScreen.kt
- .assertTrue
- TrackerScreen.kt
- Trail
- NavigationMapView.kt
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- Trail
- NavigationViewModel
- NavigationScreen
- TrailPresentation.kt
- TrailPresentation.kt
- ProfileRepositoriesImpl.kt
- TrackingSessionStore.kt
- UnitPresentation.kt
- GpxExporter
- AchievementsScreen.kt
- QazaqTourAppNavigation
- LiveNavViewModel
- CatalogViewModel
- ListsRepository
- AppModule.kt
- MigrationTest.kt
- WeatherApi.kt
- .assertTrue
- Daos.kt
- RoutingApi.kt
- AuthViewModel
- RoutePoint
- AchievementGridCard
- ExternalMapsRow
- GeoPoint
- TrailMatcherTest.kt
- MigrationTest.kt
- FavoritesViewModel
- .clearPoints
- TravelMode
- ExportDtos.kt
- TrailListDao
- ProfileRepository
- UnitType
- MainActivity.kt
- ActivityDetailScreen
- json
- AiAdvisorViewModel
- TrailDao
- UiText.kt
- UiState
- Text
- UserPhoto
- MapScreen
- ReviewEditorSheet
- UserPhotoEntity
- SelectableDates
- periodStartMillis
- StringResourcesParityTest
- WeatherWidget
- ReviewSeedI18nTest.kt
- TrackingForegroundService
- TrailCompletionDao
- LiveMapOverlay.kt
- GeminiApi.kt
- TrailModelTest.kt
- AchievementEngineTest
- UnitSystem
- ListsRepository
- ValidatorsTest.kt
- TrailI18nTest
- .`no hardcoded cyrillic string literals in main source set except allowlist`
- SettingsRepositoryImpl
- QazaqTourDatabase

## God Nodes (most connected - your core abstractions)
1. `GeoPoint` - 68 edges
2. `Trail` - 48 edges
3. `Text` - 47 edges
4. `ProfileViewModel` - 43 edges
5. `TrailRepository` - 39 edges
6. `ActivityDetailViewModel` - 38 edges
7. `Difficulty` - 35 edges
8. `MapViewModel` - 34 edges
9. `TrackerScreen()` - 33 edges
10. `Region` - 32 edges

## Surprising Connections (you probably didn't know these)
- `AchievementCelebration()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/achievements/AchievementCelebration.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `FloatingIslandBottomBar()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/navigation/NavGraph.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `TrackerScreen()` --calls--> `Destination`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/tracker/TrackerScreen.kt → app/src/main/java/com/qazaqtour/app/feature/tracker/LiveNavViewModel.kt
- `MapScreen()` --calls--> `Viewport`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/map/MapScreen.kt → app/src/main/java/com/qazaqtour/app/feature/map/MapModels.kt
- `TrackingForegroundService` --calls--> `SessionClock`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/tracker/TrackingForegroundService.kt → app/src/main/java/com/qazaqtour/app/feature/tracker/TrackingSessionStore.kt

## Import Cycles
- None detected.

## Communities (124 total, 68 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.21
Nodes (4): FormattedDuration, FormattedValue, UnitFormatter, UnitFormatterTest

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.07
Nodes (12): ImageProcessor, ProfileValidationResult, BioTooLong, CityTooLong, NameHasControlChars, NameTooLong, NameTooShort, Valid (+4 more)

### Community 7 - "Entities.kt"
Cohesion: 0.19
Nodes (9): EcoReportEntity, RecordedTrackEntity, TrailCompletionEntity, TrailListEntity, TrailListItemEntity, TrailReviewEntity, UserProfileEntity, AppInitializer (+1 more)

### Community 9 - "AppLanguage"
Cohesion: 0.09
Nodes (6): AppLanguage, EN, KK, RU, VoiceGuide, SettingsViewModel

### Community 10 - "DeviceLocation.kt"
Cohesion: 0.12
Nodes (4): requestDeviceLocation(), LocationCallback, LocationListener, screenLocationUpdates()

### Community 11 - "TrailCard"
Cohesion: 0.52
Nodes (5): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard()

### Community 12 - "Text"
Cohesion: 0.17
Nodes (19): DataRow(), InstructionCard(), maneuverTextRes(), NavigationStats(), Panel(), RoundControl(), SearchSheet(), SettingsSheet() (+11 more)

### Community 14 - "MapViewModel"
Cohesion: 0.07
Nodes (17): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+9 more)

### Community 15 - "ProfileViewModel"
Cohesion: 0.08
Nodes (9): StatsRepositoryImpl, ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, StatsRepository, ProfileUiState (+1 more)

### Community 16 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.13
Nodes (7): AchievementsRepositoryImpl, AchievementUnlocked, AchievementsRepository, AchievementEngine, AchievementProgress, AchievementSnapshot, AchievementsViewModel

### Community 18 - "ActivityRepository"
Cohesion: 0.10
Nodes (4): ActivitySummary, ActivityRepositoryImpl, ActivityDetail, ActivityRepository

### Community 20 - "ActivityDetailViewModel"
Cohesion: 0.07
Nodes (5): ElevationPoint, ElevationProfileChart(), generateElevationProfile(), ActivityDetailUiState, ActivityDetailViewModel

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.07
Nodes (17): ListNameValidationResult, Duplicate, Empty, TooLong, Valid, ListNameValidator, ReviewValidationResult, InvalidRating (+9 more)

### Community 23 - ".assertTrue"
Cohesion: 0.16
Nodes (5): GeoPoint, TrackSimplifier, TrackMapView(), GeoMathAndSimplifierTest, TrackMetricsCalculatorTest

### Community 24 - "TrackerScreen.kt"
Cohesion: 0.06
Nodes (4): openAppSettings(), PermissionPermanentlyDeniedDialog(), PermissionRationaleDialog(), Confetto

### Community 25 - "Trail"
Cohesion: 0.12
Nodes (16): Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure, Region (+8 more)

### Community 26 - "NavigationMapView.kt"
Cohesion: 0.06
Nodes (11): MapStyles, activatePuck(), addNavigationLayers(), isOnline(), line(), NavigationMapView(), OnCameraTrackingChangedListener, visibility() (+3 more)

### Community 27 - "TrackerViewModel"
Cohesion: 0.13
Nodes (5): TrackMetrics, GeoMath, TrackMetricsCalculator, TrackerUiState, TrackerViewModel

### Community 28 - "Screen"
Cohesion: 0.09
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 30 - "Trail"
Cohesion: 0.18
Nodes (3): TrackingRepository, TrailI18nEntry, TrailRepository

### Community 32 - "NavigationScreen"
Cohesion: 0.14
Nodes (13): buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance(), formatPace(), NavigationScreen() (+5 more)

### Community 35 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.16
Nodes (5): CompletionsRepositoryImpl, ReviewsRepositoryImpl, CompletionWithTrail, Review, ReviewWithTrail

### Community 36 - "TrackingSessionStore.kt"
Cohesion: 0.12
Nodes (3): SessionClock, TrackingSession, TrackingSessionStore

### Community 37 - "UnitPresentation.kt"
Cohesion: 0.76
Nodes (5): formatDistanceKm(), formatElevationGain(), formatElevationMeters(), labelRes(), rememberUnitFormatter()

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.14
Nodes (7): HelpScreen(), NavigationArgs, OnboardingScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 41 - "LiveNavViewModel"
Cohesion: 0.16
Nodes (4): SpeedLimits, SpeedLimitWay, Destination, LiveNavViewModel

### Community 42 - "CatalogViewModel"
Cohesion: 0.13
Nodes (7): CatalogScreen(), CatalogUiState, CatalogViewModel, DiscoveryEvent, Added, Error, NotFound

### Community 43 - "ListsRepository"
Cohesion: 0.11
Nodes (3): ListWithCount, ListsRepositoryImpl, ListsRepository

### Community 44 - "AppModule.kt"
Cohesion: 0.22
Nodes (5): NominatimPlace, OverpassApi, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherApi.kt"
Cohesion: 0.46
Nodes (3): CurrentWeatherDto, OpenMeteoResponse, WeatherApi

### Community 47 - ".assertTrue"
Cohesion: 0.20
Nodes (3): NavigationEngine, NavigationEngineTest, StandaloneTestRunner

### Community 48 - "Daos.kt"
Cohesion: 0.15
Nodes (4): AchievementDao, EcoReportDao, TrailRatingStats, UnlockedAchievementEntity

### Community 49 - "RoutingApi.kt"
Cohesion: 0.36
Nodes (8): ElevationResponse, OsrmGeometry, OsrmLeg, OsrmManeuver, OsrmResponse, OsrmRoute, OsrmStep, RoutingApi

### Community 51 - "AuthViewModel"
Cohesion: 0.22
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 53 - "RoutePoint"
Cohesion: 0.34
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 55 - "AchievementGridCard"
Cohesion: 0.17
Nodes (6): AchievementCelebration(), notifyAchievement(), AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint()

### Community 56 - "ExternalMapsRow"
Cohesion: 0.20
Nodes (6): ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap()

### Community 57 - "GeoPoint"
Cohesion: 0.23
Nodes (3): ActivityMetrics, ActivityMetricsCalculator, ActivityMetricsCalculatorTest

### Community 61 - ".clearPoints"
Cohesion: 0.36
Nodes (3): ReviewSeed, SeedReview, SecurityAndAuditTest

### Community 62 - "TravelMode"
Cohesion: 0.24
Nodes (8): RoutingRepository, RoutePlan, RouteStep, TravelMode, BIKE, CAR, WALK, NavProgress

### Community 63 - "ExportDtos.kt"
Cohesion: 0.49
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 65 - "ProfileRepository"
Cohesion: 0.24
Nodes (3): ProfileRepositoryImpl, ProfileData, ProfileRepository

### Community 66 - "UnitType"
Cohesion: 0.17
Nodes (12): UnitType, FT, H_MIN, KM, KMH, M, MI, MIN (+4 more)

### Community 68 - "ActivityDetailScreen"
Cohesion: 0.48
Nodes (3): ActivityDetailScreen(), MetricCell(), MetricsGrid()

### Community 69 - "json"
Cohesion: 0.29
Nodes (3): AchievementEngineAndSeedTest, SeedTrail, TrailI18nEntry

### Community 70 - "AiAdvisorViewModel"
Cohesion: 0.15
Nodes (4): AiAdvisorSheet(), AiAdvisorUiState, AiAdvisorViewModel, formatAdvisorText()

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

### Community 73 - "UiState"
Cohesion: 0.25
Nodes (6): UiState, Empty, Error, Loading, Success, TrailDetailUiState

### Community 74 - "Text"
Cohesion: 0.27
Nodes (9): Text, ActivitySummaryCard(), EmptyTabState(), ProfileScreen(), StatCard(), toDisplayString(), SettingsRadioItem(), SettingsScreen() (+1 more)

### Community 75 - "UserPhoto"
Cohesion: 0.15
Nodes (3): PhotosRepositoryImpl, UserPhoto, PhotosRepository

### Community 79 - "MapScreen"
Cohesion: 0.12
Nodes (19): buildRouteGeoJson(), buildUserGeoJson(), CategoryChip(), categoryIcon(), createMarkerBitmap(), emptyFeatureCollection(), formatDistanceMeters(), formatDuration() (+11 more)

### Community 93 - "WeatherWidget"
Cohesion: 0.32
Nodes (5): buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 100 - "GeminiApi.kt"
Cohesion: 0.18
Nodes (9): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse, AdvisorResponse, AiTrailAdvisor (+1 more)

### Community 106 - "UnitSystem"
Cohesion: 0.20
Nodes (4): SettingsRepository, UnitSystem, IMPERIAL, METRIC

### Community 112 - "TrailI18nTest"
Cohesion: 0.40
Nodes (3): TrailI18nTest, SeedTrail, TrailI18nData

## Knowledge Gaps
- **70 isolated node(s):** `Onboarding`, `Auth`, `Catalog`, `Favorites`, `Tracker` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 477 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **68 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `.assertTrue` to `MapScreen.kt`, `TrailPresentation.kt`, `TrackingSessionStore.kt`, `GpxExporter`, `asserttrue`, `ProfileRepositoriesImpl.kt`, `ActivityRepository`, `QazaqTourDatabase`, `ActivityDetailViewModel`, `TrackingForegroundService`, `TrackerScreen.kt`, `Trail`, `NavigationMapView.kt`, `TrackerViewModel`, `.clearPoints`, `Trail`, `GeoPoint`?**
  _High betweenness centrality (0.075) - this node is a cross-community bridge._
- **Are the 45 inferred relationships involving `Text` (e.g. with `PermissionPermanentlyDeniedDialog()` and `PermissionRationaleDialog()`) actually correct?**
  _`Text` has 45 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Onboarding`, `Auth`, `Catalog` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06120218579234973 - nodes in this community are weakly interconnected._
- **Why does `UserPreferencesDataStore` connect `UserPreferencesDataStore` to `MainActivity.kt`, `NavGraph.kt`, `Entities.kt`, `MigrationTest.kt`, `ProfileRepositoriesImpl.kt`, `SettingsRepositoryImpl`, `AchievementGridCard`, `ProfileScreen.kt`, `AuthViewModel`, `Trail`?**
  _High betweenness centrality (0.052) - this node is a cross-community bridge._
- **Should `ActivityDetailScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.0730804810360777 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Trail` to `ActivityDetailScreen.kt`, `TrailDetailScreen`, `Entities.kt`, `CatalogScreen.kt`, `TrailCard`, `asserttrue`, `MapViewModel`, `ActivityDetailViewModel`, `TrailListDetailViewModel.kt`, `TrailDetailScreen.kt`, `Trail`, `TrailPresentation.kt`, `TrailPresentation.kt`, `ProfileRepositoriesImpl.kt`, `CatalogViewModel`, `ProfileScreen.kt`, `RoutePoint`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `UiState`, `GeminiApi.kt`?**
  _High betweenness centrality (0.045) - this node is a cross-community bridge._