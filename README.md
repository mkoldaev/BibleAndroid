# Baịbụl Nsọ (Android) — Igbo (`ig`)

Ngwa Baịbụl Nsọ na-arụ ọrụ n'enweghị ịntanetị maka Android (Kotlin + Jetpack Compose + SQLite FTS5) site na BibleXML.

- **Koodu asụsụ**: `ig`
- **Ngwugwu Android**: `site.theholybible.igbible`
- **Alaka Git**: [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig)
- **Mba**: Naịjịrịa
- **Ndị na-asụ**: ~30 nde
- **Nsụgharị**: Baịbụl Nsọ (2006)
- **Ọdịnaya**: **66 akwụkwọ**, **1189 isi**, **31 103 amaokwu**
- **Weebụsaịtị**: [theholybible.site](https://theholybible.site)
- **Amụma Nzuzo**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Atụmatụ Ndị Isi

- Nhazi akwụkwọ dị mfe: isiokwu 4 (Auto, Akwụkwọ `#FAF8F4`, Ìhè `#FFFFFF`, Ọchịchịrị `#141414`), nha mkpụrụedemede `21 pt` (`14..40 pt`), akara ibe, detuo ma kesaa, chekwaa ebe ị gụrụ, nkwado RTL.
- Ọchụchọ ederede zuru oke ozugbo n'enweghị ịntanetị (SQLite FTS5 + BM25): ndeksi e wuburu (`0 ms`), ahịrịokwu ziri ezi, nzacha site n'akwụkwọ ma ọ bụ Ọgbụgba Ndụ.
- 100% n'enweghị ịntanetị na nzuzo: **ikike 0** na `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Mmetụ Aka Ọgụgụ

| Mmetụ aka | Omume |
|---|---|
| Jiri mkpịsị aka 1 dọrọ gaa aka ekpe (`←`) | Isiokwu na-esote |
| Jiri mkpịsị aka 1 dọrọ gaa aka nri (`→`) | Isiokwu gara aga |
| Jiri mkpịsị aka 2 dọrọ gaa aka ekpe (`←`) | Akwụkwọ na-esote |
| Jiri mkpịsị aka 2 dọrọ gaa aka nri (`→`) | Akwụkwọ gara aga |
| Mepee / chịkọta mkpịsị aka 2 | Mụbaa / belata nha mkpụrụedemede (`14..40 pt`) |

## Nrụ Ngwa Ngwa (Android)

Chọrọ JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) na Python 3 nwere `pillow`.

```bash
git clone -b ig --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Maapụ ụwa (asụsụ 110)

![Maapụ ụwa (asụsụ 110)](./world_coverage_110.svg)

## Asụsụ 110 niile nke ọrụ a (dịka mba si dị)

| # | Mba | Asụsụ | Koodu asụsụ | Ndị na-asụ | Isi / Amaokwu | Alaka | Nsụgharị |
|---:|---|---|---|---:|---:|---|---|
| 1 | Afghanistan, Pakistan | [Pashọ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 nde | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | Albania, Kosovo | [Shqip](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 nde | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Armenia | [Հայերեն](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 nde | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | Azerbaijan | [Azerbajanị (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 nde | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 5 | Bangladesh, India | [Bengali (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 nde | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 6 | Belarus | [Belarusianụ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 nde | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 7 | Bosnia & Herzegovina | [Bosnia (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 nde | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 8 | Brazil, Portugal, Angola, Mozambik | [Pọrtụgụese (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 nde | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Bulgaria | [Bọlụgarịa (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 nde | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 10 | Cambodia | [Keme (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 nde | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 11 | China, Kazakhstan | [Ụyghụr (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 nde | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 12 | China, Taiwan, Singapore | [Chainisi (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 nde | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 13 | Congo - Kinshasa, Congo | [Lịngala (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 nde | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 14 | Croatia, Bosnia & Herzegovina | [Kọrọtịan (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 nde | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 15 | Czechia | [Cheekị (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 nde | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 16 | Denmark, Greenland | [Danịsh (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 nde | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 17 | Egypt, Saudi Arabia, Iraq, Morocco | [Arabiikị (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 nde | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 18 | Eritrea, Ethiopia | [Tịgrịnya (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 nde | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | Estonia | [Ndị Estọnịa (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 nde | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | Ethiopia, Kenya | [Ọromo (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 nde | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 21 | Ethiopia | [Amariikị (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 nde | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 22 | Finland | [Fịnịsh (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 nde | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 23 | France, Belgium, Switzerland, Kanada | [Fụrenchị (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 nde | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 24 | Georgia | [Geọjịan (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 nde | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 25 | Greece, Cyprus | [Giriikị (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 nde | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 26 | Hati | [Haịtịan ndị Cerọle (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 nde | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 27 | Hungary | [Hụngarian (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 nde | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 28 | Iceland | [Icịlandịk (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 nde | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 29 | Indonesia | [Indonisia (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 nde | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 30 | Indonesia | [Java (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 nde | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 31 | Indonesia | [Basa Sunda](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 nde | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 32 | Iran, Afghanistan | [Peshianụ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 nde | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 33 | Ireland | [Ịrịsh (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 nde | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 34 | Israel | [Hebrew (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 nde | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 35 | Italy, Switzerland | [Italịanu (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 nde | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 36 | Jamanị, Austria, Switzerland | [Jamanị (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 nde | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 37 | Japan | [Japaniisi (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 nde | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 38 | Kazakhstan | [Kazak (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 nde | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 39 | Kyrgyzstan | [Kyrayz (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 nde | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 40 | Laos | [Laọ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 nde | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 41 | Latvia | [Latviani (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 nde | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 42 | Lithuania | [Lituanian (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 nde | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 43 | Madagaskar | [Malagasị (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 nde | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 44 | Malaysia, Brunei, Singapore | [Maleyi (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 nde | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 45 | Malta | [Matịse (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 nde | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 46 | Mba ụwa | [Ndị Esperantọ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 nde | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 47 | Mongolia, China | [Mọngolịan (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 nde | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 48 | Myanmar (Burma) | [Bụrmese (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 nde | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 49 | Naịjịrịa, Niger, Ghana | [Hausa](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 nde | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 50 | Naịjịrịa | **▶ Igbo** | `ig` | ~30 nde | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 51 | Naịjịrịa, Binin, Togo | [Yoruba (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 nde | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 52 | Nepal, India, Bhutan | [Nepali (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 nde | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 53 | Netherlands, Belgium, Suriname | [Dọchị (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 nde | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 54 | New Zealand | [Maọrị (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 nde | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 55 | North Macedonia | [Masedọnịa (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 nde | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 56 | Norway | [Norsk](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 nde | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 57 | Pakistan, India | [Urdụ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 nde | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 58 | Pakistan, India | [Sịndh (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 nde | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 59 | Pakistan, India | [Punjabi (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 nde | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 60 | Paraguay, Argentina | [Avañe'ẽ](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 nde | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 61 | Peru, Bolivia, Ecuador | [Qụechụa (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 nde | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 62 | Philippines | [Cebụanọ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 nde | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 63 | Philippines | [Fịlịpịnọ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 nde | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 64 | Poland | [Poliishi (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 nde | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 65 | Romania, Moldova | [Romania (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 nde | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 66 | Rwanda, Uganda, Congo - Kinshasa | [Kinyarwanda (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 nde | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 67 | Rụssịa | [Башҡортса](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 nde | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 68 | Rụssịa | [Chechen (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 nde | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 69 | Rụssịa, Belarus, Kazakhstan | [Rọshian (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 nde | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 70 | Rụssịa, Belarus, Ukraine, Serbia | [Church slavic (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ofufe | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 71 | Rụssịa | [Tata (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 nde | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 72 | Rụssịa | [Чӑвашла](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 nde | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 73 | Serbia, Montenegro, Bosnia & Herzegovina | [Sebịan (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 nde | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 74 | Slovakia | [Slova (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 nde | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 75 | Slovenia | [Slovịan (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 nde | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 76 | Somalia, Ethiopia, Djibouti | [Somali (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 nde | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 77 | South Africa, Namibia | [Afrikaans](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 nde | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 78 | South Africa | [Xhọsa (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 nde | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 79 | South Africa | [Zulu (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 nde | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 80 | South Korea, Ugwu Korea | [Korịa (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 nde | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 81 | Spain, Andorra | [Catalan (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 nde | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 82 | Spain, Mexico, Argentina, Colombia | [Spanishi (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 nde | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 83 | Spain, France | [Baskwe (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 nde | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 84 | Spain | [Galịcịan (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 nde | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 85 | Sri Lanka | [Sinhala (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 nde | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 86 | Sweden, Finland | [Sụwidiishi (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 nde | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 87 | Syria, Iraq, Lebanon | [ܣܘܪܝܝܐ](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ofufe | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 88 | Tajikistan | [Tajịk (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 nde | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 89 | Tanzania, Kenya, Uganda, Congo - Kinshasa | [Kiswahili](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 nde | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 90 | Thailand | [Taị (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 nde | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 91 | Turkey, Iraq, Iran, Syria | [Ndị Kụrdịsh (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 nde | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 92 | Turkey, Cyprus | [Tọkiishi (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 nde | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 93 | Turkmenistan | [Turkịs (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 nde | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 94 | Ukraine | [Ukureenị (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 nde | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 95 | United Kingdom | [Wesh (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 nde | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 96 | United Kingdom | [Sụkọtịs Gelị (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 nde | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 97 | United States, United Kingdom, Kanada, Australia | [Bekee (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 nde | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 98 | Uzbekistan, Afghanistan | [Ụzbek (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 nde | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 99 | Vatican City | [Latịn (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ofufe | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 100 | Vietnam | [Vietnamisi (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 nde | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 101 | Zimbabwe, Mozambik | [Shọna (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 nde | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 102 | India | [Maratị (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 nde | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | India | [Hindị (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 nde | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | India | [অসমীয়া](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 nde | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | India | [Gụaratị (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 nde | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | India | [Ọdịa (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 nde | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | India, Sri Lanka, Singapore | [Tamil (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 nde | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | India | [Telụgụ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 nde | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | India | [Kanhada (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 nde | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | India | [Malayalam (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 nde | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
