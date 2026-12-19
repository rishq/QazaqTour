# itmeteam · Órleu Hack 2026

**Русский** | [Қазақша](README.kk.md) | [English](README.en.md)

Репозиторий команды «itmeteam» на хакатоне Órleu Hack 2026 ([hackathon.kz](https://hackathon.kz)). Решение засчитывается по последнему коммиту на момент дедлайна.

## О проекте

QazaqTour помогает туристам и хайкерам в Казахстане выбрать маршрут и не потеряться там, где нет связи: в ущельях Заилийского Алатау, на Кольсае, на Чарыне. В Android-приложении уже работают каталог троп с информацией о связи, воде и экосборе, карта с навигацией, GPS-трекер и AI-гид. Данные пользователя хранятся на телефоне, регистрация и свой сервер не нужны.

Что работает:

- 12 встроенных маршрутов с GPX-треками и профилем высоты, новые места подгружаются из OpenStreetMap
- фильтры по сложности и региону, избранное, свои списки и отзывы
- карта с поиском мест, построением пути и голосовыми подсказками
- запись похода в фоне и экспорт трека в GPX
- AI-гид на Gemini, который без ключа или интернета подбирает маршрут локально
- уведомление и анимация при получении достижения
- эко-сигнал (метка мусора или поломки, пока сохраняется на устройстве), экран помощи и SOS, достижения
- русский, казахский и английский языки, светлая и тёмная темы

Без интернета доступны каталог, треки, запись похода и обзорная карта. Поиск, построение пути, погода и фотографии требуют сети.

## Демо

[Презентация проекта (PPTX)](docs/presentation/QazaqTour.pptx)

Готовый debug APK собирается в [GitHub Actions](https://github.com/rishq/QazaqTour/actions) при каждом пуше в `main` (артефакт `qazaqtour-debug-apk`).

| Каталог | Маршрут | Карта | Трекер | AI-гид |
|---|---|---|---|---|
| ![Каталог](docs/presentation/img/catalog.jpg) | ![Маршрут](docs/presentation/img/detail.jpg) | ![Карта](docs/presentation/img/map.jpg) | ![Трекер](docs/presentation/img/tracker.jpg) | ![AI-гид](docs/presentation/img/advisor.jpg) |

## Стек

- Язык и UI: Kotlin 2.0, Jetpack Compose, Material 3, Navigation Compose
- Архитектура: ViewModel с однонаправленным потоком данных, Coroutines, StateFlow, Koin
- Хранение: Room, Preferences DataStore
- Сеть: Retrofit, OkHttp, Kotlinx Serialization
- Карты и геолокация: MapLibre Android SDK, Google Play Services Location
- Внешние API: Google Gemini, Open-Meteo, OpenStreetMap (Overpass, Nominatim, routing.openstreetmap.de), высотные тайлы Terrarium
- Проверки: JUnit, Android Lint, GitHub Actions

## Как запустить

Нужны JDK 17, Android SDK 35 и телефон или эмулятор с Android 8.0 (API 26) или новее.

```bash
git clone https://github.com/rishq/QazaqTour.git
cd QazaqTour
cp .env.example .env    # впишите свой ключ Gemini, можно оставить пустым
./gradlew assembleDebug # APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug  # установка на подключённое устройство
```

Путь к Android SDK задаётся переменной `ANDROID_HOME` или строкой `sdk.dir` в `local.properties` (Android Studio создаёт её сама). `JAVA_HOME` должен указывать на корень JDK, а не на папку `bin`. В Windows вместо `./gradlew` используйте `.\gradlew.bat`.

Тесты: `./gradlew testDebugUnitTest`.

## Переменные окружения

| Переменная | Нужна | Для чего |
|---|---|---|
| `GEMINI_API_KEY` | нет | ответы AI-гида через Google Gemini |

По умолчанию гид работает локально. Только для личной отладки используйте `./gradlew assembleDebug -PlocalGemini=true`. Такой APK содержит ключ, не распространяйте его. Релизные сборки ключ не включают.

Все переменные перечислены в `.env.example` без настоящих значений. Файл `.env` с ключами в репозиторий не попадает: он в `.gitignore`.

## Структура проекта

```
app/src/main/java/com/qazaqtour/app/
  core/data        Room, сеть, репозитории
  core/domain      модели, интерфейсы репозиториев, расчёты
  core/di          модуль Koin
  core/ui          общие компоненты и тема
  feature/         экраны: каталог, карта, трекер, профиль и другие
  navigation/      граф навигации
app/src/main/assets/   маршруты (JSON), GPX-треки, офлайн-карта
app/src/main/res/      ресурсы и переводы (values, values-kk, values-en)
app/src/test/          unit-тесты
docs/presentation/     презентация и её исходник
.github/workflows/     CI
```

## Команда

| Участник | Роль |
|---|---|
| [rishq](https://github.com/rishq) | Android-разработка: данные, карты, GPS-трекер, интеграции с API, CI |
| [wataee](https://github.com/wataee) | UI/UX: дизайн экранов на Compose, локализация, тестирование, презентация |
