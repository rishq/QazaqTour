# Graph Report - app  (2026-11-28)

## Corpus Check
- 109 files · ~66,050 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 361 file(s) not represented in the graph (top: .pbf 336, .xml 12, .gpx 12)
- WARNING: 361 of 471 files seen (77%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1670 nodes · 4781 edges · 94 communities (45 shown, 49 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 56 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `811db02a`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- ReviewEditorSheet.kt
- UnitFormatter
- TrailDetailViewModel
- Query
- ActivityDetailViewModel.kt
- AiTrailAdvisorTest.kt
- SettingsViewModel.kt
- ProfileRepositoryInterfaces.kt
- AuthScreen.kt
- TrackingForegroundService.kt
- MapViewModel
- ProfileViewModel
- ProfileRepositoriesImpl.kt
- Daos.kt
- ActivityRepository
- Region
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- GeoPoint
- AchievementProgress
- UserPhoto
- MapScreen
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- TrailRepository
- Trail
- NavigationScreen
- NavigationViewModel
- TrailPresentation.kt
- ListsRepository
- RoutePoint
- QazaqTourDatabase
- GpxExporter
- Entities.kt
- QazaqTourAppNavigation
- Flow
- CatalogViewModel
- PlaceCategory
- OverpassApi.kt
- QazaqTourApp.kt
- WeatherWidget
- SettingsRepositoryImpl
- TrackingSessionStore.kt
- GeminiApi.kt
- asserttrue
- AiTrailAdvisor
- MainActivity.kt
- file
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
- UserProfileEntity
- MigrationTest.kt
- TrailDao
- .clearPoints
- UiText.kt
- TrailReviewDao
- ProfileRepository
- ProfileRepositoryInterfaces.kt
- StringResourcesParityTest
- StandaloneTestRunner
- EditProfileScreen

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
10. `TrailDetailViewModel` - 28 edges

## Surprising Connections (you probably didn't know these)
- `MapScreen()` --calls--> `Viewport`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/map/MapScreen.kt → app/src/main/java/com/qazaqtour/app/feature/map/MapModels.kt
- `ProfileScreen()` --calls--> `TrailListsContent()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/profile/ProfileScreen.kt → app/src/main/java/com/qazaqtour/app/feature/profile/TrailListsContent.kt
- `ActivityMetricsCalculatorTest` --calls--> `ActivityMetricsCalculator`  [INFERRED]
  app/src/test/java/com/qazaqtour/app/core/domain/util/ActivityMetricsCalculatorTest.kt → app/src/main/java/com/qazaqtour/app/core/domain/util/ActivityMetricsCalculator.kt
- `DifficultyBadge()` --references--> `Difficulty`  [EXTRACTED]
  app/src/main/java/com/qazaqtour/app/core/ui/components/CommonComponents.kt → app/src/main/java/com/qazaqtour/app/core/domain/model/Models.kt
- `TrailDetailScreen()` --calls--> `DifficultyBadge()`  [EXTRACTED]
  app/src/main/java/com/qazaqtour/app/feature/detail/TrailDetailScreen.kt → app/src/main/java/com/qazaqtour/app/core/ui/components/CommonComponents.kt

## Import Cycles
- None detected.

## Communities (94 total, 49 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.07
Nodes (30): FormattedDuration, FormattedValue, UnitFormatter, UnitType, FT, H_MIN, KM, KMH (+22 more)

### Community 3 - "TrailDetailViewModel"
Cohesion: 0.05
Nodes (19): ElevationPoint, generateElevationProfile(), ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap() (+11 more)

### Community 6 - "ActivityDetailViewModel.kt"
Cohesion: 0.07
Nodes (5): TrailListDetailUiState, TrailListDetailViewModel, TrailListItem, EditProfileUiState, EditProfileViewModel

### Community 7 - "AiTrailAdvisorTest.kt"
Cohesion: 0.17
Nodes (4): AiAdvisorSheet(), AiAdvisorUiState, AiAdvisorViewModel, formatAdvisorText()

### Community 9 - "SettingsViewModel.kt"
Cohesion: 0.07
Nodes (9): AppLanguage, EN, KK, RU, VoiceGuide, SettingsRadioItem(), SettingsScreen(), SettingsSection() (+1 more)

### Community 10 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.13
Nodes (5): CompletionsRepositoryImpl, ReviewsRepositoryImpl, CompletionWithTrail, Review, ReviewWithTrail

### Community 13 - "TrackingForegroundService.kt"
Cohesion: 0.08
Nodes (3): LocationCallback, TrackingForegroundService, LocationCallback

### Community 15 - "ProfileViewModel"
Cohesion: 0.07
Nodes (13): StatsRepositoryImpl, ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, SettingsRepository, StatsRepository (+5 more)

### Community 17 - "Daos.kt"
Cohesion: 0.13
Nodes (6): AchievementDao, EcoReportDao, TrailRatingStats, UserPhotoDao, UnlockedAchievementEntity, AchievementsRepositoryImpl

### Community 18 - "ActivityRepository"
Cohesion: 0.08
Nodes (6): ActivitySummary, ActivityRepositoryImpl, ActivityDetail, ActivityRepository, AppInitializer, ActivityDetailUiState

### Community 19 - "Region"
Cohesion: 0.15
Nodes (12): Region, ALMATY, BURABAY, EAST_KZ, KOLSAY, MANGYSTAU, SOUTH_KZ, CatalogUiState (+4 more)

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.09
Nodes (20): ListNameValidationResult, Duplicate, Empty, TooLong, Valid, ListNameValidator, ProfileValidationResult, BioTooLong (+12 more)

### Community 23 - "GeoPoint"
Cohesion: 0.16
Nodes (4): GeoPoint, TrackSimplifier, TrackMapView(), TrackMetricsCalculatorTest

### Community 24 - "AchievementProgress"
Cohesion: 0.23
Nodes (5): AchievementEngine, AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint()

### Community 25 - "UserPhoto"
Cohesion: 0.16
Nodes (3): PhotosRepositoryImpl, UserPhoto, PhotosRepository

### Community 26 - "MapScreen"
Cohesion: 0.14
Nodes (18): buildRouteGeoJson(), buildUserGeoJson(), CategoryChip(), categoryIcon(), createMarkerBitmap(), emptyFeatureCollection(), formatDistanceMeters(), formatDuration() (+10 more)

### Community 27 - "TrackerViewModel"
Cohesion: 0.15
Nodes (5): TrackMetrics, TrackMetricsCalculator, TrackerScreen(), TrackerUiState, TrackerViewModel

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 30 - "TrailRepository"
Cohesion: 0.21
Nodes (3): OverpassApi, TrailI18nEntry, TrailRepository

### Community 31 - "Trail"
Cohesion: 0.18
Nodes (9): Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure, Trail (+1 more)

### Community 32 - "NavigationScreen"
Cohesion: 0.11
Nodes (14): MapStyles, buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance(), formatPace() (+6 more)

### Community 34 - "TrailPresentation.kt"
Cohesion: 0.15
Nodes (3): TrailCardPresentation, TrailPresentation, TrailPresentationTest

### Community 35 - "ListsRepository"
Cohesion: 0.11
Nodes (3): ListWithCount, ListsRepositoryImpl, ListsRepository

### Community 36 - "RoutePoint"
Cohesion: 0.32
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 39 - "Entities.kt"
Cohesion: 0.13
Nodes (7): EcoReportEntity, RecordedTrackEntity, TrailCompletionEntity, TrailListItemEntity, UserPhotoEntity, TrackingRepository, ExportSerializationTest

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.14
Nodes (7): HelpScreen(), NavigationArgs, OnboardingScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 42 - "CatalogViewModel"
Cohesion: 0.13
Nodes (8): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard(), CatalogScreen(), CatalogViewModel, TrailListDetailScreen()

### Community 43 - "PlaceCategory"
Cohesion: 0.14
Nodes (15): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+7 more)

### Community 44 - "OverpassApi.kt"
Cohesion: 0.22
Nodes (4): NominatimPlace, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherWidget"
Cohesion: 0.19
Nodes (8): CurrentWeatherDto, OpenMeteoResponse, WeatherApi, buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 49 - "GeminiApi.kt"
Cohesion: 0.28
Nodes (7): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse, AdvisorResponse

### Community 53 - "asserttrue"
Cohesion: 0.12
Nodes (4): TrailModelTest, TrailI18nTest, SeedTrail, TrailI18nData

### Community 59 - ".assertTrue"
Cohesion: 0.21
Nodes (5): AchievementSnapshot, AchievementEngineAndSeedTest, SeedTrail, TrailI18nEntry, AchievementEngineTest

### Community 60 - "FavoritesViewModel"
Cohesion: 0.20
Nodes (4): FavoritesScreen(), FavoritesViewModel, CreateListDialog(), TrailListsContent()

### Community 62 - "RoutingApi.kt"
Cohesion: 0.42
Nodes (5): ElevationResponse, OsrmGeometry, OsrmResponse, OsrmRoute, RoutingApi

### Community 63 - "ExportDtos.kt"
Cohesion: 0.49
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 64 - "TravelMode"
Cohesion: 0.17
Nodes (7): RoutingRepository, RoutePlan, TravelMode, BIKE, CAR, WALK, NavigationUiState

### Community 65 - "AuthViewModel"
Cohesion: 0.24
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 66 - ".haversineMeters"
Cohesion: 0.19
Nodes (4): ActivityMetrics, ActivityMetricsCalculator, GeoMath, GeoMathAndSimplifierTest

### Community 67 - "UserProfileEntity"
Cohesion: 0.18
Nodes (3): UserProfileDao, TrailListEntity, UserProfileEntity

### Community 70 - ".clearPoints"
Cohesion: 0.36
Nodes (3): ReviewSeed, SeedReview, SecurityAndAuditTest

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

### Community 77 - "ProfileRepository"
Cohesion: 0.24
Nodes (3): ProfileRepositoryImpl, ProfileData, ProfileRepository

### Community 78 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.31
Nodes (4): AchievementUnlocked, AchievementsRepository, AchievementProgress, AchievementsViewModel

## Knowledge Gaps
- **70 isolated node(s):** `Error`, `Onboarding`, `Auth`, `Catalog`, `Favorites` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 422 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **49 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `GeoPoint` to `MapScreen.kt`, `.haversineMeters`, `QazaqTourDatabase`, `GpxExporter`, `Entities.kt`, `ActivityDetailViewModel.kt`, `.clearPoints`, `ProfileRepositoryInterfaces.kt`, `TrackingForegroundService.kt`, `ProfileRepositoryInterfaces.kt`, `TrackingSessionStore.kt`, `ActivityRepository`, `asserttrue`, `ActivityMetricsCalculatorTest`, `TrackerViewModel`, `TrailRepository`, `Trail`?**
  _High betweenness centrality (0.090) - this node is a cross-community bridge._
- **What connects `Error`, `Onboarding`, `Auth` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.04627915586819696 - nodes in this community are weakly interconnected._
- **Why does `TrailRepository` connect `TrailRepository` to `MapScreen.kt`, `ReviewEditorSheet.kt`, `TrailDetailViewModel`, `ActivityDetailViewModel.kt`, `AiTrailAdvisorTest.kt`, `ProfileScreen.kt`, `MapViewModel`, `ProfileViewModel`, `ActivityDetailViewModel`, `TrackerViewModel`, `UserPreferencesDataStore`, `Trail`, `Entities.kt`, `CatalogViewModel`, `QazaqTourApp.kt`, `AppModule.kt`, `TrailDetailScreen.kt`, `CatalogScreen.kt`, `FavoritesViewModel`, `TravelMode`, `TrailDao`?**
  _High betweenness centrality (0.067) - this node is a cross-community bridge._
- **Should `ReviewEditorSheet.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.07650273224043716 - nodes in this community are weakly interconnected._
- **Why does `MapViewModel` connect `MapViewModel` to `TravelMode`, `TrailPresentation.kt`, `NavGraph.kt`, `PlaceCategory`, `AppModule.kt`, `MapScreen`, `TrailRepository`?**
  _High betweenness centrality (0.047) - this node is a cross-community bridge._
- **Should `UnitFormatter` be split into smaller, more focused modules?**
  _Cohesion score 0.06688311688311688 - nodes in this community are weakly interconnected._