# Graph Report - app  (2026-11-28)

## Corpus Check
- 109 files · ~65,539 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 361 file(s) not represented in the graph (top: .pbf 336, .xml 12, .gpx 12)
- WARNING: 361 of 471 files seen (77%) have no supported extractor and are missing from this graph entirely. It may look complete while representing only part of the codebase.

## Summary
- 1639 nodes · 4714 edges · 83 communities (44 shown, 39 thin omitted)
- Extraction: 99% EXTRACTED · 1% INFERRED · 0% AMBIGUOUS · INFERRED: 57 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `297bf5cd`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- MapScreen.kt
- TrackerScreen.kt
- UnitFormatter
- TrailDetailViewModel
- Query
- EditProfileViewModel.kt
- AiTrailAdvisorTest.kt
- AppLanguage
- ProfileRepositoryInterfaces.kt
- ProfileScreen.kt
- CommonComponents.kt
- TrackingForegroundService.kt
- MapViewModel
- ProfileViewModel
- ProfileRepositoriesImpl.kt
- SettingsRepositoryImpl
- ActivityRepository
- Region
- ActivityDetailViewModel
- TrailListDetailViewModel.kt
- AchievementsScreen.kt
- GeoPoint
- AchievementProgress
- UserPhoto
- MapScreen
- TrackerViewModel
- Screen
- UserPreferencesDataStore
- Repositories.kt
- Trail
- NavigationScreen
- NavigationViewModel
- TrailPresentation.kt
- ListsRepository
- RoutePoint
- QazaqTourDatabase
- .assertTrue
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
- SettingsViewModel.kt
- TrailPresentation.kt
- asserttrue
- Difficulty
- MainActivity.kt
- file
- ActivityMetricsCalculatorTest
- TrailMatcherTest.kt
- TrackMetrics
- FavoritesViewModel
- TrackMapView
- RoutingApi.kt
- ExportDtos.kt
- TravelMode
- AuthViewModel
- ActivityDetailViewModel.kt
- VoiceGuide
- SettingsScreen
- TrailDao
- .clearPoints
- UiText.kt
- Test
- LocationCallback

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
- `QazaqTourApp` --references--> `TrailRepository`  [EXTRACTED]
  app/src/main/java/com/qazaqtour/app/QazaqTourApp.kt → app/src/main/java/com/qazaqtour/app/core/data/repository/Repositories.kt
- `QazaqTourApp` --references--> `AppInitializer`  [EXTRACTED]
  app/src/main/java/com/qazaqtour/app/QazaqTourApp.kt → app/src/main/java/com/qazaqtour/app/core/domain/util/AppInitializer.kt
- `TrackMetricsCalculator` --references--> `GeoPoint`  [EXTRACTED]
  app/src/main/java/com/qazaqtour/app/core/domain/util/TrackMetricsCalculator.kt → app/src/main/java/com/qazaqtour/app/core/domain/model/Models.kt

## Import Cycles
- None detected.

## Communities (83 total, 39 thin omitted)

### Community 2 - "UnitFormatter"
Cohesion: 0.06
Nodes (30): FormattedDuration, FormattedValue, UnitFormatter, UnitType, FT, H_MIN, KM, KMH (+22 more)

### Community 3 - "TrailDetailViewModel"
Cohesion: 0.05
Nodes (18): generateElevationProfile(), ExternalMapsRow(), MapProvider, GOOGLE, TWO_GIS, YANDEX, openInExternalMap(), UiState (+10 more)

### Community 5 - "Query"
Cohesion: 0.08
Nodes (4): TrackDao, TrailListDao, TrailReviewDao, RecordedTrackEntity

### Community 6 - "EditProfileViewModel.kt"
Cohesion: 0.07
Nodes (7): ProfileRepositoryImpl, ProfileData, ProfileRepository, ImageProcessor, EditProfileScreen(), EditProfileUiState, EditProfileViewModel

### Community 7 - "AiTrailAdvisorTest.kt"
Cohesion: 0.12
Nodes (6): AdvisorResponse, AiAdvisorSheet(), AiAdvisorUiState, AiAdvisorViewModel, AiTrailAdvisor, formatAdvisorText()

### Community 9 - "AppLanguage"
Cohesion: 0.20
Nodes (4): AppLanguage, EN, KK, RU

### Community 10 - "ProfileRepositoryInterfaces.kt"
Cohesion: 0.11
Nodes (10): ListWithCount, TrailCompletionEntity, AchievementsRepositoryImpl, CompletionsRepositoryImpl, ReviewsRepositoryImpl, AchievementUnlocked, CompletionWithTrail, Review (+2 more)

### Community 15 - "ProfileViewModel"
Cohesion: 0.09
Nodes (7): ProfileStats, StatsPeriod, ALL_TIME, THIS_MONTH, THIS_YEAR, ProfileUiState, ProfileViewModel

### Community 17 - "SettingsRepositoryImpl"
Cohesion: 0.09
Nodes (6): EcoReportDao, TrailCompletionDao, TrailRatingStats, UserPhotoDao, UserProfileDao, SettingsRepositoryImpl

### Community 18 - "ActivityRepository"
Cohesion: 0.11
Nodes (4): ActivitySummary, ActivityRepositoryImpl, ActivityDetail, ActivityRepository

### Community 19 - "Region"
Cohesion: 0.18
Nodes (12): Region, ALMATY, BURABAY, EAST_KZ, KOLSAY, MANGYSTAU, SOUTH_KZ, CatalogUiState (+4 more)

### Community 21 - "TrailListDetailViewModel.kt"
Cohesion: 0.06
Nodes (25): ListNameValidationResult, Duplicate, Empty, TooLong, Valid, ListNameValidator, ProfileValidationResult, BioTooLong (+17 more)

### Community 23 - "GeoPoint"
Cohesion: 0.24
Nodes (3): Converters, GeoPoint, TrackMetricsCalculatorTest

### Community 24 - "AchievementProgress"
Cohesion: 0.16
Nodes (6): AchievementEngine, AchievementProgress, AchievementGridCard(), achievementIcon(), AchievementsScreen(), AchievementsViewModel

### Community 25 - "UserPhoto"
Cohesion: 0.14
Nodes (3): PhotosRepositoryImpl, UserPhoto, PhotosRepository

### Community 26 - "MapScreen"
Cohesion: 0.16
Nodes (16): buildRouteGeoJson(), buildUserGeoJson(), CategoryChip(), categoryIcon(), createMarkerBitmap(), emptyFeatureCollection(), formatDistanceMeters(), formatDuration() (+8 more)

### Community 28 - "Screen"
Cohesion: 0.10
Nodes (15): Screen, Achievements, ActivityDetail, Auth, Catalog, Detail, EditProfile, Favorites (+7 more)

### Community 30 - "Repositories.kt"
Cohesion: 0.11
Nodes (4): StatsRepositoryImpl, TrackingRepository, TrailI18nEntry, StatsRepository

### Community 31 - "Trail"
Cohesion: 0.17
Nodes (6): TrailRepository, EcoReport, MapPoi, ParkInfrastructure, Trail, CatalogFilterTest

### Community 32 - "NavigationScreen"
Cohesion: 0.14
Nodes (13): buildNavPointGeoJson(), buildNavRouteGeoJson(), ElevationChart(), emptyCollection(), formatClock(), formatDistance(), formatPace(), NavigationScreen() (+5 more)

### Community 33 - "NavigationViewModel"
Cohesion: 0.14
Nodes (3): RoutingRepository, NavigationUiState, NavigationViewModel

### Community 36 - "RoutePoint"
Cohesion: 0.25
Nodes (3): RoutePoint, RouteGeometry, RouteGeometryTest

### Community 37 - "QazaqTourDatabase"
Cohesion: 0.19
Nodes (3): AchievementDao, QazaqTourDatabase, UnlockedAchievementEntity

### Community 38 - ".assertTrue"
Cohesion: 0.06
Nodes (14): MigrationTest, RecordedTrack, AchievementSnapshot, GpxExporter, GpxPoint, AchievementEngineAndSeedTest, SeedTrail, TrailI18nEntry (+6 more)

### Community 39 - "Entities.kt"
Cohesion: 0.10
Nodes (9): EcoReportEntity, TrailListEntity, TrailListItemEntity, TrailReviewEntity, UserPhotoEntity, UserProfileEntity, ListsRepositoryImpl, AppInitializer (+1 more)

### Community 40 - "QazaqTourAppNavigation"
Cohesion: 0.15
Nodes (6): HelpScreen(), NavigationArgs, OnboardingScreen(), FloatingIslandBottomBar(), QazaqTourAppNavigation(), Navigation

### Community 42 - "CatalogViewModel"
Cohesion: 0.13
Nodes (8): DifficultyBadge(), ErrorView(), InfrastructureRow(), LoadingView(), TrailCard(), CatalogScreen(), CatalogViewModel, TrailListDetailScreen()

### Community 43 - "PlaceCategory"
Cohesion: 0.15
Nodes (15): CameraTarget, MapPlace, PlaceCategory, ATTRACTION, HISTORY, LAKE, MOUNTAIN, PARK (+7 more)

### Community 44 - "OverpassApi.kt"
Cohesion: 0.22
Nodes (5): NominatimPlace, OverpassApi, OverpassElement, OverpassLatLon, OverpassResponse

### Community 46 - "WeatherWidget"
Cohesion: 0.19
Nodes (8): CurrentWeatherDto, OpenMeteoResponse, WeatherApi, buildWarning(), estimateOfflineWeather(), mapWmoCode(), TrailWeather, WeatherWidget()

### Community 47 - "SettingsRepositoryImpl"
Cohesion: 0.20
Nodes (4): SettingsRepository, UnitSystem, IMPERIAL, METRIC

### Community 49 - "GeminiApi.kt"
Cohesion: 0.40
Nodes (6): GeminiApi, GeminiCandidate, GeminiContent, GeminiPart, GeminiRequest, GeminiResponse

### Community 53 - "asserttrue"
Cohesion: 0.16
Nodes (3): TrailI18nTest, SeedTrail, TrailI18nData

### Community 54 - "Difficulty"
Cohesion: 0.20
Nodes (5): Difficulty, EASY, HARD, MODERATE, AiTrailAdvisorTest

### Community 57 - "ActivityMetricsCalculatorTest"
Cohesion: 0.23
Nodes (3): ActivityMetrics, ActivityMetricsCalculator, ActivityMetricsCalculatorTest

### Community 59 - "TrackMetrics"
Cohesion: 0.33
Nodes (3): TrackMetrics, TrackMetricsCalculator, TrackerUiState

### Community 62 - "RoutingApi.kt"
Cohesion: 0.36
Nodes (5): ElevationResponse, OsrmGeometry, OsrmResponse, OsrmRoute, RoutingApi

### Community 63 - "ExportDtos.kt"
Cohesion: 0.36
Nodes (8): ExportAchievementDto, ExportCompletionDto, ExportPhotoDto, ExportProfileDto, ExportRecordedTrackDto, ExportReviewDto, ExportTrailListDto, toExportDto()

### Community 64 - "TravelMode"
Cohesion: 0.23
Nodes (7): RoutePlan, TravelMode, BIKE, CAR, WALK, TravelModeChip(), travelModeIcon()

### Community 65 - "AuthViewModel"
Cohesion: 0.24
Nodes (3): AuthScreen(), AuthUiState, AuthViewModel

### Community 66 - "ActivityDetailViewModel.kt"
Cohesion: 0.19
Nodes (3): GeoMath, ElevationPoint, ActivityDetailUiState

### Community 68 - "SettingsScreen"
Cohesion: 0.47
Nodes (3): SettingsRadioItem(), SettingsScreen(), SettingsSection()

### Community 70 - ".clearPoints"
Cohesion: 0.36
Nodes (3): ReviewSeed, SeedReview, SecurityAndAuditTest

### Community 72 - "UiText.kt"
Cohesion: 0.36
Nodes (3): UiText, DynamicString, StringResource

## Knowledge Gaps
- **70 isolated node(s):** `Error`, `Onboarding`, `Auth`, `Catalog`, `Favorites` (+65 more)
  These have ≤1 connection - possible missing edges. (Counts symbols only; 401 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **39 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `GeoPoint` connect `GeoPoint` to `MapScreen.kt`, `TrackerScreen.kt`, `ActivityDetailViewModel.kt`, `QazaqTourDatabase`, `.assertTrue`, `.clearPoints`, `TrackerViewModel`, `ProfileRepositoryInterfaces.kt`, `TrackingForegroundService.kt`, `TrackingSessionStore.kt`, `ActivityRepository`, `asserttrue`, `ActivityMetricsCalculatorTest`, `TrackMetrics`, `TrackMapView`, `Repositories.kt`, `Trail`?**
  _High betweenness centrality (0.102) - this node is a cross-community bridge._
- **What connects `Error`, `Onboarding`, `Auth` to the rest of the system?**
  _70 weakly-connected nodes found - possible missing edges._
- **Should `MapScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.05017543859649123 - nodes in this community are weakly interconnected._
- **Why does `Trail` connect `Trail` to `TrackerScreen.kt`, `TrailDetailViewModel`, `AiTrailAdvisorTest.kt`, `TrailDetailScreen.kt`, `ProfileRepositoryInterfaces.kt`, `CommonComponents.kt`, `Region`, `TrailListDetailViewModel.kt`, `Repositories.kt`, `TrailPresentation.kt`, `RoutePoint`, `Entities.kt`, `CatalogViewModel`, `PlaceCategory`, `TrailPresentation.kt`, `asserttrue`, `Difficulty`, `TrailMatcherTest.kt`, `FavoritesViewModel`, `ActivityDetailViewModel.kt`?**
  _High betweenness centrality (0.066) - this node is a cross-community bridge._
- **Should `TrackerScreen.kt` be split into smaller, more focused modules?**
  _Cohesion score 0.06749482401656315 - nodes in this community are weakly interconnected._
- **Why does `TrailRepository` connect `Trail` to `TrackerScreen.kt`, `ActivityDetailViewModel.kt`, `TrailDetailViewModel`, `TrailDao`, `AiTrailAdvisorTest.kt`, `TrailDetailScreen.kt`, `CatalogViewModel`, `OverpassApi.kt`, `QazaqTourApp.kt`, `MapViewModel`, `ProfileViewModel`, `AppModule.kt`, `ActivityDetailViewModel`, `TrailListDetailViewModel.kt`, `TrackerViewModel`, `FavoritesViewModel`, `UserPreferencesDataStore`, `Repositories.kt`?**
  _High betweenness centrality (0.054) - this node is a cross-community bridge._
- **Should `UnitFormatter` be split into smaller, more focused modules?**
  _Cohesion score 0.06352087114337568 - nodes in this community are weakly interconnected._