# Biblija (Android) — Hrvatski (`hr`)

Izvanmrežna aplikacija Biblija za Android (Kotlin + Jetpack Compose + SQLite FTS5) izrađena iz BibleXML.

- **Kod jezika**: `hr`
- **Android paket**: `site.theholybible.hrbible`
- **Git grana**: [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr)
- **Države**: Hrvatska, Bosna i Hercegovina
- **Govornici**: ~5.5 mil.
- **Prijevod**: Biblija (Hrvatski)
- **Sadržaj**: **66 knjiga**, **1191 poglavlja**, **31 607 redaka**
- **Web stranica**: [theholybible.site](https://theholybible.site)
- **Pravila privatnosti**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Ključne značajke

- Minimalističko knjižno sučelje: 4 teme (Automatski, Papir `#FAF8F4`, Svijetla `#FFFFFF`, Tamna `#141414`), zadani font `21 pt` (`14..40 pt`), Sans-Serif / Serif, knjižne oznake, kopiranje i dijeljenje, pamćenje točnog položaja čitanja, RTL podrška.
- Trenutno izvanmrežno pretraživanje cijelog teksta (SQLite FTS5 + BM25): unaprijed izgrađen indeks (`0 ms`), točne fraze, prefiksi, uklanjanje dijakritika, filtar po knjizi ili Zavjetu.
- 100% izvanmrežno i privatno: **0 dopuštenja** u `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Geste čitanja

| Gesta | Radnja |
|---|---|
| 1 prst povlačenje ulijevo (`←`) | Sljedeće poglavlje |
| 1 prst povlačenje udesno (`→`) | Prethodno poglavlje |
| 2 prsta povlačenje ulijevo (`←`) | Sljedeća knjiga |
| 2 prsta povlačenje udesno (`→`) | Prethodna knjiga |
| 2 prsta širenje / skupljanje | Povećanje / smanjenje fonta (`14..40 pt`) |

## Brza izgradnja (Android)

Zahtijeva JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) i Python 3 s `pillow`.

```bash
git clone -b hr --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Karta svjetske pokrivenosti (110 jezika)

![Karta svjetske pokrivenosti (110 jezika)](./world_coverage_110.svg)

## Svih 110 jezika projekta (grupirano po državama)

| # | Država | Jezik | Kod jezika | Govornici | Poglavlja / Redci | Grana | Prijevod |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistan, Pakistan | [Paštunski (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 mil. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albanija, Kosovo | [Albanski (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 mil. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Armenija | [Armenski (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 mil. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Azerbajdžan | [Azerbajdžanski (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 mil. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | Bangladeš, Indija | [Bangla (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 mil. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Bjelorusija | [Bjeloruski (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 mil. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Bosna i Hercegovina | [Bosanski](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 mil. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | Brazil, Portugal, Angola, Mozambik | [Portugalski (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 mil. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Bugarska | [Bugarski (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 mil. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | Danska, Grenland | [Danski (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 mil. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 11 | Egipat, Saudijska Arabija, Irak, Maroko | [Arapski (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 mil. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 12 | Eritreja, Etiopija | [Tigrinja (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 mil. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 13 | Estonija | [Estonski (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 mil. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 14 | Etiopija, Kenija | [Oromski (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 mil. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 15 | Etiopija | [Amharski (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 mil. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 16 | Filipini | [Cebuano](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 mil. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 17 | Filipini | [Filipinski (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 mil. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 18 | Finska | [Finski (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 mil. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 19 | Francuska, Belgija, Švicarska, Kanada | [Francuski (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 mil. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 20 | Gruzija | [Gruzijski (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 mil. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 21 | Grčka, Cipar | [Grčki (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 mil. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 22 | Haiti | [Haićanski kreolski (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 mil. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 23 | Hrvatska, Bosna i Hercegovina | **▶ Hrvatski** | `hr` | ~5.5 mil. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 24 | Indonezija | [Indonezijski (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 mil. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 25 | Indonezija | [Javanski (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 mil. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 26 | Indonezija | [Sundanski (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 mil. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 27 | Iran, Afganistan | [Perzijski (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 mil. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 28 | Irska | [Irski (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 mil. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 29 | Island | [Islandski (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 mil. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 30 | Italija, Švicarska | [Talijanski (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 mil. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 31 | Izrael | [Hebrejski (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 mil. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 32 | Japan | [Japanski (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 mil. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 33 | Južna Koreja, Sjeverna Koreja | [Korejski (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 mil. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 34 | Južnoafrička Republika, Namibija | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 mil. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 35 | Južnoafrička Republika | [Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 mil. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 36 | Južnoafrička Republika | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 mil. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 37 | Kambodža | [Kmerski (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 mil. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 38 | Kazahstan | [Kazaški (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 mil. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 39 | Kina, Kazahstan | [Ujgurski (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 mil. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 40 | Kina, Tajvan, Singapur | [Kineski (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 mil. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 41 | Kirgistan | [Kirgiski (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 mil. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 42 | Kongo - Kinshasa, Kongo - Brazzaville | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 mil. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 43 | Laos | [Laoski (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 mil. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 44 | Latvija | [Latvijski (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 mil. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 45 | Litva | [Litavski (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 mil. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 46 | Madagaskar | [Malgaški (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 mil. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 47 | Malezija, Brunej, Singapur | [Malajski (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 mil. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 48 | Malta | [Malteški (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 mil. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 49 | Mađarska | [Mađarski (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 mil. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 50 | Međunarodni | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 mil. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 51 | Mjanmar (Burma) | [Burmanski (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 mil. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 52 | Mongolija, Kina | [Mongolski (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 mil. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 53 | Nepal, Indija, Butan | [Nepalski (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 mil. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 54 | Nigerija, Niger, Gana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 mil. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 55 | Nigerija | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 mil. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 56 | Nigerija, Benin, Togo | [Jorupski (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 mil. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 57 | Nizozemska, Belgija, Surinam | [Nizozemski (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 mil. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 58 | Njemačka, Austrija, Švicarska | [Njemački (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 mil. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 59 | Norveška | [Norveški (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 mil. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 60 | Novi Zeland | [Maorski (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 mil. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 61 | Pakistan, Indija | [Urdski (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 mil. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 62 | Pakistan, Indija | [Sindski (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 mil. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 63 | Pakistan, Indija | [Pandžapski (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 mil. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 64 | Paragvaj, Argentina | [Gvaranski (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 mil. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 65 | Peru, Bolivija, Ekvador | [Kečuanski (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 mil. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 66 | Poljska | [Poljski (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 mil. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 67 | Ruanda, Uganda, Kongo - Kinshasa | [Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 mil. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 68 | Rumunjska, Moldavija | [Rumunjski (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 mil. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 69 | Rusija | [Baškirski (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 mil. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 70 | Rusija | [Čečenski (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 mil. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 71 | Rusija, Bjelorusija, Kazahstan | [Ruski (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 mil. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 72 | Rusija, Bjelorusija, Ukrajina, Srbija | [Crkvenoslavenski (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturgijski | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 73 | Rusija | [Tatarski (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 mil. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 74 | Rusija | [Čuvaški (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 mil. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 75 | Sirija, Irak, Libanon | [Sirijski (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturgijski | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 76 | Sjedinjene Američke Države, Ujedinjeno Kraljevstvo, Kanada, Australija | [Engleski (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 mil. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 77 | Sjeverna Makedonija | [Makedonski (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 mil. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 78 | Slovačka | [Slovački (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 mil. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 79 | Slovenija | [Slovenski (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 mil. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 80 | Somalija, Etiopija, Džibuti | [Somalski (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 mil. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 81 | Srbija, Crna Gora, Bosna i Hercegovina | [Srpski (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 mil. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 82 | Tadžikistan | [Tadžički (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 mil. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 83 | Tajland | [Tajlandski (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 mil. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 84 | Tanzanija, Kenija, Uganda, Kongo - Kinshasa | [Svahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 mil. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 85 | Turkmenistan | [Turkmenski (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 mil. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 86 | Turska, Irak, Iran, Sirija | [Kurdski (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 mil. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 87 | Turska, Cipar | [Turski (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 mil. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 88 | Ujedinjeno Kraljevstvo | [Velški (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 mil. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 89 | Ujedinjeno Kraljevstvo | [Škotski gaelski (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 mil. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 90 | Ukrajina | [Ukrajinski (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 mil. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 91 | Uzbekistan, Afganistan | [Uzbečki (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 mil. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 92 | Vatikanski Grad | [Latinski (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturgijski | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 93 | Vijetnam | [Vijetnamski (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 mil. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 94 | Zimbabve, Mozambik | [Shona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 mil. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 95 | Češka | [Češki (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 mil. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 96 | Španjolska, Andora | [Katalonski (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 mil. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 97 | Španjolska, Meksiko, Argentina, Kolumbija | [Španjolski (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 mil. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 98 | Španjolska, Francuska | [Baskijski (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 mil. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 99 | Španjolska | [Galicijski (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 mil. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 100 | Šri Lanka | [Sinhaleški (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 mil. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 101 | Švedska, Finska | [Švedski (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 mil. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 102 | Indija | [Marathski (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 mil. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Indija | [Hindski (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 mil. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Indija | [Asamski (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 mil. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Indija | [Gudžaratski (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 mil. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Indija | [Orijski (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 mil. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Indija, Šri Lanka, Singapur | [Tamilski (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 mil. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Indija | [Teluški (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 mil. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Indija | [Karnatački (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 mil. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Indija | [Malajalamski (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 mil. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
