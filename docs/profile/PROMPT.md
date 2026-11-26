# QazaqTour — Профиль уровня AllTrails. Задание для автономной реализации

> Положи этот файл в репозиторий как `docs/profile/PROMPT.md`. Задача для агента одной строкой:
> «Прочитай `docs/profile/PROMPT.md` целиком и выполни его от начала до конца. Вопросов не задавай».

---

## 0. Режим работы (автономность)

Ты — старший Android-инженер (Kotlin, Jetpack Compose, Room). Человека рядом нет. Работаешь до полного выполнения раздела 12 «Definition of Done».

1. **Вопросов не задавай.** Если что-то неоднозначно, выбери вариант, который (а) проще, (б) совместим с существующим кодом, (в) не ломает существующее поведение. Запиши решение в `docs/profile/DECISIONS.md` (дата, вопрос, выбор, причина).
2. **Git.** `git checkout -b feature/profile`. Коммит после каждой фазы, сообщения в стиле `feat(profile): <что>`. Не пушить, не мерджить, не трогать другие ветки, не коммитить `local.properties` и ключи.
3. **Файл прогресса `docs/profile/PROGRESS.md`.** Создай в Фазе 0. После каждой фазы: статус фазы, что сделано, что отложено и почему, результат команд проверки. Если контекст потерян или сессия перезапущена: прочитай этот файл, `DECISIONS.md` и `PROGRESS.md`, продолжи с первой незавершённой фазы.
4. **Гейт каждой фазы:** `./gradlew testDebugUnitTest assembleDebug` зелёный. Пока красный, к следующей фазе не переходи. Если Android SDK в среде недоступен и сборка невозможна, отметь это в `PROGRESS.md`, продолжай, но каждый diff перечитывай на ошибки компиляции (импорты, сигнатуры, nullability). Запрещено «закомментировать, чтобы собралось» и удалять существующую функциональность.
5. **Застрял** (3 неудачные попытки на одной проблеме): упрости решение в рамках требований, запиши в `DECISIONS.md`, иди дальше.
6. **Перед каждой фазой** перечитай её раздел и раздел 3 «Жёсткие правила».
7. **Точечные правки.** Не рефакторь постороннее, не переименовывай существующие пакеты и классы, кроме прямо указанных в этом документе.

---

## 1. Контекст проекта (проверено по коду)

Нативное Android-приложение QazaqTour: пешие маршруты и экотуризм Казахстана, офлайн-first. Пакет `com.qazaqtour.app`, путь `app/src/main/java/com/qazaqtour/app/`.

**Стек (версии не менять):** Kotlin 2.0.21, AGP 8.7.2, Compose BOM 2024.10.01, Material 3, Navigation Compose 2.8.4, Koin 4.0.0, Room 2.6.1 (KSP), DataStore Preferences 1.1.1, Retrofit/OkHttp/kotlinx-serialization, Coil 2.7.0, MapLibre 11.6.1, play-services-location. `minSdk 26`, `compileSdk/targetSdk 35`, Java 17. Тесты: JUnit4 + kotlinx-coroutines-test 1.9.0 (`app/src/test/...`, имена тестов в обратных кавычках). Версии живут в `gradle/libs.versions.toml`. README говорит про Mapbox, но по факту используется MapLibre.

**Структура:** `feature/{auth,catalog,detail,favorites,help,map,onboarding,profile,tracker,advisor}`, `core/{data/{local,remote,repository},di,domain/{model,util},ui/{components,theme,state}}`, `navigation/NavGraph.kt`. DI: единственный модуль `core/di/AppModule.kt` (`viewModel { ... }`, `single { ... }`).

**Что есть сейчас и что важно:**

| Область | Текущее состояние |
|---|---|
| БД | `QazaqTourDatabase`, Room **version = 3**, `exportSchema = false`, в `AppModule` стоит **`fallbackToDestructiveMigration()`** (любое изменение схемы сотрёт данные). Таблицы `trails`, `recorded_tracks` (PK `Long` autoGenerate, точки в `pointsJson`), `eco_reports`. |
| Настройки | `UserPreferencesDataStore`: `user_name`, `fitness_level`, `is_guest`, `onboarding_seen`, `app_language` (ключ `app_language` есть, **нигде не применяется**). |
| Вход | Только «гость». `AuthScreen` существует, но **недостижим** из навигации (стартовый экран Catalog). Имя всегда дефолтное «Турист». |
| Профиль | `feature/profile/ProfileScreen.kt`: иконка-заглушка, 3 цифры, 3 вкладки (офлайн, треки, «Лента» из памяти). Карточки треков не кликабельны. |
| Сообщество | `core/data/local/CommunityStore.kt`: **объект в памяти** (отзывы и «лента» теряются при перезапуске, автор отзыва всегда «Турист»). Используется в `TrailDetailScreen`, `TrackerScreen`, `ProfileScreen`. |
| «Избранное» | Нижняя вкладка `FavoritesScreen` показывает `savedTrails` = флаг `Trail.isSavedOffline` (это офлайн-загрузка, а не список избранного). |
| Трекер | `TrackerViewModel` + `TrackingForegroundService`. `stopAndSaveTracking` сохраняет `RecordedTrack` с заголовком «Поход dd.MM HH:mm», опционально публикует как маршрут `user-<ts>`. Таймер `elapsedSeconds` не тикает на паузе. Метрики: `TrackMetricsCalculator` (фильтр точности ≤25 м, шаг ≥2 м, гистерезис высоты 3 м). |
| Карта | `MapScreen` создаёт `MapView` вручную, жизненный цикл через `LifecycleEventObserver`, стиль `asset://map/demo-style.json` (офлайн) или remote OpenFreeMap, линия маршрута через `GeoJsonSource` + `LineLayer`. В assets лежат векторные тайлы z5–z9. |
| График высот | `core/ui/components/ElevationProfileChart.kt` + `data class ElevationPoint(distanceKm, altitudeMeters)`; в нём зашиты «км» и «Профиль высоты». |
| GPX | `GpxExporter.generateGpx(RecordedTrack)`. |
| Строки | ~220 захардкоженных кириллических литералов в 21 файле. `res/values/strings.xml` (6 ключей, русский), `res/values-kk/strings.xml` (15 ключей). Английского нет. |
| Enum-названия | `Region.displayName`, `Difficulty.displayName` зашиты в `domain/model/Models.kt` на русском; используются в Catalog, TrailCard, DifficultyBadge, TrailDetail, AiTrailAdvisor, AuthScreen. |
| Навигация | `sealed class Screen(route, title: String, icon)`; `title` строкой. Нижняя панель `FloatingIslandBottomBar` показывается только на корневых маршрутах `BottomNavItems`. |
| Тема | `QazaqTourTheme(darkTheme = isSystemInDarkTheme())`. Тема приложения в `themes.xml`: `parent="android:Theme.Material.Light.NoActionBar"` (не AppCompat). `MainActivity : ComponentActivity`. |
| TTS | `VoiceGuide` использует `Locale("ru","RU")`. |
| AI | `AiTrailAdvisor` (Gemini) формирует русские промпты и русские офлайн-ответы. |
| Манифест | `allowBackup=true`; нет FileProvider, нет `<queries>`, нет `localeConfig`. |

---

## 2. Цель и границы

**Цель:** полноценный локальный (офлайн) профиль пользователя на уровне профиля AllTrails: идентичность, статистика, история активностей, списки маршрутов, пройденные маршруты, отзывы, фото, достижения, настройки. Приложение полностью трёхъязычное: **русский, казахский, английский**.

**В объёме:**
- Профиль: аватар, имя, био, город, дата регистрации; редактирование.
- Статистика с фильтром периода (всё время / год / месяц).
- Вкладки: Активности, Списки, Пройденные, Отзывы, Фото.
- Экран активности (карта, метрики, график высот, правка, фото, GPX-экспорт, удаление).
- Списки маршрутов: системные «Избранное» и «Хочу пройти» + пользовательские.
- «Пройденные» маршруты (вручную и по привязанной активности).
- Отзывы с сохранением в БД (редактирование/удаление своих, фото к отзывам).
- 16 достижений с прогрессом (локальный подсчёт).
- Настройки: язык, единицы, тема, экспорт всех данных (ZIP), удаление всех своих данных.
- Миграция БД с v3 на v4 без потери данных.
- Подготовка к будущей облачной синхронизации (без реализации облака).

**Вне объёма (не делать):** Firebase/любой сервер/сетевые вызовы для профиля, реальная авторизация, подписчики/лента друзей/публичные профили/лидерборды, подписки и платежи, цель на год, «итоги года», push-уведомления, аналитика, новые сторонние библиотеки сверх перечисленных в 3.2. Приватность (кому видны активности) в UI **не выводить** (без сервера она ничего не делает), но поле `visibility` не добавлять тоже. Достаточно `userId` и метаданных синхронизации (см. 5.1).

---

## 3. Жёсткие правила

### 3.1 Архитектура
1. Следуй существующим паттернам: `ViewModel` + `StateFlow<UiState>`, Koin (`viewModel { }` в `AppModule.kt`), экраны через `koinViewModel()` в `NavGraph.kt`, `LoadingView`/`ErrorView` из `CommonComponents.kt`.
2. Новые пакеты: `feature/profile` (расширить), `feature/activity`, `feature/lists`, `feature/achievements`, `feature/settings`, `core/data/local` (новые entity/DAO в **отдельных файлах**, не раздувай `Database.kt`), `core/domain/util`, `core/domain/model`.
3. Чистую логику (метрики, статистика, достижения, единицы, сопоставление маршрута, валидация) пиши как **чистые Kotlin-функции/классы без зависимостей от Android**, чтобы они тестировались JUnit без Robolectric.
4. **Подготовка к синхронизации:** UI и ViewModel работают только с интерфейсами репозиториев из `core/domain` (`ProfileRepository`, `ActivityRepository`, `ListsRepository`, `ReviewsRepository`, `PhotosRepository`, `AchievementsRepository`, `StatsRepository`, `SettingsRepository`) и их реализациями `*RepositoryImpl` поверх Room. Существующие `TrailRepository` и `TrackingRepository` остаются конкретными классами (расширяй, не заменяй). Никакого кода Firebase и заглушек синка.
5. Текущий пользователь всегда `LocalUser.ID = "local"` (константа в `core/domain/model`). Каждая новая таблица и новые данные несут `userId`.

### 3.2 Зависимости (разрешено добавить, только через `libs.versions.toml`)
- `androidx.appcompat:appcompat:1.7.0` (для `AppCompatDelegate.setApplicationLocales`).
- `androidx.exifinterface:exifinterface:1.3.7` (ориентация фото).
- Для инструментального теста миграции: `androidx.room:room-testing:2.6.1`, `androidx.test.ext:junit:1.2.1`, `androidx.test:runner:1.6.2`.
- Ничего больше. Версии AGP/Kotlin/Compose/Room/Koin не менять. Если какая-то версия не резолвится, подбери ближайшую стабильную, запиши в `DECISIONS.md`.

### 3.3 Локализация
1. **Ни одной пользовательской строки в коде.** Всё в `res/values/strings.xml` (русский, язык по умолчанию), `res/values-kk/strings.xml`, `res/values-en/strings.xml`. Это относится и к существующим экранам: перенеси все ~220 строк.
2. Числа, даты и валюты форматируй с `Locale` приложения (`DateTimeFormatter`/`NumberFormat`/`String.format(locale, …)`), не `Locale.US` для UI (только для GPX/ISO-времени и JSON).
3. Множественные числа через `<plurals>`: ru (`one/few/many/other`), kk (`one/other`), en (`one/other`).
4. Ключи в нотации `feature_element_detail`: `profile_*`, `activity_*`, `lists_*`, `achievements_*`, `settings_*`, `review_*`, `photo_*`, `common_*`, `unit_*`, `region_*`, `difficulty_*`, `nav_*`, `catalog_*`, `trail_*`, `tracker_*`, `map_*`, `help_*`, `advisor_*`, `onboarding_*`, `auth_*`, `weather_*`.
5. Казахский: только кириллица, естественный язык (не калька), терминология по глоссарию из раздела 11. Название приложения «QazaqTour» не переводится. Названия языков показываются на самом языке: «Русский», «Қазақша», «English».
6. Эмодзи в строках допустимы только как существующий декор; предпочитай Material Icons.

### 3.4 База данных
1. Версия **4**. Явная `Migration(3, 4)`. **Удалить `fallbackToDestructiveMigration()`** из `AppModule`. `exportSchema = true`, схемы коммитятся в `app/schemas/` (путь уже задан в `ksp { arg("room.schemaLocation", …) }`).
2. Данные пользователя из v3 (`recorded_tracks`, `eco_reports`, `trails` с `isSavedOffline`, `user-*` маршруты) **обязаны пережить миграцию**.
3. Каждая колонка, добавляемая через `ALTER TABLE … ADD COLUMN … NOT NULL DEFAULT x`, должна быть объявлена в entity с `@ColumnInfo(defaultValue = "x")`, **точно совпадающим** с SQL (иначе Room падает на валидации схемы).
4. **Никаких foreign key на таблицу `trails`**: `TrailRepository` делает `insertAll(... REPLACE)`, а REPLACE с FK-каскадом удалит дочерние строки. Допустим только FK `trail_list_items.listId → trail_lists.id` (`ON DELETE CASCADE`). Любой `trailId`, которого нет в `trails`, UI показывает аккуратной заглушкой «Маршрут недоступен», без краша.
5. **Производительность:** списки активностей никогда не читают `pointsJson`. Для списков используй проекцию `ActivitySummary` (без точек); точки грузятся только на экране активности и при экспорте.
6. Удаление пользовательских записей мягкое (`deletedAtMillis`), все выборки фильтруют `deletedAtMillis IS NULL`. Полное «Удалить мои данные» удаляет физически.
7. Все операции Room выполняются вне главного потока (Flow из DAO или `withContext(Dispatchers.IO)`).

### 3.5 Качество
- Edge-to-edge уже включён: учитывай insets. Поддерживай светлую и тёмную темы через `MaterialTheme.colorScheme` (не хардкодь цвета, кроме цветов уровней достижений, которые заведи в `Theme.kt`).
- Доступность: `contentDescription` у всех значимых иконок/изображений (строки из ресурсов), минимальная зона касания 48dp, размеры текста в `sp`.
- Состояния: у каждого экрана и вкладки есть Loading, Empty (с подсказкой и действием), Error (с «Повторить»).
- Деструктивные действия (удаление активности, списка, отзыва, фото, всех данных) только с подтверждением; для активности, отзыва и фото дополнительно Snackbar «Отменить» (откат мягкого удаления, ~5 с).
- Не добавляй сетевых вызовов. Не логируй персональные данные.

---

## 4. Фазы

### Фаза 0. Подготовка
1. Создай ветку, `docs/profile/{PROMPT.md (если ещё нет),PROGRESS.md,DECISIONS.md}`.
2. Прогони `./gradlew testDebugUnitTest assembleDebug`, зафиксируй базовый результат в `PROGRESS.md`.
3. Прочитай полностью: `Models.kt`, `Database.kt`, `Repositories.kt`, `AppModule.kt`, `NavGraph.kt`, `ProfileScreen.kt`, `TrackerScreen.kt`, `TrailDetailScreen.kt`, `MapScreen.kt`, `ElevationProfileChart.kt`, `CommonComponents.kt`, `AiTrailAdvisor.kt`, `TrackingForegroundService.kt`, `VoiceGuide.kt`, `UserPreferencesDataStore.kt`, `CatalogScreen.kt`.
4. Составь в `PROGRESS.md` инвентарь: все места со строками «км», «м», «ч», «мин» (форматирование единиц), все места использования `displayName`, `CommunityStore`, `userNameFlow`, `fitnessLevelFlow`.

### Фаза 1. Локализация: инфраструктура и перенос существующих строк
Подробности в разделе 6. Результат: приложение переключается между ru/kk/en, все существующие экраны переведены, паритет строк обеспечен тестами.

### Фаза 2. База данных v4 и миграция
Раздел 5.

### Фаза 3. Чистая доменная логика + тесты
Раздел 7.

### Фаза 4. Репозитории, инициализатор, замена `CommunityStore`
Раздел 8.

### Фаза 5. Профиль: шапка, статистика, вкладки, редактирование
Раздел 9.1–9.3.

### Фаза 6. Экран активности и интеграция трекера
Раздел 9.4–9.5.

### Фаза 7. Списки и «Пройденные», интеграция в карточку маршрута
Раздел 9.6–9.7.

### Фаза 8. Отзывы и фото
Раздел 9.8–9.9.

### Фаза 9. Достижения
Раздел 9.10.

### Фаза 10. Настройки (язык, единицы, тема, экспорт, удаление)
Раздел 9.11.

### Фаза 11. Локализация контента: маршруты, AI-советчик, TTS, уведомление трекера
Раздел 10.

### Фаза 12. Финал
Раздел 12.

После каждой фазы: `./gradlew testDebugUnitTest assembleDebug`, обновить `PROGRESS.md`, коммит.

---

## 5. Данные (Фаза 2)

### 5.1 Таблицы Room v4

Общее для синхронизируемых сущностей: `userId TEXT NOT NULL DEFAULT 'local'`, `updatedAtMillis INTEGER NOT NULL`, `deletedAtMillis INTEGER NULL`. Новые таблицы используют `id TEXT PRIMARY KEY` (UUID v4 строкой).

**`user_profile`**: `userId` PK, `displayName`, `bio` (по умолчанию ''), `city` (''), `avatarFile` (NULL), `fitnessLevel` (имя `Difficulty`, по умолчанию `MODERATE`), `createdAtMillis`, `updatedAtMillis`.

**`recorded_tracks`** (существующая, добавить колонки):
- `uuid TEXT NOT NULL DEFAULT ''` (в миграции заполнить `lower(hex(randomblob(16)))`), уникальный индекс по `uuid`;
- `userId TEXT NOT NULL DEFAULT 'local'`;
- `activityType TEXT NOT NULL DEFAULT 'HIKE'` (`HIKE, WALK, RUN, BIKE`);
- `trailId TEXT NULL`;
- `movingTimeSeconds INTEGER NULL`, `maxAltitudeMeters REAL NULL`, `minAltitudeMeters REAL NULL` (заполняются бэкфиллом, см. 8.3);
- `notes TEXT NOT NULL DEFAULT ''`;
- `rating INTEGER NULL` (1..5);
- `updatedAtMillis INTEGER NOT NULL DEFAULT 0` (в миграции `= startedAtMillis`), `deletedAtMillis INTEGER NULL`;
- индексы: `startedAtMillis`, `trailId`.

**`eco_reports`**: добавить `userId TEXT NOT NULL DEFAULT 'local'`.

**`trail_lists`**: `id`, `userId`, `type` (`FAVORITES | WANT_TO_DO | CUSTOM`), `name` (для системных ''), `createdAtMillis`, `updatedAtMillis`, `deletedAtMillis`. Системные списки имеют детерминированные id `"local:favorites"` и `"local:want_to_do"`, создаются инициализатором, не переименовываются и не удаляются. Названия системных списков берутся из строковых ресурсов по `type`.

**`trail_list_items`**: `listId`, `trailId`, `addedAtMillis`; PK `(listId, trailId)`; FK на `trail_lists(id)` `ON DELETE CASCADE`; индекс по `trailId`.

**`trail_completions`**: `id`, `userId`, `trailId`, `completedAtMillis` (выбранная дата, 12:00 локального времени), `activityId INTEGER NULL` (ссылка на `recorded_tracks.id`), `source` (`MANUAL | ACTIVITY`), `createdAtMillis`, `updatedAtMillis`, `deletedAtMillis`. Для пары `(trailId, activityId)` при `activityId != NULL` не более одной активной записи (проверяй в репозитории).

**`trail_reviews`**: `id`, `userId`, `trailId`, `authorName`, `rating` (1..5), `text` (до 1000 символов, может быть пустым), `visitedAtMillis NULL`, `createdAtMillis`, `updatedAtMillis`, `deletedAtMillis`, `isSeed INTEGER NOT NULL DEFAULT 0`. Индекс по `trailId`. У пользователя не более одного активного отзыва на маршрут (повторная отправка редактирует существующий).

**`user_photos`**: `id`, `userId`, `fileName` (только имя файла, относительно `filesDir/photos/`), `trailId NULL`, `activityId INTEGER NULL`, `reviewId TEXT NULL`, `caption` (''), `createdAtMillis`, `takenAtMillis NULL`, `deletedAtMillis`. Не более одного из `activityId`/`reviewId` заполнено. Индексы по `activityId`, `reviewId`.

**`unlocked_achievements`**: `userId`, `achievementId`, `unlockedAtMillis`; PK `(userId, achievementId)`.

### 5.2 Миграция `Migration(3, 4)`
Один файл `Migrations.kt`. Миграция: `ALTER TABLE` для `recorded_tracks`/`eco_reports`, `UPDATE` для `uuid` и `updatedAtMillis`, `CREATE TABLE`/`CREATE INDEX` для новых таблиц. SQL должен **в точности** соответствовать схеме, которую сгенерирует Room (сверяй с `app/schemas/.../4.json`). После миграции приложение при первом запуске:
- создаёт профиль (см. 8.2),
- создаёт системные списки,
- запускает бэкфилл метрик активностей.

### 5.3 DataStore (настройки)
Добавь в `UserPreferencesDataStore` (существующие ключи не удалять):
- `language`: `"system" | "ru" | "kk" | "en"`. Значение по умолчанию **`"system"`**. Существующий ключ `app_language` переиспользуй (`"ru"` как дефолт убрать).
- `unit_system`: `"metric" | "imperial"`, по умолчанию `"metric"`.
- `theme_mode`: `"system" | "light" | "dark"`, по умолчанию `"system"`.

`userNameFlow`/`fitnessLevelFlow`/`isGuestFlow` оставь для обратной совместимости и разового импорта, но все потребители профиля переходят на `ProfileRepository`.

### 5.4 Тест миграции (инструментальный)
`app/src/androidTest/.../MigrationTest.kt` с `MigrationTestHelper`: создать v3 с несколькими `recorded_tracks`, `eco_reports`, `trails`; мигрировать на v4; проверить сохранность данных, заполненность `uuid`, дефолты. Должен **компилироваться** (`./gradlew assembleDebugAndroidTest`); запуск на устройстве не обязателен, отметь это в `PROGRESS.md`.

---

## 6. Локализация (Фаза 1)

### 6.1 Применение языка
1. Добавь `androidx.appcompat`. Смени `MainActivity` на `AppCompatActivity` (с сохранением `installSplashScreen()`, `enableEdgeToEdge()`, `setContent`). Тема приложения: смени `parent` в `Theme.QazaqTour` на `Theme.AppCompat.DayNight.NoActionBar` (сохрани `statusBarColor` и `windowLightStatusBar`), проверь, что сплэш и системные бары не сломались.
2. `res/xml/locales_config.xml` с `ru`, `kk`, `en`; в манифесте `android:localeConfig="@xml/locales_config"`; для автосохранения языка на API < 33 добавь сервис `androidx.appcompat.app.AppLocalesMetadataHolderService` с `android:enabled="false"`, `android:exported="false"` и `<meta-data android:name="autoStoreLocales" android:value="true"/>` (по официальной инструкции AppCompat).
3. Утилита `core/domain/util/AppLanguage.kt`: `enum AppLanguage(tag)`, `apply(setting)` → `AppCompatDelegate.setApplicationLocales(...)` (`"system"` → `LocaleListCompat.getEmptyLocaleList()`), `current(): AppLanguage` (по `AppCompatDelegate.getApplicationLocales()`, затем `Locale.getDefault()`, если язык не из `{ru,kk,en}` → `ru`).
4. Смена языка в настройках: записать в DataStore и вызвать `apply`. Активити пересоздастся сама. ViewModel переживают пересоздание, поэтому любые потоки, зависящие от языка (контент маршрутов, фаза 11), делай реактивными по `settings.language`.
5. Известное ограничение (зафиксируй в `DECISIONS.md`): на API < 33 `Application`/`Service` не получают per-app локаль. Поэтому строки для уведомления сервиса передавай в `Intent` из активити (фаза 11).

### 6.2 Перенос существующих строк
1. Перенеси все кириллические литералы из `.kt` в ресурсы (список файлов в разделе 1, инвентарь в `PROGRESS.md`). Для форматов используй позиционные аргументы (`%1$s`, `%2$d`), для чисел с единицами `unit_*` (см. 7.3).
2. `Region.displayName` и `Difficulty.displayName` убрать из `Models.kt`. Взамен:
   - UI: расширения `@StringRes val Region.labelRes: Int` и `@StringRes val Difficulty.labelRes: Int` в `core/ui/` + ключи `region_*`, `difficulty_*`;
   - не-UI код (AiTrailAdvisor): через `context.getString(...)` или `StringProvider`-интерфейс.
   Обнови все использования (Catalog, TrailCard, DifficultyBadge, TrailDetail, AuthScreen, AiTrailAdvisor).
3. `Screen.title: String` в `NavGraph.kt` заменить на `@StringRes titleRes: Int` и обновить нижнюю панель.
4. `ElevationProfileChart`: заголовок и подписи осей через ресурсы и форматтер единиц (фаза 3). Не использовать `Locale.US` в UI.
5. Данные, пришедшие извне и пользовательский контент (имена OSM-мест, тексты отзывов, названия пользовательских маршрутов), **не переводятся**.
6. Оставшиеся в Kotlin русские строки допускаются только в файле сид-отзывов (`ReviewSeed.kt`) и в KDoc/комментариях.

### 6.3 Тесты-стражи (обязательны)
1. `StringResourcesParityTest`: парсит `app/src/main/res/values/strings.xml`, `values-kk`, `values-en` (рабочая директория unit-тестов Gradle — `app/`). Проверяет: одинаковый набор ключей `<string>`, `<plurals>`, `<string-array>` во всех трёх; одинаковые наборы форматных спецификаторов (`%1$s`, `%d`, …) на ключ; для `<plurals>` ru содержит `one/few/many/other`, kk и en содержат `one/other`; нет пустых значений.
2. `NoHardcodedCyrillicTest`: рекурсивно по `app/src/main/java`, убирает комментарии (`//`, `/* */`), ищет строковые литералы с кириллицей; allowlist: `ReviewSeed.kt`. Падает со списком нарушений (файл:строка).

---

## 7. Чистая доменная логика (Фаза 3)

Все файлы в `core/domain/util/` (и `core/domain/model/`). Все покрыты unit-тестами (раздел 13).

### 7.1 `ActivityMetricsCalculator`
Вход: `List<GeoPoint>` (отсортированы по времени) и `durationSeconds` (из записи). Выход `ActivityMetrics`: `distanceMeters`, `elevationGainMeters` (переиспользуй логику `TrackMetricsCalculator`: точность ≤25 м, шаг ≥2 м, гистерезис 3 м, для консистентности со значениями, показанными в трекере), `movingTimeSeconds`, `maxAltitudeMeters`, `minAltitudeMeters`, `avgSpeedMps` (по движению).
- Движущимся считается сегмент между двумя принятыми точками, если скорость сегмента ≥ 0.3 м/с и `dt ≤ 120 с` (дольше — пауза, в движение не входит).
- Максимум/минимум высоты считаются только по точкам, прошедшим фильтр точности.
- Пустой или единичный список → нули и `null`-высоты, без исключений.

### 7.2 `ProfileStats` и период
`enum StatsPeriod { ALL_TIME, THIS_YEAR, THIS_MONTH }`. Функция `periodStartMillis(period, now, zoneId)` на `java.time` (границы по локальной таймзоне: с 1 января / с 1-го числа 00:00). Поля `ProfileStats`: `activitiesCount`, `totalDistanceKm`, `totalElevationGainMeters`, `totalMovingTimeSeconds` (сумма `COALESCE(movingTimeSeconds, durationSeconds)`), `longestActivityKm`, `maxAltitudeMeters?`, `uniqueTrailsCompleted`.

### 7.3 `UnitFormatter`
Класс без Android-зависимостей, получает `UnitSystem` и `Locale`, возвращает **структуры** (`value` + `unit`-тип), а строки собираются в UI из ресурсов (`unit_km`, `unit_mi`, `unit_m`, `unit_ft`, `unit_kmh`, `unit_mph`, `unit_min_per_km`, `unit_min_per_mi`).
- Расстояние: метрика — км с одним знаком (меньше 1 км — метры); имперская — мили с одним знаком (миля = 1609.344 м).
- Высота: метры или футы (×3.28084, округление до целого).
- Скорость: км/ч или mph. Темп: мин/км или мин/миля в формате `M:SS`.
- Длительность: `H ч MM мин` (<1 ч → `N мин`, <1 мин → `N сек`), форматы в ресурсах.
- Для `BIKE` показывай скорость, для остальных типов темп.
- В БД всё хранится в метрической системе, конвертация только на выводе. **Применить форматтер везде, где сейчас выводятся км/м/мин:** профиль, активность, карточки маршрутов (`TrailCard`), экран маршрута, трекер, график высот.

### 7.4 `AchievementEngine`
Чистая функция `evaluate(snapshot): List<AchievementProgress>` (каталог — раздел 9.10). `AchievementSnapshot`: `totalDistanceKm`, `totalElevationGainMeters`, `activitiesCount`, `uniqueTrailsCompleted`, `completedRegions: Set<Region>`, `completedHardTrail: Boolean`, `earlyBirdActivity: Boolean`, `longestActivityKm`, `maxAltitudeMeters`, `ecoReportsCount`, `reviewsCount`, `photosCount`. Результат на достижение: `current`, `target`, `unlocked`.

### 7.5 `TrailMatcher`
`suggest(startLat, startLon, trails): Trail?` — ближайший маршрут по `startLat/startLon` в радиусе 1500 м (гаверсинус), иначе `null`. Используется для подсказки при привязке активности.

### 7.6 Валидация
`ProfileValidator`: имя (trim, 2–40 символов, без управляющих символов), био ≤ 200, город ≤ 60. `ListNameValidator`: trim, 1–40 символов, уникальность без учёта регистра среди неудалённых списков пользователя, нельзя пустое. `ReviewValidator`: рейтинг 1..5, текст ≤ 1000. Возвращают sealed-результат с кодом ошибки (маппится на строку в UI).

---

## 8. Репозитории и инициализация (Фаза 4)

### 8.1 Репозитории (интерфейс в `core/domain`, реализация в `core/data/repository`)
- `ProfileRepository`: `profile: Flow<ProfileData>`, `updateProfile(...)`, `setAvatar(uri)`, `removeAvatar()`.
- `ActivityRepository`: `summaries(filter, sort): Flow<List<ActivitySummary>>`, `observe(id): Flow<ActivityDetail?>`, `loadPoints(id)`, `update(id, title, type, notes, rating, trailId)`, `softDelete(id)`, `restore(id)`, `exportGpx(id)`. Метод сохранения новой активности принимает `activityType` и сам считает метрики через `ActivityMetricsCalculator`.
- `ListsRepository`: `lists(): Flow<List<ListWithCount>>`, `listItems(listId)`, `create(name)`, `rename`, `delete`, `addTrail(listId, trailId)`, `removeTrail`, `membership(trailId): Flow<Set<String>>`, `toggleFavorite(trailId)`.
- `CompletionsRepository`: `completions(): Flow<List<CompletionWithTrail>>`, `markCompleted(trailId, dateMillis, activityId?)`, `unmark(completionId)`, `isCompleted(trailId): Flow<Boolean>`.
- `ReviewsRepository`: `reviewsFor(trailId): Flow<List<Review>>` (включая сид-отзывы), `myReviews(): Flow<List<ReviewWithTrail>>`, `upsertMyReview(...)`, `softDelete`, `restore`, `averageRating(trailId)`.
- `PhotosRepository`: `photos(): Flow<List<UserPhoto>>`, `forActivity(id)`, `forReview(id)`, `addFromUri(uri, owner…)`, `addFromCamera(file, owner…)`, `softDelete`, `restore`, `count()`.
- `AchievementsRepository`: `progress(): Flow<List<AchievementProgress>>`, `recompute()` (собирает `AchievementSnapshot` из БД, вызывает `AchievementEngine`, записывает **только новые** разблокировки), `events: SharedFlow<AchievementUnlocked>`.
- `StatsRepository`: `stats(period): Flow<ProfileStats>` на SQL-агрегатах (`SUM/COUNT/MAX`, `COALESCE`, фильтр `userId`, `deletedAtMillis IS NULL`, `startedAtMillis >= :from`). Никакой загрузки всех строк в память для подсчёта.
- `SettingsRepository`: язык, единицы, тема (поверх DataStore), плюс `exportAll(outputUri)` и `deleteAllUserData()`.

Все новые репозитории регистрируются в `AppModule`. После любого изменения, влияющего на достижения (новая активность, завершённый маршрут, отзыв, фото, эко-сигнал), вызывай `achievementsRepository.recompute()`.

### 8.2 `AppInitializer`
Вызывается из `QazaqTourApp.onCreate` в `applicationScope` (`CoroutineScope(SupervisorJob() + Dispatchers.IO)`), строго по порядку:
1. Профиль: если строки нет, создай. Имя берётся из старого `userNameFlow` (если не пустое), иначе локализованный дефолт `profile_default_name` («Турист» / «Турист» / «Hiker»; при показе пустое/дефолтное имя заменяется на ресурс текущего языка). `fitnessLevel` из старого `fitnessLevelFlow`. `createdAtMillis = now`.
2. Системные списки «Избранное» и «Хочу пройти».
3. Сид-отзывы: перенеси 6 текстов из `CommunityStore.reviews` в `ReviewSeed.kt` (`isSeed = 1`, стабильные id `seed-1…seed-6`, `createdAtMillis` соответствуют месяцам из оригинала, `authorName` как в оригинале), вставка идемпотентна.
4. Бэкфилл метрик (8.3).
5. `achievementsRepository.recompute()`.

Существующий вызов `trailRepository.seedDatabaseIfEmpty()` в `CatalogScreen` оставь как есть.

### 8.3 Бэкфилл метрик
Для строк `recorded_tracks` с `movingTimeSeconds IS NULL`: по одной (пагинация по id) загружай `pointsJson`, считай `ActivityMetricsCalculator`, записывай `movingTimeSeconds`, `maxAltitudeMeters`, `minAltitudeMeters`. Не пересчитывай `distanceKm` и `elevationGainMeters` у существующих записей (они уже показаны пользователю). Нет точек → `movingTimeSeconds = durationSeconds`, высоты `NULL`. Идемпотентно.

### 8.4 Удаление `CommunityStore`
Удали `CommunityStore.kt`, заменяя использования:
- `TrailDetailScreen`: отзывы через `ReviewsRepository`; `logView`/`logSave` удалить (ленты больше нет).
- `TrackerScreen`: `CommunityStore.logEcoReport()` удалить.
- `ProfileScreen`: вкладка «Лента» удалена.
`TrailReview`/`ActivityLogItem` удалить.

---

## 9. UI и поведение

Общее: нижняя панель только на корневых экранах. Новые маршруты навигации (в `NavGraph.kt`): `profile/edit`, `settings`, `activity/{activityId}` (`NavType.LongType`), `achievements`, `list/{listId}` (`StringType`). Экран «Помощь и SOS» остаётся доступным из профиля (маленькая кнопка SOS в верхней строке шапки сохраняется).

### 9.1 Шапка профиля (`ProfileScreen`, переписать)
```
┌──────────────────────────────────────────────┐
│ [SOS]                                [⚙ Настр]│
│        ( аватар 88dp, бейдж ✎ )              │
│        Имя (titleLarge, bold)                │
│        📍 Город · С нами с «месяц год»        │
│        Био (до 3 строк, «Ещё» раскрывает)    │
│        [ Редактировать профиль ]             │
├──────────────────────────────────────────────┤
│ [Всё время] [Год] [Месяц]                    │
│ ┌────────┬────────┬────────┐                 │
│ │Дистанц.│Набор   │Время в │                 │
│ ├────────┼────────┼────────┤                 │
│ │Актив-ти│Самая   │Макс.   │                 │
│ │        │длинная │высота  │                 │
│ └────────┴────────┴────────┘                 │
├──────────────────────────────────────────────┤
│ Достижения 5 из 16        [Все →]            │
│ (горизонтальная лента: ближайшие/последние)  │
├──────────────────────────────────────────────┤
│ Активности | Списки | Пройденные | Отзывы | Фото │ (scrollable tabs)
│ … содержимое вкладки …                       │
└──────────────────────────────────────────────┘
```
- Вся страница в одном `LazyColumn` со `stickyHeader` для вкладок; содержимое вкладки не должно быть вложенным скроллом.
- Аватар: если нет файла, круг с инициалами имени на цвете темы. Загрузка через Coil (с размером, `crossfade`).
- Ненулевые статистики: значение `titleMedium` bold, подпись `labelSmall` приглушённая; единицы по настройке.
- Период по умолчанию `ALL_TIME`; выбор запоминается только в `ViewModel` (не в БД).
- Если профиль не заполнен (имя дефолтное, био и город пусты, нет аватара), показать компактную карточку «Заполните профиль» с кнопкой «Редактировать» (можно закрыть крестиком, состояние в ViewModel).
- Состояние выбранной вкладки сохраняется через `rememberSaveable`.

### 9.2 Редактирование профиля (`profile/edit`)
Поля: аватар (меню: «Выбрать из галереи», «Сделать фото», «Удалить фото»), имя (обязательно), город, био (счётчик символов `n/200`), уровень подготовки (`FilterChip` по `Difficulty`). Кнопка «Сохранить» активна, только если есть изменения и данные валидны; ошибки валидации показываются под полем (`supportingText`). Выход с несохранёнными изменениями: диалог «Отменить изменения?».
Аватар: обработка в `ImageProcessor` (фон, IO): декодирование с `inSampleSize`, поворот по EXIF, центрированная обрезка в квадрат, масштаб до 512×512, JPEG q=88, файл `filesDir/avatars/avatar_<millis>.jpg`, старый файл удаляется.

### 9.3 Вкладки профиля
1. **Активности.** Заголовок вкладки с счётчиком. Сверху фильтр по типу (`FilterChip`: Все/Поход/Прогулка/Бег/Вело) и сортировка (Сначала новые / По дистанции / По времени). Карточка: название, тип (иконка), дата и время начала (по `Locale`), дистанция, набор, длительность (в движении, если есть), мини-превью трека (простая `Canvas`-полилиния из упрощённых точек; для списка **не** подгружай все точки: храни в `ActivitySummary` либо опусти превью, если это тяжело, и запиши в `DECISIONS.md`). Тап → `activity/{id}`. Empty: «Запишите первый поход в трекере» + кнопка перехода на Tracker.
2. **Списки.** Общий composable `TrailListsContent`, который также используется на нижней вкладке «Избранное» (см. 9.6).
3. **Пройденные.** Список `CompletionWithTrail`: карточка маршрута + дата завершения + бейдж числа прохождений (если >1). Тап → маршрут. Меню: «Изменить дату», «Убрать отметку». Empty: «Отмечайте пройденные маршруты в карточке маршрута».
4. **Отзывы.** Мои отзывы: название маршрута, звёзды, дата, текст (до 3 строк), счётчик фото. Тап → маршрут (прокрутка к отзывам не обязательна). Меню: «Редактировать» (тот же `ReviewEditorSheet`, что на экране маршрута), «Удалить». Empty: «Вы ещё не писали отзывов».
5. **Фото.** Сетка 3 колонки (`LazyVerticalGrid` внутри общего скролла: реализуй как чанки по 3 в `LazyColumn`, чтобы не вкладывать скролл), квадратные превью. Тап → полноэкранный просмотр (`HorizontalPager`, подпись, ссылки «К активности»/«К маршруту», удалить). Empty: «Добавляйте фото к активностям и отзывам».

### 9.4 Экран активности (`feature/activity`, `activity/{id}`)
Сверху вниз:
1. TopAppBar: назад, название (одна строка), меню «⋮»: «Экспорт GPX», «Удалить».
2. Карта (высота 240dp, скруглённая, `TrackMapView`): новый переиспользуемый composable в `core/ui/components`, по образцу `MapScreen` (создание `MapView`, `LifecycleEventObserver`, `onDestroy` в `onDispose`), стиль `asset://map/demo-style.json` (офлайн по умолчанию), линия трека (`#2E7D32`, ширина 4.5, круглые окончания), маркеры старта (зелёный) и финиша (красный), стартовая камера `fit bounds` с отступами. Линия должна быть видна и без тайлов основы (проверь, что слой не зависит от наличия тайлов). Если точек меньше 2 — вместо карты заглушка «Недостаточно данных GPS». Точки упрощай (Douglas–Peucker, допуск ~5 м) до ≤ 1500 точек для рендера.
3. Блок метрик (сетка 2×3): дистанция, время в движении, общее время, средний темп/скорость, набор высоты, макс. высота. Единицы по настройке.
4. `ElevationProfileChart` на реальных точках: `ElevationPoint(distanceKm накопленная, altitudeMeters)`, децимация до ≤ 200 точек; подписи по единицам; если высот нет — блок скрыт.
5. Редактируемые поля (инлайн): название (тап → диалог), тип активности (чипы), оценка (5 звёзд, тап по выбранной снимает оценку), заметка (многострочное поле, автосохранение с debounce ~600 мс и при уходе с экрана).
6. Маршрут: если `trailId` задан, карточка маршрута (тап → экран маршрута) + кнопка «Отвязать»; если нет, кнопка «Привязать к маршруту» (диалог-поиск по названию среди `allTrails`; если `TrailMatcher` нашёл кандидата, он показан первым как «Возможно, вы шли: …»). При привязке автоматически создаётся отметка `trail_completions` (`source = ACTIVITY`, дата = начало активности), при отвязке отметка с этим `activityId` удаляется (мягко).
7. Фото: горизонтальная лента + кнопка «Добавить» (меню галерея/камера, множественный выбор до 10). Долгий тап/меню: удалить.
8. Действия: «Экспорт GPX» (`GpxExporter` → файл в `cacheDir/exports/` → шеринг через `FileProvider` + `ACTION_SEND`, mime `application/gpx+xml`), «Удалить» (подтверждение → мягкое удаление → выход на профиль со Snackbar «Отменить»).
Если id не найден/удалён: экран ошибки «Активность не найдена» с кнопкой «Назад».

### 9.5 Интеграция трекера
1. На `TrackerScreen` перед стартом записи: чипы типа активности (`HIKE` по умолчанию); тип блокируется на время записи. Хранится в `TrackerUiState`.
2. `stopAndSaveTracking`: передаёт тип в сохранение; метрики (`movingTime`, `max/minAltitude`) считает репозиторий. Заголовок по умолчанию: `"{тип} {dd.MM HH:mm}"` через строковый ресурс (`activity_default_title`) и `Locale`.
3. После сохранения показывать Snackbar «Сохранено» с действием «Открыть» → `activity/{id}`; также сохраняется существующая опция «Сохранить и опубликовать в каталог».
4. После сохранения вызывается `recompute()` достижений.
5. Тексты `saveMessage` и др. в `TrackerViewModel` вынести в ресурсы (через `UiText`/`@StringRes`, а не `String` из VM).

### 9.6 Списки (нижняя вкладка «Избранное» и вкладка профиля)
- Общий `TrailListsContent`: секция «Мои списки» (карточки: иконка/название/число маршрутов; системные «Избранное» и «Хочу пройти» всегда сверху), кнопка «Новый список» (диалог, `ListNameValidator`), секция **«Скачано для офлайн (N)»**: отдельная строка, ведущая на экран со списком офлайн-маршрутов (то, что раньше показывала вкладка «Избранное», включая тексты «Доступны оффлайн в горах без связи»).
- `list/{listId}`: заголовок, список маршрутов (`TrailCard`), удаление маршрута из списка (меню на карточке или свайп), меню списка «Переименовать»/«Удалить» (только для `CUSTOM`). Empty: подсказка «Добавляйте маршруты кнопкой на странице маршрута».
- Заголовок и подпись нижней вкладки: ключ `nav_favorites` остаётся, текст «Избранное»/«Таңдаулылар»/«Favorites». Иконка не меняется.
- Маршруты с отсутствующим `trailId` показываются как «Маршрут недоступен» с возможностью убрать.

### 9.7 «Пройденные» и действия на экране маршрута (`TrailDetailScreen`)
Добавь в верхнюю панель/блок действий (не ломая существующие «Скачать GPX» и «Открыть на карте»):
- ♡ «Избранное» (переключает `local:favorites`);
- «В список» → `ModalBottomSheet`: чекбоксы по спискам пользователя (изменение сразу в БД) + «Новый список»;
- «Отметить пройденным» → диалог выбора даты (M3 `DatePicker`, по умолчанию сегодня, будущие даты запрещены) → `markCompleted`; если уже пройден, кнопка показывает «Пройден · дата» и меню «Добавить ещё одно прохождение»/«Убрать отметку».
Состояния (в избранном, в списках, пройден) наблюдаются потоками.

### 9.8 Отзывы
- Экран маршрута: секция отзывов использует `ReviewsRepository.reviewsFor` (сид-отзывы + мои). Средний рейтинг и число отзывов реальные.
- Если у пользователя есть отзыв: карточка «Ваш отзыв» с «Редактировать»/«Удалить»; иначе форма «Написать отзыв» (по нажатию открывает `ReviewEditorSheet`).
- `ReviewEditorSheet`: 5 звёзд (обязательно), текст (≤1000, счётчик), дата визита (необязательно, `DatePicker`), фото до 5 (галерея/камера), «Отправить»/«Сохранить». Автор: `displayName` профиля (при смене имени ранее написанные отзывы **не** переписываются).
- Отзывы на устройстве приватные, без сетевой отправки; подпись-подсказка не нужна.

### 9.9 Фото
- Единый `PhotoPicker`-компонент: «Галерея» (`ActivityResultContracts.PickMultipleVisualMedia(maxItems)`, разрешений не нужно) и «Камера» (`ActivityResultContracts.TakePicture` с `FileProvider`-URI в `cacheDir/camera/`; **разрешение `CAMERA` в манифест не добавлять**). Пункт «Камера» скрывается, если `ACTION_IMAGE_CAPTURE` не обрабатывается (добавь `<queries><intent><action android:name="android.media.action.IMAGE_CAPTURE"/></intent></queries>`).
- `ImageProcessor`: EXIF-поворот, масштаб так, чтобы длинная сторона ≤ 1600 px, JPEG q=85, файл `filesDir/photos/<uuid>.jpg`; временные файлы камеры удаляются. Ошибки декодирования → Snackbar «Не удалось добавить фото».
- Манифест: `FileProvider` (`${applicationId}.fileprovider`), `res/xml/file_paths.xml` (`cache/camera/`, `cache/exports/`).

### 9.10 Достижения
Экран `achievements`: сетка 2 колонки, карточка: иконка (Material Icons), название, описание, прогресс-бар `current/target`, дата получения у открытых; закрытые приглушены (иконка серая/полупрозрачная). Сверху сводка «N из 16». На профиле лента-превью (до 6: сначала недавно открытые, затем ближайшие к цели по доле прогресса). При разблокировке: `AchievementUnlocked` попадает в `SharedFlow`; корневой `Scaffold` в `NavGraph.kt` показывает Snackbar «Достижение: {название}» с действием «Смотреть» (→ `achievements`). Разблокировки **не отзываются**, даже если активность потом удалена (запиши в `DECISIONS.md`).

Каталог (id, условие, иконка, названия ru / kk / en):

| id | Условие | Иконка | ru | kk | en |
|---|---|---|---|---|---|
| `first_steps` | ≥1 активность | `DirectionsWalk` | Первые шаги | Алғашқы қадамдар | First Steps |
| `distance_50` | Σ дистанция ≥ 50 км | `Route` | 50 км пути | 50 км жол | 50 km Traveled |
| `distance_200` | ≥ 200 км | `Route` | 200 км пути | 200 км жол | 200 km Traveled |
| `distance_1000` | ≥ 1000 км | `Route` | 1000 км пути | 1000 км жол | 1,000 km Traveled |
| `elevation_1000` | Σ набор ≥ 1000 м | `Terrain` | Километр вверх | Бір шақырым жоғары | A Kilometer Up |
| `elevation_8848` | Σ набор ≥ 8848 м | `Landscape` | Эверест по частям | Эверестті бөлшектеп | Everest in Pieces |
| `trails_5` | ≥5 разных пройденных маршрутов | `Flag` | Пятёрка маршрутов | Бес маршрут | Five Trails |
| `regions_3` | пройденные маршруты в ≥3 регионах | `Explore` | Три региона | Үш өңір | Three Regions |
| `regions_all` | во всех 5 регионах (`Region`) | `Public` | Весь Казахстан | Бүкіл Қазақстан | All of Kazakhstan |
| `hard_trail` | пройден маршрут `Difficulty.HARD` | `Whatshot` | Сложный маршрут | Қиын маршрут | Tough Trail |
| `early_bird` | активность начата 04:00–06:59 локального времени | `WbSunny` | Ранняя пташка | Ерте тұрған | Early Bird |
| `long_day` | одна активность ≥ 20 км | `Timer` | Долгий день | Ұзақ жорық | Long Haul |
| `high_altitude` | макс. высота ≥ 3000 м | `Height` | Выше 3000 | 3000 метрден жоғары | Above 3,000 m |
| `eco_guardian` | ≥1 эко-сигнал | `Eco` | Страж природы | Табиғат сақшысы | Nature Guardian |
| `reviewer` | ≥3 отзыва (неудалённых, не сид) | `RateReview` | Голос туристов | Туристер үні | Trail Voice |
| `photographer` | ≥10 фото | `PhotoCamera` | Фотограф троп | Соқпақ фотографы | Trail Photographer |

Описания (`achievements_<id>_desc`) напиши сам во всех трёх языках по условию. Если какой-то значок отсутствует в Material Icons Extended 1.7 из BOM, подбери ближайший и запиши в `DECISIONS.md`. Цвета уровней (бронза/серебро/золото) для `distance_*`/`elevation_*` задай константами в `Theme.kt`.

### 9.11 Настройки (`settings`)
Точка входа: шестерёнка в шапке профиля. Секции:
1. **Язык:** «Как в системе / Русский / Қазақша / English» (радиокнопки, применяется сразу).
2. **Единицы измерения:** «Метрические (км, м) / Имперские (мили, футы)».
3. **Тема:** «Системная / Светлая / Тёмная». `MainActivity` читает `theme_mode` и передаёт в `QazaqTourTheme(darkTheme = …)`.
4. **Данные:**
   - «Экспорт моих данных»: `ActivityResultContracts.CreateDocument("application/zip")`, имя `qazaqtour-export-YYYYMMDD.zip`. Содержимое: `profile.json`, `activities.json` (метаданные), `activities/<uuid>.gpx`, `lists.json`, `completions.json`, `reviews.json` (только мои), `achievements.json`, `photos/<файл>`, `avatar.jpg` (если есть). DTO на `kotlinx.serialization`, запись через `java.util.zip`, в IO, с индикатором прогресса и итоговым Snackbar (успех/ошибка).
   - «Удалить все мои данные»: двойное подтверждение (диалог → второй диалог с вводом слова-подтверждения не требуется, достаточно второго явного «Удалить безвозвратно»). Физически удаляет: активности, эко-сигналы, списки и элементы (системные пересоздаются пустыми), отметки, мои отзывы, фото (записи и файлы), аватар, достижения, маршруты `user-*` из `trails`; профиль сбрасывается к значению по умолчанию (новая `createdAtMillis`). **Не трогает:** каталог (`seed` и `osm-*`), настройки (язык, единицы, тема, `onboarding_seen`), офлайн-флаги маршрутов. После: переход на профиль + Snackbar.
5. **О приложении:** версия (`versionName` из `BuildConfig`), ссылка «Помощь и SOS».

---

## 10. Локализация контента и системных мест (Фаза 11)

1. **Маршруты.** Добавь `app/src/main/assets/data/trails_i18n.json`: `{ "<trailId>": { "kk": { "name": "...", "description": "..." }, "en": { "name": "...", "description": "..." } } }` для всех 12 маршрутов из `trails_seed.json` (русский остаётся в БД). Переводы пиши сам (казахский по глоссарию, английский естественный; имена собственные в общепринятой транслитерации). `TrailRepository` на выдаче (`allTrails`, `savedTrails`, `getTrailById`) накладывает перевод по текущему языку, если запись есть, иначе русский оригинал. Поток должен реагировать на смену `settings.language` (`combine`). Схему БД не менять. Для `osm-*` и `user-*` маршрутов перевода нет (остаются как есть).
2. **`AiTrailAdvisor`:** все русские промпты и офлайн-ответы вынеси в ресурсы; системный промпт для Gemini дополни инструкцией «отвечай на языке: {ru|kk|en}» (текущий `AppLanguage`). Классификация поиска по названиям региона/сложности должна учитывать локализованные названия.
3. **`VoiceGuide`:** язык TTS по текущему языку (`ru-RU`, `kk-KZ`, `en-US`); если TTS не поддерживает язык (`LANG_NOT_SUPPORTED`/`LANG_MISSING_DATA`) → откат на `ru-RU`, без падения. Фразы голосового гида в ресурсы.
4. **Уведомление `TrackingForegroundService`:** заголовок/текст/название действий передаются в `Intent` extras из активити (локализованными), сервис не обращается к ресурсам напрямую.
5. **Погода (`WeatherWidget`), `HelpScreen`, `OnboardingScreen`, `AuthScreen`, `MapScreen`, `ExternalMapsRow`, `TrailPhotoGallery`:** все строки в ресурсы (если ещё нет).
6. Телефоны экстренных служб в `HelpScreen` не менять и не переводить.

---

## 11. Глоссарий для перевода (RU → KK / EN)

Профиль → Профиль / Profile · Достижения → Жетістіктер / Achievements · Списки → Тізімдер / Lists · Избранное → Таңдаулылар / Favorites · Хочу пройти → Өткім келеді / Want to do · Пройденные → Өтілгендер / Completed · Отзывы → Пікірлер / Reviews · Фото → Фото / Photos · Настройки → Баптаулар / Settings · Активность → Белсенділік / Activity · Поход → Жорық / Hike · Прогулка → Серуен / Walk · Бег → Жүгіру / Run · Велосипед → Велосипед / Bike · Маршрут → Маршрут / Trail · Дистанция → Қашықтық / Distance · Набор высоты → Көтерілу биіктігі / Elevation gain · Время в движении → Қозғалыс уақыты / Moving time · Общее время → Жалпы уақыт / Total time · Максимальная высота → Ең жоғары биіктік / Max elevation · Темп → Қарқын / Pace · Скорость → Жылдамдық / Speed · Заметка → Жазба / Notes · Оценка → Баға / Rating · Сохранить → Сақтау / Save · Отмена → Бас тарту / Cancel · Удалить → Жою / Delete · Редактировать → Өңдеу / Edit · Язык → Тіл / Language · Единицы измерения → Өлшем бірліктері / Units · Тема → Тақырып / Theme · Эко-сигнал → Эко-сигнал / Eco report · Скачано для офлайн → Офлайн жүктелгендер / Downloaded for offline · км → км / km · м → м / m · ч → сағ / h · мин → мин / min.

Казахские строки по возможности проверяет носитель языка; в `DECISIONS.md` отметь, что казахский перевод требует вычитки.

---

## 12. Definition of Done (все пункты обязательны)

**Сборка и тесты**
- [ ] `./gradlew testDebugUnitTest assembleDebug` зелёный; `./gradlew assembleDebugAndroidTest` компилируется.
- [ ] `./gradlew lintDebug` не добавляет новых ошибок (особенно `MissingTranslation`, `ExtraTranslation`, `MissingPlurals`/`ImpliedQuantity`).
- [ ] Все тесты раздела 13 написаны и проходят, включая `StringResourcesParityTest` и `NoHardcodedCyrillicTest`.

**БД**
- [ ] Room v4, `Migration(3,4)`, `fallbackToDestructiveMigration()` удалён, схема `4.json` (и `3.json`, если можно сгенерировать) в `app/schemas/`.
- [ ] Ни один запрос списков не читает `pointsJson`. Нет FK на `trails`.

**Функциональность** (проверь каждый пункт чтением кода и, если есть возможность, запуском)
- [ ] Профиль: аватар/имя/город/био редактируются и переживают перезапуск; «С нами с …» берётся из `createdAtMillis`.
- [ ] Статистика корректна для трёх периодов, единицы переключаются.
- [ ] 5 вкладок работают, у каждой Loading/Empty/Error.
- [ ] Экран активности: карта, метрики, график высот, правка названия/типа/оценки/заметки, привязка к маршруту, фото, экспорт GPX, удаление с отменой.
- [ ] Трекер: выбор типа активности, сохранение с метриками, «Открыть» после сохранения.
- [ ] Списки: «Избранное»/«Хочу пройти»/свои; добавление с экрана маршрута; нижняя вкладка и вкладка профиля показывают одно и то же; офлайн-загрузки отдельно.
- [ ] «Пройденные»: ручная отметка с датой, авто-отметка при привязке активности.
- [ ] Отзывы сохраняются в БД; один активный отзыв пользователя на маршрут; сид-отзывы на месте; `CommunityStore` удалён.
- [ ] Фото: галерея и камера (без `CAMERA` permission), EXIF-поворот, сжатие; просмотр, удаление с отменой.
- [ ] 16 достижений с прогрессом; Snackbar при разблокировке; повторный `recompute()` ничего не дублирует.
- [ ] Настройки: язык (3 + системный), единицы, тема, экспорт ZIP, удаление данных.
- [ ] Язык переключается без перезапуска вручную; все экраны, включая существующие, показывают выбранный язык; контент 12 маршрутов переведён; AI-советчик отвечает на выбранном языке; TTS не падает на неподдерживаемом языке.
- [ ] Единицы применяются везде (профиль, активность, `TrailCard`, экран маршрута, трекер, график).

**Регрессия** (не сломано существующее)
- [ ] Каталог, поиск, фильтры, детали маршрута, карта, трекер (старт/пауза/стоп), эко-сигнал, SOS, онбординг, AI-советчик работают как раньше.
- [ ] Данные v3 (активности, эко-сигналы, офлайн-маршруты, `user-*`) видны после миграции.

**Документация**
- [ ] `docs/profile/PROGRESS.md` (все фазы со статусом), `docs/profile/DECISIONS.md`.
- [ ] `docs/profile/QA_CHECKLIST.md`: ручной чек-лист для человека (по 5–10 пунктов на фазу: что нажать и что должно произойти, включая миграцию со старой сборки, смену языка, поворот экрана, тёмную тему, отсутствие сети).
- [ ] В README исправь «Mapbox» на «MapLibre» и добавь раздел «Профиль и данные» (3–6 строк).
- [ ] Итоговый отчёт в конце `PROGRESS.md`: что сделано, что отложено, известные ограничения, какие решения приняты самостоятельно.

---

## 13. Обязательные unit-тесты (JUnit4, backtick-имена, без Android-зависимостей)

- `ActivityMetricsCalculatorTest`: пустой список; одна точка; плохая точность отбрасывается; микрошаги <2 м; пауза >120 с не входит в движение; гистерезис высоты; max/min высоты; согласованность `distance`/`elevationGain` с `TrackMetricsCalculator` на одном наборе точек.
- `StatsPeriodTest`: границы месяца/года, конец года, високосный год, таймзоны `Asia/Almaty` и UTC.
- `UnitFormatterTest`: км↔мили, м↔футы, темп и скорость, округления на границах (0.95 км, 1609.344 м), длительности (59 сек, 60 сек, 3599 сек, 3600 сек), локали `ru`/`kk`/`en` (десятичный разделитель).
- `AchievementEngineTest`: каждое из 16 достижений на границах (n−1 / n), независимость от порядка, повторный вызов даёт то же; `early_bird` на 03:59/04:00/06:59/07:00; `regions_all` только при всех 5 регионах.
- `TrailMatcherTest`: в радиусе, вне радиуса, несколько кандидатов (ближайший), пустой список.
- `ProfileValidatorTest`, `ListNameValidatorTest` (регистр, пробелы, дубликаты, длина), `ReviewValidatorTest`.
- `StringResourcesParityTest`, `NoHardcodedCyrillicTest` (раздел 6.3).
- Существующие тесты (`CatalogFilterTest`, `AiTrailAdvisorTest`, `TrailModelTest`, `GpxExporterTest`, `TrackMetricsCalculatorTest`) обновляй только там, где сломала замена `displayName`/локализация; смысл проверок не ослабляй.
- Инструментальный `MigrationTest` (5.4).

---

## 14. Запреты (повтор критичного)

1. Не добавлять Firebase, сеть и серверный код для профиля; не добавлять соцфункции, подписки, цель на год, «итоги года».
2. Не менять версии AGP/Kotlin/Compose BOM/Room/Koin; не менять каталог `assets/map` и тайлы.
3. Не делать `fallbackToDestructiveMigration`, не вешать FK на `trails`, не читать `pointsJson` в списках.
4. Не оставлять русские (или любые) строки в коде вне `ReviewSeed.kt`.
5. Не делать `AuthScreen` достижимым и не менять логику онбординга.
6. Не коммитить `local.properties`, ключи, `build/`. Не пушить.
7. Не удалять существующую функциональность и не ослаблять существующие тесты.
