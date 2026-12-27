# IBhayibheli Elingcwele (Android) — isiZulu (`zu`)

Uhlelo lokusebenza lweBhayibheli elingaxhunyiwe ku-inthanethi lwe-Android (Kotlin + Jetpack Compose + SQLite FTS5) olwakhiwe nge-BibleXML.

- **Ikhodi yolimi**: `zu`
- **Iphakheji ye-Android**: `site.theholybible.zubible`
- **Igatsha le-Git**: [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu)
- **Amazwe**: iNingizimu Afrika
- **Abakhulumi**: ~28 M
- **Ukuhumusha**: IBhayibheli Elingcwele (2020)
- **Okuqukethwe**: **66 izincwadi**, **1189 izahluko**, **31 103 amavesi**
- **Iwebhusayithi**: [theholybible.site](https://theholybible.site)
- **Inqubomgomo Yobumfihlo**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Izici Eziyinhloko

- Isixhumi esibonakalayo sencwadi esilula: izindikimba ezi-4 (Auto, Iphepha `#FAF8F4`, Ukukhanya `#FFFFFF`, Ubumnyama `#141414`), usayizi wefonti `21 pt` (`14..40 pt`), amabhukhimakhi, kopisha futhi wabelane, ukugcina indawo yokufunda, ukwesekwa kwe-RTL.
- Ukusesha okusheshayo kokuqukethwe konke ungaxhunyiwe ku-inthanethi (SQLite FTS5 + BM25): inkomba eyakhiwe ngaphambili (`0 ms`), imisho eqondile, hlunga ngencwadi noma ngeTestamente.
- 100% ungaxhunyiwe ku-inthanethi futhi kuyimfihlo: **izimvume ezi-0** ku-`AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Izimpawu Zokufunda

| Uphawu | Isenzo |
|---|---|
| Swayipha umunwe o-1 kwesokunxele (`←`) | Isahluko esilandelayo |
| Swayipha umunwe o-1 kwesokudla (`→`) | Isahluko esidlule |
| Swayipha iminwe emi-2 kwesokunxele (`←`) | Incwadi elandelayo |
| Swayipha iminwe emi-2 kwesokudla (`→`) | Incwadi edlule |
| Vula / cindezela iminwe emi-2 | Khulisa / nciphisa ifonti (`14..40 pt`) |

## Ukwakha Okusheshayo (Android)

Idinga JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) kanye ne-Python 3 ene-`pillow`.

```bash
git clone -b zu --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Imephu yomhlaba (izilimi eziyi-110)

![Imephu yomhlaba (izilimi eziyi-110)](./world_coverage_110.svg)

## Zonke izilimi eziyi-110 zephrojekthi (ngamazwe)

| # | Izwe | Ulimi | Ikhodi yolimi | Abakhulumi | Izahluko / Amavesi | Igatsha | Ukuhumusha |
|---:|---|---|---|---:|---:|---|---|
| 1 | i-Afghanistan, i-Pakistan | [Isi-Pashto (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 M | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | i-Albania, i-Kosovo | [Isi-Albania (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 M | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | i-Armenia | [Isi-Armenia (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 M | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | i-Azerbaijan | [Isi-Azerbaijani (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 M | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | i-Bangladesh, i-India | [Isi-Bengali (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 M | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | i-Belarus | [Isi-Belarusian (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 M | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | i-Bosnia ne-Herzegovina | [Isi-Bosnian (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 M | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | i-Brazil, i-Portugal, i-Angola, i-Mozambique | [Isi-Portuguese (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 M | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | i-Bulgaria | [Isi-Bulgari (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 M | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | i-Cambodia | [Isi-Khmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 M | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 11 | i-China, i-Kazakhstan | [Isi-Uighur (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 M | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 12 | i-China, i-Taiwan, i-Singapore | [Isi-Chinese (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 M | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 13 | i-Congo - Kinshasa, i-Congo - Brazzaville | [Isi-Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 M | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 14 | i-Croatia, i-Bosnia ne-Herzegovina | [Isi-Croatian (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 M | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 15 | i-Czechia | [Isi-Czech (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 M | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 16 | i-Denmark, i-Greenland | [Isi-Danish (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 M | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 17 | i-Egypt, i-Saudi Arabia, i-Iraq, i-Morocco | [Isi-Arabic (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 M | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 18 | i-Eritrea, i-Ethiopia | [Isi-Tigrinya (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 M | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | i-Estonia | [Isi-Estonia (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 M | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | i-Ethiopia, i-Kenya | [Isi-Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 M | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 21 | i-Ethiopia | [Isi-Amharic (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 M | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 22 | i-Finland | [Isi-Finnish (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 M | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 23 | i-France, i-Belgium, i-Switzerland, i-Canada | [Isi-French (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 M | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 24 | i-Georgia | [Isi-Georgian (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 M | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 25 | i-Germany, i-Austria, i-Switzerland | [Isi-German (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 M | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 26 | i-Greece, i-Cyprus | [Isi-Greek (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 M | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 27 | i-Haiti | [Isi-Haitian (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 M | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 28 | i-Hungary | [Isi-Hungarian (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 M | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 29 | i-Iceland | [Isi-Icelandic (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 M | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 30 | i-Indonesia | [Isi-Indonesian (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 M | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 31 | i-Indonesia | [Isi-Javanese (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 M | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 32 | i-Indonesia | [Isi-Sundanese (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 M | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 33 | i-Iran, i-Afghanistan | [Isi-Persian (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 M | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 34 | i-Ireland | [Isi-Irish (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 M | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 35 | i-Italy, i-Switzerland | [Isi-Italian (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 M | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 36 | i-Japan | [Isi-Japanese (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 M | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 37 | i-Kazakhstan | [Isi-Kazakh (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 M | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 38 | i-Kyrgyzstan | [Isi-Kyrgyz (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 M | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 39 | i-Laos | [Isi-Lao (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 M | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 40 | i-Latvia | [Isi-Latvian (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 M | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 41 | i-Lithuania | [Isi-Lithuanian (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 M | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 42 | i-Madagascar | [Isi-Malagasy (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 M | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 43 | i-Malaysia, i-Brunei, i-Singapore | [Isi-Malay (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 M | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 44 | i-Malta | [Isi-Maltese (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 M | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 45 | i-Mongolia, i-China | [Isi-Mongolian (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 M | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 46 | i-Myanmar (Burma) | [Isi-Burmese (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 M | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 47 | i-Nepal, i-India, i-Bhutan | [Isi-Nepali (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 M | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 48 | i-Netherlands, i-Belgium, i-Suriname | [Isi-Dutch (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 M | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 49 | i-New Zealand | [Isi-Maori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 M | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 50 | i-Nigeria, i-Niger, i-Ghana | [Isi-Hausa (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 M | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 51 | i-Nigeria | [Isi-Igbo (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 M | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 52 | i-Nigeria, i-Benin, i-Togo | [Isi-Yoruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 M | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 53 | i-North Macedonia | [Isi-Macedonian (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 M | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 54 | i-Norway | [Isi-Norwegian (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 M | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 55 | i-Pakistan, i-India | [Isi-Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 M | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 56 | i-Pakistan, i-India | [Isi-Sindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 M | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 57 | i-Pakistan, i-India | [Isi-Punjabi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 M | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 58 | i-Paraguay, i-Argentina | [Isi-Guarani (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 M | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 59 | i-Peru, i-Bolivia, i-Ecuador | [Isi-Quechua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 M | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 60 | i-Philippines | [Isi-Cebuano (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 M | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 61 | i-Philippines | [Isi-Filipino (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 M | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 62 | i-Poland | [Isi-Polish (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 M | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 63 | i-Romania, i-Moldova | [Isi-Romanian (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 M | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 64 | i-Russia | [Isi-Bashkir (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 M | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 65 | i-Russia | [Isi-Chechen (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 M | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 66 | i-Russia, i-Belarus, i-Kazakhstan | [Isi-Russian (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 M | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 67 | i-Russia, i-Belarus, i-Ukraine, i-Serbia | [Isi-Church Slavic (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | yenkolo | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 68 | i-Russia | [Isi-Tatar (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 M | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 69 | i-Russia | [Isi-Chuvash (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 M | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 70 | i-Rwanda, i-Uganda, i-Congo - Kinshasa | [Isi-Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 M | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 71 | i-Serbia, i-Montenegro, i-Bosnia ne-Herzegovina | [Isi-Serbian (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 M | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 72 | i-Slovakia | [Isi-Slovak (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 M | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 73 | i-Slovenia | [Isi-Slovenian (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 M | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 74 | i-Somalia, i-Ethiopia, i-Djibouti | [Isi-Somali (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 M | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 75 | i-South Korea, i-North Korea | [Isi-Korean (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 M | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 76 | i-Spain, i-Andorra | [Isi-Catalan (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 M | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 77 | i-Spain, i-Mexico, i-Argentina, i-Colombia | [Isi-Spanish (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 M | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 78 | i-Spain, i-France | [Isi-Basque (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 M | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 79 | i-Spain | [Isi-Galicia (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 M | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 80 | i-Sri Lanka | [Isi-Sinhala (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 M | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 81 | i-Sweden, i-Finland | [Isi-Swedish (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 M | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 82 | i-Syria, i-Iraq, i-Lebanon | [Isi-Syriac (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | yenkolo | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 83 | i-Tajikistan | [Isi-Tajik (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 M | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 84 | i-Tanzania, i-Kenya, i-Uganda, i-Congo - Kinshasa | [IsiSwahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 M | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 85 | i-Thailand | [Isi-Thai (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 M | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 86 | i-Turkey, i-Iraq, i-Iran, i-Syria | [Isi-Kurdish (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 M | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 87 | i-Turkey, i-Cyprus | [Isi-Turkish (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 M | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 88 | i-Turkmenistan | [Isi-Turkmen (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 M | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 89 | i-Ukraine | [Isi-Ukrainian (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 M | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 90 | i-United Kingdom | [Isi-Welsh (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 M | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 91 | i-United Kingdom | [Isi-Scottish Gaelic (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 M | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 92 | i-United States, i-United Kingdom, i-Canada, i-Australia | [I-English (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 M | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 93 | i-Uzbekistan, i-Afghanistan | [Isi-Uzbek (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 M | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 94 | i-Vatican City | [Isi-Latin (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | yenkolo | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 95 | i-Vietnam | [Isi-Vietnamese (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 M | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 96 | iNingizimu Afrika, i-Namibia | [I-Afrikaans (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 M | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 97 | iNingizimu Afrika | [isiXhosa](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 M | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 98 | iNingizimu Afrika | **▶ isiZulu** | `zu` | ~28 M | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 99 | iZimbabwe, i-Mozambique | [IsiShona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 M | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 100 | kwa-Israel | [Isi-Hebrew (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 M | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 101 | Umhlaba wonke | [Isi-Esperanto (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 M | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 102 | i-India | [Isi-Marathi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 M | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | i-India | [Isi-Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 M | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | i-India | [Isi-Assamese (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 M | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | i-India | [Isi-Gujarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 M | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | i-India | [Isi-Odia (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 M | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | i-India, i-Sri Lanka, i-Singapore | [Isi-Tamil (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 M | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | i-India | [Isi-Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 M | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | i-India | [Isi-Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 M | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | i-India | [Isi-Malayalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 M | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
