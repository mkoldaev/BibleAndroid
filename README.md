# Изге Яҙма (Android) — Башҡортса (`ba`)

Android өсөн офлайн Изге Яҙма ҡушымтаһы (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML нигеҙендә йыйылған.

- **Тел коды**: `ba`
- **Android пакеты**: `site.theholybible.babible`
- **Git тармағы**: [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba)
- **Илдәр**: Россия
- **Һөйләшеүселәр**: ~1.2 млн
- **Тәржемә**: Изге Яҙма (2023)
- **Составы**: **66 китап**, **1189 бүлек**, **30 909 аят**
- **Сайт**: [theholybible.site](https://theholybible.site)
- **Конфиденциаллыҡ сәйәсәте**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Төп үҙенсәлектәр

- Минималистик китап интерфейсы: 4 тема (Авто, Ҡағыҙ `#FAF8F4`, Яҡты `#FFFFFF`, Ҡараңғы `#141414`), төп шрифт `21 pt` (`14..40 pt`), Sans-Serif / Serif, ҡыҫтырғыстар, күсереп алыу һәм уртаҡлашыу, уҡыу урынын һаҡлау, RTL ярҙамы.
- Шунда уҡ офлайн тулы текстлы эҙләү (SQLite FTS5 + BM25): алдан йыйылған индекс (`0 ms`), теүәл һүҙбәйләнештәр, префикстар, китап йәки Ғәһед буйынса фильтр.
- 100% офлайн һәм шәхси: `AndroidManifest.xml`-дә **0 рөхсәт**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Уҡыу ишаралары

| Ишара | Ғәмәл |
|---|---|
| 1 бармаҡ менән һулға (`←`) | Киләһе бүлек |
| 1 бармаҡ менән уңға (`→`) | Алдағы бүлек |
| 2 бармаҡ менән һулға (`←`) | Киләһе китап |
| 2 бармаҡ менән уңға (`→`) | Алдағы китап |
| 2 бармаҡты йәйеү / яҡынайтыу | Шрифт ҙурлығын арттырыу / кәметеү (`14..40 pt`) |

## Тиҙ йыйыу (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) һәм `pillow` менән Python 3 кәрәк.

```bash
git clone -b ba --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Донъя ҡамтыу картаһы (110 тел)

![Донъя ҡамтыу картаһы (110 тел)](./world_coverage_110.svg)

## Проекттың бөтә 110 теле (илдәр буйынса)

| № | Ил | Тел | Тел коды | Һөйләшеүселәр | Бүлектәр / Аяттар | Тармаҡ | Тәржемә |
|---:|---|---|---|---:|---:|---|---|
| 1 | Myanmar (Burma) | [Бирма (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 млн | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 2 | South Korea, Төньяк Корея | [Корея (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 млн | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 3 | Vatican City | [Латин (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ғибәҙәт | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 4 | АКШ, Берләшкән Корольлек, Канада, Австралия | [Инглиз (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 млн | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 5 | Албания, Косово | [Албан (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 млн | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 6 | Бангладеш, Индия | [Бенгали (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 млн | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 7 | Беларусь | [Белорус (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 млн | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 8 | Берләшкән Корольлек | [Уэльс (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 млн | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 9 | Берләшкән Корольлек | [Шотланд гэль (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 млн | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 10 | Болгария | [Болгар (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 млн | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 11 | Босния һәм Герцеговина | [Босния (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 млн | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 12 | Бразилия, Португалия, Ангола, Мозамбик | [Португал (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 млн | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 13 | Венгрия | [Венгр (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 млн | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 14 | Вьетнам | [Вьетнам (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 млн | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 15 | Гаити | [Гаити креол (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 млн | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 16 | Германия, Австрия, Швейцария | [Алман (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 млн | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 17 | Греция, Кипр | [Грек (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 млн | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 18 | Грузия | [Грузин (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 млн | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 19 | Дания, Гренландия | [Дания (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 млн | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 20 | Зимбабве, Мозамбик | [chiShona](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 млн | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 21 | Израиль | [Яһүд (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 млн | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 22 | Индонезия | [Индонезия (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 млн | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 23 | Индонезия | [Basa Jawa](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 млн | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 24 | Индонезия | [Basa Sunda](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 млн | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 25 | Иран, Әфганстан | [Фарсы (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 млн | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 26 | Ирландия | [Ирланд (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 млн | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 27 | Исландия | [Исланд (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 млн | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 28 | Испания, Андорра | [Каталан (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 млн | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 29 | Испания, Мексика, Аргентина, Колумбия | [Испан (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 млн | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 30 | Испания, Франция | [Баск (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 млн | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 31 | Испания | [Галисия (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 млн | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 32 | Италия, Швейцария | [Итальян (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 млн | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 33 | Казахстан | [Казакъ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 млн | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 34 | Камбоджа | [Кхмер (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 млн | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 35 | Конго (КДР), Congo - Brazzaville | [Lingála](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 млн | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 36 | Кыргызстан | [Кыргыз (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 млн | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 37 | Кытай, Казахстан | [Уйгыр (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 млн | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 38 | Кытай, Тайвань, Сингапур | [Кытай (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 млн | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 39 | Көньяк Африка, Намибия | [Африкаанс (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 млн | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 40 | Көньяк Африка | [isiXhosa](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 млн | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 41 | Көньяк Африка | [isiZulu](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 млн | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 42 | Лаос | [Лаос (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 млн | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 43 | Латвия | [Латыш (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 млн | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 44 | Литва | [Литва (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 млн | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 45 | Мадагаскар | [Малагаси (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 млн | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 46 | Малайзия, Бруней, Сингапур | [Малай (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 млн | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 47 | Мальта | [Мальта (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 млн | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 48 | Мисыр, Согуд Гарәбстаны, Гыйрак, Марокко | [Гарәп (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 млн | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 49 | Монголия, Кытай | [Монгол](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 млн | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 50 | Непал, Индия, Бутан | [Непали (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 млн | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 51 | Нигерия, Нигер, Гана | [Хауса (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 млн | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 52 | Нигерия | [Игбо (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 млн | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 53 | Нигерия, Бенин, Того | [Йоруба (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 млн | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 54 | Нидерланд, Бельгия, Суринам | [Голланд (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 млн | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 55 | Норвегия | [Norsk](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 млн | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 56 | Пакистан, Индия | [Урду (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 млн | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 57 | Пакистан, Индия | [Синдһи (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 млн | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 58 | Пакистан, Индия | [Пәнҗаби (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 млн | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 59 | Парагвай, Аргентина | [Гуарани (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 млн | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 60 | Перу, Боливия, Эквадор | [Кечуа (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 млн | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 61 | Польша | [Поляк (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 млн | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 62 | Россия | **▶ Башкорт (Башҡортса)** | `ba` | ~1.2 млн | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 63 | Россия | [Нохчийн](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 млн | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 64 | Россия, Беларусь, Казахстан | [Рус (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 млн | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 65 | Россия, Беларусь, Украина, Сербия | [Словѣ́ньскъ](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ғибәҙәт | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 66 | Россия | [Татар (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 млн | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 67 | Россия | [Чӑвашла](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 млн | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 68 | Руанда, Уганда, Конго (КДР) | [Руанда (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 млн | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 69 | Румыния, Молдова | [Румын (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 млн | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 70 | Сербия, Черногория, Босния һәм Герцеговина | [Серб (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 млн | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 71 | Словакия | [Словак (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 млн | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 72 | Словения | [Словен (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 млн | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 73 | Сомали, Эфиопия, Җибүти | [Сомали (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 млн | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 74 | Сүрия, Гыйрак, Ливан | [Сүрия (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ғибәҙәт | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 75 | Тайланд | [Тай (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 млн | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 76 | Танзания, Кения, Уганда, Конго (КДР) | [Kiswahili](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 млн | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 77 | Таҗикстан | [Таҗик (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 млн | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 78 | Төньяк Македония | [Македон (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 млн | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 79 | Төркия, Гыйрак, Иран, Сүрия | [Көрд (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 млн | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 80 | Төркия, Кипр | [Төрек (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 млн | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 81 | Төркмәнстан | [Төрекмән (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 млн | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 82 | Украина | [Украин (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 млн | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 83 | Филиппин | [Себуано (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 млн | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 84 | Филиппин | [Филиппин (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 млн | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 85 | Финляндия | [Фин (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 млн | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 86 | Франция, Бельгия, Швейцария, Канада | [Француз (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 млн | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 87 | Халыҡ-ара | [Эсперанто (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 млн | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 88 | Хорватия, Босния һәм Герцеговина | [Хорват (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 млн | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 89 | Чехия Республикасы | [Чех (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 млн | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 90 | Швеция, Финляндия | [Швед (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 млн | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 91 | Шри-Ланка | [Сингал (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 млн | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 92 | Эритрея, Эфиопия | [Тигринья (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 млн | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 93 | Эстония | [Эстон (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 млн | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 94 | Эфиопия, Кения | [Оромо (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 млн | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 95 | Эфиопия | [Амхар (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 млн | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 96 | Япония | [Япон (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 млн | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 97 | Яңа Зеландия | [Маори (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 млн | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 98 | Үзбәкстан, Әфганстан | [Үзбәк (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 млн | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 99 | Әзәрбайҗан | [Әзәрбайҗан (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 млн | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 100 | Әрмәнстан | [Әрмән (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 млн | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 101 | Әфганстан, Пакистан | [Пушту (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 млн | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 102 | Индия | [Маратхи (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 млн | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Индия | [Һинд (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 млн | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Индия | [Ассам (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 млн | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Индия | [Гуҗарати (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 млн | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Индия | [Ория (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 млн | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Индия, Шри-Ланка, Сингапур | [Тамил (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 млн | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Индия | [Телугу (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 млн | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Индия | [Каннада (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 млн | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Индия | [Малаялам (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 млн | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
