# Biblían (Android) — Íslenska (`is`)

Ótengt Biblíuforrit fyrir Android (Kotlin + Jetpack Compose + SQLite FTS5) byggt á BibleXML.

- **Tungumálakóði**: `is`
- **Android-pakki**: `site.theholybible.isbible`
- **Git-grein**: [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is)
- **Lönd**: Ísland
- **Mælendur**: ~0.38 millj.
- **Þýðing**: Íslenska Biblían (1981)
- **Innihald**: **66 bækur**, **1189 kaflar**, **31 383 vers**
- **Vefsíða**: [theholybible.site](https://theholybible.site)
- **Persónuverndarstefna**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Helstu eiginleikar

- Lágmarks bókaviðmót: 4 þemu (Sjálfvirkt, Pappír `#FAF8F4`, Ljóst `#FFFFFF`, Dökkt `#141414`), sjálfgefin leturstærð `21 pt` (`14..40 pt`), bókamerki, afritun og deiling, nákvæm vistun lesstaðar, RTL-stuðningur.
- Tafarlaus ótengd heildartextaleit (SQLite FTS5 + BM25): forbyggt atriðaskrá (`0 ms`), nákvæmar setningar, forskeyti, sía eftir bók eða Testamenti.
- 100% ótengt og einkamál: **0 heimildir** í `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Lesbendingar

| Bending | Aðgerð |
|---|---|
| Strjúka 1 fingri til vinstri (`←`) | Næsti kafli |
| Strjúka 1 fingri til hægri (`→`) | Fyrri kafli |
| Strjúka 2 fingrum til vinstri (`←`) | Næsta bók |
| Strjúka 2 fingrum til hægri (`→`) | Fyrri bók |
| Opna / klípa 2 fingrum | Stækka / minnka leturstærð (`14..40 pt`) |

## Fljótleg smíði (Android)

Krefst JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) og Python 3 með `pillow`.

```bash
git clone -b is --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Heimskort yfir útbreiðslu (110 tungumál)

![Heimskort yfir útbreiðslu (110 tungumál)](./world_coverage_110.svg)

## Öll 110 tungumál verkefnisins (flokkuð eftir löndum)

| # | Land | Tungumál | Tungumálakóði | Mælendur | Kaflar / Vers | Grein | Þýðing |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistan, Pakistan | [Pastú (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 millj. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albanía, Kósóvó | [Albanska (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 millj. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Alþjóðlegt | [Esperantó (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 millj. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 4 | Armenía | [Armenska (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 millj. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | Aserbaídsjan | [Aserska (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 millj. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 6 | Bandaríkin, Bretland, Kanada, Ástralía | [Enska (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 millj. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 7 | Bangladess, Indland | [Bengalska (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 millj. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 8 | Bosnía og Hersegóvína | [Bosníska (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 millj. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 9 | Brasilía, Portúgal, Angóla, Mósambík | [Portúgalska (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 millj. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 10 | Bretland | [Velska (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 millj. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 11 | Bretland | [Skosk gelíska (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 millj. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 12 | Búlgaría | [Búlgarska (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 millj. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 13 | Danmörk, Grænland | [Danska (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 millj. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 14 | Egyptaland, Sádi-Arabía, Írak, Marokkó | [Arabíska (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 millj. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 15 | Eistland | [Eistneska (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 millj. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 16 | Erítrea, Eþíópía | [Tígrinja (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 millj. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 17 | Eþíópía, Kenía | [Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 millj. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 18 | Eþíópía | [Amharíska (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 millj. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 19 | Filippseyjar | [Kebúanó (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 millj. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 20 | Filippseyjar | [Filippseyska (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 millj. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 21 | Finnland | [Finnska (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 millj. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 22 | Frakkland, Belgía, Sviss, Kanada | [Franska (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 millj. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 23 | Georgía | [Georgíska (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 millj. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 24 | Grikkland, Kýpur | [Gríska (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 millj. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 25 | Haítí | [Haítíska (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 millj. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 26 | Holland, Belgía, Súrínam | [Hollenska (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 millj. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 27 | Hvíta-Rússland | [Hvítrússneska (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 millj. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 28 | Indónesía | [Indónesíska (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 millj. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 29 | Indónesía | [Javanska (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 millj. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 30 | Indónesía | [Súndanska (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 millj. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 31 | Japan | [Japanska (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 millj. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | Kambódía | [Kmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 millj. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 33 | Kasakstan | [Kasakska (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 millj. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 34 | Kirgistan | [Kirgiska (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 millj. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 35 | Kongó-Kinshasa, Kongó-Brazzaville | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 millj. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 36 | Króatía, Bosnía og Hersegóvína | [Króatíska (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 millj. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 37 | Kína, Kasakstan | [Úígúr (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 millj. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 38 | Kína, Taívan, Singapúr | [Kínverska (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 millj. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 39 | Laos | [Laó (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 millj. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 40 | Lettland | [Lettneska (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 millj. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 41 | Litháen | [Litháíska (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 millj. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 42 | Madagaskar | [Malagasíska (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 millj. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 43 | Malasía, Brúnei, Singapúr | [Malaíska (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 millj. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 44 | Malta | [Maltneska (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 millj. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 45 | Mjanmar (Búrma) | [Búrmneska (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 millj. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 46 | Mongólía, Kína | [Mongólska (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 millj. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 47 | Nepal, Indland, Bútan | [Nepalska (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 millj. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 48 | Noregur | [Norska (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 millj. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 49 | Norður-Makedónía | [Makedónska (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 millj. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 50 | Nígería, Níger, Gana | [Hása (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 millj. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 51 | Nígería | [Ígbó (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 millj. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 52 | Nígería, Benín, Tógó | [Jórúba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 millj. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 53 | Nýja-Sjáland | [Maorí (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 millj. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 54 | Pakistan, Indland | [Úrdú (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 millj. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 55 | Pakistan, Indland | [Sindí (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 millj. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 56 | Pakistan, Indland | [Púnjabí (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 millj. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 57 | Paragvæ, Argentína | [Gvaraní (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 millj. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 58 | Perú, Bólivía, Ekvador | [Kvesjúa (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 millj. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 59 | Pólland | [Pólska (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 millj. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 60 | Rúanda, Úganda, Kongó-Kinshasa | [Kínjarvanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 millj. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 61 | Rúmenía, Moldóva | [Rúmenska (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 millj. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 62 | Rússland | [Baskír (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 millj. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 63 | Rússland | [Tsjetsjenska (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 millj. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 64 | Rússland, Hvíta-Rússland, Kasakstan | [Rússneska (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 millj. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 65 | Rússland, Hvíta-Rússland, Úkraína, Serbía | [Kirkjuslavneska (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | helgisiðamál | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 66 | Rússland | [Tatarska (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 millj. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 67 | Rússland | [Sjúvas (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 millj. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 68 | Serbía, Svartfjallaland, Bosnía og Hersegóvína | [Serbneska (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 millj. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 69 | Simbabve, Mósambík | [Shona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 millj. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 70 | Slóvakía | [Slóvakíska (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 millj. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 71 | Slóvenía | [Slóvenska (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 millj. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 72 | Spánn, Andorra | [Katalónska (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 millj. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 73 | Spánn, Mexíkó, Argentína, Kólumbía | [Spænska (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 millj. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 74 | Spánn, Frakkland | [Baskneska (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 millj. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 75 | Spánn | [Galisíska (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 millj. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 76 | Srí Lanka | [Singalíska (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 millj. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 77 | Suður-Afríka, Namibía | [Afríkanska (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 millj. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 78 | Suður-Afríka | [Sósa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 millj. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 79 | Suður-Afríka | [Súlú (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 millj. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 80 | Suður-Kórea, Norður-Kórea | [Kóreska (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 millj. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 81 | Svíþjóð, Finnland | [Sænska (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 millj. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 82 | Sómalía, Eþíópía, Djíbútí | [Sómalska (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 millj. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 83 | Sýrland, Írak, Líbanon | [Sýrlenska (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | helgisiðamál | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 84 | Tadsíkistan | [Tadsjikska (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 millj. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 85 | Tansanía, Kenía, Úganda, Kongó-Kinshasa | [Svahílí (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 millj. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 86 | Taíland | [Taílenska (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 millj. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 87 | Tyrkland, Írak, Íran, Sýrland | [Kúrdíska (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 millj. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 88 | Tyrkland, Kýpur | [Tyrkneska (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 millj. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 89 | Tékkland | [Tékkneska (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 millj. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 90 | Túrkmenistan | [Túrkmenska (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 millj. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 91 | Ungverjaland | [Ungverska (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 millj. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 92 | Vatíkanið | [Latína (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | helgisiðamál | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 93 | Víetnam | [Víetnamska (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 millj. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 94 | Íran, Afganistan | [Persneska (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 millj. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 95 | Írland | [Írska (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 millj. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 96 | Ísland | **▶ Íslenska** | `is` | ~0.38 millj. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 97 | Ísrael | [Hebreska (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 millj. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 98 | Ítalía, Sviss | [Ítalska (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 millj. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 99 | Úkraína | [Úkraínska (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 millj. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 100 | Úsbekistan, Afganistan | [Úsbekska (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 millj. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 101 | Þýskaland, Austurríki, Sviss | [Þýska (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 millj. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 102 | Indland | [Maratí (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 millj. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Indland | [Hindí (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 millj. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Indland | [Assamska (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 millj. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Indland | [Gújaratí (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 millj. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Indland | [Óría (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 millj. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Indland, Srí Lanka, Singapúr | [Tamílska (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 millj. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Indland | [Telúgú (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 millj. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Indland | [Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 millj. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Indland | [Malajalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 millj. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
