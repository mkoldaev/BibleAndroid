# Библија (Android) — Македонски (`mk`)

Офлајн апликација Библија за Android (Kotlin + Jetpack Compose + SQLite FTS5), изградена од BibleXML.

- **Код на јазик**: `mk`
- **Android пакет**: `site.theholybible.mkbible`
- **Git гранка**: [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk)
- **Држави**: Северна Македонија
- **Говорници**: ~2 мил.
- **Превод**: Македонска Библија
- **Содржина**: **66 книги**, **1189 глави**, **31 373 стихови**
- **Веб-страница**: [theholybible.site](https://theholybible.site)
- **Политика за приватност**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Клучни карактеристики

- Минималистички книжен интерфејс: 4 теми (Автоматски, Хартија `#FAF8F4`, Светла `#FFFFFF`, Темна `#141414`), стандарден фонт `21 pt` (`14..40 pt`), обележувачи, копирање и споделување, точно зачувување на позицијата за читање, RTL поддршка.
- Инстант офлајн пребарување на цел текст (SQLite FTS5 + BM25): однапред изграден индекс (`0 ms`), точни фрази, префикси, филтер по книга или Завет.
- 100% офлајн и приватно: **0 дозволи** во `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Гестови за читање

| Гест | Дејство |
|---|---|
| Повлекување со 1 прст налево (`←`) | Следна глава |
| Повлекување со 1 прст надесно (`→`) | Претходна глава |
| Повлекување со 2 прста налево (`←`) | Следна книга |
| Повлекување со 2 прста надесно (`→`) | Претходна книга |
| Ширење / собирање со 2 прста | Зголемување / намалување на фонтот (`14..40 pt`) |

## Брзо градење (Android)

Потребни се JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) и Python 3 со `pillow`.

```bash
git clone -b mk --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Светска карта на опфат (110 јазици)

![Светска карта на опфат (110 јазици)](./world_coverage_110.svg)

## Сите 110 јазици на проектот (групирани по држави)

| № | Држава | Јазик | Код на јазик | Говорници | Глави / Стихови | Гранка | Превод |
|---:|---|---|---|---:|---:|---|---|
| 1 | Авганистан, Пакистан | [Паштунски (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 мил. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Азербејџан | [Азербејџански (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 мил. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | Албанија, Косово | [Албански (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 мил. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 4 | Бангладеш, Индија | [Бенгалски (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 мил. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 5 | Белорусија | [Белоруски (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 мил. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 6 | Босна и Херцеговина | [Босански (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 мил. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 7 | Бразил, Португалија, Ангола, Мозамбик | [Португалски (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 мил. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 8 | Бугарија | [Бугарски (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 мил. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 9 | Ватикан | [Латински (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | богослужбен | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 10 | Виетнам | [Виетнамски (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 мил. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 11 | Германија, Австрија, Швајцарија | [Германски (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 мил. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 12 | Грузија | [Грузиски (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 мил. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 13 | Грција, Кипар | [Грчки (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 мил. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 14 | Данска, Гренланд | [Дански (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 мил. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 15 | Египет, Саудиска Арабија, Ирак, Мароко | [Арапски (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 мил. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 16 | Еритреја, Етиопија | [Тигриња (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 мил. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 17 | Ерменија | [Ерменски (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 мил. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 18 | Естонија | [Естонски (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 мил. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 19 | Етиопија, Кенија | [Оромо (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 мил. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 20 | Етиопија | [Амхарски (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 мил. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 21 | Зимбабве, Мозамбик | [Шона (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 мил. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 22 | Израел | [Хебрејски (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 мил. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 23 | Индонезија | [Индонезиски (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 мил. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 24 | Индонезија | [Јавански (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 мил. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 25 | Индонезија | [Сундски (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 мил. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 26 | Иран, Авганистан | [Персиски (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 мил. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 27 | Ирска | [Ирски (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 мил. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 28 | Исланд | [Исландски (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 мил. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 29 | Италија, Швајцарија | [Италијански (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 мил. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 30 | Казахстан | [Казашки (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 мил. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 31 | Камбоџа | [Кмерски (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 мил. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 32 | Кина, Казахстан | [Ујгурски (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 мил. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 33 | Кина, Тајван, Сингапур | [Кинески (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 мил. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 34 | Киргистан | [Киргиски (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 мил. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 35 | Конго - Киншаса, Конго - Бразавил | [Лингала (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 мил. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 36 | Лаос | [Лаошки (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 мил. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 37 | Латвија | [Латвиски (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 мил. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 38 | Литванија | [Литвански (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 мил. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 39 | Мадагаскар | [Малгашки (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 мил. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 40 | Малезија, Брунеј, Сингапур | [Малајски (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 мил. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 41 | Малта | [Малтешки (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 мил. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 42 | Меѓународен | [Есперанто (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 мил. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 43 | Монголија, Кина | [Монголски (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 мил. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 44 | Мјанмар (Бурма) | [Бурмански (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 мил. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 45 | Непал, Индија, Бутан | [Непалски (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 мил. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 46 | Нигерија, Нигер, Гана | [Хауса (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 мил. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 47 | Нигерија | [Игбо (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 мил. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 48 | Нигерија, Бенин, Того | [Јорупски (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 мил. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 49 | Нов Зеланд | [Маорски (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 мил. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 50 | Норвешка | [Норвешки (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 мил. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 51 | Обединето Кралство | [Велшки (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 мил. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 52 | Обединето Кралство | [Шкотски гелски (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 мил. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 53 | Пакистан, Индија | [Урду (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 мил. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 54 | Пакистан, Индија | [Синди (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 мил. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 55 | Пакистан, Индија | [Пенџапски (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 мил. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 56 | Парагвај, Аргентина | [Гварански (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 мил. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 57 | Перу, Боливија, Еквадор | [Кечуански (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 мил. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 58 | Полска | [Полски (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 мил. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 59 | Романија, Молдавија | [Романски (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 мил. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 60 | Руанда, Уганда, Конго - Киншаса | [Руандски (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 мил. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 61 | Русија | [Башкирски (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 мил. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 62 | Русија | [Чеченски (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 мил. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 63 | Русија, Белорусија, Казахстан | [Руски (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 мил. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 64 | Русија, Белорусија, Украина, Србија | [Црковнословенски (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | богослужбен | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 65 | Русија | [Татарски (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 мил. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 66 | Русија | [Чувашки (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 мил. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 67 | Северна Македонија | **▶ Македонски** | `mk` | ~2 мил. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 68 | Сирија, Ирак, Либан | [Сириски (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | богослужбен | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 69 | Словачка | [Словачки (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 мил. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 70 | Словенија | [Словенечки (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 мил. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 71 | Соединети Американски Држави, Обединето Кралство, Канада, Австралија | [Англиски (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 мил. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 72 | Сомалија, Етиопија, Џибути | [Сомалиски (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 мил. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 73 | Србија, Црна Гора, Босна и Херцеговина | [Српски](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 мил. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 74 | Танзанија, Кенија, Уганда, Конго - Киншаса | [Свахили (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 мил. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 75 | Тајланд | [Тајландски (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 мил. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 76 | Таџикистан | [Таџикистански (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 мил. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 77 | Туркменистан | [Туркменски (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 мил. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 78 | Турција, Ирак, Иран, Сирија | [Курдски (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 мил. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 79 | Турција, Кипар | [Турски (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 мил. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 80 | Узбекистан, Авганистан | [Узбечки (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 мил. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 81 | Украина | [Украински (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 мил. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 82 | Унгарија | [Унгарски (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 мил. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 83 | Филипини | [Себуански (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 мил. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 84 | Филипини | [Филипински (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 мил. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 85 | Финска | [Фински (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 мил. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 86 | Франција, Белгија, Швајцарија, Канада | [Француски (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 мил. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 87 | Хаити | [Хаитски (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 мил. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 88 | Холандија, Белгија, Суринам | [Холандски (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 мил. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 89 | Хрватска, Босна и Херцеговина | [Хрватски (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 мил. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 90 | Чешка | [Чешки (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 мил. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 91 | Шведска, Финска | [Шведски (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 мил. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 92 | Шпанија, Андора | [Каталонски (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 мил. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 93 | Шпанија, Мексико, Аргентина, Колумбија | [Шпански (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 мил. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 94 | Шпанија, Франција | [Баскиски (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 мил. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 95 | Шпанија | [Галициски (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 мил. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 96 | Шри Ланка | [Синхалски (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 мил. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 97 | Јапонија | [Јапонски (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 мил. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 98 | Јужна Кореја, Северна Кореја | [Корејски (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 мил. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 99 | Јужноафриканска Република, Намибија | [Африканс (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 мил. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 100 | Јужноафриканска Република | [Коса (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 мил. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 101 | Јужноафриканска Република | [Зулу (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 мил. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 102 | Индија | [Марати (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 мил. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Индија | [Хинди (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 мил. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Индија | [Асамски (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 мил. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Индија | [Гуџарати (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 мил. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Индија | [Одија (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 мил. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Индија, Шри Ланка, Сингапур | [Тамилски (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 мил. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Индија | [Телугу (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 мил. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Индија | [Каннада (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 мил. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Индија | [Малајалски (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 мил. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
