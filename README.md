# Bibliya (Android) — Cebuano (`ceb`)

Offline nga Bibliya app para sa Android (Kotlin + Jetpack Compose + SQLite FTS5) gikan sa BibleXML.

- **Kodigo sa pinulongan**: `ceb`
- **Android package**: `site.theholybible.cebbible`
- **Git branch**: [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb)
- **Mga nasud**: Pilipinas
- **Mga mamumulong**: ~25 M
- **Hubad**: Ang Biblia (PBS)
- **Sulod**: **66 ka libro**, **1189 ka kapitulo**, **31 102 ka bersikulo**
- **Website**: [theholybible.site](https://theholybible.site)
- **Polisiya sa Pagkapribado**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Mga Pangunang Bahin

- Minimalist nga disenyo sa libro: 4 ka tema (Auto, Papel `#FAF8F4`, Hayag `#FFFFFF`, Ngitngit `#141414`), default nga font `21 pt` (`14..40 pt`), Sans-Serif / Serif, mga bookmark, kopya ug pagpaambit, pagtipig sa eksaktong posisyon sa pagbasa, suporta sa RTL.
- Dali nga offline nga pagpangita sa tibuok teksto (SQLite FTS5 + BM25): prebuilt nga index (`0 ms`), eksaktong mga pulong, prefix, filter sa libro o Tugon.
- 100% offline ug pribado: **0 ka permiso** sa `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Mga Lihok sa Pagbasa

| Lihok | Aksyon |
|---|---|
| 1 ka tudlo swipe pawala (`←`) | Sunod nga kapitulo |
| 1 ka tudlo swipe patuo (`→`) | Miaging kapitulo |
| 2 ka tudlo swipe pawala (`←`) | Sunod nga libro |
| 2 ka tudlo swipe patuo (`→`) | Miaging libro |
| 2 ka tudlo pagbuka / pagpiit | Pagpadako / pagpagamay sa font (`14..40 pt`) |

## Dali nga Paghimo (Android)

Nagkinahanglan og JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ug Python 3 nga may `pillow`.

```bash
git clone -b ceb --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Mapa sa tibuok kalibotan (110 ka pinulongan)

![Mapa sa tibuok kalibotan (110 ka pinulongan)](./world_coverage_110.svg)

## Tanan nga 110 ka pinulongan (gigrupo pinaagi sa nasud)

| # | Nasud | Pinulongan | Kodigo sa pinulongan | Mga mamumulong | Kapitulo / Bersikulo | Branch | Hubad |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afghanistan, Pakistan | [پښتو](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 M | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albania, Kosovo | [Shqip](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 M | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Alemanya, Austria, Switzerland | [Aleman (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 M | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 4 | Armenia | [Հայերեն](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 M | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | Azerbaijan | [Azərbaycan](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 M | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 6 | Bangladesh, India | [Bangla (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 M | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 7 | Belarus | [Беларуская](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 M | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 8 | Bosnia & Herzegovina | [Bosanski](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 M | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 9 | Brazil, Portugal, Angola, Mozambique | [Portuguese (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 M | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 10 | Bulgaria | [Български](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 M | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 11 | Cambodia | [ភាសាខ្មែរ](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 M | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 12 | Congo - Kinshasa, Congo - Brazzaville | [Lingála](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 M | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 13 | Croatia, Bosnia & Herzegovina | [Hrvatski](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 M | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 14 | Czechia | [Čeština](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 M | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 15 | Denmark, Greenland | [Dansk](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 M | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 16 | Egypt, Saudi Arabia, Iraq, Morocco | [Arabic (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 M | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 17 | Eritrea, Ethiopia | [ትግርኛ](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 M | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 18 | Espanya, Andorra | [Català](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 M | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 19 | Espanya, Mexico, Argentina, Colombia | [Espanyol (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 M | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 20 | Espanya, Pransya | [Euskara](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 M | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 21 | Espanya | [Galego](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 M | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 22 | Estados Unidos, United Kingdom, Canada, Australia | [Ingles (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 M | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 23 | Estonia | [Eesti](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 M | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 24 | Ethiopia, Kenya | [Afaan Oromoo](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 M | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 25 | Ethiopia | [አማርኛ](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 M | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 26 | Finland | [Suomi](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 M | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 27 | Georgia | [ქართული](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 M | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 28 | Greece, Cyprus | [Ελληνικά](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 M | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 29 | Haiti | [Kreyòl](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 M | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 30 | Hungary | [Magyar](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 M | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 31 | Iceland | [Íslenska](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 M | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 32 | Indonesia | [Indonesian (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 M | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 33 | Indonesia | [Basa Jawa](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 M | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 34 | Indonesia | [Basa Sunda](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 M | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 35 | Internasyonal | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 M | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 36 | Iran, Afghanistan | [فارسی](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 M | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 37 | Ireland | [Gaeilge](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 M | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 38 | Israel | [עברית](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 M | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 39 | Italya, Switzerland | [Italiano](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 M | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 40 | Japan | [Hinapon (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 M | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 41 | Kazakhstan | [Қазақша](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 M | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 42 | Kyrgyzstan | [Кыргызча](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 M | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 43 | Laos | [ພາສາລາວ](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 M | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 44 | Latvia | [Latviešu](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 M | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 45 | Lithuania | [Lietuvių](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 M | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 46 | Madagascar | [Malagasy](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 M | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 47 | Malaysia, Brunei, Singapore | [Bahasa Melayu](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 M | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 48 | Malta | [Malti](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 M | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 49 | Mongolia, Tsina | [Монгол](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 M | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 50 | Myanmar (Burma) | [မြန်မာဘာသာ](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 M | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 51 | Nepal, India, Bhutan | [नेपाली](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 M | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 52 | Netherlands, Belgium, Suriname | [Dutch (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 M | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 53 | New Zealand | [Te Reo Māori](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 M | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 54 | Nigeria, Niger, Ghana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 M | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 55 | Nigeria | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 M | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 56 | Nigeria, Benin, Togo | [Yorùbá](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 M | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 57 | North Macedonia | [Македонски](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 M | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 58 | Norway | [Norsk](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 M | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 59 | Pakistan, India | [اردو](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 M | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 60 | Pakistan, India | [سنڌي](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 M | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 61 | Pakistan, India | [ਪੰਜਾਬੀ](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 M | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 62 | Paraguay, Argentina | [Avañe'ẽ](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 M | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 63 | Peru, Bolivia, Ecuador | [Runasimi](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 M | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 64 | Pilipinas | **▶ Binisaya (Cebuano)** | `ceb` | ~25 M | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 65 | Pilipinas | [Tagalog](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 M | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 66 | Poland | [Polish (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 M | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 67 | Pransya, Belgium, Switzerland, Canada | [Pranses (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 M | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 68 | Romania, Moldova | [Română](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 M | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 69 | Russia | [Башҡортса](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 M | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 70 | Russia | [Нохчийн](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 M | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 71 | Russia, Belarus, Kazakhstan | [Ruso (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 M | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 72 | Russia, Belarus, Ukraine, Serbia | [Словѣ́ньскъ](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturhiko | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 73 | Russia | [Татарча](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 M | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 74 | Russia | [Чӑвашла](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 M | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 75 | Rwanda, Uganda, Congo - Kinshasa | [Ikinyarwanda](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 M | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 76 | Serbia, Montenegro, Bosnia & Herzegovina | [Српски](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 M | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 77 | Slovakia | [Slovenčina](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 M | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 78 | Slovenia | [Slovenščina](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 M | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 79 | Somalia, Ethiopia, Djibouti | [Soomaali](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 M | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 80 | South Africa, Namibia | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 M | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 81 | South Africa | [isiXhosa](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 M | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 82 | South Africa | [isiZulu](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 M | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 83 | South Korea, North Korea | [Korean (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 M | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 84 | Sri Lanka | [සිංහල](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 M | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 85 | Sweden, Finland | [Svenska](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 M | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 86 | Syria, Iraq, Lebanon | [ܣܘܪܝܝܐ](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturhiko | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 87 | Tajikistan | [Тоҷикӣ](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 M | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 88 | Tanzania, Kenya, Uganda, Congo - Kinshasa | [Kiswahili](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 M | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 89 | Thailand | [Thai (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 M | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 90 | Tsina, Kazakhstan | [ئۇيغۇرچە](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 M | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 91 | Tsina, Taiwan, Singapore | [Inintsik (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 M | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 92 | Turkey, Iraq, Iran, Syria | [Kurdî](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 M | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 93 | Turkey, Cyprus | [Turkish (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 M | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 94 | Turkmenistan | [Türkmençe](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 M | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 95 | Ukraine | [Українська](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 M | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 96 | United Kingdom | [Cymraeg](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 M | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 97 | United Kingdom | [Gàidhlig](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 M | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 98 | Uzbekistan, Afghanistan | [Oʻzbekcha](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 M | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 99 | Vatican City | [Latina](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturhiko | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 100 | Vietnam | [Tiếng Việt](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 M | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 101 | Zimbabwe, Mozambique | [chiShona](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 M | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 102 | India | [मराठी](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 M | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 M | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [অসমীয়া](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 M | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [ગુજરાતી](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 M | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [ଓଡ଼ିଆ](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 M | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Sri Lanka, Singapore | [தமிழ்](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 M | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [తెలుగు](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 M | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [ಕನ್ನಡ](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 M | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [മലയാളം](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 M | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
