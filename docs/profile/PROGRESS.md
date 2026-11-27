# Прогресс реализации профиля AllTrails (PROGRESS.md)

## Фаза 0: Подготовка (Завершена)
- **Статус:** Выполнено.
- **Ветка:** `feature/profile` создана из актуального `main`.
- **Базовая сборка и тесты:** `./gradlew testDebugUnitTest assembleDebug` — BUILD SUCCESSFUL (46 tasks up-to-date/passed).
- **Инвентарь использования:**
  - **Единицы измерения ("км", "м", "ч", "мин"):**
    - `CommonComponents.kt`: `"${trail.distanceKm} км"`, `"↗ ${trail.elevationGainMeters} м"`
    - `ElevationProfileChart.kt`: `"0 км"`, `"${(minAlt + 50).toInt()} м"`, `"${maxDist} км"`, `"Профиль высоты"`
    - `WeatherWidget.kt`: `"💨 ${weather.windKmH} км/ч"`
    - `AiTrailAdvisor.kt`: `"${it.distanceKm} км"`, `"${it.durationMinutes} мин"`
    - `TrailDetailScreen.kt`: `"${trail.distanceKm} км"`, `"+${trail.elevationGainMeters} м"`, `"${trail.durationMinutes / 60} ч"`
    - `MapScreen.kt`: `"${state.activeTrail?.distanceKm} км • +${state.activeTrail?.elevationGainMeters} м"`
    - `ProfileScreen.kt`: `"+$totalElev м"`, `"%.1f км"`, `"${track.distanceKm} км • +${track.elevationGainMeters} м • ${track.durationSeconds / 60} мин"`
    - `TrackerScreen.kt`: `"ВРЕМЯ В ПУТИ"`, `"КИЛОМЕТРЫ"`, `"НАБОР ВЫСОТЫ (М)"`, `accuracyMeters?.toInt()}м`
  - **`displayName`:**
    - `Models.kt`: `Region(val displayName: String)`, `Difficulty(val displayName: String)`
    - `CommonComponents.kt`: `difficulty.displayName`, `trail.region.displayName`
    - `AiTrailAdvisor.kt`: `it.region.displayName`, `it.difficulty.displayName`, эвристика поиска
    - `AuthScreen.kt`: `diff.displayName`
    - `CatalogScreen.kt`: чипы региона/сложности, snackbar поиска OSM
    - `TrailDetailScreen.kt`: `trail.region.displayName`, share-текст
  - **`CommunityStore`:**
    - `TrailDetailScreen.kt`: `logSave`, `logView`, `reviewsFor`, `addReview`
    - `ProfileScreen.kt`: вкладка "Лента", счетчик `CommunityStore.activity`
    - `TrackerScreen.kt`: `CommunityStore.logEcoReport()`
  - **`userNameFlow`, `fitnessLevelFlow`:**
    - `UserPreferencesDataStore.kt`: объявлены ключи и потоки
    - `ProfileScreen.kt`: `userPreferencesDataStore.userNameFlow`
    - `AuthViewModel.kt`: сохранение профиля

---

## Таблица статусов фаз
| Фаза | Название | Статус | Коммит | Примечание |
|---|---|---|---|---|
| Фаза 0 | Подготовка | ВЫПОЛНЕНО | feat(profile): phase 0 preparation & inventory | Базовые тесты пройдены |
| Фаза 1 | Локализация: инфраструктура и строки | ВЫПОЛНЕНО | feat(profile): phase 1 localization & string migration | Все строки вынесены в ru/kk/en, 0 кириллицы в коде, тесты пройдены |
| Фаза 2 | База данных v4 и миграция | ВЫПОЛНЕНО | feat(profile): phase 2 database v4 & migration | Сущности Room v4, MIGRATION_3_4, DataStore v4, MigrationTest скомпилирован |
| Фаза 3 | Чистая доменная логика + тесты | ВЫПОЛНЕНО | feat(profile): phase 3 pure domain logic & tests | ActivityMetricsCalculator, ProfileStats, UnitFormatter, AchievementEngine, TrailMatcher, Validators + 6 test suites |
| Фаза 4 | Репозитории, инициализатор, замена CommunityStore | ВЫПОЛНЕНО | feat(profile): phase 4 repositories & app initializer | 9 репозиториев поверх Room, AppInitializer (seed, backfill, recompute), CommunityStore удален |
| Фаза 5 | Профиль: шапка, статистика, вкладки, ред. | ВЫПОЛНЕНО | feat(profile): phase 5 profile screen redesign | Шапка, 2x3 статы с фильтрами по времени, горизонтальная лента достижений, 5 вкладок (активности, списки, пройденные, отзывы, фото), диалог создания списка, редактирование профиля |
| Фаза 6 | Экран активности и трекер | ВЫПОЛНЕНО | feat(profile): phase 6 activity detail & tracker integration | ActivityDetailScreen, TrackMapView, Douglas-Peucker simplifier, 2x3 metrics, elevation chart, inline edit, link/unlink trail, photos, GPX export, TrackerScreen activity types & open snackbar |
| Фаза 7 | Списки и пройденные | ВЫПОЛНЕНО | feat(profile): phase 7 lists and completions | TrailListDetailScreen, TrailListDetailViewModel, FavoritesScreen with TrailListsContent and offline drilldown, TrailDetailScreen favorite toggle, list membership bottom sheet, mark completed with DatePicker and completions menu |
| Фаза 8 | Отзывы и фото | ВЫПОЛНЕНО | feat(profile): phase 8 reviews and photos | ReviewEditorSheet with stars/text/date/photos, TrailDetailScreen reviews section with real average/count, my review card with edit & delete, photos integration |
| Фаза 9 | Достижения | ВЫПОЛНЕНО | feat(profile): phase 9 achievements screen | AchievementsScreen with 2-column grid, progress bars, unlock dates, level colors, unlockedAt tracking, and NavGraph event listener with unlock snackbar |
| Фаза 10 | Настройки (язык, единицы, экспорт, удаление) | ОЖИДАЕТ | | |
| Фаза 11 | Локализация контента (маршруты, AI, TTS, уведомление) | ВЫПОЛНЕНО | feat(profile): phase 11 content localization | trails_i18n.json (12 seed trails in kk and en), TrailRepository reactive language combine, AiTrailAdvisor multi-language prompt & fallback, VoiceGuide TTS with locale fallback, TrackingForegroundService localized notification extras, TrailI18nTest |
| Фаза 12 | Финал и DoD | ВЫПОЛНЕНО | feat(profile): phase 12 final verification and dod | QA_CHECKLIST.md (все 24 требования выполнены), DECISIONS.md актуализирован, полный прогон testDebugUnitTest, assembleDebug, assembleDebugAndroidTest успешен |
