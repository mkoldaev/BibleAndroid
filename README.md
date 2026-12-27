# Bijbel (Android) — Nederlands (`du`)

Offline Bijbel-app voor Android (Kotlin + Jetpack Compose + SQLite FTS5) gebouwd vanuit BibleXML.

- **Taalcode**: `du`
- **Android-pakket**: `site.theholybible.dubible`
- **Git-branch**: [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du)
- **Landen**: Nederland, België, Suriname
- **Sprekers**: ~25 mln.
- **Vertaling**: Statenvertaling
- **Inhoud**: **66 boeken**, **1189 hoofdstukken**, **31 352 verzen**
- **Website**: [theholybible.site](https://theholybible.site)
- **Privacybeleid**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Belangrijkste functies

- Minimalistische boekinterface: 4 thema's (Auto, Papier `#FAF8F4`, Licht `#FFFFFF`, Donker `#141414`), standaard lettergrootte `21 pt` (`14..40 pt`), Sans-Serif / Serif, bladwijzers, kopiëren en delen, nauwkeurig herstel van leespositie, RTL-ondersteuning.
- Directe offline volledige-tekstzoekfunctie (SQLite FTS5 + BM25): vooraf gebouwde index (`0 ms`), exacte zinnen, voorvoegsels, verwijderen van diakritische tekens, filter op boek of Testament.
- 100% offline en privé: **0 machtigingen** in `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB paginagrootte, Edge-to-edge, AAB.

## Leesgebaren

| Gebaar | Actie |
|---|---|
| 1 vinger naar links vegen (`←`) | Volgend hoofdstuk |
| 1 vinger naar rechts vegen (`→`) | Vorig hoofdstuk |
| 2 vingers naar links vegen (`←`) | Volgend boek |
| 2 vingers naar rechts vegen (`→`) | Vorig boek |
| 2 vingers uit elkaar / naar elkaar | Lettertype vergroten / verkleinen (`14..40 pt`) |

## Snel bouwen (Android)

Vereist JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) en Python 3 met `pillow`.

```bash
git clone -b du --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Wereldkaart van taaldekking (110 talen)

![Wereldkaart van taaldekking (110 talen)](./world_coverage_110.svg)

## Alle 110 talen van het project (gegroepeerd per land)

| # | Land | Taal | Taalcode | Sprekers | Hoofdstukken / Verzen | Branch | Vertaling |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afghanistan, Pakistan | [Pasjtoe (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 mln. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albanië, Kosovo | [Albanees (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 mln. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Armenië | [Armeens (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 mln. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Azerbeidzjan | [Azerbeidzjaans (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 mln. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | Bangladesh, India | [Bengaals (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 mln. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Belarus | [Belarussisch (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 mln. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Bosnië en Herzegovina | [Bosnisch (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 mln. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | Brazilië, Portugal, Angola, Mozambique | [Portugees (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 mln. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Bulgarije | [Bulgaars (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 mln. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | Cambodja | [Khmer (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 mln. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 11 | China, Kazachstan | [Oeigoers (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 mln. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 12 | China, Taiwan, Singapore | [Chinees (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 mln. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 13 | Congo-Kinshasa, Congo-Brazzaville | [Lingala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 mln. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 14 | Denemarken, Groenland | [Deens (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 mln. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 15 | Duitsland, Oostenrijk, Zwitserland | [Duits (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 mln. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 16 | Egypte, Saoedi-Arabië, Irak, Marokko | [Arabisch (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 mln. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 17 | Eritrea, Ethiopië | [Tigrinya (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 mln. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 18 | Estland | [Estisch (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 mln. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 19 | Ethiopië, Kenia | [Afaan Oromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 mln. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 20 | Ethiopië | [Amhaars (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 mln. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 21 | Filipijnen | [Cebuano](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 mln. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 22 | Filipijnen | [Filipijns (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 mln. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 23 | Finland | [Fins (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 mln. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 24 | Frankrijk, België, Zwitserland, Canada | [Frans (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 mln. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 25 | Georgië | [Georgisch (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 mln. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 26 | Griekenland, Cyprus | [Grieks (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 mln. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 27 | Haïti | [Haïtiaans Creools (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 mln. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 28 | Hongarije | [Hongaars (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 mln. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 29 | Ierland | [Iers (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 mln. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 30 | IJsland | [IJslands (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 mln. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 31 | Indonesië | [Indonesisch (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 mln. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 32 | Indonesië | [Javaans (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 mln. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 33 | Indonesië | [Soendanees (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 mln. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 34 | Internationaal | [Esperanto](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 mln. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 35 | Iran, Afghanistan | [Perzisch (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 mln. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 36 | Israël | [Hebreeuws (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 mln. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 37 | Italië, Zwitserland | [Italiaans (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 mln. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 38 | Japan | [Japans (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 mln. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 39 | Kazachstan | [Kazachs (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 mln. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 40 | Kirgizië | [Kirgizisch (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 mln. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 41 | Kroatië, Bosnië en Herzegovina | [Kroatisch (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 mln. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 42 | Laos | [Laotiaans (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 mln. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 43 | Letland | [Lets (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 mln. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 44 | Litouwen | [Litouws (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 mln. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 45 | Madagaskar | [Malagassisch (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 mln. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 46 | Maleisië, Brunei, Singapore | [Maleis (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 mln. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 47 | Malta | [Maltees (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 mln. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 48 | Mongolië, China | [Mongools (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 mln. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 49 | Myanmar (Birma) | [Birmaans (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 mln. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 50 | Nederland, België, Suriname | **▶ Nederlands** | `du` | ~25 mln. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 51 | Nepal, India, Bhutan | [Nepalees (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 mln. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 52 | Nieuw-Zeeland | [Maori (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 mln. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 53 | Nigeria, Niger, Ghana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 mln. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 54 | Nigeria | [Igbo](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 mln. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 55 | Nigeria, Benin, Togo | [Yoruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 mln. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 56 | Noord-Macedonië | [Macedonisch (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 mln. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 57 | Noorwegen | [Noors (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 mln. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 58 | Oekraïne | [Oekraïens (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 mln. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 59 | Oezbekistan, Afghanistan | [Oezbeeks (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 mln. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 60 | Pakistan, India | [Urdu (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 mln. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 61 | Pakistan, India | [Sindhi (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 mln. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 62 | Pakistan, India | [Punjabi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 mln. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 63 | Paraguay, Argentinië | [Guaraní (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 mln. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 64 | Peru, Bolivia, Ecuador | [Quechua (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 mln. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 65 | Polen | [Pools (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 mln. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 66 | Roemenië, Moldavië | [Roemeens (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 mln. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 67 | Rusland | [Basjkiers (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 mln. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 68 | Rusland | [Tsjetsjeens (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 mln. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 69 | Rusland, Belarus, Kazachstan | [Russisch (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 mln. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 70 | Rusland, Belarus, Oekraïne, Servië | [Kerkslavisch (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | liturgisch | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 71 | Rusland | [Tataars (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 mln. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 72 | Rusland | [Tsjoevasjisch (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 mln. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 73 | Rwanda, Oeganda, Congo-Kinshasa | [Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 mln. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 74 | Servië, Montenegro, Bosnië en Herzegovina | [Servisch (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 mln. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 75 | Slovenië | [Sloveens (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 mln. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 76 | Slowakije | [Slowaaks (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 mln. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 77 | Somalië, Ethiopië, Djibouti | [Somalisch (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 mln. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 78 | Spanje, Andorra | [Catalaans (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 mln. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 79 | Spanje, Mexico, Argentinië, Colombia | [Spaans (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 mln. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 80 | Spanje, Frankrijk | [Baskisch (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 mln. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 81 | Spanje | [Galicisch (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 mln. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 82 | Sri Lanka | [Singalees (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 mln. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 83 | Syrië, Irak, Libanon | [Syrisch (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | liturgisch | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 84 | Tadzjikistan | [Tadzjieks (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 mln. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 85 | Tanzania, Kenia, Oeganda, Congo-Kinshasa | [Swahili (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 mln. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 86 | Thailand | [Thai (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 mln. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 87 | Tsjechië | [Tsjechisch (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 mln. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 88 | Turkije, Irak, Iran, Syrië | [Koerdisch (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 mln. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 89 | Turkije, Cyprus | [Turks (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 mln. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 90 | Turkmenistan | [Turkmeens (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 mln. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 91 | Vaticaanstad | [Latijn (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | liturgisch | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 92 | Verenigd Koninkrijk | [Welsh (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 mln. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 93 | Verenigd Koninkrijk | [Schots-Gaelisch (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 mln. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 94 | Verenigde Staten, Verenigd Koninkrijk, Canada, Australië | [Engels (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 mln. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 95 | Vietnam | [Vietnamees (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 mln. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 96 | Zimbabwe, Mozambique | [Shona (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 mln. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 97 | Zuid-Afrika, Namibië | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 mln. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 98 | Zuid-Afrika | [Xhosa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 mln. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 99 | Zuid-Afrika | [Zoeloe (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 mln. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 100 | Zuid-Korea, Noord-Korea | [Koreaans (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 mln. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 101 | Zweden, Finland | [Zweeds (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 mln. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 102 | India | [Marathi (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 mln. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Hindi (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 mln. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [Assamees (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 mln. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [Gujarati (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 mln. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [Odia (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 mln. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Sri Lanka, Singapore | [Tamil (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 mln. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [Telugu (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 mln. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [Kannada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 mln. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [Malayalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 mln. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
