# పరిశుద్ధ గ్రంథం (Android) — తెలుగు (`te`)

Android కోసం ఆఫ్‌లైన్ పరిశుద్ధ బైబిల్ యాప్ (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML నుండి నిర్మించబడింది.

- **భాషా కోడ్**: `te`
- **Android ప్యాకేజీ**: `site.theholybible.tebible`
- **Git బ్రాంచ్**: [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te)
- **దేశాలు**: భారతదేశం
- **మాట్లాడేవారు**: ~95 మిలియన్
- **అనువాదం**: Telugu OV (BSI)
- **వివరాలు**: **66 పుస్తకాలు**, **1189 అధ్యాయాలు**, **31 100 వచనాలు**
- **వెబ్‌సైట్**: [theholybible.site](https://theholybible.site)
- **గోప్యతా విధానం**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ప్రధాన లక్షణాలు

- సరళమైన పుస్తక శైలి UI: 4 థీమ్‌లు (ఆటో, పేపర్ `#FAF8F4`, లైట్ `#FFFFFF`, డార్క్ `#141414`), డిఫాల్ట్ ఫాంట్ `21 pt` (`14..40 pt`), బుక్‌మార్క్‌లు, కాపీ & షేర్, చదివే స్థానాన్ని సేవ్ చేయడం, RTL మద్దతు.
- తక్షణ ఆఫ్‌లైన్ పూర్తి-వచన శోధన (SQLite FTS5 + BM25): ముందుగా నిర్మించిన ఇండెక్స్ (`0 ms`), ఖచ్చితమైన పదబంధాలు, పుస్తకం లేదా నిబంధన ఫిల్టర్.
- 100% ఆఫ్‌లైన్ & ప్రైవేట్: `AndroidManifest.xml` లో **0 అనుమతులు**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## చదివే సంజ్ఞలు

| సంజ్ఞ | చర్య |
|---|---|
| 1 వేలితో ఎడమవైపు స్వైప్ (`←`) | తదుపరి అధ్యాయం |
| 1 వేలితో కుడివైపు స్వైప్ (`→`) | మునుపటి అధ్యాయం |
| 2 వేళ్లతో ఎడమవైపు స్వైప్ (`←`) | తదుపరి పుస్తకం |
| 2 వేళ్లతో కుడివైపు స్వైప్ (`→`) | మునుపటి పుస్తకం |
| 2 వేళ్లను విస్తరించండి / దగ్గరకు తీసుకురండి | ఫాంట్ పరిమాణాన్ని పెంచండి / తగ్గించండి (`14..40 pt`) |

## త్వరిత బిల్డ్ (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) మరియు `pillow` తో Python 3 అవసరం.

```bash
git clone -b te --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ప్రపంచ కవరేజ్ మ్యాప్ (110 భాషలు)

![ప్రపంచ కవరేజ్ మ్యాప్ (110 భాషలు)](./world_coverage_110.svg)

## ప్రాజెక్ట్‌లోని మొత్తం 110 భాషలు (దేశాల వారీగా)

| # | దేశం | భాష | భాషా కోడ్ | మాట్లాడేవారు | అధ్యాయాలు / వచనాలు | బ్రాంచ్ | అనువాదం |
|---:|---|---|---|---:|---:|---|---|
| 1 | అంతర్జాతీయ | [ఎస్పెరాంటో (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 మిలియన్ | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 2 | అజర్బైజాన్ | [అజర్బైజాని (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 మిలియన్ | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | అల్బేనియా, కొసోవో | [అల్బేనియన్ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 మిలియన్ | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 4 | ఆఫ్ఘనిస్తాన్, పాకిస్తాన్ | [పాష్టో (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 మిలియన్ | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | ఆర్మేనియా | [ఆర్మేనియన్ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 మిలియన్ | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 6 | ఇండోనేషియా | [ఇండోనేషియన్ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 మిలియన్ | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 7 | ఇండోనేషియా | [జావనీస్ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 మిలియన్ | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 8 | ఇండోనేషియా | [సండానీస్ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 మిలియన్ | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 9 | ఇజ్రాయెల్ | [హిబ్రూ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 మిలియన్ | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 10 | ఇటలీ, స్విట్జర్లాండ్ | [ఇటాలియన్ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 మిలియన్ | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 11 | ఇథియోపియా, కెన్యా | [ఒరోమో (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 మిలియన్ | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 12 | ఇథియోపియా | [అమ్హారిక్ (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 మిలియన్ | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 13 | ఇరాన్, ఆఫ్ఘనిస్తాన్ | [పర్షియన్ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 మిలియన్ | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 14 | ఈజిప్ట్, సౌదీ అరేబియా, ఇరాక్, మొరాకో | [అరబిక్ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 మిలియన్ | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 15 | ఉక్రెయిన్ | [ఉక్రెయినియన్ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 మిలియన్ | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 16 | ఉజ్బెకిస్తాన్, ఆఫ్ఘనిస్తాన్ | [ఉజ్బెక్ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 మిలియన్ | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 17 | ఉత్తర మాసిడోనియా | [మాసిడోనియన్ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 మిలియన్ | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 18 | ఎరిట్రియా, ఇథియోపియా | [టిగ్రిన్యా (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 మిలియన్ | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | ఎస్టోనియా | [ఎస్టోనియన్ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 మిలియన్ | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | ఐర్లాండ్ | [ఐరిష్ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 మిలియన్ | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 21 | ఐస్లాండ్ | [ఐస్లాండిక్ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 మిలియన్ | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 22 | కంబోడియా | [ఖ్మేర్ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 మిలియన్ | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 23 | కజకిస్తాన్ | [కజఖ్ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 మిలియన్ | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 24 | కాంగో- కిన్షాసా, కాంగో- బ్రాజావిల్లి | [లింగాల (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 మిలియన్ | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 25 | కిర్గిజిస్తాన్ | [కిర్గిజ్ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 మిలియన్ | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 26 | క్రొయేషియా, బోస్నియా మరియు హెర్జిగోవినా | [క్రొయేషియన్ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 మిలియన్ | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 27 | గ్రీస్, సైప్రస్ | [గ్రీక్ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 మిలియన్ | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 28 | చెకియా | [చెక్ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 మిలియన్ | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 29 | చైనా, కజకిస్తాన్ | [ఉయ్‌ఘర్ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 మిలియన్ | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 30 | చైనా, తైవాన్, సింగపూర్ | [చైనీస్ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 మిలియన్ | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 31 | జపాన్ | [జపనీస్ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 మిలియన్ | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | జర్మనీ, ఆస్ట్రియా, స్విట్జర్లాండ్ | [జర్మన్ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 మిలియన్ | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 33 | జార్జియా | [జార్జియన్ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 మిలియన్ | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 34 | జింబాబ్వే, మొజాంబిక్ | [షోన (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 మిలియన్ | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 35 | టర్కీ, ఇరాక్, ఇరాన్, సిరియా | [కుర్దిష్ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 మిలియన్ | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 36 | టర్కీ, సైప్రస్ | [టర్కిష్ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 మిలియన్ | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 37 | టర్క్‌మెనిస్తాన్ | [తుర్క్‌మెన్ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 మిలియన్ | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 38 | టాంజానియా, కెన్యా, ఉగాండా, కాంగో- కిన్షాసా | [స్వాహిలి (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 మిలియన్ | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 39 | డెన్మార్క్, గ్రీన్‌ల్యాండ్ | [డానిష్ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 మిలియన్ | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 40 | తజికిస్తాన్ | [తజిక్ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 మిలియన్ | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 41 | థాయిలాండ్ | [థాయ్ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 మిలియన్ | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 42 | దక్షిణ ఆఫ్రికా, నమీబియా | [ఆఫ్రికాన్స్ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 మిలియన్ | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 43 | దక్షిణ ఆఫ్రికా | [షోసా (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 మిలియన్ | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 44 | దక్షిణ ఆఫ్రికా | [జూలూ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 మిలియన్ | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 45 | దక్షిణ కొరియా, ఉత్తర కొరియా | [కొరియన్ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 మిలియన్ | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 46 | నార్వే | [నార్వేజియన్ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 మిలియన్ | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 47 | నెదర్లాండ్స్, బెల్జియం, సూరినామ్ | [డచ్ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 మిలియన్ | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 48 | నేపాల్, భారతదేశం, భూటాన్ | [నేపాలి (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 మిలియన్ | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 49 | నైజీరియా, నైజర్, ఘనా | [హౌసా (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 మిలియన్ | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 50 | నైజీరియా | [ఇగ్బో (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 మిలియన్ | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 51 | నైజీరియా, బెనిన్, టోగో | [యోరుబా (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 మిలియన్ | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 52 | న్యూజిలాండ్ | [మావొరీ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 మిలియన్ | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 53 | పరాగ్వే, అర్జెంటీనా | [గ్వారనీ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 మిలియన్ | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 54 | పాకిస్తాన్, భారతదేశం | [ఉర్దూ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 మిలియన్ | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 55 | పాకిస్తాన్, భారతదేశం | [సింధీ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 మిలియన్ | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 56 | పాకిస్తాన్, భారతదేశం | [పంజాబీ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 మిలియన్ | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 57 | పెరూ, బొలీవియా, ఈక్వడార్ | [కెచువా (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 మిలియన్ | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 58 | పోలాండ్ | [పోలిష్ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 మిలియన్ | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 59 | ఫిన్లాండ్ | [ఫిన్నిష్ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 మిలియన్ | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 60 | ఫిలిప్పైన్స్ | [సెబువానో (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 మిలియన్ | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 61 | ఫిలిప్పైన్స్ | [ఫిలిపినో (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 మిలియన్ | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 62 | ఫ్రాన్స్‌, బెల్జియం, స్విట్జర్లాండ్, కెనడా | [ఫ్రెంచ్ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 మిలియన్ | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 63 | బంగ్లాదేశ్, భారతదేశం | [బంగ్లా (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 మిలియన్ | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 64 | బల్గేరియా | [బల్గేరియన్ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 మిలియన్ | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 65 | బెలారస్ | [బెలారుషియన్ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 మిలియన్ | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 66 | బోస్నియా మరియు హెర్జిగోవినా | [బోస్నియన్ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 మిలియన్ | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 67 | బ్రెజిల్, పోర్చుగల్, అంగోలా, మొజాంబిక్ | [పోర్చుగీస్ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 మిలియన్ | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 68 | మంగోలియా, చైనా | [మంగోలియన్ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 మిలియన్ | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 69 | మడగాస్కర్ | [మలగాసి (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 మిలియన్ | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 70 | మయన్మార్ | [బర్మీస్ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 మిలియన్ | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 71 | మలేషియా, బ్రూనే, సింగపూర్ | [మలయ్ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 మిలియన్ | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 72 | మాల్టా | [మాల్టీస్ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 మిలియన్ | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 73 | యునైటెడ్ కింగ్‌డమ్ | [వెల్ష్ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 మిలియన్ | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 74 | యునైటెడ్ కింగ్‌డమ్ | [స్కాటిష్ గేలిక్ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 మిలియన్ | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 75 | యునైటెడ్ స్టేట్స్, యునైటెడ్ కింగ్‌డమ్, కెనడా, ఆస్ట్రేలియా | [ఇంగ్లీష్ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 మిలియన్ | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 76 | రష్యా | [బాష్కిర్ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 మిలియన్ | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 77 | రష్యా | [చెచెన్ (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 మిలియన్ | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 78 | రష్యా, బెలారస్, కజకిస్తాన్ | [రష్యన్ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 మిలియన్ | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 79 | రష్యా, బెలారస్, ఉక్రెయిన్, సెర్బియా | [చర్చ్ స్లావిక్ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | మతపరమైన | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 80 | రష్యా | [టాటర్ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 మిలియన్ | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 81 | రష్యా | [చువాష్ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 మిలియన్ | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 82 | రువాండా, ఉగాండా, కాంగో- కిన్షాసా | [కిన్యర్వాండా (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 మిలియన్ | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 83 | రోమేనియా, మోల్డోవా | [రోమేనియన్ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 మిలియన్ | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 84 | లాత్వియా | [లాట్వియన్ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 మిలియన్ | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 85 | లావోస్ | [లావో (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 మిలియన్ | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 86 | లిథువేనియా | [లిథువేనియన్ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 మిలియన్ | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 87 | వాటికన్ నగరం | [లాటిన్ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | మతపరమైన | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 88 | వియత్నాం | [వియత్నామీస్ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 మిలియన్ | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 89 | శ్రీలంక | [సింహళం (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 మిలియన్ | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 90 | సిరియా, ఇరాక్, లెబనాన్ | [సిరియాక్ (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | మతపరమైన | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 91 | సెర్బియా, మాంటెనెగ్రో, బోస్నియా మరియు హెర్జిగోవినా | [సెర్బియన్ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 మిలియన్ | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 92 | సోమాలియా, ఇథియోపియా, జిబౌటి | [సోమాలి (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 మిలియన్ | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | స్పెయిన్, ఆండోరా | [కాటలాన్ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 మిలియన్ | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 94 | స్పెయిన్, మెక్సికో, అర్జెంటీనా, కొలంబియా | [స్పానిష్ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 మిలియన్ | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 95 | స్పెయిన్, ఫ్రాన్స్‌ | [బాస్క్యూ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 మిలియన్ | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 96 | స్పెయిన్ | [గాలిషియన్ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 మిలియన్ | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 97 | స్లొవేకియా | [స్లోవక్ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 మిలియన్ | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 98 | స్లోవేనియా | [స్లోవేనియన్ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 మిలియన్ | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 99 | స్వీడన్, ఫిన్లాండ్ | [స్వీడిష్ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 మిలియన్ | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 100 | హంగేరీ | [హంగేరియన్ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 మిలియన్ | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | హైటి | [హైటియన్ క్రియోల్ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 మిలియన్ | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | భారతదేశం | [మరాఠీ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 మిలియన్ | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | భారతదేశం | [హిందీ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 మిలియన్ | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | భారతదేశం | [అస్సామీస్ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 మిలియన్ | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | భారతదేశం | [గుజరాతి (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 మిలియన్ | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | భారతదేశం | [ఒడియా (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 మిలియన్ | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | భారతదేశం, శ్రీలంక, సింగపూర్ | [తమిళము (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 మిలియన్ | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | భారతదేశం | **▶ తెలుగు** | `te` | ~95 మిలియన్ | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | భారతదేశం | [కన్నడ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 మిలియన్ | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | భారతదేశం | [మలయాళం (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 మిలియన్ | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
