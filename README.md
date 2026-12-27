# Աստվածաշունչ (Android) — Հայերեն (`hy`)

Ավտոնոմ Աստվածաշունչ Android-ի համար (Kotlin + Jetpack Compose + SQLite FTS5), կառուցված BibleXML-ից։

- **Լեզվի կոդ**: `hy`
- **Android փաթեթ**: `site.theholybible.hybible`
- **Git ճյուղ**: [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy)
- **Երկրներ**: Հայաստան
- **Խոսողներ**: ~6 մլն
- **Թարգմանություն**: Etchmiadzin (1994)
- **Բովանդակություն**: **66 գիրք**, **1195 գլուխ**, **31 544 համար**
- **Կայք**: [theholybible.site](https://theholybible.site)
- **Գաղտնիության քաղաքականություն**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Հիմնական հնարավորություններ

- Մինիմալիստական գրքային ինտերֆեյս․ 4 թեմա (Ավտո, Թուղթ `#FAF8F4`, Բաց `#FFFFFF`, Մուգ `#141414`), լռելյայն տառաչափ `21 pt` (`14..40 pt`), Sans-Serif / Serif, էջանիշներ, պատճենում և համօգտագործում, ընթերցման դիրքի ճշգրիտ պահպանում, RTL աջակցություն։
- Ակնթարթային օֆլայն լիատեքստ որոնում (SQLite FTS5 + BM25)․ նախապես կառուցված ինդեքս (`0 մվ`), ճշգրիտ արտահայտություններ, նախածանցներ, զտում ըստ գրքի կամ Կտակարանի։
- 100% օֆլայն և գաղտնի․ **0 թույլտվություն** `AndroidManifest.xml`-ում, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB։

## Ընթերցման ժեստեր

| Ժեստ | Գործողություն |
|---|---|
| 1 մատով սահեցում ձախ (`←`) | Հաջորդ գլուխ |
| 1 մատով սահեցում աջ (`→`) | Նախորդ գլուխ |
| 2 մատով սահեցում ձախ (`←`) | Հաջորդ գիրք |
| 2 մատով սահեցում աջ (`→`) | Նախորդ գիրք |
| 2 մատը բացել / մոտեցնել | Տառաչափի մեծացում / փոքրացում (`14..40 pt`) |

## Արագ հավաքում (Android)

Պահանջվում է JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) և Python 3 (`pillow`-ով)։

```bash
git clone -b hy --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Աշխարհի ընդգրկման քարտեզ (110 լեզու)

![Աշխարհի ընդգրկման քարտեզ (110 լեզու)](./world_coverage_110.svg)

## Ծրագրի բոլոր 110 լեզուները (ըստ երկրների)

| # | Երկիր | Լեզու | Լեզվի կոդ | Խոսողներ | Գլուխներ / Համարներ | Ճյուղ | Թարգմանություն |
|---:|---|---|---|---:|---:|---|---|
| 1 | Ադրբեջան | [Ադրբեջաներեն (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 մլն | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | Ալբանիա, Կոսովո | [Ալբաներեն (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 մլն | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | Աֆղանստան, Պակիստան | [Փուշթու (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 մլն | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 4 | Բանգլադեշ, Հնդկաստան | [Բենգալերեն (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 մլն | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 5 | Բելառուս | [Բելառուսերեն (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 մլն | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 6 | Բոսնիա և Հերցեգովինա | [Բոսնիերեն (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 մլն | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 7 | Բուլղարիա | [Բուլղարերեն (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 մլն | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 8 | Բրազիլիա, Պորտուգալիա, Անգոլա, Մոզամբիկ | [Պորտուգալերեն (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 մլն | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 9 | Գերմանիա, Ավստրիա, Շվեյցարիա | [Գերմաներեն (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 մլն | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 10 | Դանիա, Գրենլանդիա | [Դանիերեն (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 մլն | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 11 | Եգիպտոս, Սաուդյան Արաբիա, Իրաք, Մարոկկո | [Արաբերեն (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 մլն | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 12 | Եթովպիա, Քենիա | [Օրոմո (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 մլն | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 13 | Եթովպիա | [Ամհարերեն (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 մլն | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 14 | Զիմբաբվե, Մոզամբիկ | [Շոնա (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 մլն | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 15 | Էստոնիա | [Էստոներեն (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 մլն | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 16 | Էրիթրեա, Եթովպիա | [Տիգրինյա (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 մլն | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 17 | Թայլանդ | [Թայերեն (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 մլն | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 18 | Թուրքիա, Իրաք, Իրան, Սիրիա | [Քրդերեն (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 մլն | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 19 | Թուրքիա, Կիպրոս | [Թուրքերեն (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 մլն | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 20 | Թուրքմենստան | [Թուրքմեներեն (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 մլն | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 21 | Ինդոնեզիա | [Ինդոնեզերեն (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 մլն | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 22 | Ինդոնեզիա | [Ճավայերեն (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 մլն | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 23 | Ինդոնեզիա | [Սունդաներեն (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 մլն | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 24 | Իռլանդիա | [Իռլանդերեն (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 մլն | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 25 | Իսլանդիա | [Իսլանդերեն (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 մլն | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 26 | Իսպանիա, Անդորրա | [Կատալաներեն (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 մլն | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 27 | Իսպանիա, Մեքսիկա, Արգենտինա, Կոլումբիա | [Իսպաներեն (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 մլն | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 28 | Իսպանիա, Ֆրանսիա | [Բասկերեն (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 մլն | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 29 | Իսպանիա | [Գալիսերեն (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 մլն | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 30 | Իսրայել | [Եբրայերեն (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 մլն | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 31 | Իտալիա, Շվեյցարիա | [Իտալերեն (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 մլն | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 32 | Իրան, Աֆղանստան | [Պարսկերեն (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 մլն | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 33 | Լաոս | [Լաոսերեն (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 մլն | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 34 | Լատվիա | [Լատվիերեն (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 մլն | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 35 | Լեհաստան | [Լեհերեն (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 մլն | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 36 | Լիտվա | [Լիտվերեն (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 մլն | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 37 | Խորվաթիա, Բոսնիա և Հերցեգովինա | [Խորվաթերեն (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 մլն | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 38 | Կամբոջա | [Քմերերեն (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 մլն | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 39 | Կոնգո - Կինշասա, Կոնգո - Բրազավիլ | [Լինգալա (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 մլն | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 40 | Հայաստան | **▶ Հայերեն** | `hy` | ~6 մլն | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 41 | Հայիթի | [Խառնակերտ հայիթերեն (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 մլն | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 42 | Հարավային Կորեա, Հյուսիսային Կորեա | [Կորեերեն (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 մլն | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 43 | Հարավաֆրիկյան Հանրապետություն, Նամիբիա | [Աֆրիկաանս (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 մլն | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 44 | Հարավաֆրիկյան Հանրապետություն | [Քոսա (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 մլն | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 45 | Հարավաֆրիկյան Հանրապետություն | [Զուլուերեն (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 մլն | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 46 | Հյուսիսային Մակեդոնիա | [Մակեդոներեն (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 մլն | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 47 | Հունաստան, Կիպրոս | [Հունարեն (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 մլն | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 48 | Հունգարիա | [Հունգարերեն (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 մլն | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 49 | Ղազախստան | [Ղազախերեն (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 մլն | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 50 | Ղրղզստան | [Ղրղզերեն (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 մլն | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 51 | Ճապոնիա | [Ճապոներեն (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 մլն | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 52 | Մադագասկար | [Մալգաշերեն (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 մլն | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 53 | Մալայզիա, Բրունեյ, Սինգապուր | [Մալայերեն (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 մլն | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 54 | Մալթա | [Մալթայերեն (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 մլն | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 55 | Միացյալ Թագավորություն | [Ուելսերեն (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 մլն | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 56 | Միացյալ Թագավորություն | [Շոտլանդական գաելերեն (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 մլն | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 57 | Միացյալ Նահանգներ, Միացյալ Թագավորություն, Կանադա, Ավստրալիա | [Անգլերեն (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 մլն | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 58 | Միջազգային | [Էսպերանտո (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 մլն | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 59 | Մյանմա (Բիրմա) | [Բիրմայերեն (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 մլն | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 60 | Մոնղոլիա, Չինաստան | [Մոնղոլերեն (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 մլն | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 61 | Նեպալ, Հնդկաստան, Բութան | [Նեպալերեն (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 մլն | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 62 | Նիգերիա, Նիգեր, Գանա | [Հաուսա (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 մլն | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 63 | Նիգերիա | [Իգբո (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 մլն | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 64 | Նիգերիա, Բենին, Տոգո | [Յորուբա (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 մլն | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 65 | Նիդեռլանդներ, Բելգիա, Սուրինամ | [Հոլանդերեն (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 մլն | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 66 | Նոր Զելանդիա | [Մաորի (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 մլն | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 67 | Նորվեգիա | [Նորվեգերեն (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 մլն | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 68 | Շվեդիա, Ֆինլանդիա | [Շվեդերեն (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 մլն | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 69 | Շրի Լանկա | [Սինհալերեն (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 մլն | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 70 | Ուզբեկստան, Աֆղանստան | [Ուզբեկերեն (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 մլն | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 71 | Ուկրաինա | [Ուկրաիներեն (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 մլն | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 72 | Չեխիա | [Չեխերեն (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 մլն | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 73 | Չինաստան, Ղազախստան | [Ույղուրերեն (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 մլն | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 74 | Չինաստան, Թայվան, Սինգապուր | [Չինարեն (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 մլն | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 75 | Պակիստան, Հնդկաստան | [Ուրդու (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 մլն | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 76 | Պակիստան, Հնդկաստան | [Սինդհի (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 մլն | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 77 | Պակիստան, Հնդկաստան | [Փենջաբերեն (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 մլն | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 78 | Պարագվայ, Արգենտինա | [Գուարանի (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 մլն | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 79 | Պերու, Բոլիվիա, Էկվադոր | [Կեչուա (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 մլն | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 80 | Ռուանդա, Ուգանդա, Կոնգո - Կինշասա | [Կինյառուանդա (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 մլն | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 81 | Ռումինիա, Մոլդովա | [Ռումիներեն (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 մլն | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 82 | Ռուսաստան | [Բաշկիրերեն (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 մլն | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 83 | Ռուսաստան | [Չեչեներեն (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 մլն | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 84 | Ռուսաստան, Բելառուս, Ղազախստան | [Ռուսերեն (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 մլն | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 85 | Ռուսաստան, Բելառուս, Ուկրաինա, Սերբիա | [Սլավոներեն, եկեղեցական (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ծիսական | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 86 | Ռուսաստան | [Թաթարերեն (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 մլն | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 87 | Ռուսաստան | [Չուվաշերեն (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 մլն | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 88 | Սերբիա, Չեռնոգորիա, Բոսնիա և Հերցեգովինա | [Սերբերեն (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 մլն | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 89 | Սիրիա, Իրաք, Լիբանան | [Ասորերեն (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ծիսական | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 90 | Սլովակիա | [Սլովակերեն (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 մլն | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 91 | Սլովենիա | [Սլովեներեն (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 մլն | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 92 | Սոմալի, Եթովպիա, Ջիբութի | [Սոմալիերեն (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 մլն | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | Վատիկան | [Լատիներեն (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ծիսական | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 94 | Վիետնամ | [Վիետնամերեն (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 մլն | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 95 | Վրաստան | [Վրացերեն (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 մլն | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 96 | Տանզանիա, Քենիա, Ուգանդա, Կոնգո - Կինշասա | [Սուահիլի (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 մլն | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 97 | Տաջիկստան | [Տաջիկերեն (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 մլն | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 98 | Ֆիլիպիններ | [Սեբուերեն (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 մլն | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 99 | Ֆիլիպիններ | [Ֆիլիպիներեն (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 մլն | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 100 | Ֆինլանդիա | [Ֆիններեն (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 մլն | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 101 | Ֆրանսիա, Բելգիա, Շվեյցարիա, Կանադա | [Ֆրանսերեն (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 մլն | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 102 | Հնդկաստան | [Մարաթի (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 մլն | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Հնդկաստան | [Հինդի (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 մլն | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Հնդկաստան | [Ասամերեն (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 մլն | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Հնդկաստան | [Գուջարաթի (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 մլն | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Հնդկաստան | [Օրիյա (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 մլն | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Հնդկաստան, Շրի Լանկա, Սինգապուր | [Թամիլերեն (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 մլն | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Հնդկաստան | [Թելուգու (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 մլն | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Հնդկաստան | [Կաննադա (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 մլն | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Հնդկաստան | [Մալայալամ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 մլն | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
