# Graph Report - app  (2026-11-28)

## Corpus Check
- 113 files · ~69,811 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 360 file(s) not represented in the graph (top: .pbf 336, .gpx 12, .xml 11)
- WARNING: 360 of 479 files seen (75%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1745 nodes · 5043 edges · 99 communities (45 shown, 54 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 76 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `67ca4bdd`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MapScreen.kt
- ProfileScreen.kt
- UnitFormatter
- TrailDetailScreen
- Query
- EditProfileViewModel.kt
- QazaqTourDatabase
- WeatherWidget.kt
- UnitSystem
- TrailListEntity
- CommonComponents.kt
- EditProfileScreen.kt
- TrackingForegroundService.kt
- MapViewModel
- ProfileViewModel
- AchievementProgress
- FloatingIsland.kt
- SettingsRepositoryImpl
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- .assertTrue
- AppLanguage
- UnitType
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- Trail
- Region
- MapScreen
- TrackMapView
- TrailPresentation.kt
- ProfileRepositoryInterfaces.kt
- RoutePoint
- UnitPresentation.kt
- GpxExporter
- TrackingSessionStore
- QazaqTourAppNavigation
- .evaluate
- CatalogViewModel
- PlaceCategory
- AppModule.kt
- MigrationTest.kt
- WeatherApi.kt
- AiAdvisorViewModel
- Repositories.kt
- DiscoveryEvent
- AuthViewModel
- asserttrue
- MainActivity.kt
- ExternalMapsRow
- GeoPoint
- TrailMatcherTest.kt
- MigrationTest.kt
- FavoritesViewModel
- StandaloneTestRunner
- Flow
- ExportDtos.kt
- TravelMode
- ProfileRepositoriesImpl.kt
- TrackMetrics
- StringResourcesParityTest
- WeatherWidget
- ActivityDetailScreen
- SecurityAndAuditTest.kt
- VoiceGuide
- UiText.kt
- UiState
- SettingsScreen
- UserPhoto
- SelectableDates
- ReviewEditorSheet
- .haversineMeters

## God Nodes (most connected - your core abstractions)
1. `GeoPoint` - 68 edges
2. `Trail` - 48 edges
3. `ProfileViewModel` - 43 edges
4. `TrailRepository` - 39 edges
5. `ActivityDetailViewModel` - 38 edges
6. `Difficulty` - 35 edges
7. `MapViewModel` - 34 edges
8. `Region` - 32 edges
9. `TrackDao` - 29 edges
10. `TrailDetailScreen()` - 29 edges

## Surprising Connections (you probably didn't know these)
- `PermissionPermanentlyDeniedDialog()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/PermissionDialogs.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `PermissionRationaleDialog()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/PermissionDialogs.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `TrackerScreen()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/tracker/TrackerScreen.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt
- `MapScreen()` --calls--> `Viewport`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/map/MapScreen.kt → app/src/main/java/com/qazaqtour/app/feature/map/MapModels.kt
- `ProfileScreen()` --calls--> `TrailListsContent()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/ProfileScreen.kt → app/src/main/java/com/qazaqtour/app/feature/profile/TrailListsContent.kt

## Import Cycles
- None detected.

## Communities (99 total, 54 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.19
Nodes (4): FormattedDuration, FormattedValue, UnitFormatter, UnitFormatterTest

### Community 5 - "Query"
Cohesion: 0.06
Nodes (7): EcoReportDao, TrackDao, TrailCompletionDao, TrailListDao, TrailRatingStats, TrailReviewDao, UserPhotoDao

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.10
Nodes (4): ImageProcessor, EditProfileScreen(), EditProfileUiState, EditProfileViewModel

### Community 7 - "QazaqTourDatabase"
Cohesion: 0.10
Nodes (9): AchievementDao, QazaqTourDatabase, EcoReportEntity, RecordedTrackEntity, TrailCompletionEntity, TrailEntity, TrailReviewEntity, UnlockedAchievementEntity (+1 more)

### Community 9 - "UnitSystem"
Cohesion: 0.14
Nodes (5): SettingsRepository, UnitSystem, IMPERIAL, METRIC, SettingsViewModel

### Community 10 - "TrailListEntity"
Cohesion: 0.17
Nodes (3): TrailListEntity, TrailListItemEntity, ListsRepositoryImpl

### Community 11 - "CommonComponents.kt"
Cohesion: 0.15
Nodes (5): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard()

### Community 15 - "ProfileViewModel"
Cohesion: 0.06
Nodes (11): ListWithCount, StatsRepositoryImpl, ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, ListsRepository (+3 more)

### Community 16 - "AchievementProgress"
Cohesion: 0.11
Nodes (9): periodStartMillis(), AchievementEngine, AchievementProgress, AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint(), AchievementsViewModel (+1 more)

### Community 20 - "ActivityDetailViewModel"
Cohesion: 0.07
Nodes (4): ElevationPoint, generateElevationProfile(), ActivityDetailUiState, ActivityDetailViewModel

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.05
Nodes (26): ListNameValidationResult, Duplicate, Empty, TooLong, Valid, ListNameValidator, ProfileValidationResult, BioTooLong (+18 more)

### Community 23 - ".assertTrue"
Cohesion: 0.24
Nodes (3): Converters, GeoPoint, TrackMetricsCalculatorTest

### Community 25 - "AppLanguage"
Cohesion: 0.17
Nodes (4): AppLanguage, EN, KK, RU

### Community 26 - "UnitType"
Cohesion: 0.17
Nodes (12): UnitType, FT, H_MIN, KM, KMH, M, MI, MIN (+4 more)

### Community 27 - "TrackerViewModel"
Cohesion: 0.18
Nodes (4): PermissionPermanentlyDeniedDialog(), PermissionRationaleDialog(), TrackerScreen(), TrackerViewModel

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 31 - "Region"
Cohesion: 0.12
Nodes (17): Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure, Region (+9 more)

### Community 32 - "MapScreen"
Cohesion: 0.05
Nodes (40): ReviewSeedI18n, Text, buildRouteGeoJson(), buildUserGeoJson(), CategoryChip(), categoryIcon(), createMarkerBitmap(), emptyFeatureCollection() (+32 more)

### Community 34 - "TrailPresentation.kt"
Cohesion: 0.15
Nodes (3): TrailCardPresentation, TrailPresentation, TrailPresentationTest

### Community 35 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.06
Nodes (11): ActivitySummary, ReviewsRepositoryImpl, AchievementUnlocked, ActivityDetail, CompletionWithTrail, Review, ReviewWithTrail, AchievementsRepository (+3 more)

### Community 36 - "RoutePoint"
Cohesion: 0.33
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 37 - "UnitPresentation.kt"
Cohesion: 0.33
Nodes (6): ElevationProfileChart(), formatDistanceKm(), formatElevationGain(), formatElevationMeters(), labelRes(), rememberUnitFormatter()

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.15
Nodes (6): HelpScreen(), OnboardingScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 43 - "PlaceCategory"
Cohesion: 0.15
Nodes (15): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+7 more)

### Community 44 - "AppModule.kt"
Cohesion: 0.22
Nodes (5): NominatimPlace, OverpassApi, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherApi.kt"
Cohesion: 0.46
Nodes (3): CurrentWeatherDto, OpenMeteoResponse, WeatherApi

### Community 47 - "AiAdvisorViewModel"
Cohesion: 0.09
Nodes (13): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse, AdvisorResponse, AiAdvisorSheet() (+5 more)

### Community 49 - "DiscoveryEvent"
Cohesion: 0.50
Nodes (4): DiscoveryEvent, Added, Error, NotFound

### Community 51 - "AuthViewModel"
Cohesion: 0.22
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 53 - "asserttrue"
Cohesion: 0.09
Nodes (8): TrailModelTest, AchievementEngineAndSeedTest, SeedTrail, TrailI18nEntry, NoHardcodedCyrillicTest, TrailI18nTest, SeedTrail, TrailI18nData

### Community 56 - "ExternalMapsRow"
Cohesion: 0.20
Nodes (6): ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap()

### Community 62 - "Flow"
Cohesion: 0.36
Nodes (5): ElevationResponse, OsrmGeometry, OsrmResponse, OsrmRoute, RoutingApi

### Community 63 - "ExportDtos.kt"
Cohesion: 0.49
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 64 - "TravelMode"
Cohesion: 0.09
Nodes (9): RoutingRepository, RoutePlan, TravelMode, BIKE, CAR, WALK, NavigationArgs, NavigationUiState (+1 more)

### Community 65 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.08
Nodes (7): UserProfileDao, UserProfileEntity, ProfileRepositoryImpl, ProfileData, ActivityRepository, ProfileRepository, AppInitializer

### Community 66 - "TrackMetrics"
Cohesion: 0.33
Nodes (3): TrackMetrics, TrackMetricsCalculator, TrackerUiState

### Community 68 - "WeatherWidget"
Cohesion: 0.32
Nodes (5): buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 69 - "ActivityDetailScreen"
Cohesion: 0.48
Nodes (3): ActivityDetailScreen(), MetricCell(), MetricsGrid()

### Community 70 - "SecurityAndAuditTest.kt"
Cohesion: 0.36
Nodes (3): ReviewSeed, SeedReview, SecurityAndAuditTest

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

### Community 73 - "UiState"
Cohesion: 0.25
Nodes (6): UiState, Empty, Error, Loading, Success, TrailDetailUiState

### Community 74 - "SettingsScreen"
Cohesion: 0.47
Nodes (3): SettingsRadioItem(), SettingsScreen(), SettingsSection()

### Community 75 - "UserPhoto"
Cohesion: 0.12
Nodes (6): TrailDao, UserPhotoEntity, AchievementsRepositoryImpl, CompletionsRepositoryImpl, PhotosRepositoryImpl, UserPhoto

### Community 92 - ".haversineMeters"
Cohesion: 0.24
Nodes (4): ActivityMetrics, ActivityMetricsCalculator, GeoMath, GeoMathAndSimplifierTest

## Knowledge Gaps
- **70 isolated node(s):** `RU`, `KK`, `EN`, `NO_LOCATION`, `FAILED` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 436 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **54 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `.assertTrue` to `MapScreen.kt`, `ProfileRepositoriesImpl.kt`, `TrackMetrics`, `ProfileRepositoryInterfaces.kt`, `TrackMapView`, `GpxExporter`, `QazaqTourDatabase`, `TrackingSessionStore`, `SecurityAndAuditTest.kt`, `TrackingForegroundService.kt`, `Repositories.kt`, `SettingsRepositoryImpl`, `ActivityDetailViewModel`, `GeoPoint`, `TrackerViewModel`, `.haversineMeters`, `Trail`, `Region`?**
  _High betweenness centrality (0.102) - this node is a cross-community bridge._
- **What connects `RU`, `KK`, `EN` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.0455480458419042 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Region` to `ProfileScreen.kt`, `TrailPresentation.kt`, `ProfileRepositoryInterfaces.kt`, `RoutePoint`, `TrailDetailScreen`, `QazaqTourDatabase`, `UiState`, `CommonComponents.kt`, `PlaceCategory`, `AiAdvisorViewModel`, `Repositories.kt`, `ActivityDetailViewModel`, `CatalogScreen.kt`, `TrailListDetailViewModel.kt`, `TrailDetailScreen.kt`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `Trail`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `ProfileScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06317954745812518 - nodes in this community are weakly interconnected._
- **Why does `MapViewModel` connect `MapViewModel` to `MapScreen`, `TravelMode`, `TrailPresentation.kt`, `NavGraph.kt`, `PlaceCategory`, `AppModule.kt`, `AchievementGridCard`, `AppLanguage`, `Trail`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `NavGraph.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06451612903225806 - nodes in this community are weakly interconnected._