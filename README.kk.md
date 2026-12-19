# itmeteam · Órleu Hack 2026

[Русский](README.md) | **Қазақша** | [English](README.en.md)

Órleu Hack 2026 ([hackathon.kz](https://hackathon.kz)) хакатонындағы «itmeteam» командасының репозиторийі. Шешім дедлайн сәтіндегі соңғы коммит бойынша бағаланады.

## Жоба туралы

QazaqTour Қазақстандағы туристер мен хайкерлерге маршрут таңдауға және байланыс жоқ жерде адаспауға көмектеседі: Іле Алатауының шатқалдарында, Көлсайда, Шарында. Android қосымшасында байланыс, су және экологиялық алым туралы мәліметі бар соқпақтар каталогы, навигациясы бар карта, GPS-трекер және AI-гид жұмыс істеп тұр. Пайдаланушы деректері телефонда сақталады, тіркелу мен жеке сервер қажет емес.

Не жұмыс істейді:

- GPX-тректері мен биіктік профилі бар 12 дайын маршрут, жаңа орындар OpenStreetMap-тан жүктеледі
- күрделілігі мен аймағы бойынша сүзгілер, таңдаулылар, жеке тізімдер және пікірлер
- орындарды іздеу, жол салу және дауыстық нұсқаулары бар карта
- жорықты фондық режимде жазу және тректі GPX форматында экспорттау
- Gemini негізіндегі AI-гид, кілт немесе интернет болмаса маршрутты құрылғының өзінде таңдайды
- жетістік алғанда хабарлама мен анимация
- эко-сигнал (қоқыс не бүлінген жердің белгісі, әзірге құрылғыда сақталады), көмек және SOS экраны, жетістіктер
- қазақ, орыс және ағылшын тілдері, ашық және қараңғы тақырыптар

Интернетсіз каталог, тректер, жорықты жазу және шолу картасы қолжетімді. Іздеу, жол салу, ауа райы және фотосуреттер үшін желі керек.

## Демо

[Жоба презентациясы (PPTX, орыс тілінде)](docs/presentation/QazaqTour.pptx)

Дайын debug APK `main` тармағына әр пуш жасалғанда [GitHub Actions](https://github.com/rishq/QazaqTour/actions) ішінде жиналады (`qazaqtour-debug-apk` артефакты).

| Каталог | Маршрут | Карта | Трекер | AI-гид |
|---|---|---|---|---|
| ![Каталог](docs/presentation/img/catalog.jpg) | ![Маршрут](docs/presentation/img/detail.jpg) | ![Карта](docs/presentation/img/map.jpg) | ![Трекер](docs/presentation/img/tracker.jpg) | ![AI-гид](docs/presentation/img/advisor.jpg) |

## Стек

- Тіл және интерфейс: Kotlin 2.0, Jetpack Compose, Material 3, Navigation Compose
- Архитектура: деректер ағыны бір бағытты ViewModel, Coroutines, StateFlow, Koin
- Сақтау: Room, Preferences DataStore
- Желі: Retrofit, OkHttp, Kotlinx Serialization
- Карта және геолокация: MapLibre Android SDK, Google Play Services Location
- Сыртқы API: Google Gemini, Open-Meteo, OpenStreetMap (Overpass, Nominatim, routing.openstreetmap.de), Terrarium биіктік тайлдары
- Тексеру: JUnit, Android Lint, GitHub Actions

## Қалай іске қосу керек

JDK 17, Android SDK 35 және Android 8.0 (API 26) не одан жаңа нұсқасы бар телефон немесе эмулятор қажет.

```bash
git clone https://github.com/rishq/QazaqTour.git
cd QazaqTour
cp .env.example .env    # Gemini кілтін жазыңыз, бос қалдыруға болады
./gradlew assembleDebug # APK: app/build/outputs/apk/debug/app-debug.apk
./gradlew installDebug  # қосылған құрылғыға орнату
```

Android SDK жолы `ANDROID_HOME` айнымалысымен немесе `local.properties` файлындағы `sdk.dir` жолымен беріледі (Android Studio оны өзі жасайды). `JAVA_HOME` `bin` қалтасын емес, JDK түбірін көрсетуі тиіс. Windows жүйесінде `./gradlew` орнына `.\gradlew.bat` қолданыңыз.

Тесттер: `./gradlew testDebugUnitTest`.

## Орта айнымалылары

| Айнымалы | Міндетті ме | Не үшін |
|---|---|---|
| `GEMINI_API_KEY` | жоқ | AI-гидтің Google Gemini арқылы жауап беруі |

Әдепкіде гид офлайн жұмыс істейді. Тек жеке сынақ үшін `./gradlew assembleDebug -PlocalGemini=true` пәрменін қолданыңыз. Бұл APK ішінде кілт бар, оны таратпаңыз. Релизге кілт қосылмайды.

Барлық айнымалылар `.env.example` файлында нақты мәндерсіз көрсетілген. Кілттері бар `.env` файлы репозиторийге түспейді: ол `.gitignore` тізімінде.

## Жоба құрылымы

```
app/src/main/java/com/qazaqtour/app/
  core/data        Room, желі, репозиторийлер
  core/domain      модельдер, репозиторий интерфейстері, есептеулер
  core/di          Koin модулі
  core/ui          ортақ компоненттер және тақырып
  feature/         экрандар: каталог, карта, трекер, профиль және басқалары
  navigation/      навигация графы
app/src/main/assets/   маршруттар (JSON), GPX-тректер, офлайн карта
app/src/main/res/      ресурстар және аудармалар (values, values-kk, values-en)
app/src/test/          unit-тесттер
docs/presentation/     презентация және оның бастапқы коды
.github/workflows/     CI
```

## Команда

| Қатысушы | Рөлі |
|---|---|
| [rishq](https://github.com/rishq) | Android әзірлеу: деректер, карталар, GPS-трекер, API интеграциялары, CI |
| [wataee](https://github.com/wataee) | UI/UX: Compose экрандарының дизайны, локализация, тестілеу, презентация |
