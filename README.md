# Библија (Android) — Српски (`sr`)

Офлајн апликација Библија за Android (Kotlin + Jetpack Compose + SQLite FTS5), изграђена из BibleXML.

- **Код језика**: `sr`
- **Android пакет**: `site.theholybible.srbible`
- **Git грана**: [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr)
- **Државе**: Србија, Црна Гора, Босна и Херцеговина
- **Говорници**: ~9 мил.
- **Превод**: Даничић–Караџић
- **Садржај**: **66 књига**, **1189 глава**, **31 375 стихова**
- **Веб-сајт**: [theholybible.site](https://theholybible.site)
- **Политика приватности**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Кључне карактеристике

- Минималистички књижни интерфејс: 4 теме (Ауто, Папир `#FAF8F4`, Светла `#FFFFFF`, Тамна `#141414`), подразумевани фонт `21 pt` (`14..40 pt`), Sans-Serif / Serif, обележивачи, копирање и дељење, тачно памћење позиције читања, RTL подршка.
- Тренутна офлајн претрага целог текста (SQLite FTS5 + BM25): унапред изграђен индекс (`0 ms`), тачне фразе, префикси, филтер по књизи или Завету.
- 100% офлајн и приватно: **0 дозвола** у `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Гестови читања

| Гест | Радња |
|---|---|
| Превлачење 1 прстом улево (`←`) | Следећа глава |
| Превлачење 1 прстом удесно (`→`) | Претходна глава |
| Превлачење 2 прста улево (`←`) | Следећа књига |
| Превлачење 2 прста удесно (`→`) | Претходна књига |
| Ширење / скупљање 2 прста | Повећање / смањење фонта (`14..40 pt`) |

## Брза изградња (Android)

Захтева JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) и Python 3 са `pillow`.

```bash
git clone -b sr --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Светска карта покривености (110 језика)

![Светска карта покривености (110 језика)](./world_coverage_110.svg)

## Свих 110 језика пројекта (груписано по државама)

| № | Држава | Језик | Код језика | Говорници | Главе / Стихови | Грана | Превод |
|---:|---|---|---|---:|---:|---|---|
| 1 | Авганистан, Пакистан | [Паштунски (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 мил. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Азербејџан | [Азербејџански (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 мил. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | Албанија, Косово | [Албански (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 мил. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 4 | Бангладеш, Индија | [Бенгалски (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 мил. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 5 | Белорусија | [Белоруски (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 мил. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 6 | Босна и Херцеговина | [Босански (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 мил. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 7 | Бразил, Португалија, Ангола, Мозамбик | [Португалски (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 мил. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 8 | Бугарска | [Бугарски (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 мил. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 9 | Ватикан | [Латински (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | богослужбени | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 10 | Вијетнам | [Вијетнамски (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 мил. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 11 | Грузија | [Грузијски (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 мил. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 12 | Грчка, Кипар | [Грчки (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 мил. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 13 | Данска, Гренланд | [Дански (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 мил. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 14 | Египат, Саудијска Арабија, Ирак, Мароко | [Арапски (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 мил. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 15 | Еритреја, Етиопија | [Тигриња (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 мил. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 16 | Естонија | [Естонски (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 мил. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 17 | Етиопија, Кенија | [Оромо (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 мил. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 18 | Етиопија | [Амхарски (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 мил. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 19 | Зимбабве, Мозамбик | [Шона (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 мил. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 20 | Израел | [Хебрејски (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 мил. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 21 | Индонезија | [Индонежански (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 мил. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 22 | Индонезија | [Јавански (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 мил. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 23 | Индонезија | [Сундански (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 мил. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 24 | Иран, Авганистан | [Персијски (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 мил. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 25 | Ирска | [Ирски (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 мил. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 26 | Исланд | [Исландски (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 мил. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 27 | Италија, Швајцарска | [Италијански (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 мил. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 28 | Казахстан | [Казашки (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 мил. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 29 | Камбоџа | [Кмерски (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 мил. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 30 | Кина, Казахстан | [Ујгурски (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 мил. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 31 | Кина, Тајван, Сингапур | [Кинески (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 мил. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 32 | Киргистан | [Киргиски (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 мил. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 33 | Конго - Киншаса, Конго - Бразавил | [Лингала (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 мил. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 34 | Лаос | [Лаоски (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 мил. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 35 | Летонија | [Летонски (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 мил. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 36 | Литванија | [Литвански (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 мил. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 37 | Мадагаскар | [Малгашки (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 мил. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 38 | Малезија, Брунеј, Сингапур | [Малајски (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 мил. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 39 | Малта | [Малтешки (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 мил. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 40 | Мађарска | [Мађарски (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 мил. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 41 | Међународни | [Есперанто (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 мил. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 42 | Мијанмар (Бурма) | [Бурмански (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 мил. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 43 | Монголија, Кина | [Монголски (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 мил. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 44 | Немачка, Аустрија, Швајцарска | [Немачки (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 мил. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 45 | Непал, Индија, Бутан | [Непалски (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 мил. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 46 | Нигерија, Нигер, Гана | [Хауса (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 мил. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 47 | Нигерија | [Игбо (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 мил. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 48 | Нигерија, Бенин, Того | [Јоруба (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 мил. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 49 | Нови Зеланд | [Маорски (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 мил. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 50 | Норвешка | [Норвешки (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 мил. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 51 | Пакистан, Индија | [Урду (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 мил. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 52 | Пакистан, Индија | [Синди (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 мил. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 53 | Пакистан, Индија | [Пенџапски (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 мил. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 54 | Парагвај, Аргентина | [Гварани (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 мил. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 55 | Перу, Боливија, Еквадор | [Кечуа (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 мил. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 56 | Пољска | [Пољски (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 мил. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 57 | Руанда, Уганда, Конго - Киншаса | [Кињаруанда (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 мил. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 58 | Румунија, Молдавија | [Румунски (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 мил. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 59 | Русија | [Башкирски (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 мил. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 60 | Русија | [Чеченски (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 мил. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 61 | Русија, Белорусија, Казахстан | [Руски (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 мил. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 62 | Русија, Белорусија, Украјина, Србија | [Црквенословенски (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | богослужбени | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 63 | Русија | [Татарски (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 мил. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 64 | Русија | [Чувашки (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 мил. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 65 | Северна Македонија | [Македонски](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 мил. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 66 | Сирија, Ирак, Либан | [Сиријски (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | богослужбени | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 67 | Словачка | [Словачки (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 мил. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 68 | Словенија | [Словеначки (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 мил. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 69 | Сомалија, Етиопија, Џибути | [Сомалски (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 мил. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 70 | Србија, Црна Гора, Босна и Херцеговина | **▶ Српски** | `sr` | ~9 мил. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 71 | Сједињене Државе, Уједињено Краљевство, Канада, Аустралија | [Енглески (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 мил. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 72 | Танзанија, Кенија, Уганда, Конго - Киншаса | [Свахили (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 мил. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 73 | Тајланд | [Тајски (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 мил. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 74 | Таџикистан | [Таџички (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 мил. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 75 | Туркменистан | [Туркменски (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 мил. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 76 | Турска, Ирак, Иран, Сирија | [Курдски (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 мил. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 77 | Турска, Кипар | [Турски (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 мил. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 78 | Узбекистан, Авганистан | [Узбечки (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 мил. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 79 | Украјина | [Украјински (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 мил. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 80 | Уједињено Краљевство | [Велшки (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 мил. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 81 | Уједињено Краљевство | [Шкотски гелски (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 мил. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 82 | Филипини | [Себуански (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 мил. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 83 | Филипини | [Филипински (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 мил. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 84 | Финска | [Фински (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 мил. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 85 | Француска, Белгија, Швајцарска, Канада | [Француски (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 мил. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 86 | Хаити | [Хаићански (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 мил. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 87 | Холандија, Белгија, Суринам | [Холандски (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 мил. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 88 | Хрватска, Босна и Херцеговина | [Хрватски (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 мил. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 89 | Чешка | [Чешки (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 мил. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 90 | Шведска, Финска | [Шведски (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 мил. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 91 | Шпанија, Андора | [Каталонски (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 мил. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 92 | Шпанија, Мексико, Аргентина, Колумбија | [Шпански (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 мил. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 93 | Шпанија, Француска | [Баскијски (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 мил. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 94 | Шпанија | [Галицијски (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 мил. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 95 | Шри Ланка | [Синхалешки (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 мил. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 96 | Јапан | [Јапански (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 мил. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 97 | Јерменија | [Јерменски (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 мил. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 98 | Јужна Кореја, Северна Кореја | [Корејски (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 мил. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 99 | Јужноафричка Република, Намибија | [Африканс (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 мил. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 100 | Јужноафричка Република | [Коса (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 мил. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 101 | Јужноафричка Република | [Зулу (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 мил. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 102 | Индија | [Марати (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 мил. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Индија | [Хинди (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 мил. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Индија | [Асамски (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 мил. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Индија | [Гуџарати (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 мил. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Индија | [Одија (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 мил. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Индија, Шри Ланка, Сингапур | [Тамилски (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 мил. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Индија | [Телугу (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 мил. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Индија | [Канада (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 мил. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Индија | [Малајалам (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 мил. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
