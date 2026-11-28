# Graph Report - app  (2026-11-28)

## Corpus Check
- 110 files · ~67,980 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 361 file(s) not represented in the graph (top: .pbf 336, .xml 12, .gpx 12)
- WARNING: 361 of 472 files seen (76%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1717 nodes · 4942 edges · 103 communities (54 shown, 49 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 58 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `11e79165`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MapScreen.kt
- UnitFormatter
- TrailDetailScreen
- Query
- EditProfileViewModel.kt
- UnlockedAchievementEntity
- ProfileScreen.kt
- UnitSystem
- ReviewsRepositoryImpl
- TrailDetailScreen.kt
- EditProfileScreen.kt
- TrackingForegroundService.kt
- MapViewModel
- ProfileViewModel
- ProfileRepositoriesImpl.kt
- UserPhotoEntity
- ActivityRepository
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- TrackMetricsCalculatorTest
- UserPhoto
- MapScreen
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- Trail
- Trail
- NavigationScreen.kt
- TrackMapView.kt
- TrailPresentation.kt
- ProfileRepositoryInterfaces.kt
- RoutePoint
- QazaqTourDatabase
- GpxExporter
- TrailReviewDao
- QazaqTourAppNavigation
- CatalogViewModel
- PlaceCategory
- OverpassApi.kt
- QazaqTourApp.kt
- WeatherWidget
- AiTrailAdvisorTest.kt
- TrackingSessionStore.kt
- DiscoveryEvent
- AiTrailAdvisor
- asserttrue
- MapViewModel.kt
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
- UserProfileEntity
- ProfileValidationResult
- TrailCompletionEntity
- SettingsRepository
- Entities.kt
- SecurityAndAuditTest.kt
- Validators.kt
- UiText.kt
- UiState
- Theme.kt
- ProfileRepositoryInterfaces.kt
- Daos.kt
- SettingsRepositoryImpl
- ListNameValidationResult
- LocationCallback
- TrailCard
- ReviewEditorSheet
- ValidatorsTest.kt
- TrailListDetailScreen
- OnboardingScreen
- AiAdvisorViewModel
- TrailPresentation.kt
- EditProfileScreen

## God Nodes (most connected - your core abstractions)
1. `GeoPoint` - 68 edges
2. `Trail` - 48 edges
3. `ProfileViewModel` - 43 edges
4. `ActivityDetailViewModel` - 38 edges
5. `TrailRepository` - 36 edges
6. `Difficulty` - 35 edges
7. `MapViewModel` - 34 edges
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

## Communities (103 total, 49 thin omitted)

### Community 0 - "MapScreen.kt"
Cohesion: 0.05
Nodes (5): buildRouteGeoJson(), buildUserGeoJson(), createMarkerBitmap(), emptyFeatureCollection(), setupMapStyle()

### Community 2 - "UnitFormatter"
Cohesion: 0.07
Nodes (30): FormattedDuration, FormattedValue, UnitFormatter, UnitType, FT, H_MIN, KM, KMH (+22 more)

### Community 3 - "TrailDetailScreen"
Cohesion: 0.12
Nodes (3): TrailDetailScreen(), SelectableDates, TrailDetailViewModel

### Community 5 - "Query"
Cohesion: 0.14
Nodes (3): TrackDao, TrailListDao, RecordedTrackEntity

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.12
Nodes (5): ProfileRepositoryImpl, ProfileData, ProfileRepository, EditProfileUiState, EditProfileViewModel

### Community 7 - "UnlockedAchievementEntity"
Cohesion: 0.25
Nodes (3): AchievementDao, UnlockedAchievementEntity, ExportSerializationTest

### Community 9 - "UnitSystem"
Cohesion: 0.07
Nodes (12): AppLanguage, EN, KK, RU, UnitSystem, IMPERIAL, METRIC, VoiceGuide (+4 more)

### Community 10 - "ReviewsRepositoryImpl"
Cohesion: 0.15
Nodes (5): ListsRepositoryImpl, ReviewsRepositoryImpl, CompletionWithTrail, Review, ReviewWithTrail

### Community 15 - "ProfileViewModel"
Cohesion: 0.10
Nodes (6): StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, ProfileUiState, ProfileViewModel

### Community 16 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.14
Nodes (5): StatsRepositoryImpl, periodStartMillis(), ProfileStats, StatsRepository, StatsPeriodTest

### Community 18 - "ActivityRepository"
Cohesion: 0.10
Nodes (4): ActivitySummary, ActivityRepositoryImpl, ActivityDetail, ActivityRepository

### Community 20 - "ActivityDetailViewModel"
Cohesion: 0.05
Nodes (5): ElevationPoint, generateElevationProfile(), HideOnScrollState, ActivityDetailUiState, ActivityDetailViewModel

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.19
Nodes (3): TrailListDetailUiState, TrailListDetailViewModel, TrailListItem

### Community 23 - "TrackMetricsCalculatorTest"
Cohesion: 0.19
Nodes (4): GeoPoint, TrackSimplifier, GeoMathAndSimplifierTest, TrackMetricsCalculatorTest

### Community 26 - "MapScreen"
Cohesion: 0.21
Nodes (14): buildPlacesGeoJson(), CategoryChip(), categoryIcon(), formatDistanceMeters(), formatDuration(), haversineMeters(), LayerRow(), MapControlButton() (+6 more)

### Community 27 - "TrackerViewModel"
Cohesion: 0.14
Nodes (5): TrackMetrics, TrackMetricsCalculator, TrackerScreen(), TrackerUiState, TrackerViewModel

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 29 - "UserPreferencesDataStore"
Cohesion: 0.08
Nodes (4): UserPreferencesDataStore, AuthScreen(), AuthUiState, AuthViewModel

### Community 30 - "Trail"
Cohesion: 0.24
Nodes (3): TrackingRepository, TrailI18nEntry, TrailRepository

### Community 31 - "Trail"
Cohesion: 0.11
Nodes (17): TrailEntity, Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure (+9 more)

### Community 32 - "NavigationScreen.kt"
Cohesion: 0.08
Nodes (13): buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance(), formatPace(), NavigationScreen() (+5 more)

### Community 34 - "TrailPresentation.kt"
Cohesion: 0.21
Nodes (3): TrailCardPresentation, TrailPresentation, TrailPresentationTest

### Community 35 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.07
Nodes (4): CompletionsRepository, ListsRepository, PhotosRepository, ReviewsRepository

### Community 36 - "RoutePoint"
Cohesion: 0.25
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 39 - "TrailReviewDao"
Cohesion: 0.13
Nodes (3): TrailReviewDao, TrailReviewEntity, AppInitializer

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.22
Nodes (5): HelpScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 42 - "CatalogViewModel"
Cohesion: 0.17
Nodes (3): CatalogScreen(), CatalogUiState, CatalogViewModel

### Community 43 - "PlaceCategory"
Cohesion: 0.21
Nodes (11): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+3 more)

### Community 44 - "OverpassApi.kt"
Cohesion: 0.22
Nodes (5): NominatimPlace, OverpassApi, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherWidget"
Cohesion: 0.19
Nodes (8): CurrentWeatherDto, OpenMeteoResponse, WeatherApi, buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 47 - "AiTrailAdvisorTest.kt"
Cohesion: 0.36
Nodes (6): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse

### Community 49 - "DiscoveryEvent"
Cohesion: 0.50
Nodes (4): DiscoveryEvent, Added, Error, NotFound

### Community 51 - "AiTrailAdvisor"
Cohesion: 0.21
Nodes (3): AdvisorResponse, AiTrailAdvisor, AiTrailAdvisorTest

### Community 53 - "asserttrue"
Cohesion: 0.11
Nodes (5): TrailModelTest, NoHardcodedCyrillicTest, TrailI18nTest, SeedTrail, TrailI18nData

### Community 54 - "MapViewModel.kt"
Cohesion: 0.22
Nodes (3): RouteError, FAILED, NO_LOCATION

### Community 56 - "ExternalMapsRow"
Cohesion: 0.20
Nodes (6): ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap()

### Community 57 - "ActivityMetricsCalculatorTest"
Cohesion: 0.23
Nodes (3): ActivityMetrics, ActivityMetricsCalculator, ActivityMetricsCalculatorTest

### Community 59 - ".assertTrue"
Cohesion: 0.06
Nodes (14): MigrationTest, AchievementEngine, AchievementSnapshot, AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint(), AchievementEngineAndSeedTest (+6 more)

### Community 60 - "FavoritesViewModel"
Cohesion: 0.20
Nodes (5): ListWithCount, FavoritesScreen(), FavoritesViewModel, CreateListDialog(), TrailListsContent()

### Community 62 - "RoutingApi.kt"
Cohesion: 0.36
Nodes (5): ElevationResponse, OsrmGeometry, OsrmResponse, OsrmRoute, RoutingApi

### Community 63 - "ExportDtos.kt"
Cohesion: 0.49
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 64 - "TravelMode"
Cohesion: 0.11
Nodes (9): RoutingRepository, RoutePlan, TravelMode, BIKE, CAR, WALK, NavigationArgs, NavigationUiState (+1 more)

### Community 66 - "ProfileValidationResult"
Cohesion: 0.22
Nodes (8): ProfileValidationResult, BioTooLong, CityTooLong, NameHasControlChars, NameTooLong, NameTooShort, Valid, ProfileValidator

### Community 69 - "Entities.kt"
Cohesion: 0.31
Nodes (3): EcoReportEntity, TrailListEntity, TrailListItemEntity

### Community 70 - "SecurityAndAuditTest.kt"
Cohesion: 0.36
Nodes (3): ReviewSeed, SeedReview, SecurityAndAuditTest

### Community 71 - "Validators.kt"
Cohesion: 0.29
Nodes (6): ListNameValidator, ReviewValidationResult, InvalidRating, TextTooLong, Valid, ReviewValidator

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

### Community 73 - "UiState"
Cohesion: 0.25
Nodes (6): UiState, Empty, Error, Loading, Success, TrailDetailUiState

### Community 75 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.13
Nodes (6): AchievementsRepositoryImpl, CompletionsRepositoryImpl, AchievementUnlocked, AchievementsRepository, AchievementProgress, AchievementsViewModel

### Community 77 - "Daos.kt"
Cohesion: 0.14
Nodes (3): EcoReportDao, TrailDao, TrailRatingStats

### Community 79 - "ListNameValidationResult"
Cohesion: 0.29
Nodes (5): ListNameValidationResult, Duplicate, Empty, TooLong, Valid

### Community 85 - "TrailCard"
Cohesion: 0.52
Nodes (5): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard()

### Community 90 - "AiAdvisorViewModel"
Cohesion: 0.17
Nodes (4): AiAdvisorSheet(), AiAdvisorUiState, AiAdvisorViewModel, formatAdvisorText()

## Knowledge Gaps
- **70 isolated node(s):** `Error`, `NO_LOCATION`, `FAILED`, `Onboarding`, `Auth` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 430 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **49 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `TrackMetricsCalculatorTest` to `TrackMapView.kt`, `QazaqTourDatabase`, `Query`, `GpxExporter`, `SecurityAndAuditTest.kt`, `ProfileRepositoryInterfaces.kt`, `TrackingForegroundService.kt`, `ProfileRepositoriesImpl.kt`, `TrackingSessionStore.kt`, `ActivityRepository`, `ActivityDetailViewModel`, `TrackerScreen.kt`, `ActivityMetricsCalculatorTest`, `TrackerViewModel`, `TrailPresentation.kt`, `Trail`, `Trail`?**
  _High betweenness centrality (0.084) - this node is a cross-community bridge._
- **What connects `Error`, `NO_LOCATION`, `FAILED` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.0545876887340302 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Trail` to `ActivityDetailScreen.kt`, `TrailDetailScreen`, `ReviewsRepositoryImpl`, `TrailDetailScreen.kt`, `ActivityDetailViewModel`, `TrailListDetailViewModel.kt`, `CatalogScreen.kt`, `Trail`, `TrailPresentation.kt`, `RoutePoint`, `CatalogViewModel`, `PlaceCategory`, `AiTrailAdvisorTest.kt`, `AiTrailAdvisor`, `TrackerScreen.kt`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `Entities.kt`, `UiState`, `TrailCard`?**
  _High betweenness centrality (0.058) - this node is a cross-community bridge._
- **Should `ActivityDetailScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.0824524312896406 - nodes in this community are weakly interconnected._
- **Why does `TrailRepository` connect `Trail` to `TrailDetailScreen`, `TrailDetailScreen.kt`, `MapViewModel`, `ProfileViewModel`, `ActivityDetailViewModel`, `TrailListDetailViewModel.kt`, `CatalogScreen.kt`, `TrackerViewModel`, `UserPreferencesDataStore`, `Trail`, `CatalogViewModel`, `OverpassApi.kt`, `QazaqTourApp.kt`, `AppModule.kt`, `TrackerScreen.kt`, `MapViewModel.kt`, `FavoritesViewModel`, `Daos.kt`, `AiAdvisorViewModel`?**
  _High betweenness centrality (0.040) - this node is a cross-community bridge._
- **Should `UnitFormatter` be split into smaller, more focused modules?**
  _Cohesion score 0.06516290726817042 - nodes in this community are weakly interconnected._