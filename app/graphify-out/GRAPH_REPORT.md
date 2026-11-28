# Graph Report - app  (2026-11-28)

## Corpus Check
- 109 files · ~66,562 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 361 file(s) not represented in the graph (top: .pbf 336, .xml 12, .gpx 12)
- WARNING: 361 of 471 files seen (77%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1676 nodes · 4829 edges · 99 communities (47 shown, 52 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 58 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `8906c52f`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- UnitFormatter
- TrailDetailScreen
- Query
- EditProfileViewModel.kt
- AiTrailAdvisorTest.kt
- SettingsViewModel.kt
- ProfileRepositoryInterfaces.kt
- TrackerScreen.kt
- TrackingForegroundService.kt
- MapViewModel
- ProfileViewModel
- ProfileRepositoriesImpl.kt
- TrailListDetailViewModel.kt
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
- ProfileRepositoriesImpl.kt
- Trail
- NavigationScreen
- NavigationViewModel
- TrailPresentation.kt
- ListsRepository
- RoutePoint
- Converters
- GpxExporter
- QazaqTourDatabase
- QazaqTourAppNavigation
- Flow
- CatalogViewModel
- PlaceCategory
- OverpassApi.kt
- QazaqTourApp.kt
- WeatherWidget
- ActivityDetailViewModel.kt
- TrackingSessionStore.kt
- GeminiApi.kt
- asserttrue
- AiTrailAdvisorTest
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
- TrackMapView
- UserProfileEntity
- MigrationTest.kt
- ListsRepositoryImpl
- .clearPoints
- ActivityRepository
- UiText.kt
- UiState
- ProfileScreen
- ListNameValidationResult
- ProfileValidationResult
- TrailCard
- StringResourcesParityTest
- LocationCallback
- StandaloneTestRunner
- ReviewEditorSheet
- TrailI18nTest
- SelectableDates
- AiAdvisorSheet
- .haversineMeters
- TrailListDetailScreen

## God Nodes (most connected - your core abstractions)
1. `GeoPoint` - 68 edges
2. `Trail` - 48 edges
3. `ProfileViewModel` - 42 edges
4. `ActivityDetailViewModel` - 38 edges
5. `TrailRepository` - 36 edges
6. `Difficulty` - 35 edges
7. `MapViewModel` - 33 edges
8. `Region` - 32 edges
9. `TrailDetailScreen()` - 29 edges
10. `TrackDao` - 29 edges

## Surprising Connections (you probably didn't know these)
- `TrailCard()` --calls--> `formatDistanceKm()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/CommonComponents.kt → app/src/main/java/com/qazaqtour/app/core/ui/components/UnitPresentation.kt
- `TrailDetailScreen()` --calls--> `ReviewEditorSheet()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/detail/TrailDetailScreen.kt → app/src/main/java/com/qazaqtour/app/feature/detail/ReviewEditorSheet.kt
- `MapScreen()` --calls--> `Viewport`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/map/MapScreen.kt → app/src/main/java/com/qazaqtour/app/feature/map/MapModels.kt
- `ProfileScreen()` --calls--> `TrailListsContent()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/ProfileScreen.kt → app/src/main/java/com/qazaqtour/app/feature/profile/TrailListsContent.kt
- `DifficultyBadge()` --references--> `Difficulty`  [EXTRACTED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/CommonComponents.kt → app/src/main/java/com/qazaqtour/app/core/domain/model/Models.kt

## Import Cycles
- None detected.

## Communities (99 total, 52 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.07
Nodes (25): FormattedDuration, FormattedValue, UnitFormatter, UnitType, FT, H_MIN, KM, KMH (+17 more)

### Community 5 - "Query"
Cohesion: 0.06
Nodes (7): EcoReportDao, TrackDao, TrailCompletionDao, TrailListDao, TrailRatingStats, TrailReviewDao, UserPhotoDao

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.09
Nodes (6): ProfileRepositoryImpl, ProfileData, ProfileRepository, EditProfileScreen(), EditProfileUiState, EditProfileViewModel

### Community 7 - "AiTrailAdvisorTest.kt"
Cohesion: 0.16
Nodes (4): AdvisorResponse, AiAdvisorUiState, AiAdvisorViewModel, AiTrailAdvisor

### Community 9 - "SettingsViewModel.kt"
Cohesion: 0.06
Nodes (13): SettingsRepository, AppLanguage, EN, KK, RU, UnitSystem, IMPERIAL, METRIC (+5 more)

### Community 10 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.14
Nodes (4): AchievementsRepositoryImpl, CompletionsRepositoryImpl, ReviewsRepositoryImpl, Review

### Community 11 - "TrackerScreen.kt"
Cohesion: 0.10
Nodes (3): TrailPhotoGallery(), EmergencyContact, OnboardingPage

### Community 15 - "ProfileViewModel"
Cohesion: 0.07
Nodes (12): ActivitySummary, StatsRepositoryImpl, AchievementUnlocked, ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR (+4 more)

### Community 17 - "TrailListDetailViewModel.kt"
Cohesion: 0.20
Nodes (3): TrailListDetailUiState, TrailListDetailViewModel, TrailListItem

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.17
Nodes (8): ListNameValidator, ProfileValidator, ReviewValidationResult, InvalidRating, TextTooLong, Valid, ReviewValidator, ValidatorsTest

### Community 24 - "AchievementProgress"
Cohesion: 0.15
Nodes (8): AchievementEngine, AchievementProgress, AchievementSnapshot, AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint(), AchievementsViewModel

### Community 26 - "MapScreen"
Cohesion: 0.16
Nodes (16): buildRouteGeoJson(), buildUserGeoJson(), CategoryChip(), categoryIcon(), createMarkerBitmap(), emptyFeatureCollection(), formatDistanceMeters(), formatDuration() (+8 more)

### Community 27 - "TrackerViewModel"
Cohesion: 0.16
Nodes (5): TrackMetrics, TrackMetricsCalculator, TrackerScreen(), TrackerUiState, TrackerViewModel

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 30 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.07
Nodes (7): TrailDao, OverpassApi, TrackingRepository, TrailI18nEntry, TrailRepository, CompletionWithTrail, ReviewWithTrail

### Community 31 - "Trail"
Cohesion: 0.10
Nodes (21): Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure, Region (+13 more)

### Community 32 - "NavigationScreen"
Cohesion: 0.11
Nodes (14): MapStyles, buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance(), formatPace() (+6 more)

### Community 33 - "NavigationViewModel"
Cohesion: 0.14
Nodes (3): RoutingRepository, NavigationUiState, NavigationViewModel

### Community 34 - "TrailPresentation.kt"
Cohesion: 0.15
Nodes (3): TrailCardPresentation, TrailPresentation, TrailPresentationTest

### Community 36 - "RoutePoint"
Cohesion: 0.25
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 39 - "QazaqTourDatabase"
Cohesion: 0.12
Nodes (12): AchievementDao, QazaqTourDatabase, EcoReportEntity, RecordedTrackEntity, TrailCompletionEntity, TrailEntity, TrailListEntity, TrailListItemEntity (+4 more)

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.14
Nodes (7): HelpScreen(), NavigationArgs, OnboardingScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 41 - "Flow"
Cohesion: 0.10
Nodes (3): CompletionsRepository, PhotosRepository, ReviewsRepository

### Community 43 - "PlaceCategory"
Cohesion: 0.11
Nodes (15): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+7 more)

### Community 44 - "OverpassApi.kt"
Cohesion: 0.22
Nodes (4): NominatimPlace, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherWidget"
Cohesion: 0.19
Nodes (8): CurrentWeatherDto, OpenMeteoResponse, WeatherApi, buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 47 - "ActivityDetailViewModel.kt"
Cohesion: 0.22
Nodes (3): ElevationPoint, generateElevationProfile(), ActivityDetailUiState

### Community 49 - "GeminiApi.kt"
Cohesion: 0.36
Nodes (6): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse

### Community 56 - "ExternalMapsRow"
Cohesion: 0.20
Nodes (6): ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap()

### Community 57 - "ActivityMetricsCalculatorTest"
Cohesion: 0.26
Nodes (4): GeoPoint, ActivityMetrics, ActivityMetricsCalculator, ActivityMetricsCalculatorTest

### Community 59 - ".assertTrue"
Cohesion: 0.22
Nodes (4): AchievementEngineAndSeedTest, SeedTrail, TrailI18nEntry, AchievementEngineTest

### Community 60 - "FavoritesViewModel"
Cohesion: 0.16
Nodes (5): ListWithCount, FavoritesScreen(), FavoritesViewModel, CreateListDialog(), TrailListsContent()

### Community 62 - "RoutingApi.kt"
Cohesion: 0.42
Nodes (5): ElevationResponse, OsrmGeometry, OsrmResponse, OsrmRoute, RoutingApi

### Community 63 - "ExportDtos.kt"
Cohesion: 0.36
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 64 - "TravelMode"
Cohesion: 0.23
Nodes (7): RoutePlan, TravelMode, BIKE, CAR, WALK, TravelModeChip(), travelModeIcon()

### Community 65 - "AuthViewModel"
Cohesion: 0.22
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 66 - "TrackMapView"
Cohesion: 0.19
Nodes (3): TrackSimplifier, TrackMapView(), GeoMathAndSimplifierTest

### Community 67 - "UserProfileEntity"
Cohesion: 0.17
Nodes (4): UserProfileDao, UserProfileEntity, SettingsRepositoryImpl, AppInitializer

### Community 70 - ".clearPoints"
Cohesion: 0.25
Nodes (3): ReviewSeed, SeedReview, SecurityAndAuditTest

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

### Community 73 - "UiState"
Cohesion: 0.25
Nodes (6): UiState, Empty, Error, Loading, Success, TrailDetailUiState

### Community 74 - "ProfileScreen"
Cohesion: 0.50
Nodes (5): ActivitySummaryCard(), EmptyTabState(), ProfileScreen(), StatCard(), toDisplayString()

### Community 75 - "ListNameValidationResult"
Cohesion: 0.29
Nodes (5): ListNameValidationResult, Duplicate, Empty, TooLong, Valid

### Community 77 - "ProfileValidationResult"
Cohesion: 0.29
Nodes (7): ProfileValidationResult, BioTooLong, CityTooLong, NameHasControlChars, NameTooLong, NameTooShort, Valid

### Community 78 - "TrailCard"
Cohesion: 0.52
Nodes (5): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard()

### Community 87 - "TrailI18nTest"
Cohesion: 0.40
Nodes (3): TrailI18nTest, SeedTrail, TrailI18nData

## Knowledge Gaps
- **70 isolated node(s):** `TWO_GIS`, `GOOGLE`, `YANDEX`, `Error`, `NO_LOCATION` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 419 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **52 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `ActivityMetricsCalculatorTest` to `MapScreen.kt`, `ProfileRepositoryInterfaces.kt`, `TrackerScreen.kt`, `TrackingForegroundService.kt`, `ProfileViewModel`, `ActivityRepositoryImpl`, `TrackMetricsCalculatorTest`, `TrackerViewModel`, `ProfileRepositoriesImpl.kt`, `Trail`, `Converters`, `GpxExporter`, `QazaqTourDatabase`, `ActivityDetailViewModel.kt`, `TrackingSessionStore.kt`, `TrackMapView`, `.clearPoints`, `ActivityRepository`, `.haversineMeters`?**
  _High betweenness centrality (0.080) - this node is a cross-community bridge._
- **What connects `TWO_GIS`, `GOOGLE`, `YANDEX` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.04927536231884058 - nodes in this community are weakly interconnected._
- **Why does `TrailRepository` connect `ProfileRepositoriesImpl.kt` to `AiTrailAdvisor.kt`, `TrailDetailScreen`, `AiTrailAdvisorTest.kt`, `TrailDetailScreen.kt`, `TrackerScreen.kt`, `MapViewModel`, `ProfileViewModel`, `TrailListDetailViewModel.kt`, `ActivityDetailViewModel`, `TrackerViewModel`, `UserPreferencesDataStore`, `Trail`, `CatalogViewModel`, `PlaceCategory`, `QazaqTourApp.kt`, `ActivityDetailViewModel.kt`, `AppModule.kt`, `CatalogScreen.kt`, `FavoritesViewModel`?**
  _High betweenness centrality (0.053) - this node is a cross-community bridge._
- **Should `AiTrailAdvisor.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.1 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Trail` to `AiTrailAdvisor.kt`, `TrailDetailScreen`, `AiTrailAdvisorTest.kt`, `TrailDetailScreen.kt`, `TrailListDetailViewModel.kt`, `ProfileRepositoriesImpl.kt`, `TrailPresentation.kt`, `RoutePoint`, `QazaqTourDatabase`, `PlaceCategory`, `ActivityDetailViewModel.kt`, `GeminiApi.kt`, `CommonComponents.kt`, `CatalogScreen.kt`, `asserttrue`, `AiTrailAdvisorTest`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `UiState`, `TrailCard`?**
  _High betweenness centrality (0.051) - this node is a cross-community bridge._
- **Should `UnitFormatter` be split into smaller, more focused modules?**
  _Cohesion score 0.07482993197278912 - nodes in this community are weakly interconnected._