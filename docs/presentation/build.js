// Builds QazaqTour.pptx. Run: npm install && npm run build
const path = require("path");
const fs = require("fs");
const PptxGenJS = require("pptxgenjs");

const FONT = "Calibri";
const GREEN = "1F5B3F";
const DARK = "10241A";
const MINT = "93D4AE";
const PAPER = "F4F3EC";
const INK = "1B1F1C";
const MUTED = "55605A";
const WHITE = "FFFFFF";
const AMBER = "B7791F";

const pptx = new PptxGenJS();
pptx.layout = "LAYOUT_WIDE"; // 13.333 x 7.5 in
pptx.theme = { headFontFace: FONT, bodyFontFace: FONT };
pptx.author = "itmeteam";
pptx.title = "QazaqTour";

const boxes = []; // text boxes, for the optional fit check (LAYOUT_DUMP=file.json)
let slideNo = 0;

function newSlide(bg = PAPER) {
  const s = pptx.addSlide();
  s.background = { color: bg };
  slideNo += 1;
  return s;
}

function text(s, value, x, y, w, h, o = {}) {
  const opts = { x, y, w, h, fontFace: FONT, fontSize: 18, color: INK, margin: 0, valign: "top", ...o };
  s.addText(value, opts);
  boxes.push({ slide: slideNo, text: Array.isArray(value) ? value.map((r) => r.text).join("\n") : value, w, h, size: opts.fontSize, bold: !!opts.bold });
}

function bullets(s, items, x, y, w, h, o = {}) {
  const runs = items.map((t, i) => ({ text: t, options: { bullet: { indent: 18 }, breakLine: i < items.length - 1 } }));
  text(s, runs, x, y, w, h, { paraSpaceAfter: 10, ...o });
}

function title(s, value, color = INK) {
  text(s, value, 0.7, 0.55, 11.9, 0.75, { fontSize: 34, bold: true, color });
}

function card(s, x, y, w, h, fill = WHITE) {
  s.addShape(pptx.ShapeType.roundRect, { x, y, w, h, rectRadius: 0.12, fill: { color: fill }, line: { color: fill } });
}

// Screenshots are 1080x2340.
function phone(s, name, x, y, h, alt) {
  const w = (h * 1080) / 2340;
  s.addShape(pptx.ShapeType.rect, { x: x - 0.05, y: y - 0.05, w: w + 0.1, h: h + 0.1, fill: { color: DARK }, line: { color: DARK } });
  s.addImage({ path: path.join(__dirname, "img", `${name}.jpg`), x, y, w, h, altText: alt });
}

// 1. Title
{
  const s = newSlide(DARK);
  text(s, "itmeteam · Órleu Hack 2026", 0.8, 1.0, 7, 0.4, { fontSize: 18, color: MINT });
  text(s, "QazaqTour", 0.8, 2.0, 7.5, 1.2, { fontSize: 66, bold: true, color: WHITE });
  text(s, "Маршруты по Казахстану, которые остаются с вами без связи", 0.8, 3.45, 6.6, 1.3, { fontSize: 28, color: WHITE });
  text(s, "Android-приложение для хайкинга и экотуризма", 0.8, 5.3, 6.6, 0.4, { fontSize: 18, color: MINT });
  phone(s, "catalog", 7.9, 0.75, 6.0, "Каталог маршрутов");
  phone(s, "detail", 10.7, 0.75, 6.0, "Карточка маршрута");
}

// 2. Problem
{
  const s = newSlide();
  title(s, "В горах пропадает связь, а вместе с ней карта");
  const items = [
    ["Нет сети", "В ущельях и на дальних тропах онлайн-карты и сайты с описаниями не открываются."],
    ["Мало сведений", "Перед выходом трудно узнать, есть ли на маршруте связь, вода, туалеты и сколько стоит экосбор."],
    ["Мусор и поломки", "Турист видит проблему на тропе, но ему негде быстро отметить место."],
  ];
  items.forEach(([head, body], i) => {
    const x = 0.7 + i * 4.05;
    card(s, x, 2.0, 3.8, 3.6);
    text(s, head, x + 0.3, 2.35, 3.2, 0.5, { fontSize: 24, bold: true, color: GREEN });
    text(s, body, x + 0.3, 3.15, 3.2, 2.1, { fontSize: 19, color: MUTED });
  });
  text(s, "Для кого: туристы и хайкеры, семьи на выходных, гости страны.", 0.7, 6.25, 11.9, 0.4, { fontSize: 18 });
}

// 3. Solution
{
  const s = newSlide();
  title(s, "Что делает QazaqTour");
  const items = [
    ["Каталог", "12 встроенных маршрутов с треками и высотами, ещё места из OpenStreetMap."],
    ["Карта и навигация", "Поиск мест, построение пути, голосовые подсказки."],
    ["GPS-трекер", "Запись похода при выключенном экране и экспорт в GPX."],
    ["AI-гид", "Подбирает маршрут по запросу на вашем языке, есть локальный режим."],
  ];
  items.forEach(([head, body], i) => {
    const x = 0.7 + (i % 2) * 6.05;
    const y = 1.8 + Math.floor(i / 2) * 2.2;
    card(s, x, y, 5.85, 1.95);
    text(s, head, x + 0.35, y + 0.28, 5.2, 0.45, { fontSize: 23, bold: true, color: GREEN });
    text(s, body, x + 0.35, y + 0.9, 5.2, 0.85, { fontSize: 18, color: MUTED });
  });
  text(s, "Три языка: казахский, русский, английский. Регистрация не нужна.", 0.7, 6.4, 11.9, 0.4, { fontSize: 18 });
}

// 4. Catalog and route card
{
  const s = newSlide();
  title(s, "Выбор маршрута");
  bullets(s, [
    "Фильтры по сложности и региону, поиск по названию",
    "Дистанция, набор высоты, время пути",
    "Связь, источники воды, экосбор и предупреждения",
    "Профиль высоты, погода, фотографии и отзывы",
    "Сохранение маршрута для офлайна",
  ], 0.7, 1.9, 5.6, 4.6, { fontSize: 20 });
  phone(s, "catalog", 6.9, 1.55, 5.5, "Каталог с фильтрами");
  phone(s, "detail", 9.9, 1.55, 5.5, "Инфраструктура маршрута");
}

// 5. Map and tracker
{
  const s = newSlide();
  title(s, "На тропе");
  bullets(s, [
    "Карта MapLibre с обзорным офлайн-слоем",
    "Путь до выбранной точки и пошаговые подсказки",
    "Живой трекер: скорость, дистанция, высота, 3D-вид",
    "Фоновая запись и экспорт GPX",
    "Эко-сигнал и экран SOS с быстрым звонком",
  ], 0.7, 1.9, 5.6, 4.6, { fontSize: 20 });
  phone(s, "map", 6.9, 1.55, 5.5, "Карта с поиском");
  phone(s, "tracker", 9.9, 1.55, 5.5, "Трекер");
}

// 6. AI guide
{
  const s = newSlide();
  title(s, "AI-гид");
  text(s, "«Куда пойти с детьми на полдня?»", 0.7, 1.85, 7.8, 0.6, { fontSize: 26, bold: true, color: GREEN });
  card(s, 0.7, 2.85, 3.85, 2.9);
  text(s, "Есть ключ и интернет", 1.0, 3.15, 3.3, 0.8, { fontSize: 20, bold: true });
  text(s, "Gemini получает каталог маршрутов вместе с вопросом и отвечает на языке интерфейса.", 1.0, 4.1, 3.3, 1.5, { fontSize: 17, color: MUTED });
  card(s, 4.75, 2.85, 3.85, 2.9);
  text(s, "Нет ключа или сети", 5.05, 3.15, 3.3, 0.8, { fontSize: 20, bold: true, color: AMBER });
  text(s, "Приложение само подбирает маршрут по региону и сложности из локальной базы.", 5.05, 4.1, 3.3, 1.5, { fontSize: 17, color: MUTED });
  phone(s, "advisor", 9.6, 0.9, 6.0, "Экран AI-гида");
}

// 7. Architecture
{
  const s = newSlide();
  title(s, "Как устроено");
  const layers = [
    ["Экраны", "Jetpack Compose, Material 3, edge-to-edge"],
    ["ViewModel", "StateFlow, Coroutines, один поток данных"],
    ["Репозитории", "Правила и расчёты, зависимости через Koin"],
  ];
  layers.forEach(([head, body], i) => {
    const y = 1.75 + i * 1.3;
    card(s, 0.7, y, 6.4, 1.0);
    text(s, head, 1.0, y + 0.3, 2.0, 0.4, { fontSize: 20, bold: true, color: GREEN });
    text(s, body, 3.1, y + 0.2, 3.7, 0.65, { fontSize: 16, color: MUTED });
    if (i < layers.length - 1) {
      s.addShape(pptx.ShapeType.downArrow, { x: 3.72, y: y + 1.04, w: 0.36, h: 0.22, fill: { color: GREEN }, line: { color: GREEN } });
    }
  });
  card(s, 0.7, 5.65, 6.4, 1.0, GREEN);
  text(s, "Room и DataStore: данные на телефоне", 1.0, 5.97, 5.8, 0.4, { fontSize: 20, bold: true, color: WHITE });
  s.addShape(pptx.ShapeType.downArrow, { x: 3.72, y: 5.39, w: 0.36, h: 0.22, fill: { color: GREEN }, line: { color: GREEN } });

  text(s, "Внешние сервисы", 8.0, 1.85, 4.6, 0.4, { fontSize: 22, bold: true });
  bullets(s, [
    "Google Gemini: AI-гид",
    "Open-Meteo: погода и высоты",
    "OpenStreetMap: места и построение пути",
    "Terrarium: рельеф",
  ], 8.0, 2.55, 4.6, 2.8, { fontSize: 18 });
  text(s, "Своего сервера нет: приложение обращается к сервисам напрямую.", 8.0, 5.65, 4.6, 0.9, { fontSize: 17, color: MUTED });
}

// 8. Quality
{
  const s = newSlide();
  title(s, "Качество");
  const stats = [
    ["81", "тест в проекте: расчёты, переводы, стили карты и другое"],
    ["3", "языка интерфейса с проверкой, что строки есть во всех"],
    ["26+", "минимальный API Android (8.0), целевой API 35"],
  ];
  stats.forEach(([n, body], i) => {
    const x = 0.7 + i * 4.05;
    card(s, x, 1.9, 3.8, 3.2);
    text(s, n, x + 0.3, 2.2, 3.2, 1.1, { fontSize: 60, bold: true, color: GREEN });
    text(s, body, x + 0.3, 3.6, 3.2, 1.2, { fontSize: 18, color: MUTED });
  });
  text(s, "GitHub Actions на каждый пуш в main запускает unit-тесты, lint и сборку APK.", 0.7, 5.75, 11.9, 0.4, { fontSize: 19 });
}

// 9. Team and next steps
{
  const s = newSlide(DARK);
  title(s, "Команда itmeteam", WHITE);
  const team = [
    ["rishq", "Android-разработка: данные, карты, GPS-трекер, интеграции с API, CI"],
    ["wataee", "UI/UX: дизайн экранов, локализация, тестирование, презентация"],
  ];
  team.forEach(([name, role], i) => {
    const y = 1.8 + i * 1.85;
    card(s, 0.7, y, 5.9, 1.6);
    text(s, name, 1.0, y + 0.2, 5.3, 0.45, { fontSize: 24, bold: true, color: GREEN, hyperlink: { url: `https://github.com/${name}` } });
    text(s, role, 1.0, y + 0.75, 5.3, 0.7, { fontSize: 16, color: MUTED });
  });
  text(s, "Что дальше", 7.3, 1.8, 5.3, 0.45, { fontSize: 24, bold: true, color: MINT });
  bullets(s, [
    "Передача эко-сигналов службам нацпарков",
    "Подробные офлайн-карты по регионам",
    "Больше проверенных маршрутов",
  ], 7.3, 2.55, 5.3, 2.8, { fontSize: 19, color: WHITE });
  text(s, "github.com/rishq/QazaqTour", 0.7, 6.35, 11.9, 0.45, { fontSize: 20, color: MINT, hyperlink: { url: "https://github.com/rishq/QazaqTour" } });
}

if (process.env.LAYOUT_DUMP) fs.writeFileSync(process.env.LAYOUT_DUMP, JSON.stringify(boxes));
pptx.writeFile({ fileName: path.join(__dirname, "QazaqTour.pptx") }).then((f) => console.log("written", f));
