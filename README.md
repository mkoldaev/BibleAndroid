# Biblia (Android) — Slovenčina (`sk`)

Offline aplikácia Biblia pre Android (Kotlin + Jetpack Compose + SQLite FTS5) zostavená z BibleXML.

- **Kód jazyka**: `sk`
- **Balík Android**: `site.theholybible.skbible`
- **Vetva Git**: [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk)
- **Krajiny**: Slovensko
- **Hovoriaci**: ~5.4 mil.
- **Preklad**: Katolícky preklad SSV
- **Obsah**: **66 kníh**, **1197 kapitol**, **31 711 veršov**
- **Webstránka**: [theholybible.site](https://theholybible.site)
- **Zásady ochrany súkromia**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Kľúčové vlastnosti

- Minimalistické knižné rozhranie: 4 motívy (Automatický, Papier `#FAF8F4`, Svetlý `#FFFFFF`, Tmavý `#141414`), predvolené písmo `21 pt` (`14..40 pt`), Sans-Serif / Serif, záložky, kopírovanie a zdieľanie, presné uloženie pozície čítania, podpora RTL.
- Okamžité offline fulltextové vyhľadávanie (SQLite FTS5 + BM25): vopred vytvorený index (`0 ms`), presné frázy, predpony, odstránenie diakritiky, filter podľa knihy alebo Zákona.
- 100% offline a súkromné: **0 povolení** v `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Gestá čítania

| Gesto | Akcia |
|---|---|
| Potiahnutie 1 prstom doľava (`←`) | Ďalšia kapitola |
| Potiahnutie 1 prstom doprava (`→`) | Predchádzajúca kapitola |
| Potiahnutie 2 prstami doľava (`←`) | Ďalšia kniha |
| Potiahnutie 2 prstami doprava (`→`) | Predchádzajúca kniha |
| Roztiahnutie / stiahnutie 2 prstov | Zväčšenie / zmenšenie písma (`14..40 pt`) |

## Rýchle zostavenie (Android)

Vyžaduje JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) a Python 3 s `pillow`.

```bash
git clone -b sk --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Mapa svetového pokrytia (110 jazykov)

![Mapa svetového pokrytia (110 jazykov)](./world_coverage_110.svg)

## Všetkých 110 jazykov projektu (podľa krajín)

| # | Krajina | Jazyk | Kód jazyka | Hovoriaci | Kapitoly / Verše | Vetva | Preklad |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afganistan, Pakistan | [Paštčina (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 mil. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albánsko, Kosovo | [Albánčina (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 mil. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Arménsko | [Arménčina (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 mil. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Azerbajdžan | [Azerbajdžančina (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 mil. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | Bangladéš, India | [Bengálčina (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 mil. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Bielorusko | [Bieloruština (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 mil. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Bosna a Hercegovina | [Bosniačtina (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 mil. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | Brazília, Portugalsko, Angola, Mozambik | [Portugalčina (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 mil. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Bulharsko | [Bulharčina (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 mil. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | Chorvátsko, Bosna a Hercegovina | [Chorvátčina (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 mil. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 11 | Dánsko, Grónsko | [Dánčina (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 mil. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 12 | Egypt, Saudská Arábia, Irak, Maroko | [Arabčina (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 mil. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 13 | Eritrea, Etiópia | [Tigriňa (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 mil. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 14 | Estónsko | [Estónčina (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 mil. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 15 | Etiópia, Keňa | [Oromčina (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 mil. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 16 | Etiópia | [Amharčina (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 mil. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 17 | Filipíny | [Cebuánčina (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 mil. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 18 | Filipíny | [Filipínčina (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 mil. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 19 | Francúzsko, Belgicko, Švajčiarsko, Kanada | [Francúzština (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 mil. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 20 | Fínsko | [Fínčina (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 mil. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 21 | Gruzínsko | [Gruzínčina (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 mil. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 22 | Grécko, Cyprus | [Gréčtina (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 mil. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 23 | Haiti | [Haitská kreolčina (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 mil. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 24 | Holandsko, Belgicko, Surinam | [Holandčina (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 mil. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 25 | Indonézia | [Indonézština (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 mil. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 26 | Indonézia | [Jávčina (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 mil. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 27 | Indonézia | [Sundčina (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 mil. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 28 | Irán, Afganistan | [Perzština (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 mil. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 29 | Island | [Islandčina (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 mil. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 30 | Izrael | [Hebrejčina (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 mil. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 31 | Japonsko | [Japončina (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 mil. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | Južná Afrika, Namíbia | [Afrikánčina (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 mil. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 33 | Južná Afrika | [Xhoština (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 mil. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 34 | Južná Afrika | [Zuluština (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 mil. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 35 | Južná Kórea, Severná Kórea | [Kórejčina (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 mil. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 36 | Kambodža | [Khmérčina (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 mil. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 37 | Kazachstan | [Kazaština (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 mil. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 38 | Kirgizsko | [Kirgizština (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 mil. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 39 | Konžská demokratická republika, Konžská republika | [Lingalčina (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 mil. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 40 | Laos | [Laoština (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 mil. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 41 | Litva | [Litovčina (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 mil. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 42 | Lotyšsko | [Lotyština (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 mil. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 43 | Madagaskar | [Malgaština (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 mil. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 44 | Malajzia, Brunej, Singapur | [Malajčina (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 mil. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 45 | Malta | [Maltčina (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 mil. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 46 | Maďarsko | [Maďarčina (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 mil. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 47 | Medzinárodný | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 mil. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 48 | Mjanmarsko | [Barmčina (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 mil. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 49 | Mongolsko, Čína | [Mongolčina (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 mil. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 50 | Nemecko, Rakúsko, Švajčiarsko | [Nemčina (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 mil. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 51 | Nepál, India, Bhután | [Nepálčina (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 mil. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 52 | Nigéria, Niger, Ghana | [Hauština (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 mil. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 53 | Nigéria | [Igboština (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 mil. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 54 | Nigéria, Benin, Togo | [Jorubčina (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 mil. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 55 | Nový Zéland | [Maorijčina (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 mil. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 56 | Nórsko | [Nórčina (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 mil. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 57 | Pakistan, India | [Urdčina (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 mil. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 58 | Pakistan, India | [Sindhčina (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 mil. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 59 | Pakistan, India | [Pandžábčina (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 mil. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 60 | Paraguaj, Argentína | [Guaraníjčina (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 mil. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 61 | Peru, Bolívia, Ekvádor | [Kečuánčina (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 mil. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 62 | Poľsko | [Poľština (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 mil. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 63 | Rumunsko, Moldavsko | [Rumunčina (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 mil. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 64 | Rusko | [Baškirčina (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 mil. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 65 | Rusko | [Čečenčina (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 mil. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 66 | Rusko, Bielorusko, Kazachstan | [Ruština (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 mil. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 67 | Rusko, Bielorusko, Ukrajina, Srbsko | [Cirkevná slovančina (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturgický | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 68 | Rusko | [Tatárčina (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 mil. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 69 | Rusko | [Čuvaština (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 mil. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 70 | Rwanda, Uganda, Konžská demokratická republika | [Rwandčina (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 mil. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 71 | Severné Macedónsko | [Macedónčina (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 mil. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 72 | Slovensko | **▶ Slovenčina** | `sk` | ~5.4 mil. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 73 | Slovinsko | [Slovinčina (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 mil. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 74 | Somálsko, Etiópia, Džibutsko | [Somálčina (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 mil. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 75 | Spojené kráľovstvo | [Waleština (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 mil. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 76 | Spojené kráľovstvo | [Škótska gaelčina (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 mil. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 77 | Spojené štáty, Spojené kráľovstvo, Kanada, Austrália | [Angličtina (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 mil. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 78 | Srbsko, Čierna Hora, Bosna a Hercegovina | [Srbčina (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 mil. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 79 | Srí Lanka | [Sinhalčina (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 mil. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 80 | Sýria, Irak, Libanon | [Sýrčina (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturgický | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 81 | Tadžikistan | [Tadžičtina (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 mil. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 82 | Taliansko, Švajčiarsko | [Taliančina (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 mil. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 83 | Tanzánia, Keňa, Uganda, Konžská demokratická republika | [Swahilčina (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 mil. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 84 | Thajsko | [Thajčina (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 mil. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 85 | Turecko, Irak, Irán, Sýria | [Kurdčina (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 mil. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 86 | Turecko, Cyprus | [Turečtina (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 mil. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 87 | Turkménsko | [Turkménčina (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 mil. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 88 | Ukrajina | [Ukrajinčina (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 mil. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 89 | Uzbekistan, Afganistan | [Uzbečtina (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 mil. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 90 | Vatikán | [Latinčina (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturgický | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 91 | Vietnam | [Vietnamčina (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 mil. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 92 | Zimbabwe, Mozambik | [Šončina (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 mil. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 93 | Írsko | [Írčina (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 mil. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 94 | Česko | [Čeština](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 mil. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 95 | Čína, Kazachstan | [Ujgurčina (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 mil. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 96 | Čína, Taiwan, Singapur | [Čínština (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 mil. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 97 | Španielsko, Andorra | [Katalánčina (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 mil. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 98 | Španielsko, Mexiko, Argentína, Kolumbia | [Španielčina (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 mil. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 99 | Španielsko, Francúzsko | [Baskičtina (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 mil. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 100 | Španielsko | [Galícijčina (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 mil. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 101 | Švédsko, Fínsko | [Švédčina (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 mil. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 102 | India | [Maráthčina (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 mil. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Hindčina (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 mil. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [Ásamčina (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 mil. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [Gudžarátčina (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 mil. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [Uríjčina (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 mil. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Srí Lanka, Singapur | [Tamilčina (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 mil. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [Telugčina (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 mil. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [Kannadčina (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 mil. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [Malajálamčina (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 mil. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
