# Biblia (Android) — Română (`ro`)

Aplicație Biblie offline pentru Android (Kotlin + Jetpack Compose + SQLite FTS5) construită din BibleXML.

- **Cod limbă**: `ro`
- **Pachet Android**: `site.theholybible.robible`
- **Ramură Git**: [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro)
- **Țări**: România, Republica Moldova
- **Vorbitori**: ~24 mil.
- **Traducere**: Dumitru Cornilescu
- **Conținut**: **66 cărți**, **1189 capitole**, **31 375 versete**
- **Site web**: [theholybible.site](https://theholybible.site)
- **Politica de confidențialitate**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Caracteristici principale

- Interfață minimalistă de carte: 4 teme (Automat, Hârtie `#FAF8F4`, Luminos `#FFFFFF`, Întunecat `#141414`), font implicit `21 pt` (`14..40 pt`), Sans-Serif / Serif, marcaje, copiere și partajare, salvarea exactă a poziției de citire, suport RTL.
- Căutare instantanee offline în tot textul (SQLite FTS5 + BM25): index preconstruit (`0 ms`), fraze exacte, prefixe, eliminarea diacriticelor, filtru după carte sau Testament.
- 100% offline și privat: **0 permisiuni** în `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Gesturi de citire

| Gest | Acțiune |
|---|---|
| Glisare cu 1 deget spre stânga (`←`) | Capitolul următor |
| Glisare cu 1 deget spre dreapta (`→`) | Capitolul anterior |
| Glisare cu 2 degete spre stânga (`←`) | Cartea următoare |
| Glisare cu 2 degete spre dreapta (`→`) | Cartea anterioară |
| Depărtare / apropiere 2 degete | Mărire / micșorare font (`14..40 pt`) |

## Compilare rapidă (Android)

Necesită JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) și Python 3 cu `pillow`.

```bash
git clone -b ro --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Harta acoperirii mondiale (110 limbi)

![Harta acoperirii mondiale (110 limbi)](./world_coverage_110.svg)

## Toate cele 110 limbi ale proiectului (grupate pe țări)

| # | Țară | Limbă | Cod limbă | Vorbitori | Capitole / Versete | Ramură | Traducere |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistan, Pakistan | [Paștună (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 mil. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Africa de Sud, Namibia | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 mil. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 3 | Africa de Sud | [Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 mil. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 4 | Africa de Sud | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 mil. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 5 | Albania, Kosovo | [Albaneză (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 mil. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 6 | Armenia | [Armeană (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 mil. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 7 | Azerbaidjan | [Azeră (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 mil. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 8 | Bangladesh, India | [Bengaleză (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 mil. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 9 | Belarus | [Belarusă (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 mil. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 10 | Bosnia și Herțegovina | [Bosniacă (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 mil. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 11 | Brazilia, Portugalia, Angola, Mozambic | [Portugheză (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 mil. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 12 | Bulgaria | [Bulgară (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 mil. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 13 | Cambodgia | [Khmeră (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 mil. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 14 | Cehia | [Cehă (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 mil. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 15 | China, Kazahstan | [Uigură (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 mil. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 16 | China, Taiwan, Singapore | [Chineză (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 mil. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 17 | Congo - Kinshasa, Congo - Brazzaville | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 mil. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 18 | Coreea de Sud, Coreea de Nord | [Coreeană (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 mil. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 19 | Croația, Bosnia și Herțegovina | [Croată (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 mil. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 20 | Danemarca, Groenlanda | [Daneză (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 mil. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 21 | Egipt, Arabia Saudită, Irak, Maroc | [Arabă (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 mil. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 22 | Eritreea, Etiopia | [Tigrină (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 mil. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 23 | Estonia | [Estonă (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 mil. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 24 | Etiopia, Kenya | [Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 mil. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 25 | Etiopia | [Amharică (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 mil. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 26 | Filipine | [Cebuană (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 mil. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 27 | Filipine | [Filipineză (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 mil. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 28 | Finlanda | [Finlandeză (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 mil. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 29 | Franța, Belgia, Elveția, Canada | [Franceză (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 mil. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 30 | Georgia | [Georgiană (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 mil. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 31 | Germania, Austria, Elveția | [Germană (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 mil. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 32 | Grecia, Cipru | [Greacă (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 mil. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 33 | Haiti | [Haitiană (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 mil. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 34 | Indonezia | [Indoneziană (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 mil. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 35 | Indonezia | [Javaneză (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 mil. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 36 | Indonezia | [Sundaneză (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 mil. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 37 | Internațional | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 mil. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 38 | Iran, Afganistan | [Persană (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 mil. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 39 | Irlanda | [Irlandeză (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 mil. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 40 | Islanda | [Islandeză (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 mil. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 41 | Israel | [Ebraică (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 mil. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 42 | Italia, Elveția | [Italiană (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 mil. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 43 | Japonia | [Japoneză (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 mil. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 44 | Kazahstan | [Kazahă (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 mil. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 45 | Kârgâzstan | [Kârgâză (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 mil. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 46 | Laos | [Laoțiană (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 mil. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 47 | Letonia | [Letonă (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 mil. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 48 | Lituania | [Lituaniană (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 mil. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 49 | Macedonia de Nord | [Macedoneană (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 mil. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 50 | Madagascar | [Malgașă (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 mil. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 51 | Malaysia, Brunei, Singapore | [Malaeză (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 mil. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 52 | Malta | [Malteză (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 mil. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 53 | Mongolia, China | [Mongolă (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 mil. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 54 | Myanmar (Birmania) | [Birmană (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 mil. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 55 | Nepal, India, Bhutan | [Nepaleză (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 mil. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 56 | Nigeria, Niger, Ghana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 mil. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 57 | Nigeria | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 mil. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 58 | Nigeria, Benin, Togo | [Yoruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 mil. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 59 | Norvegia | [Norvegiană (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 mil. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 60 | Noua Zeelandă | [Maori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 mil. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 61 | Pakistan, India | [Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 mil. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 62 | Pakistan, India | [Sindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 mil. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 63 | Pakistan, India | [Punjabi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 mil. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 64 | Paraguay, Argentina | [Guarani (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 mil. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 65 | Peru, Bolivia, Ecuador | [Quechua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 mil. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 66 | Polonia | [Poloneză (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 mil. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 67 | Regatul Unit | [Galeză (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 mil. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 68 | Regatul Unit | [Gaelică scoțiană (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 mil. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 69 | România, Republica Moldova | **▶ Română** | `ro` | ~24 mil. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 70 | Rusia | [Bașkiră (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 mil. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 71 | Rusia | [Cecenă (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 mil. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 72 | Rusia, Belarus, Kazahstan | [Rusă (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 mil. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 73 | Rusia, Belarus, Ucraina, Serbia | [Slavonă (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturgică | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 74 | Rusia | [Tătară (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 mil. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 75 | Rusia | [Ciuvașă (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 mil. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 76 | Rwanda, Uganda, Congo - Kinshasa | [Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 mil. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 77 | Serbia, Muntenegru, Bosnia și Herțegovina | [Sârbă (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 mil. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 78 | Siria, Irak, Liban | [Siriacă (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturgică | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 79 | Slovacia | [Slovacă (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 mil. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 80 | Slovenia | [Slovenă (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 mil. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 81 | Somalia, Etiopia, Djibouti | [Somaleză (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 mil. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 82 | Spania, Andorra | [Catalană (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 mil. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 83 | Spania, Mexic, Argentina, Columbia | [Spaniolă (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 mil. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 84 | Spania, Franța | [Bască (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 mil. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 85 | Spania | [Galiciană (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 mil. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 86 | Sri Lanka | [Singhaleză (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 mil. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 87 | Statele Unite ale Americii, Regatul Unit, Canada, Australia | [Engleză (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 mil. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 88 | Statul Cetății Vaticanului | [Latină (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturgică | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 89 | Suedia, Finlanda | [Suedeză (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 mil. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 90 | Tadjikistan | [Tadjică (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 mil. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 91 | Tanzania, Kenya, Uganda, Congo - Kinshasa | [Swahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 mil. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 92 | Thailanda | [Thailandeză (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 mil. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 93 | Turcia, Irak, Iran, Siria | [Kurdă (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 mil. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 94 | Turcia, Cipru | [Turcă (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 mil. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 95 | Turkmenistan | [Turkmenă (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 mil. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 96 | Ucraina | [Ucraineană (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 mil. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 97 | Ungaria | [Maghiară (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 mil. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 98 | Uzbekistan, Afganistan | [Uzbecă (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 mil. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 99 | Vietnam | [Vietnameză (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 mil. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 100 | Zimbabwe, Mozambic | [Shona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 mil. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 101 | Țările de Jos, Belgia, Suriname | [Neerlandeză (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 mil. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 102 | India | [Marathi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 mil. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 mil. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [Asameză (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 mil. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [Gujarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 mil. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [Odia (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 mil. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Sri Lanka, Singapore | [Tamilă (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 mil. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 mil. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 mil. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [Malayalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 mil. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
