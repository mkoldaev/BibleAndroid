# Ыйык Китеп (Android) — Кыргызча (`ky`)

Android үчүн офлайн Ыйык Китеп колдонмосу (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML негизинде түзүлгөн.

- **Тил коду**: `ky`
- **Android пакети**: `site.theholybible.kybible`
- **Git бутагы**: [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky)
- **Өлкөлөр**: Кыргызстан
- **Сүйлөөчүлөр**: ~5 млн
- **Котормо**: Ыйык Китеп (2004)
- **Курамы**: **66 китеп**, **1189 бөлүм**, **31 129 аят**
- **Веб-сайт**: [theholybible.site](https://theholybible.site)
- **Купуялык саясаты**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Негизги мүмкүнчүлүктөр

- Минималисттик китеп интерфейси: 4 тема (Авто, Кагаз `#FAF8F4`, Жарык `#FFFFFF`, Караңгы `#141414`), негизги шрифт `21 pt` (`14..40 pt`), кыстармалар, көчүрүү жана бөлүшүү, окуу ордун так сактоо, RTL колдоосу.
- Заматта офлайн толук тексттик издөө (SQLite FTS5 + BM25): алдын ала түзүлгөн индекс (`0 мс`), так сөз айкаштары, китеп же Осуят боюнча чыпка.
- 100% офлайн жана купуя: `AndroidManifest.xml`-де **0 уруксат**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Окуу жаңсоолору

| Жаңсоо | Аракет |
|---|---|
| 1 манжа менен солго сыдыруу (`←`) | Кийинки бөлүм |
| 1 манжа менен оңго сыдыруу (`→`) | Мурунку бөлүм |
| 2 манжа менен солго сыдыруу (`←`) | Кийинки китеп |
| 2 манжа менен оңго сыдыруу (`→`) | Мурунку китеп |
| 2 манжаны ачуу / жакындатуу | Шрифтти чоңойтуу / кичирейтүү (`14..40 pt`) |

## Тез жыйноо (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) жана `pillow` менен Python 3 талап кылынат.

```bash
git clone -b ky --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Дүйнөлүк камтуу картасы (110 тил)

![Дүйнөлүк камтуу картасы (110 тил)](./world_coverage_110.svg)

## Долбоордун бардык 110 тили (өлкөлөр боюнча)

| № | Өлкө | Тил | Тил коду | Сүйлөөчүлөр | Бөлүмдөр / Аяттар | Бутак | Котормо |
|---:|---|---|---|---:|---:|---|---|
| 1 | Азербайжан | [Азербайжанча (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 млн | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | Албания, Косово | [Албанча (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 млн | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Армения | [Армянча (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 млн | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Афганистан, Пакистан | [Пуштуча (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 млн | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | Бангладеш, Индия | [Бангладешче (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 млн | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Беларусь | [Беларусча (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 млн | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Болгария | [Болгарча (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 млн | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 8 | Босния жана Герцеговина | [Боснийче (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 млн | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 9 | Бразилия, Португалия, Ангола, Мозамбик | [Португалча (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 млн | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 10 | Ватикан | [Латынча (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | диний | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 11 | Венгрия | [Венгерче (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 млн | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 12 | Вьетнам | [Вьетнамча (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 млн | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 13 | Гаити | [Гаитиче (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 млн | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 14 | Германия, Австрия, Швейцария | [Немисче (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 млн | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 15 | Греция, Кипр | [Грекче (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 млн | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 16 | Грузия | [Грузинче (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 млн | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 17 | Дания, Гренландия | [Датча (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 млн | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 18 | Египет, Сауд Арабиясы, Ирак, Марокко | [Арабча (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 млн | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 19 | Жаңы Зеландия | [Маориче (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 млн | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 20 | Зимбабве, Мозамбик | [Шонача (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 млн | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 21 | Израиль | [Ивритче (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 млн | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 22 | Индонезия | [Индонезияча (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 млн | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 23 | Индонезия | [Жаванизче (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 млн | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 24 | Индонезия | [Сунданча (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 млн | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 25 | Иран, Афганистан | [Фарсча (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 млн | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 26 | Ирландия | [Ирландча (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 млн | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 27 | Исландия | [Исландча (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 млн | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 28 | Испания, Андорра | [Каталончо (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 млн | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 29 | Испания, Мексика, Аргентина, Колумбия | [Испанча (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 млн | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 30 | Испания, Франция | [Баскча (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 млн | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 31 | Испания | [Галисияча (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 млн | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 32 | Италия, Швейцария | [Италиянча (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 млн | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 33 | Казакстан | [Казакча (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 млн | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 34 | Камбоджа | [Кмерче (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 млн | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 35 | Конго-Киншаса, Конго-Браззавил | [Лингалача (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 млн | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 36 | Кошмо Штаттар, Улуу Британия, Канада, Австралия | [Англисче (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 млн | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 37 | Кыргызстан | **▶ Кыргызча** | `ky` | ~5 млн | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 38 | Кытай, Казакстан | [Уйгурча (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 млн | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 39 | Кытай, Тайвань, Сингапур | [Кытайча (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 млн | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 40 | Лаос | [Лаочо (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 млн | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 41 | Латвия | [Латышча (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 млн | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 42 | Литва | [Литовчо (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 млн | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 43 | Мадагаскар | [Малагасча (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 млн | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 44 | Малайзия, Бруней, Сингапур | [Малайча (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 млн | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 45 | Мальта | [Малтизче (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 млн | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 46 | Монголия, Кытай | [Монголчо (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 млн | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 47 | Мьянма (Бирма) | [Бурмача (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 млн | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 48 | Непал, Индия, Бутан | [Непалча (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 млн | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 49 | Нигерия, Нигер, Гана | [Хаусача (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 млн | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 50 | Нигерия | [Игбочо (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 млн | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 51 | Нигерия, Бенин, Того | [Йорубача (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 млн | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 52 | Нидерланд, Бельгия, Суринам | [Голландча (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 млн | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 53 | Норвегия | [Норвежче (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 млн | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 54 | Пакистан, Индия | [Урдуча (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 млн | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 55 | Пакистан, Индия | [Синдхиче (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 млн | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 56 | Пакистан, Индия | [Пунжабиче (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 млн | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 57 | Парагвай, Аргентина | [Гуараниче (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 млн | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 58 | Перу, Боливия, Эквадор | [Кечуача (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 млн | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 59 | Польша | [Полякча (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 млн | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 60 | Россия | [Башкырча (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 млн | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 61 | Россия | [Чеченче (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 млн | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 62 | Россия, Беларусь, Казакстан | [Орусча (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 млн | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 63 | Россия, Беларусь, Украина, Сербия | [Чиркөө славянча (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | диний | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 64 | Россия | [Татарча](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 млн | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 65 | Россия | [Чувашча (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 млн | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 66 | Руанда, Уганда, Конго-Киншаса | [Руандача (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 млн | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 67 | Румыния, Молдова | [Румынча (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 млн | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 68 | Сербия, Черногория, Босния жана Герцеговина | [Сербче (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 млн | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 69 | Сирия, Ирак, Ливан | [Сирияча (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | диний | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 70 | Словакия | [Словакча (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 млн | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 71 | Словения | [Словенче (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 млн | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 72 | Сомали, Эфиопия, Джибути | [Сомаличе (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 млн | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 73 | Тажикстан | [Тажикче (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 млн | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 74 | Тайланд | [Тайча (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 млн | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 75 | Танзания, Кения, Уганда, Конго-Киншаса | [Суахиличе (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 млн | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 76 | Түндүк Македония | [Македончо (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 млн | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 77 | Түркия, Ирак, Иран, Сирия | [Курдча (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 млн | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 78 | Түркия, Кипр | [Түркчө (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 млн | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 79 | Түркмөнстан | [Түркмөнчө (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 млн | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 80 | Түштүк Корея, Түндүк Корея | [Корейче (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 млн | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 81 | Түштүк-Африка Республикасы, Намибия | [Африкаанча (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 млн | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 82 | Түштүк-Африка Республикасы | [Косача (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 млн | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 83 | Түштүк-Африка Республикасы | [Зулуча (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 млн | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 84 | Украина | [Украинче (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 млн | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 85 | Улуу Британия | [Уелшче (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 млн | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 86 | Улуу Британия | [Шотладиялык гелча (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 млн | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 87 | Филиппин | [Себуанча (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 млн | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 88 | Филиппин | [Филипинче (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 млн | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 89 | Финляндия | [Финче (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 млн | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 90 | Франция, Бельгия, Швейцария, Канада | [Французча (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 млн | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 91 | Хорватия, Босния жана Герцеговина | [Хорватча (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 млн | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 92 | Чехия | [Чехче (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 млн | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 93 | Швеция, Финляндия | [Шведче (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 млн | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 94 | Шри-Ланка | [Сингалача (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 млн | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 95 | Эл аралык | [Эсперанто (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 млн | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 96 | Эритрея, Эфиопия | [Тигриниача (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 млн | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 97 | Эстония | [Эстончо (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 млн | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 98 | Эфиопия, Кения | [Оромочо (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 млн | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 99 | Эфиопия | [Амхарча (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 млн | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 100 | Япония | [Жапончо (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 млн | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 101 | Өзбекстан, Афганистан | [Өзбекче (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 млн | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 102 | Индия | [Маратиче (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 млн | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Индия | [Хиндиче (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 млн | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Индия | [Ассамча (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 млн | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Индия | [Гужаратча (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 млн | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Индия | [Орияча (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 млн | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Индия, Шри-Ланка, Сингапур | [Тамилче (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 млн | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Индия | [Телугуча (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 млн | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Индия | [Каннадача (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 млн | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Индия | [Малайаламча (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 млн | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
