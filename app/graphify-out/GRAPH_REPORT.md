# Graph Report - app  (2026-11-28)

## Corpus Check
- 121 files · ~76,070 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 361 file(s) not represented in the graph (top: .pbf 336, .xml 12, .gpx 12)
- WARNING: 361 of 488 files seen (74%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1914 nodes · 5575 edges · 115 communities (48 shown, 67 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 129 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `30ad072c`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ActivityDetailScreen.kt
- UnitFormatter
- TrailDetailScreen
- Query
- EditProfileViewModel.kt
- QazaqTourDatabase
- CommonComponents.kt
- AppLanguage
- DeviceLocation.kt
- TrailCard
- Text
- asserttrue
- MapViewModel
- ProfileViewModel
- file
- FloatingIsland.kt
- ActivityRepositoryImpl
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- .assertTrue
- ProfileScreen.kt
- Trail
- NavigationMapView.kt
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- Trail
- Region
- NavigationScreen
- TrailPresentation.kt
- TrailPresentation.kt
- ProfileRepositoriesImpl.kt
- TrackingSessionStore.kt
- UnitPresentation.kt
- GpxExporter
- QazaqTourAppNavigation
- .assertTrue
- CatalogViewModel
- PlaceCategory
- AppModule.kt
- MigrationTest.kt
- WeatherWidget
- AiAdvisorViewModel
- ActivityDetailViewModel.kt
- RoutingApi.kt
- AuthViewModel
- TrackingSessionStore
- ActivityRepository
- ExternalMapsRow
- GeoPoint
- TrailMatcherTest.kt
- MigrationTest.kt
- FavoritesViewModel
- .clearPoints
- TrackMapView
- ExportDtos.kt
- ProfileRepository
- TrackMetrics
- MainActivity.kt
- ActivityDetailScreen
- VoiceGuide
- AiAdvisorViewModel
- TrailListDetailScreen
- UiText.kt
- UiState
- Text
- UserPhoto
- MapScreen
- ReviewEditorSheet
- LocationCallback
- SelectableDates
- periodStartMillis
- .haversineMeters
- RouteError
- ReviewSeedI18nTest.kt
- TrackingForegroundService
- LiveMapOverlay.kt
- GeminiApi.kt
- UnitSystem
- ListsRepository
- SettingsRepositoryImpl
- Converters
- LocationCallback

## God Nodes (most connected - your core abstractions)
1. `GeoPoint` - 68 edges
2. `Trail` - 48 edges
3. `Text` - 46 edges
4. `ProfileViewModel` - 43 edges
5. `TrailRepository` - 39 edges
6. `ActivityDetailViewModel` - 38 edges
7. `Difficulty` - 35 edges
8. `MapViewModel` - 34 edges
9. `TrackerScreen()` - 33 edges
10. `Region` - 32 edges

## Surprising Connections (you probably didn't know these)
- `EditProfileScreen()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/EditProfileScreen.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `ProfileScreen()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/ProfileScreen.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `ProfileScreen()` --calls--> `TrailListsContent()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/ProfileScreen.kt → app/src/main/java/com/qazaqtour/app/feature/profile/TrailListsContent.kt
- `StatCard()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/ProfileScreen.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `ActivitySummaryCard()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/ProfileScreen.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt

## Import Cycles
- None detected.

## Communities (115 total, 67 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.09
Nodes (21): FormattedDuration, FormattedValue, UnitFormatter, UnitType, FT, H_MIN, KM, KMH (+13 more)

### Community 5 - "Query"
Cohesion: 0.06
Nodes (10): TrackDao, TrailCompletionDao, TrailDao, TrailListDao, TrailRatingStats, TrailReviewDao, UserPhotoDao, UserProfileDao (+2 more)

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.09
Nodes (4): ImageProcessor, EditProfileScreen(), EditProfileUiState, EditProfileViewModel

### Community 7 - "QazaqTourDatabase"
Cohesion: 0.09
Nodes (13): AchievementDao, QazaqTourDatabase, EcoReportEntity, TrailCompletionEntity, TrailEntity, TrailListEntity, TrailListItemEntity, TrailReviewEntity (+5 more)

### Community 9 - "AppLanguage"
Cohesion: 0.17
Nodes (4): AppLanguage, EN, KK, RU

### Community 10 - "DeviceLocation.kt"
Cohesion: 0.12
Nodes (4): requestDeviceLocation(), LocationCallback, LocationListener, screenLocationUpdates()

### Community 11 - "TrailCard"
Cohesion: 0.52
Nodes (5): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard()

### Community 12 - "Text"
Cohesion: 0.22
Nodes (15): InstructionCard(), maneuverTextRes(), NavigationStats(), Panel(), RoundControl(), SideControls(), SpeedLimitSign(), SpeedReadout() (+7 more)

### Community 13 - "asserttrue"
Cohesion: 0.15
Nodes (4): TrailModelTest, TrailI18nTest, SeedTrail, TrailI18nData

### Community 15 - "ProfileViewModel"
Cohesion: 0.08
Nodes (10): ActivitySummary, StatsRepositoryImpl, ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, StatsRepository (+2 more)

### Community 16 - "file"
Cohesion: 0.06
Nodes (15): AchievementEngine, AchievementProgress, AchievementSnapshot, AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint(), AchievementsViewModel (+7 more)

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.06
Nodes (26): ListWithCount, ListNameValidationResult, Duplicate, Empty, TooLong, Valid, ListNameValidator, ProfileValidationResult (+18 more)

### Community 25 - "Trail"
Cohesion: 0.18
Nodes (9): Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure, Trail (+1 more)

### Community 26 - "NavigationMapView.kt"
Cohesion: 0.06
Nodes (11): MapStyles, activatePuck(), addNavigationLayers(), isOnline(), line(), NavigationMapView(), OnCameraTrackingChangedListener, visibility() (+3 more)

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 30 - "Trail"
Cohesion: 0.18
Nodes (3): TrackingRepository, TrailI18nEntry, TrailRepository

### Community 31 - "Region"
Cohesion: 0.16
Nodes (11): Region, ALMATY, BURABAY, EAST_KZ, KOLSAY, MANGYSTAU, SOUTH_KZ, DiscoveryEvent (+3 more)

### Community 32 - "NavigationScreen"
Cohesion: 0.16
Nodes (14): PermissionPermanentlyDeniedDialog(), PermissionRationaleDialog(), buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance() (+6 more)

### Community 35 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.10
Nodes (7): AchievementsRepositoryImpl, CompletionsRepositoryImpl, ReviewsRepositoryImpl, AchievementUnlocked, Review, ReviewWithTrail, AchievementsRepository

### Community 37 - "UnitPresentation.kt"
Cohesion: 0.44
Nodes (6): ElevationProfileChart(), formatDistanceKm(), formatElevationGain(), formatElevationMeters(), labelRes(), rememberUnitFormatter()

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.14
Nodes (7): HelpScreen(), NavigationArgs, OnboardingScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 41 - ".assertTrue"
Cohesion: 0.05
Nodes (19): RoutingRepository, RoutePoint, RoutePlan, RouteStep, TravelMode, BIKE, CAR, WALK (+11 more)

### Community 42 - "CatalogViewModel"
Cohesion: 0.17
Nodes (3): CatalogScreen(), CatalogUiState, CatalogViewModel

### Community 43 - "PlaceCategory"
Cohesion: 0.19
Nodes (12): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+4 more)

### Community 44 - "AppModule.kt"
Cohesion: 0.22
Nodes (5): NominatimPlace, OverpassApi, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherWidget"
Cohesion: 0.19
Nodes (8): CurrentWeatherDto, OpenMeteoResponse, WeatherApi, buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 47 - "AiAdvisorViewModel"
Cohesion: 0.21
Nodes (3): AdvisorResponse, AiTrailAdvisor, AiTrailAdvisorTest

### Community 48 - "ActivityDetailViewModel.kt"
Cohesion: 0.19
Nodes (4): ActivityDetail, ElevationPoint, generateElevationProfile(), ActivityDetailUiState

### Community 49 - "RoutingApi.kt"
Cohesion: 0.36
Nodes (8): ElevationResponse, OsrmGeometry, OsrmLeg, OsrmManeuver, OsrmResponse, OsrmRoute, OsrmStep, RoutingApi

### Community 51 - "AuthViewModel"
Cohesion: 0.22
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 56 - "ExternalMapsRow"
Cohesion: 0.20
Nodes (6): ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap()

### Community 57 - "GeoPoint"
Cohesion: 0.22
Nodes (3): ActivityMetrics, ActivityMetricsCalculator, ActivityMetricsCalculatorTest

### Community 63 - "ExportDtos.kt"
Cohesion: 0.49
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 65 - "ProfileRepository"
Cohesion: 0.12
Nodes (4): ListsRepositoryImpl, ProfileRepositoryImpl, ProfileData, ProfileRepository

### Community 66 - "TrackMetrics"
Cohesion: 0.33
Nodes (3): TrackMetrics, TrackMetricsCalculator, TrackerUiState

### Community 68 - "ActivityDetailScreen"
Cohesion: 0.48
Nodes (3): ActivityDetailScreen(), MetricCell(), MetricsGrid()

### Community 70 - "AiAdvisorViewModel"
Cohesion: 0.17
Nodes (4): AiAdvisorSheet(), AiAdvisorUiState, AiAdvisorViewModel, formatAdvisorText()

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

### Community 73 - "UiState"
Cohesion: 0.25
Nodes (6): UiState, Empty, Error, Loading, Success, TrailDetailUiState

### Community 74 - "Text"
Cohesion: 0.24
Nodes (9): Text, SettingsRadioItem(), SettingsScreen(), SettingsSection(), DataRow(), SearchSheet(), SettingsSheet(), ToggleRow() (+1 more)

### Community 75 - "UserPhoto"
Cohesion: 0.16
Nodes (3): PhotosRepositoryImpl, UserPhoto, PhotosRepository

### Community 79 - "MapScreen"
Cohesion: 0.14
Nodes (18): buildRouteGeoJson(), buildUserGeoJson(), CategoryChip(), categoryIcon(), createMarkerBitmap(), emptyFeatureCollection(), formatDistanceMeters(), formatDuration() (+10 more)

### Community 93 - "RouteError"
Cohesion: 0.67
Nodes (3): RouteError, FAILED, NO_LOCATION

### Community 94 - "ReviewSeedI18nTest.kt"
Cohesion: 0.24
Nodes (4): ReviewSeed, SeedReview, ReviewSeedI18n, ReviewSeedI18nTest

### Community 100 - "GeminiApi.kt"
Cohesion: 0.36
Nodes (6): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse

### Community 106 - "UnitSystem"
Cohesion: 0.16
Nodes (5): SettingsRepository, UnitSystem, IMPERIAL, METRIC, SettingsViewModel

### Community 107 - "ListsRepository"
Cohesion: 0.09
Nodes (3): CompletionsRepository, ListsRepository, ReviewsRepository

## Knowledge Gaps
- **70 isolated node(s):** `Duplicate`, `Empty`, `TooLong`, `Valid`, `BioTooLong` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 476 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **67 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `.assertTrue` to `MapScreen.kt`, `QazaqTourDatabase`, `ActivityRepositoryImpl`, `ActivityDetailViewModel`, `Trail`, `NavigationMapView.kt`, `TrackerViewModel`, `Trail`, `TrailPresentation.kt`, `ProfileRepositoriesImpl.kt`, `TrackingSessionStore.kt`, `GpxExporter`, `ActivityDetailViewModel.kt`, `ActivityRepository`, `GeoPoint`, `.clearPoints`, `TrackMapView`, `TrackingForegroundService.kt`, `TrackMetrics`, `.haversineMeters`, `TrackingForegroundService`, `Converters`?**
  _High betweenness centrality (0.084) - this node is a cross-community bridge._
- **Are the 44 inferred relationships involving `Text` (e.g. with `PermissionPermanentlyDeniedDialog()` and `PermissionRationaleDialog()`) actually correct?**
  _`Text` has 44 INFERRED edges - model-reasoned connections that need verification._
- **What connects `Duplicate`, `Empty`, `TooLong` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.047784810126582276 - nodes in this community are weakly interconnected._
- **Why does `TrailRepository` connect `Trail` to `MapScreen.kt`, `TrailDetailScreen`, `Query`, `MapViewModel`, `ProfileViewModel`, `ActivityDetailViewModel`, `TrailListDetailViewModel.kt`, `TrailDetailScreen.kt`, `Trail`, `TrackerViewModel`, `UserPreferencesDataStore`, `CatalogViewModel`, `AppModule.kt`, `MigrationTest.kt`, `ActivityDetailViewModel.kt`, `AchievementGridCard`, `CatalogScreen.kt`, `FavoritesViewModel`, `AiAdvisorViewModel`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `ActivityDetailScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.07407407407407407 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Trail` to `ActivityDetailScreen.kt`, `TrailDetailScreen`, `QazaqTourDatabase`, `CommonComponents.kt`, `TrailCard`, `asserttrue`, `TrailListDetailViewModel.kt`, `TrailDetailScreen.kt`, `Trail`, `Region`, `TrailPresentation.kt`, `TrailPresentation.kt`, `ProfileRepositoriesImpl.kt`, `.assertTrue`, `CatalogViewModel`, `PlaceCategory`, `AiAdvisorViewModel`, `ActivityDetailViewModel.kt`, `CatalogScreen.kt`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `UiState`, `GeminiApi.kt`?**
  _High betweenness centrality (0.042) - this node is a cross-community bridge._