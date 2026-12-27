# Diospa Simin Qellqa (Android) — Runasimi (`qu`)

Android-paq mana internetniyuq Diospa Simin Qellqa app (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML-manta rurasqa.

- **Simi kódiqo**: `qu`
- **Android q'ipi**: `site.theholybible.qubible`
- **Git k'allma**: [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu)
- **Suyukuna**: Perú, Bolivia, Ecuador
- **Rimaqkuna**: ~8 M
- **Tikray**: Diospa Simin Qellqa (2010)
- **Kaqninkuna**: **66 liwrukuna**, **1189 kapítulukuna**, **30 871 wirsíkulukuna**
- **Web p'anqa**: [theholybible.site](https://theholybible.site)
- **Pakasqa kamachiy**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Hatun ruwaykuna

- Qillqa p'anqa hina rikch'aynin: 4 tema (Auto, Papil `#FAF8F4`, K'anchay `#FFFFFF`, Tutayaq `#141414`), qillqa sayaynin `21 pt` (`14..40 pt`), chimpukuna, qillqay hinaspa rakiy, ñawinchasqa maypi kasqanta waqaychay, RTL yanapay.
- Utqaylla mana internetniyuq maskhay (SQLite FTS5 + BM25): ñawpaqta rurasqa índice (`0 ms`), chiqap rimaykuna, qillqa utaq Testamento akllay.
- 100% mana internetniyuq: **0 permiso** `AndroidManifest.xml`-pi, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Ñawinchay kuyuykuna

| Kuyuy | Ruway |
|---|---|
| 1 ruk'anawan lluq'iman (`←`) | Qatiq uma qillqa |
| 1 ruk'anawan pañaman (`→`) | Ñawpaq uma qillqa |
| 2 ruk'anawan lluq'iman (`←`) | Qatiq qillqa |
| 2 ruk'anawan pañaman (`→`) | Ñawpaq qillqa |
| 2 ruk'anata kichay / wichq'ay | Qillqa sayayninta hatunyachiy / uchuyachiy (`14..40 pt`) |

## Utqaylla ruray (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) hinallataq `pillow`-yuq Python 3 necesitakun.

```bash
git clone -b qu --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Tiqsi muyu mapa (110 simikuna)

![Tiqsi muyu mapa (110 simikuna)](./world_coverage_110.svg)

## Llapan 110 simikuna (suyukunaman hina)

| # | Suyu | Simi | Simi kódiqo | Rimaqkuna | Kapítulukuna / Wirsíkulukuna | K'allma | Tikray |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistán, Pakistán | [Pashto Simi (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 M | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albania, Kosovo | [Albanes Simi (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 M | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Alemania, Austria, Suiza | [Aleman Simi (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 M | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 4 | Armenia | [Armenio Simi (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 M | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | Azerbaiyán | [Azerbaiyano Simi (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 M | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 6 | Bangladesh, India | [Bangla Simi (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 M | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 7 | Belarús | [Bielorruso Simi (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 M | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 8 | Bosnia y Herzegovina | [Bosnio Simi (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 M | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 9 | Brasil, Portugal, Angola, Mozambique | [Portugues Simi (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 M | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 10 | Bulgaria | [Bulgaro Simi (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 M | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 11 | Camboya | [Khmer Simi (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 M | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 12 | Chequia | [Checo Simi (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 M | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 13 | China, Kazajistán | [Uigur Simi (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 M | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 14 | China, Taiwán, Singapur | [Chino Simi (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 M | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 15 | Congo (RDC), Congo | [Lingala Simi (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 M | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 16 | Corea del Sur, Corea del Norte | [Coreano Simi (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 M | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 17 | Croacia, Bosnia y Herzegovina | [Croata Simi (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 M | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 18 | Dinamarca, Groenlandia | [Danes Simi (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 M | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 19 | Egipto, Arabia Saudí, Irak, Marruecos | [Arabe Simi (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 M | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 20 | Eritrea, Etiopía | [Tigriña Simi (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 M | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 21 | Eslovaquia | [Eslovaco Simi (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 M | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 22 | Eslovenia | [Esloveno Simi (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 M | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 23 | España, Andorra | [Catalan Simi (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 M | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 24 | España, México, Argentina, Colombia | [Español Simi (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 M | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 25 | España, Francia | [Euskera Simi (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 M | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 26 | España | [Gallego Simi (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 M | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 27 | Estados Unidos, Reino Unido, Canadá, Australia | [Ingles Simi (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 M | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 28 | Estonia | [Estonio Simi (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 M | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 29 | Etiopía, Kenia | [Oromo Simi (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 M | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 30 | Etiopía | [Amarico Simi (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 M | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 31 | Filipinas | [Cebuano Simi (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 M | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 32 | Filipinas | [Filipino Simi (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 M | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 33 | Finlandia | [Fines Simi (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 M | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 34 | Francia, Bélgica, Suiza, Canadá | [Frances Simi (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 M | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 35 | Georgia | [Georgiano Simi (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 M | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 36 | Grecia, Chipre | [Griego Simi (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 M | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 37 | Haití | [Haitiano Criollo Simi (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 M | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 38 | Hungría | [Hungaro Simi (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 M | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 39 | Indonesia | [Indonesio Simi (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 M | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 40 | Indonesia | [Javanés Simi (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 M | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 41 | Indonesia | [Sundanés Simi (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 M | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 42 | Irlanda | [Irlandes Simi (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 M | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 43 | Irán, Afganistán | [Persa Simi (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 M | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 44 | Islandia | [Islandes Simi (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 M | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 45 | Israel | [Hebreo Simi (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 M | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 46 | Italia, Suiza | [Italiano Simi (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 M | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 47 | Japón | [Japones Simi (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 M | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 48 | Kazajistán | [Kazajo Simi (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 M | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 49 | Kirguistán | [Kirghiz Simi (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 M | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 50 | Laos | [Lao Simi (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 M | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 51 | Letonia | [Leton Simi (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 M | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 52 | Lituania | [Lituano Simi (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 M | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 53 | Macedonia del Norte | [Macedonio Simi (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 M | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 54 | Madagascar | [Malgache Simi (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 M | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 55 | Malasia, Brunéi, Singapur | [Malayo Simi (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 M | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 56 | Malta | [Maltes Simi (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 M | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 57 | Mongolia, China | [Mongol Simi (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 M | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 58 | Myanmar | [Birmano Simi (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 M | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 59 | Nepal, India, Bután | [Nepali Simi (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 M | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 60 | Nigeria, Níger, Ghana | [Hausa Simi (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 M | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 61 | Nigeria | [Igbo Simi (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 M | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 62 | Nigeria, Benín, Togo | [Yoruba Simi (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 M | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 63 | Noruega | [Noruego Simi (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 M | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 64 | Nueva Zelanda | [Maori Simi (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 M | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 65 | Pakistán, India | [Urdu Simi (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 M | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 66 | Pakistán, India | [Sindhi Simi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 M | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 67 | Pakistán, India | [Punyabi Simi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 M | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 68 | Paraguay, Argentina | [Avañe'ẽ](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 M | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 69 | Países Bajos, Bélgica, Surinam | [Neerlandes Simi (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 M | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 70 | Perú, Bolivia, Ecuador | **▶ Runasimi** | `qu` | ~8 M | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 71 | Polonia | [Polaco Simi (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 M | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 72 | Reino Unido | [Gales Simi (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 M | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 73 | Reino Unido | [Gaelico Escoces Simi (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 M | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 74 | Ruanda, Uganda, Congo (RDC) | [Kinyarwanda Simi (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 M | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 75 | Rumania, Moldova | [Rumano Simi (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 M | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 76 | Rusia | [Baskir Simi (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 M | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 77 | Rusia | [Checheno Simi (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 M | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 78 | Rusia, Belarús, Kazajistán | [Ruso Simi (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 M | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 79 | Rusia, Belarús, Ucrania, Serbia | [Eslavo Eclesiástico Simi (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | iñiypaq | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 80 | Rusia | [Tartaro Simi (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 M | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 81 | Rusia | [Чӑвашла](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 M | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 82 | Santa Sede (Ciudad del Vaticano) | [Latín Simi (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | iñiypaq | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 83 | Serbia, Montenegro, Bosnia y Herzegovina | [Serbio Simi (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 M | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 84 | Siria, Irak, Líbano | [Siriaco Simi (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | iñiypaq | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 85 | Somalia, Etiopía, Yibuti | [Somali Simi (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 M | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 86 | Sri Lanka | [Cingales Simi (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 M | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 87 | Sudáfrica, Namibia | [Afrikaans Simi (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 M | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 88 | Sudáfrica | [Isixhosa Simi (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 M | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 89 | Sudáfrica | [Isizulu Simi (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 M | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 90 | Suecia, Finlandia | [Sueco Simi (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 M | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 91 | Tailandia | [Tailandes Simi (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 M | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 92 | Tanzania, Kenia, Uganda, Congo (RDC) | [Suajili Simi (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 M | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 93 | Tayikistán | [Tayiko Simi (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 M | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 94 | Tukuy pachapaq | [Esperanto Simi (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 M | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 95 | Turkmenistán | [Turcomano Simi (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 M | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 96 | Turquía, Irak, Irán, Siria | [Kurdo Simi (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 M | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 97 | Turquía, Chipre | [Turco Simi (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 M | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 98 | Ucrania | [Ucraniano Simi (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 M | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 99 | Uzbekistán, Afganistán | [Uzbeko Simi (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 M | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 100 | Vietnam | [Vietnamita Simi (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 M | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 101 | Zimbabue, Mozambique | [Shona Simi (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 M | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 102 | India | [Marathi Simi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 M | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Hindi Simi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 M | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [Asames Simi (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 M | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [Gujarati Simi (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 M | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [Odia Simi (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 M | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Sri Lanka, Singapur | [Tamil Simi (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 M | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [Telugu Simi (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 M | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [Kannada Simi (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 M | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [Malayalam Simi (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 M | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
