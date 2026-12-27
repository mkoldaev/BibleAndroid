# BibleAndroid — Автономная Библия для Android на 110 языках

Единая кодовая база на **Kotlin + Jetpack Compose (Material 3)** с предсобранным полнотекстовым поиском **SQLite FTS5** (`androidx.sqlite:sqlite-bundled`) для 110 отдельных автономных приложений Библии из [mkoldaev/BibleXML](https://github.com/mkoldaev/BibleXML).

Каждый из **110 языков** оформлен в собственной готовой к сборке ветке (`git checkout <lang>`) с встроенной базой текста (`app/src/main/assets/bible.db`), нативной иконкой, настроенным `applicationId` (`site.theholybible.<lang>bible`) и локализованным `README.md` на соответствующем языке.

- **Сайт проекта**: [theholybible.site](https://theholybible.site)
- **Политика конфиденциальности**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Ключевые особенности

- **Строгий книжный минималистичный UI**:
  - 4 режима темы: **Авто** (Бумага днём / Тёмная ночью), **Бумага** (`#FAF8F4`), **Светлая** (`#FFFFFF`), **Тёмная** (`#141414`).
  - **Настройка шрифта (`Aa`)**: размер по умолчанию **`21 pt`** (обычный чистый `Sans-Serif`), плавная регулировка **`14..40 pt`** (`A−` / `A+` + слайдер + сброс), переключение **Обычный / Книжный** и межстрочного интервала (`1.4×` / `1.55×` / `1.8×`).
  - Закладки, копирование и отправка стиха со ссылкой (`Бытие 1:1`), запоминание точной позиции текста (книга, глава, стих/курсор) и шрифта при выходе.
  - Безрамочные адаптивные иконки с фоном неба и облаков ([icon_bg_sky.jpg](tools/icon_bg_sky.jpg)) и названием на родном языке.
  - Автоматическая поддержка **RTL** (арабский, иврит, фарси, урду, пушту, сирийский и др.).
- **Мгновенный офлайн полнотекстовый поиск (SQLite FTS5 + BM25)**:
  - Индекс строится заранее на этапе сборки (`0 мс` на индексацию при запуске).
  - Точные фразы в кавычках (`"да будет свет"`), префиксы (`возлюб*`), нормализация `ё → е`, снятие диакритики и огласовок (арабский *харакат*, еврейский *никуд*).
  - Для языков без пробелов (`zh`, `jap`, `ko`, `th`, `km`, `lo`, `my`) используется FTS5 **`trigram`** + автоматический fallback для коротких запросов в 1–2 иероглифа.
  - Фильтр области поиска: *Вся Библия / Ветхий Завет / Новый Завет / Текущая книга*, подсветка совпадений в списке и в тексте главы.
- **100% офлайн и приватность**: **0 разрешений** в `AndroidManifest.xml` (даже `INTERNET` не требуется), полная совместимость с требованиями Google Play (**Android 16**, `compileSdk = 36`, `targetSdk = 36`, `minSdk = 24`, 16 KB page size, Edge-to-edge, AAB).

## Жесты чтения

| Жест | Действие |
|---|---|
| 1 палец свайп **влево** (`←`) | Следующая глава |
| 1 палец свайп **вправо** (`→`) | Предыдущая глава |
| 2 пальца свайп **влево** (`←`) | Следующая книга |
| 2 пальца свайп **вправо** (`→`) | Предыдущая книга |
| 2 пальца **развести / свести** | Увеличить / уменьшить шрифт (`14..40 pt`) |

## Быстрая сборка для любого из 110 языков

Требуется JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) и Python 3 с `pillow`.

### Вариант 1 — Собрать готовую языковую ветку напрямую

```bash
git clone -b en --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

### Вариант 2 — Собрать любой язык из ветки `main`

```bash
# Собрать русскую версию (APK + AAB)
python3 tools/build_lang.py --lang ru --apk --aab

# Собрать несколько языков сразу
python3 tools/build_lang.py --lang en,uk,de,fr,es --apk --aab

# Пакетная сборка AAB + графика + 4 скриншота (headless-эмулятор)
python3 tools/batch_build_and_shots.py --limit 15
```

Готовые файлы сохраняются в `dist/<lang>/`:
- `bible-<lang>-release.aab` — пакет для Google Play
- `bible-<lang>-release.apk` — автономный APK
- `play_icon_512.png` — иконка 512×512 для карточки в Google Play
- `feature_graphic_1024x500.png` — баннер 1024×500 для карточки в Google Play

## Подписание release-сборок для Google Play

Скопируйте [.env.example](.env.example) в `.env` (файл `.env` и папка `keys/` находятся в `.gitignore` и никогда не коммитятся в git):

```dotenv
KEYSTORE_PATH=keys/bible_upload.jks
KEYSTORE_PASSWORD=your_store_password
KEY_ALIAS=bible_upload
KEY_PASSWORD=your_key_password
```

Создать новый Upload Keystore и экспортировать публичный сертификат (`keys/upload_certificate.pem`):

```bash
python3 tools/init_keystore.py
```

## Автоматическая выгрузка обновлений в Google Play (API v3)

```bash
pip install google-api-python-client google-auth

# Проверка без загрузки
python3 tools/publish_play.py --service-account play-service-account.json --lang ru,en,de --dry-run

# Загрузка в production
python3 tools/publish_play.py --service-account play-service-account.json --lang ru,en,de --track production --upload-listing
```

## Карта охвата мира (110 языков)

![Карта охвата мира (110 языков)](./world_coverage_110.svg)

## Все 110 языковых веток проекта (сгруппированы по странам)

| № | Страна | Язык | Код языка | Количество носителей | Глав / Стихов | Ветка | Канонический перевод |
|---:|---|---|---|---:|---:|---|---|
| 1 | Азербайджан | [Азербайджанский (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 млн | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | Албания, Косово | [Албанский (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 млн | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Армения | [Армянский (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 млн | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Афганистан, Пакистан | [Пушту (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 млн | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | Бангладеш, Индия | [Бенгальский (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 млн | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Беларусь | [Белорусский (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 млн | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Болгария | [Болгарский (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 млн | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 8 | Босния и Герцеговина | [Боснийский (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 млн | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 9 | Бразилия, Португалия, Ангола, Мозамбик | [Португальский (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 млн | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 10 | Ватикан | [Латинский (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | богосл. | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 11 | Великобритания | [Валлийский (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 млн | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 12 | Великобритания | [Гэльский (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 млн | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 13 | Венгрия | [Венгерский (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 млн | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 14 | Вьетнам | [Вьетнамский (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 млн | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 15 | Гаити | [Гаитянский (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 млн | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 16 | Германия, Австрия, Швейцария | [Немецкий (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 млн | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 17 | Греция, Кипр | [Греческий (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 млн | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 18 | Грузия | [Грузинский (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 млн | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 19 | Дания, Гренландия | [Датский (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 млн | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 20 | Египет, Саудовская Аравия, Ирак, Марокко | [Арабский (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 млн | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 21 | Зимбабве, Мозамбик | [Шона (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 млн | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 22 | Израиль | [Иврит (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 млн | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 23 | Индонезия | [Индонезийский (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 млн | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 24 | Индонезия | [Яванский (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 млн | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 25 | Индонезия | [Сунданский (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 млн | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 26 | Иран, Афганистан | [Персидский (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 млн | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 27 | Ирландия | [Ирландский (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 млн | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 28 | Исландия | [Исландский (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 млн | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 29 | Испания, Андорра | [Каталанский (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 млн | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 30 | Испания, Мексика, Аргентина, Колумбия | [Испанский (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 млн | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 31 | Испания, Франция | [Баскский (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 млн | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 32 | Испания | [Галисийский (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 млн | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 33 | Италия, Швейцария | [Итальянский (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 млн | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 34 | Казахстан | [Казахский (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 млн | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 35 | Камбоджа | [Кхмерский (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 млн | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 36 | Киргизия | [Киргизский (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 млн | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 37 | Китай, Казахстан | [Уйгурский (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 млн | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 38 | Китай, Тайвань, Сингапур | [Китайский (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 млн | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 39 | Конго - Киншаса, Конго - Браззавиль | [Лингала (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 млн | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 40 | Лаос | [Лаосский (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 млн | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 41 | Латвия | [Латышский (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 млн | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 42 | Литва | [Литовский (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 млн | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 43 | Мадагаскар | [Малагасийский (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 млн | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 44 | Малайзия, Бруней-Даруссалам, Сингапур | [Малайский (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 млн | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 45 | Мальта | [Мальтийский (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 млн | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 46 | Международный | [Эсперанто (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 млн | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 47 | Монголия, Китай | [Монгольский (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 млн | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 48 | Мьянма (Бирма) | [Бирманский (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 млн | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 49 | Непал, Индия, Бутан | [Непальский (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 млн | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 50 | Нигерия, Нигер, Гана | [Хауса (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 млн | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 51 | Нигерия | [Игбо (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 млн | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 52 | Нигерия, Бенин, Того | [Йоруба (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 млн | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 53 | Нидерланды, Бельгия, Суринам | [Нидерландский (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 млн | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 54 | Новая Зеландия | [Маори (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 млн | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 55 | Норвегия | [Норвежский (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 млн | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 56 | Пакистан, Индия | [Урду (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 млн | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 57 | Пакистан, Индия | [Синдхи (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 млн | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 58 | Пакистан, Индия | [Панджаби (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 млн | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 59 | Парагвай, Аргентина | [Гуарани (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 млн | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 60 | Перу, Боливия, Эквадор | [Кечуа (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 млн | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 61 | Польша | [Польский (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 млн | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 62 | Республика Корея, КНДР | [Корейский (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 млн | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 63 | Россия | [Башкирский (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 млн | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 64 | Россия | [Чеченский (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 млн | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 65 | Россия, Беларусь, Казахстан | [Русский](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 млн | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 66 | Россия, Беларусь, Украина, Сербия | [Церковнославянский (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | богосл. | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 67 | Россия | [Татарский (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 млн | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 68 | Россия | [Чувашский (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 млн | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 69 | Руанда, Уганда, Конго - Киншаса | [Киньяруанда (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 млн | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 70 | Румыния, Молдова | [Румынский (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 млн | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 71 | Северная Македония | [Македонский (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 млн | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 72 | Сербия, Черногория, Босния и Герцеговина | [Сербский (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 млн | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 73 | Сирия, Ирак, Ливан | [Сирийский (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | богосл. | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 74 | Словакия | [Словацкий (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 млн | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 75 | Словения | [Словенский (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 млн | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 76 | Соединенные Штаты, Великобритания, Канада, Австралия | [Английский (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 млн | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 77 | Сомали, Эфиопия, Джибути | [Сомали (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 млн | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 78 | Таджикистан | [Таджикский (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 млн | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 79 | Таиланд | [Тайский (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 млн | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 80 | Танзания, Кения, Уганда, Конго - Киншаса | [Суахили (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 млн | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 81 | Туркменистан | [Туркменский (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 млн | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 82 | Турция, Ирак, Иран, Сирия | [Курдский (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 млн | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 83 | Турция, Кипр | [Турецкий (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 млн | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 84 | Узбекистан, Афганистан | [Узбекский (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 млн | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 85 | Украина | [Украинский (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 млн | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 86 | Филиппины | [Себуано (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 млн | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 87 | Филиппины | [Филиппинский (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 млн | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 88 | Финляндия | [Финский (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 млн | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 89 | Франция, Бельгия, Швейцария, Канада | [Французский (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 млн | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 90 | Хорватия, Босния и Герцеговина | [Хорватский (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 млн | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 91 | Чехия | [Чешский (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 млн | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 92 | Швеция, Финляндия | [Шведский (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 млн | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 93 | Шри-Ланка | [Сингальский (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 млн | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 94 | Эритрея, Эфиопия | [Тигринья (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 млн | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 95 | Эстония | [Эстонский (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 млн | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 96 | Эфиопия, Кения | [Оромо (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 млн | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 97 | Эфиопия | [Амхарский (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 млн | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 98 | Южно-Африканская Республика, Намибия | [Африкаанс (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 млн | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 99 | Южно-Африканская Республика | [Коса (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 млн | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 100 | Южно-Африканская Республика | [Зулу (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 млн | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 101 | Япония | [Японский (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 млн | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 102 | Индия | [Маратхи (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 млн | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Индия | [Хинди (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 млн | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Индия | [Ассамский (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 млн | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Индия | [Гуджарати (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 млн | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Индия | [Ория (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 млн | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Индия, Шри-Ланка, Сингапур | [Тамильский (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 млн | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Индия | [Телугу (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 млн | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Индия | [Каннада (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 млн | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Индия | [Малаялам (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 млн | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
