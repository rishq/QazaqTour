# Graph Report - app  (2026-11-28)

## Corpus Check
- 121 files · ~75,661 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 361 file(s) not represented in the graph (top: .pbf 336, .xml 12, .gpx 12)
- WARNING: 361 of 488 files seen (74%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1901 nodes · 5527 edges · 124 communities (54 shown, 70 thin omitted)
- Extraction: 98% EXTRACTED · 2% INFERRED · 0% AMBIGUOUS · INFERRED: 113 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `b58bcf99`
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
- CommonComponents.kt
- UnitSystem
- Flow
- TrailCard
- MapViewModel
- ProfileViewModel
- AchievementProgress
- FloatingIsland.kt
- ActivityRepository
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- .assertTrue
- AppLanguage
- NavigationMapView.kt
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- ProfileRepositoriesImpl.kt
- Region
- NavigationScreen
- TrackMapView
- TrailPresentation.kt
- ProfileRepositoryInterfaces.kt
- RoutePoint
- UnitPresentation.kt
- GpxExporter
- TrackingSessionStore
- QazaqTourAppNavigation
- LiveNavViewModel
- CatalogViewModel
- PlaceCategory
- AppModule.kt
- MigrationTest.kt
- WeatherWidget
- AiAdvisorViewModel
- TrackingSessionStore.kt
- DiscoveryEvent
- AuthViewModel
- AiTrailAdvisor.kt
- asserttrue
- MainActivity.kt
- dp
- GeoPoint
- TrailMatcherTest.kt
- MigrationTest.kt
- FavoritesViewModel
- .assertTrue
- Flow
- ExportDtos.kt
- TravelMode
- ProfileRepository
- TrackMetrics
- DeviceLocation.kt
- Daos.kt
- TravelMode
- SecurityAndAuditTest.kt
- VoiceGuide
- UiText.kt
- UiState
- SettingsScreen
- UserPhoto
- MapScreen
- ReviewEditorSheet
- TrailReviewDao
- ActivityDetailViewModel.kt
- periodStartMillis
- GeoMathAndSimplifierTest.kt
- UnlockedAchievementEntity
- ReviewSeedI18nTest.kt
- TrackingForegroundService
- LiveMapOverlay.kt
- GeminiApi.kt
- TrailCompletionEntity
- Theme.kt
- UserPhotoEntity
- UnitSystem
- ListsRepository
- AiTrailAdvisor
- CompletionsRepository
- AchievementEngineAndSeedTest.kt
- setupMapStyle
- NoHardcodedCyrillicTest.kt
- TrailI18nTest.kt
- SettingsRepositoryImpl
- MapProvider
- Converters
- LocationCallback

## God Nodes (most connected - your core abstractions)
1. `GeoPoint` - 68 edges
2. `Trail` - 48 edges
3. `ProfileViewModel` - 43 edges
4. `TrailRepository` - 39 edges
5. `ActivityDetailViewModel` - 38 edges
6. `Difficulty` - 35 edges
7. `MapViewModel` - 34 edges
8. `TrackerScreen()` - 33 edges
9. `Region` - 32 edges
10. `Text` - 30 edges

## Surprising Connections (you probably didn't know these)
- `TrackerScreen()` --calls--> `Destination`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/tracker/TrackerScreen.kt → app/src/main/java/com/qazaqtour/app/feature/tracker/LiveNavViewModel.kt
- `TrackerScreen()` --calls--> `NavMapController`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/tracker/TrackerScreen.kt → app/src/main/java/com/qazaqtour/app/feature/tracker/NavigationMapView.kt
- `TrackerScreen()` --calls--> `NavigationMapView()`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/tracker/TrackerScreen.kt → app/src/main/java/com/qazaqtour/app/feature/tracker/NavigationMapView.kt
- `TrackingForegroundService` --calls--> `SessionClock`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/feature/tracker/TrackingForegroundService.kt → app/src/main/java/com/qazaqtour/app/feature/tracker/TrackingSessionStore.kt
- `FloatingIslandBottomBar()` --calls--> `Text`  [INFERRED]
  app/src/main/java/com/qazaqtour/app/navigation/NavGraph.kt → app/src/main/java/com/qazaqtour/app/core/data/local/ReviewSeedI18n.kt

## Import Cycles
- None detected.

## Communities (124 total, 70 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.08
Nodes (24): FormattedDuration, FormattedValue, UnitFormatter, UnitType, FT, H_MIN, KM, KMH (+16 more)

### Community 3 - "TrailDetailScreen"
Cohesion: 0.14
Nodes (3): TrailDetailScreen(), SelectableDates, TrailDetailViewModel

### Community 5 - "Query"
Cohesion: 0.13
Nodes (5): TrackDao, TrailListDao, TrailRatingStats, ActivitySummary, RecordedTrackEntity

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.09
Nodes (4): ImageProcessor, EditProfileScreen(), EditProfileUiState, EditProfileViewModel

### Community 7 - "QazaqTourDatabase"
Cohesion: 0.11
Nodes (7): UserProfileDao, QazaqTourDatabase, EcoReportEntity, TrailListEntity, TrailListItemEntity, UserProfileEntity, AppInitializer

### Community 10 - "Flow"
Cohesion: 0.10
Nodes (3): CompletionsRepositoryImpl, ListsRepositoryImpl, ReviewsRepositoryImpl

### Community 11 - "TrailCard"
Cohesion: 0.52
Nodes (5): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard()

### Community 14 - "MapViewModel"
Cohesion: 0.12
Nodes (3): RoutingRepository, Viewport, MapViewModel

### Community 15 - "ProfileViewModel"
Cohesion: 0.09
Nodes (7): ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, ProfileUiState, ProfileViewModel

### Community 16 - "AchievementProgress"
Cohesion: 0.11
Nodes (9): AchievementEngine, AchievementProgress, AchievementSnapshot, AchievementGridCard(), achievementIcon(), AchievementsScreen(), achievementTint(), AchievementsViewModel (+1 more)

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.05
Nodes (27): ListWithCount, ListNameValidationResult, Duplicate, Empty, TooLong, Valid, ListNameValidator, ProfileValidationResult (+19 more)

### Community 25 - "AppLanguage"
Cohesion: 0.22
Nodes (4): AppLanguage, EN, KK, RU

### Community 26 - "NavigationMapView.kt"
Cohesion: 0.05
Nodes (13): MapStyles, activatePuck(), addNavigationLayers(), isOnline(), line(), NavigationMapView(), OnCameraTrackingChangedListener, OnLocationCameraTransitionListener (+5 more)

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 30 - "ProfileRepositoriesImpl.kt"
Cohesion: 0.09
Nodes (5): StatsRepositoryImpl, TrackingRepository, TrailI18nEntry, TrailRepository, StatsRepository

### Community 31 - "Region"
Cohesion: 0.11
Nodes (18): Difficulty, EASY, HARD, MODERATE, EcoReport, MapPoi, ParkInfrastructure, Region (+10 more)

### Community 32 - "NavigationScreen"
Cohesion: 0.14
Nodes (13): buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance(), formatPace(), NavigationScreen() (+5 more)

### Community 34 - "TrailPresentation.kt"
Cohesion: 0.16
Nodes (3): TrailCardPresentation, TrailPresentation, TrailPresentationTest

### Community 35 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.16
Nodes (6): AchievementUnlocked, CompletionWithTrail, Review, ReviewWithTrail, AchievementsRepository, ReviewsRepository

### Community 36 - "RoutePoint"
Cohesion: 0.34
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 37 - "UnitPresentation.kt"
Cohesion: 0.44
Nodes (6): ElevationProfileChart(), formatDistanceKm(), formatElevationGain(), formatElevationMeters(), labelRes(), rememberUnitFormatter()

### Community 38 - "GpxExporter"
Cohesion: 0.24
Nodes (4): RecordedTrack, GpxExporter, GpxPoint, GpxExporterTest

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.14
Nodes (7): HelpScreen(), NavigationArgs, OnboardingScreen(), FloatingIslandBottomBar(), navigateToTab(), QazaqTourAppNavigation(), Navigation

### Community 41 - "LiveNavViewModel"
Cohesion: 0.13
Nodes (4): SpeedLimits, SpeedLimitWay, Destination, LiveNavViewModel

### Community 43 - "PlaceCategory"
Cohesion: 0.14
Nodes (15): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+7 more)

### Community 44 - "AppModule.kt"
Cohesion: 0.22
Nodes (5): NominatimPlace, OverpassApi, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherWidget"
Cohesion: 0.19
Nodes (8): CurrentWeatherDto, OpenMeteoResponse, WeatherApi, buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 47 - "AiAdvisorViewModel"
Cohesion: 0.17
Nodes (4): AiAdvisorSheet(), AiAdvisorUiState, AiAdvisorViewModel, formatAdvisorText()

### Community 49 - "DiscoveryEvent"
Cohesion: 0.50
Nodes (4): DiscoveryEvent, Added, Error, NotFound

### Community 51 - "AuthViewModel"
Cohesion: 0.22
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 53 - "asserttrue"
Cohesion: 0.16
Nodes (3): TrailModelTest, StringResourcesParityTest, ParsedStrings

### Community 57 - "GeoPoint"
Cohesion: 0.22
Nodes (3): ActivityMetrics, ActivityMetricsCalculator, ActivityMetricsCalculatorTest

### Community 62 - "Flow"
Cohesion: 0.36
Nodes (8): ElevationResponse, OsrmGeometry, OsrmLeg, OsrmManeuver, OsrmResponse, OsrmRoute, OsrmStep, RoutingApi

### Community 63 - "ExportDtos.kt"
Cohesion: 0.49
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 65 - "ProfileRepository"
Cohesion: 0.22
Nodes (3): ProfileRepositoryImpl, ProfileData, ProfileRepository

### Community 66 - "TrackMetrics"
Cohesion: 0.33
Nodes (3): TrackMetrics, TrackMetricsCalculator, TrackerUiState

### Community 67 - "DeviceLocation.kt"
Cohesion: 0.11
Nodes (4): requestDeviceLocation(), LocationCallback, LocationListener, screenLocationUpdates()

### Community 68 - "Daos.kt"
Cohesion: 0.16
Nodes (4): EcoReportDao, TrailDao, TrailEntity, AchievementsRepositoryImpl

### Community 69 - "TravelMode"
Cohesion: 0.22
Nodes (9): RoutePlan, RouteStep, TravelMode, BIKE, CAR, WALK, NavigationEngine, NavProgress (+1 more)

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
Cohesion: 0.15
Nodes (3): PhotosRepositoryImpl, UserPhoto, PhotosRepository

### Community 79 - "MapScreen"
Cohesion: 0.23
Nodes (13): CategoryChip(), categoryIcon(), formatDistanceMeters(), formatDuration(), haversineMeters(), LayerRow(), MapControlButton(), MapScreen() (+5 more)

### Community 89 - "ActivityDetailViewModel.kt"
Cohesion: 0.17
Nodes (5): ActivityDetail, GeoMath, ElevationPoint, generateElevationProfile(), ActivityDetailUiState

### Community 93 - "UnlockedAchievementEntity"
Cohesion: 0.23
Nodes (3): AchievementDao, UnlockedAchievementEntity, ExportSerializationTest

### Community 99 - "LiveMapOverlay.kt"
Cohesion: 0.11
Nodes (19): Text, DataRow(), InstructionCard(), maneuverIcon(), maneuverTextRes(), NavigationStats(), Panel(), RoundControl() (+11 more)

### Community 100 - "GeminiApi.kt"
Cohesion: 0.40
Nodes (6): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse

### Community 106 - "UnitSystem"
Cohesion: 0.22
Nodes (4): SettingsRepository, UnitSystem, IMPERIAL, METRIC

### Community 110 - "AchievementEngineAndSeedTest.kt"
Cohesion: 0.39
Nodes (3): AchievementEngineAndSeedTest, SeedTrail, TrailI18nEntry

### Community 111 - "setupMapStyle"
Cohesion: 0.29
Nodes (5): buildRouteGeoJson(), buildUserGeoJson(), createMarkerBitmap(), emptyFeatureCollection(), setupMapStyle()

### Community 113 - "TrailI18nTest.kt"
Cohesion: 0.43
Nodes (3): TrailI18nTest, SeedTrail, TrailI18nData

### Community 115 - "MapProvider"
Cohesion: 0.40
Nodes (4): MapProvider, GOOGLE, TWO_GIS, YANDEX

## Knowledge Gaps
- **70 isolated node(s):** `CAR`, `WALK`, `BIKE`, `Onboarding`, `Auth` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 469 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **70 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `.assertTrue` to `MapScreen.kt`, `QazaqTourDatabase`, `Flow`, `TrackingForegroundService.kt`, `ActivityRepository`, `NavigationMapView.kt`, `TrackerViewModel`, `ProfileRepositoriesImpl.kt`, `Region`, `TrackMapView`, `ProfileRepositoryInterfaces.kt`, `GpxExporter`, `TrackingSessionStore.kt`, `GeoPoint`, `TrackMetrics`, `SecurityAndAuditTest.kt`, `ActivityDetailViewModel.kt`, `GeoMathAndSimplifierTest.kt`, `TrackingForegroundService`, `Converters`?**
  _High betweenness centrality (0.093) - this node is a cross-community bridge._
- **What connects `CAR`, `WALK`, `BIKE` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.04607046070460705 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Region` to `ProfileScreen.kt`, `TrailPresentation.kt`, `ProfileRepositoryInterfaces.kt`, `RoutePoint`, `TrailDetailScreen`, `QazaqTourDatabase`, `CommonComponents.kt`, `UiState`, `TrailCard`, `AiTrailAdvisor`, `PlaceCategory`, `AiTrailAdvisor.kt`, `TrailListDetailViewModel.kt`, `CatalogScreen.kt`, `ActivityDetailViewModel.kt`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `ProfileRepositoriesImpl.kt`?**
  _High betweenness centrality (0.041) - this node is a cross-community bridge._
- **Should `ProfileScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06134371957156767 - nodes in this community are weakly interconnected._
- **Why does `TrailRepository` connect `ProfileRepositoriesImpl.kt` to `MapScreen.kt`, `ProfileScreen.kt`, `TrailDetailScreen`, `MapViewModel`, `ProfileViewModel`, `ActivityDetailViewModel`, `TrailListDetailViewModel.kt`, `CatalogScreen.kt`, `TrackerViewModel`, `UserPreferencesDataStore`, `Region`, `CatalogViewModel`, `AppModule.kt`, `MigrationTest.kt`, `AiAdvisorViewModel`, `AchievementGridCard`, `AiTrailAdvisor.kt`, `FavoritesViewModel`, `Daos.kt`, `ActivityDetailViewModel.kt`?**
  _High betweenness centrality (0.039) - this node is a cross-community bridge._
- **Should `UnitFormatter` be split into smaller, more focused modules?**
  _Cohesion score 0.07536231884057971 - nodes in this community are weakly interconnected._