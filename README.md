# Bibel (Android) — Deutsch (`de`)

Offline-Bibel-App für Android (Kotlin + Jetpack Compose + SQLite FTS5) auf Basis von BibleXML.

- **Sprachcode**: `de`
- **Android-Paket**: `site.theholybible.debible`
- **Git-Branch**: [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de)
- **Länder**: Deutschland, Österreich, Schweiz
- **Sprecher**: ~130 Mio.
- **Übersetzung**: Lutherbibel
- **Inhalt**: **66 Bücher**, **1189 Kapitel**, **31 077 Verse**
- **Website**: [theholybible.site](https://theholybible.site)
- **Datenschutzerklärung**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Hauptfunktionen

- Minimalistische Buch-Oberfläche: 4 Designs (Auto, Papier `#FAF8F4`, Hell `#FFFFFF`, Dunkel `#141414`), Standardschrift `21 pt` (`14..40 pt`), Sans-Serif / Serif, Lesezeichen, Kopieren & Teilen, exaktes Speichern der Leseposition, RTL-Unterstützung.
- Sofortige Offline-Volltextsuche (SQLite FTS5 + BM25): vorgefertigter Index (`0 ms`), exakte Phrasen, Präfixe, Diakritika-Normalisierung, Filter nach Buch oder Testament.
- 100% offline & privat: **0 Berechtigungen** in `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB Page Size, Edge-to-Edge, AAB.

## Lesegesten

| Geste | Aktion |
|---|---|
| 1 Finger nach links wischen (`←`) | Nächstes Kapitel |
| 1 Finger nach rechts wischen (`→`) | Vorheriges Kapitel |
| 2 Finger nach links wischen (`←`) | Nächstes Buch |
| 2 Finger nach rechts wischen (`→`) | Vorheriges Buch |
| 2 Finger auseinander / zusammen | Schriftgröße vergrößern / verkleinern (`14..40 pt`) |

## Schneller Build (Android)

Erfordert JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) und Python 3 mit `pillow`.

```bash
git clone -b de --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Weltkarte der Sprachabdeckung (110 Sprachen)

![Weltkarte der Sprachabdeckung (110 Sprachen)](./world_coverage_110.svg)

## Alle 110 Sprachen des Projekts (nach Ländern gruppiert)

| # | Land | Sprache | Sprachcode | Sprecher | Kapitel / Verse | Branch | Übersetzung |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afghanistan, Pakistan | [Paschtu (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 Mio. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albanien, Kosovo | [Albanisch (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 Mio. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Armenien | [Armenisch (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 Mio. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Aserbaidschan | [Aserbaidschanisch (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 Mio. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | Bangladesch, Indien | [Bengalisch (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 Mio. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Belarus | [Belarussisch (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 Mio. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Bosnien und Herzegowina | [Bosnisch (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 Mio. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | Brasilien, Portugal, Angola, Mosambik | [Portugiesisch (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 Mio. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Bulgarien | [Bulgarisch (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 Mio. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | China, Kasachstan | [Uigurisch (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 Mio. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 11 | China, Taiwan, Singapur | [Chinesisch (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 Mio. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 12 | Deutschland, Österreich, Schweiz | **▶ Deutsch** | `de` | ~130 Mio. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 13 | Dänemark, Grönland | [Dänisch (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 Mio. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 14 | Eritrea, Äthiopien | [Tigrinya (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 Mio. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 15 | Estland | [Estnisch (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 Mio. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 16 | Finnland | [Finnisch (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 Mio. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 17 | Frankreich, Belgien, Schweiz, Kanada | [Französisch (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 Mio. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 18 | Georgien | [Georgisch (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 Mio. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 19 | Griechenland, Zypern | [Griechisch (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 Mio. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 20 | Haiti | [Haiti-Kreolisch (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 Mio. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 21 | Indonesien | [Indonesisch (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 Mio. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 22 | Indonesien | [Javanisch (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 Mio. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 23 | Indonesien | [Sundanesisch (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 Mio. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 24 | International | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 Mio. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 25 | Iran, Afghanistan | [Persisch (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 Mio. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 26 | Irland | [Irisch (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 Mio. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 27 | Island | [Isländisch (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 Mio. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 28 | Israel | [Hebräisch (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 Mio. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 29 | Italien, Schweiz | [Italienisch (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 Mio. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 30 | Japan | [Japanisch (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 Mio. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 31 | Kambodscha | [Khmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 Mio. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 32 | Kasachstan | [Kasachisch (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 Mio. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 33 | Kirgisistan | [Kirgisisch (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 Mio. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 34 | Kongo-Kinshasa, Kongo-Brazzaville | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 Mio. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 35 | Kroatien, Bosnien und Herzegowina | [Kroatisch (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 Mio. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 36 | Laos | [Laotisch (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 Mio. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 37 | Lettland | [Lettisch (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 Mio. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 38 | Litauen | [Litauisch (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 Mio. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 39 | Madagaskar | [Malagasy](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 Mio. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 40 | Malaysia, Brunei Darussalam, Singapur | [Malaiisch (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 Mio. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 41 | Malta | [Maltesisch (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 Mio. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 42 | Mongolei, China | [Mongolisch (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 Mio. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 43 | Myanmar | [Birmanisch (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 Mio. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 44 | Nepal, Indien, Bhutan | [Nepalesisch (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 Mio. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 45 | Neuseeland | [Māori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 Mio. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 46 | Niederlande, Belgien, Suriname | [Niederländisch (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 Mio. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 47 | Nigeria, Niger, Ghana | [Haussa (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 Mio. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 48 | Nigeria | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 Mio. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 49 | Nigeria, Benin, Togo | [Yoruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 Mio. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 50 | Nordmazedonien | [Mazedonisch (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 Mio. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 51 | Norwegen | [Norwegisch (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 Mio. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 52 | Pakistan, Indien | [Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 Mio. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 53 | Pakistan, Indien | [Sindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 Mio. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 54 | Pakistan, Indien | [Punjabi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 Mio. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 55 | Paraguay, Argentinien | [Guaraní (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 Mio. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 56 | Peru, Bolivien, Ecuador | [Quechua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 Mio. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 57 | Philippinen | [Cebuano](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 Mio. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 58 | Philippinen | [Filipino (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 Mio. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 59 | Polen | [Polnisch (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 Mio. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 60 | Ruanda, Uganda, Kongo-Kinshasa | [Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 Mio. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 61 | Rumänien, Republik Moldau | [Rumänisch (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 Mio. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 62 | Russland | [Baschkirisch (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 Mio. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 63 | Russland | [Tschetschenisch (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 Mio. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 64 | Russland, Belarus, Kasachstan | [Russisch (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 Mio. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 65 | Russland, Belarus, Ukraine, Serbien | [Kirchenslawisch (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturgisch | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 66 | Russland | [Tatarisch (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 Mio. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 67 | Russland | [Tschuwaschisch (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 Mio. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 68 | Schweden, Finnland | [Schwedisch (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 Mio. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 69 | Serbien, Montenegro, Bosnien und Herzegowina | [Serbisch (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 Mio. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 70 | Simbabwe, Mosambik | [Shona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 Mio. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 71 | Slowakei | [Slowakisch (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 Mio. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 72 | Slowenien | [Slowenisch (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 Mio. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 73 | Somalia, Äthiopien, Dschibuti | [Somali (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 Mio. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 74 | Spanien, Andorra | [Katalanisch (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 Mio. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 75 | Spanien, Mexiko, Argentinien, Kolumbien | [Spanisch (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 Mio. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 76 | Spanien, Frankreich | [Baskisch (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 Mio. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 77 | Spanien | [Galicisch (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 Mio. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 78 | Sri Lanka | [Singhalesisch (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 Mio. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 79 | Syrien, Irak, Libanon | [Syrisch (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturgisch | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 80 | Südafrika, Namibia | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 Mio. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 81 | Südafrika | [Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 Mio. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 82 | Südafrika | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 Mio. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 83 | Südkorea, Nordkorea | [Koreanisch (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 Mio. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 84 | Tadschikistan | [Tadschikisch (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 Mio. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 85 | Tansania, Kenia, Uganda, Kongo-Kinshasa | [Suaheli (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 Mio. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 86 | Thailand | [Thailändisch (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 Mio. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 87 | Tschechien | [Tschechisch (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 Mio. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 88 | Turkmenistan | [Turkmenisch (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 Mio. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 89 | Türkei, Irak, Iran, Syrien | [Kurdisch (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 Mio. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 90 | Türkei, Zypern | [Türkisch (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 Mio. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 91 | Ukraine | [Ukrainisch (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 Mio. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 92 | Ungarn | [Ungarisch (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 Mio. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 93 | Usbekistan, Afghanistan | [Usbekisch (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 Mio. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 94 | Vatikanstadt | [Latein (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturgisch | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 95 | Vereinigte Staaten, Vereinigtes Königreich, Kanada, Australien | [Englisch (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 Mio. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 96 | Vereinigtes Königreich | [Walisisch (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 Mio. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 97 | Vereinigtes Königreich | [Gälisch (Schottland) (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 Mio. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 98 | Vietnam | [Vietnamesisch (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 Mio. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 99 | Ägypten, Saudi-Arabien, Irak, Marokko | [Arabisch (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 Mio. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 100 | Äthiopien, Kenia | [Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 Mio. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 101 | Äthiopien | [Amharisch (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 Mio. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 102 | Indien | [Marathi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 Mio. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Indien | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 Mio. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Indien | [Assamesisch (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 Mio. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Indien | [Gujarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 Mio. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Indien | [Oriya (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 Mio. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Indien, Sri Lanka, Singapur | [Tamil (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 Mio. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Indien | [Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 Mio. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Indien | [Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 Mio. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Indien | [Malayalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 Mio. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
