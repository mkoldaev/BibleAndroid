# Macaafa Qulqulluu (Android) — Afaan Oromoo (`om`)

Appii Macaafa Qulqulluu interneetii malee Android irratti hojjetu (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML irraa ijaarame.

- **Koodii afaanii**: `om`
- **Paakeejii Android**: `site.theholybible.ombible`
- **Damee Git**: [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om)
- **Biyyoota**: Itoophiyaa, Keeniyaa
- **Dubbattoota**: ~40 M
- **Hiikaa**: Macaafa Qulqulluu
- **Qabiyyee**: **66 macaafota**, **1189 boqonnaalee**, **31 068 lakkoofsota**
- **Weebsaayitii**: [theholybible.site](https://theholybible.site)
- **Imaammata Dhuunfaa**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Amaloota Ijoo

- Bifa kitaabaa salphaa: teemoota 4 (Auto, Waraqaa `#FAF8F4`, Ifa `#FFFFFF`, Dukkana `#141414`), guddina qubee `21 pt` (`14..40 pt`), mallattoo fuulaa, garagalchuu fi qooduu, bakka dubbisaa kuusuu, deeggarsa RTL.
- Barbaacha barreeffama guutuu ariifataa interneetii malee (SQLite FTS5 + BM25): indeksii dursee qophaa'e (`0 ms`), hima sirrii, kitaaba ykn Kakuudhaan calaluu.
- 100% interneetii malee fi dhuunfaa: **eyyama 0** `AndroidManifest.xml` keessatti, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Sochii Qubaa Dubbisaa

| Sochii | Gocha |
|---|---|
| Quba 1 gara bitaatti harkisuu (`←`) | Boqonnaa itti aanu |
| Quba 1 gara mirgaatti harkisuu (`→`) | Boqonnaa darbe |
| Quba 2 gara bitaatti harkisuu (`←`) | Kitaaba itti aanu |
| Quba 2 gara mirgaatti harkisuu (`→`) | Kitaaba darbe |
| Quba 2 banuu / walitti qabuu | Guddina qubee guddisuu / xiqqeessuu (`14..40 pt`) |

## Ijaarsa Saffisaa (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) fi Python 3 `pillow` waliin barbaachisa.

```bash
git clone -b om --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Kaartaa addunyaa (afaanota 110)

![Kaartaa addunyaa (afaanota 110)](./world_coverage_110.svg)

## Afaanota pirojektichaa 110 hunda (akka biyyootaatti)

| # | Biyya | Afaan | Koodii afaanii | Dubbattoota | Boqonnaalee / Lakkoofsota | Damee | Hiikaa |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afghanistan, Pakistan | [پښتو](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 M | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albania, Kosovo | [Afaan Albaniyaa (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 M | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Armenia | [Հայերեն](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 M | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Azerbaijan | [Afaan Azerbaijani (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 M | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | Bangladesh, India | [Afaan Baangladeshi (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 M | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Belarus | [Afaan Belarusia (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 M | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Bosnia & Herzegovina | [Afaan Bosniyaa (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 M | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | Brazil, Portugal, Angola, Mozambique | [Afaan Porchugaal (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 M | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Bulgaria | [Afaan Bulgariya (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 M | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | Cambodia | [ភាសាខ្មែរ](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 M | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 11 | China, Kazakhstan | [ئۇيغۇرچە](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 M | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 12 | China, Taiwan, Singapore | [Chinese (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 M | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 13 | Congo - Kinshasa, Congo - Brazzaville | [Lingála](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 M | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 14 | Croatia, Bosnia & Herzegovina | [Afaan Croatian (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 M | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 15 | Czechia | [Afaan Czech (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 M | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 16 | Denmark, Greenland | [Afaan Deenmaark (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 M | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 17 | Egypt, Saudi Arabia, Iraq, Morocco | [Arabiffaa (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 M | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 18 | Eritrea, Itoophiyaa | [Afaan Tigiree (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 M | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | Estonia | [Afaan Istooniya (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 M | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | Finland | [Afaan Fiilaandi (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 M | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 21 | France, Belgium, Switzerland, Canada | [Afaan Faransaayii (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 M | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 22 | Georgia | [Afaan Georgian (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 M | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 23 | Germany, Austria, Switzerland | [Afaan Jarmanii (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 M | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 24 | Greece, Cyprus | [Afaan Giriiki (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 M | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 25 | Haiti | [Kreyòl](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 M | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 26 | Hungary | [Afaan Hangaari (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 M | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 27 | Iceland | [Ayiislandiffaa (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 M | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 28 | Idil-addunyaa | [Afaan Esperantoo (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 M | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 29 | Indonesia | [Afaan Indoneziya (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 M | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 30 | Indonesia | [Afaan Java (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 M | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 31 | Indonesia | [Afaan Sudaanii (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 M | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 32 | Iran, Afghanistan | [Afaan Persia (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 M | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 33 | Ireland | [Afaan Ayirishii (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 M | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 34 | Israel | [Afaan Hebrew (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 M | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 35 | Italy, Switzerland | [Afaan Xaaliyaani (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 M | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 36 | Itoophiyaa, Keeniyaa | **▶ Oromoo (Afaan Oromoo)** | `om` | ~40 M | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 37 | Itoophiyaa | [Afaan Sidaamaa (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 M | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 38 | Japan | [Afaan Japanii (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 M | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 39 | Kazakhstan | [Қазақша](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 M | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 40 | Kyrgyzstan | [Кыргызча](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 M | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 41 | Laos | [ພາສາລາວ](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 M | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 42 | Latvia | [Afaan Lativiyaa (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 M | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 43 | Lithuania | [Afaan Liituniyaa (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 M | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 44 | Madagascar | [Malagasy](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 M | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 45 | Malaysia, Brunei, Singapore | [Malaayiffaa (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 M | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 46 | Malta | [Afaan Maltesii (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 M | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 47 | Mongolia, China | [Монгол](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 M | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 48 | Myanmar (Burma) | [မြန်မာဘာသာ](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 M | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 49 | Nepal, India, Bhutan | [Afaan Nepalii (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 M | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 50 | Netherlands, Belgium, Suriname | [Afaan Dachii (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 M | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 51 | New Zealand | [Te Reo Māori](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 M | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 52 | Nigeria, Niger, Ghana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 M | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 53 | Nigeria | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 M | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 54 | Nigeria, Benin, Togo | [Yorùbá](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 M | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 55 | North Macedonia | [Afaan Macedooniyaa (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 M | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 56 | Norway | [Afaan Norweyii (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 M | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 57 | Pakistan, India | [Afaan Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 M | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 58 | Pakistan, India | [سنڌي](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 M | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 59 | Pakistan, India | [Afaan Punjabii (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 M | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 60 | Paraguay, Argentina | [Afaan Guarani (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 M | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 61 | Peru, Bolivia, Ecuador | [Runasimi](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 M | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 62 | Philippines | [Cebuano](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 M | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 63 | Philippines | [Afaan Filippinii (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 M | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 64 | Poland | [Afaan Polandii (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 M | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 65 | Romania, Moldova | [Afaan Romaniyaa (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 M | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 66 | Russia | [Башҡортса](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 M | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 67 | Russia | [Нохчийн](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 M | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 68 | Russia, Belarus, Kazakhstan | [Afaan Rushiyaa (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 M | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 69 | Russia, Belarus, Ukraine, Serbia | [Словѣ́ньскъ](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | amantii | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 70 | Russia | [Татарча](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 M | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 71 | Russia | [Чӑвашла](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 M | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 72 | Rwanda, Uganda, Congo - Kinshasa | [Ikinyarwanda](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 M | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 73 | Serbia, Montenegro, Bosnia & Herzegovina | [Afaan Serbiya (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 M | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 74 | Slovakia | [Afaan Slovak (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 M | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 75 | Slovenia | [Afaan Islovaniyaa (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 M | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 76 | Somalia, Itoophiyaa, Djibouti | [Soomaali](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 M | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 77 | South Africa, Namibia | [Afrikoota (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 M | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 78 | South Africa | [Afaan Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 M | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 79 | South Africa | [Afaan Zuulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 M | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 80 | South Korea, North Korea | [Afaan Korea (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 M | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 81 | Spain, Andorra | [Afaan Katalaa (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 M | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 82 | Spain, Mexico, Argentina, Colombia | [Afaan Ispeen (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 M | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 83 | Spain, France | [Afaan Baskuu (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 M | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 84 | Spain | [Afaan Galishii (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 M | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 85 | Sri Lanka | [Afaan Sinhalese (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 M | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 86 | Sweden, Finland | [Afaan Suwidiin (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 M | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 87 | Syria, Iraq, Lebanon | [ܣܘܪܝܝܐ](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | amantii | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 88 | Tajikistan | [Тоҷикӣ](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 M | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 89 | Tanzania, Keeniyaa, Uganda, Congo - Kinshasa | [Suwahilii (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 M | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 90 | Thailand | [Afaan Tayii (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 M | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 91 | Turkey, Iraq, Iran, Syria | [Kurdî](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 M | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 92 | Turkey, Cyprus | [Afaan Turkii (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 M | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 93 | Turkmenistan | [Lammii Turkii (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 M | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 94 | Ukraine | [Afaan Ukreenii (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 M | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 95 | United Kingdom | [Welishiffaa (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 M | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 96 | United Kingdom | [Scots Gaelic (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 M | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 97 | United States, United Kingdom, Canada, Australia | [Ingliffa (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 M | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 98 | Uzbekistan, Afghanistan | [Afaan Uzbek (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 M | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 99 | Vatican City | [Afaan Laatini (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | amantii | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 100 | Vietnam | [Afaan Veetinam (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 M | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 101 | Zimbabwe, Mozambique | [chiShona](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 M | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 102 | India | [Afaan Maratii (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 M | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Afaan Hindii (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 M | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [অসমীয়া](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 M | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [Afaan Gujarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 M | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [ଓଡ଼ିଆ](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 M | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Sri Lanka, Singapore | [Afaan Tamilii (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 M | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [Afaan Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 M | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [Afaan Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 M | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [Malayaalamiffaa (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 M | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
