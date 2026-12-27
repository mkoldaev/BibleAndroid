# Αγία Γραφή (Android) — Ελληνικά (`gr`)

Εφαρμογή Αγίας Γραφής εκτός σύνδεσης για Android (Kotlin + Jetpack Compose + SQLite FTS5) από το BibleXML.

- **Κωδικός γλώσσας**: `gr`
- **Πακέτο Android**: `site.theholybible.grbible`
- **Κλάδος Git**: [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr)
- **Χώρες**: Ελλάδα, Κύπρος
- **Ομιλητές**: ~13.5 εκατ.
- **Μετάφραση**: Vamvas
- **Περιεχόμενο**: **66 βιβλία**, **1189 κεφάλαια**, **31 102 εδάφια**
- **Ιστότοπος**: [theholybible.site](https://theholybible.site)
- **Πολιτική απορρήτου**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## Βασικά χαρακτηριστικά

- Μινιμαλιστική διεπαφή βιβλίου: 4 θέματα (Αυτόματο, Χαρτί `#FAF8F4`, Φωτεινό `#FFFFFF`, Σκούρο `#141414`), προεπιλεγμένη γραμματοσειρά `21 pt` (`14..40 pt`), Sans-Serif / Serif, σελιδοδείκτες, αντιγραφή και κοινοποίηση, ακριβής επαναφορά θέσης ανάγνωσης, υποστήριξη RTL.
- Άμεση αναζήτηση πλήρους κειμένου εκτός σύνδεσης (SQLite FTS5 + BM25): προκατασκευασμένο ευρετήριο (`0 ms`), ακριβείς φράσεις, προθέματα, αφαίρεση τόνων, φίλτρο ανά βιβλίο ή Διαθήκη.
- 100% εκτός σύνδεσης και ιδιωτικό: **0 δικαιώματα** στο `AndroidManifest.xml`, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## Χειρονομίες ανάγνωσης

| Χειρονομία | Ενέργεια |
|---|---|
| Σύρσιμο 1 δακτύλου αριστερά (`←`) | Επόμενο κεφάλαιο |
| Σύρσιμο 1 δακτύλου δεξιά (`→`) | Προηγούμενο κεφάλαιο |
| Σύρσιμο 2 δακτύλων αριστερά (`←`) | Επόμενο βιβλίο |
| Σύρσιμο 2 δακτύλων δεξιά (`→`) | Προηγούμενο βιβλίο |
| Άνοιγμα / κλείσιμο 2 δακτύλων | Μεγέθυνση / σμίκρυνση γραμματοσειράς (`14..40 pt`) |

## Γρήγορη μεταγλώττιση (Android)

Απαιτεί JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) και Python 3 με `pillow`.

```bash
git clone -b gr --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## Παγκόσμιος χάρτης κάλυψης (110 γλώσσες)

![Παγκόσμιος χάρτης κάλυψης (110 γλώσσες)](./world_coverage_110.svg)

## Και οι 110 γλώσσες του έργου (ανά χώρα)

| # | Χώρα | Γλώσσα | Κωδικός γλώσσας | Ομιλητές | Κεφάλαια / Εδάφια | Κλάδος | Μετάφραση |
|---:|---|---|---|---:|---:|---|---|
| 1 | Αίγυπτος, Σαουδική Αραβία, Ιράκ, Μαρόκο | [Αραβικά (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 εκατ. | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 2 | Αζερμπαϊτζάν | [Αζερμπαϊτζανικά (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 εκατ. | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | Αιθιοπία, Κένυα | [Ορόμο (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 εκατ. | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 4 | Αιθιοπία | [Αμχαρικά (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 εκατ. | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 5 | Αλβανία, Κοσσυφοπέδιο | [Αλβανικά (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 εκατ. | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 6 | Αρμενία | [Αρμενικά (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 εκατ. | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 7 | Αφγανιστάν, Πακιστάν | [Πάστο (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 εκατ. | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 8 | Αϊτή | [Αϊτιανά (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 εκατ. | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 9 | Βατικανό | [Λατινικά (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | λειτουργική | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 10 | Βιετνάμ | [Βιετναμικά (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 εκατ. | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 11 | Βοσνία - Ερζεγοβίνη | [Βοσνιακά (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 εκατ. | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 12 | Βουλγαρία | [Βουλγαρικά (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 εκατ. | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 13 | Βραζιλία, Πορτογαλία, Αγκόλα, Μοζαμβίκη | [Πορτογαλικά (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 εκατ. | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 14 | Βόρεια Μακεδονία | [Σλαβομακεδονικά (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 εκατ. | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 15 | Γαλλία, Βέλγιο, Ελβετία, Καναδάς | [Γαλλικά (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 εκατ. | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 16 | Γερμανία, Αυστρία, Ελβετία | [Γερμανικά (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 εκατ. | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 17 | Γεωργία | [Γεωργιανά (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 εκατ. | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 18 | Δανία, Γροιλανδία | [Δανικά (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 εκατ. | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 19 | Διεθνής | [Εσπεράντο (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 εκατ. | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 20 | Ελλάδα, Κύπρος | **▶ Ελληνικά** | `gr` | ~13.5 εκατ. | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 21 | Ερυθραία, Αιθιοπία | [Τιγκρινικά (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 εκατ. | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 22 | Εσθονία | [Εσθονικά (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 εκατ. | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 23 | Ζιμπάμπουε, Μοζαμβίκη | [Σόνα (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 εκατ. | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 24 | Ηνωμένες Πολιτείες, Ηνωμένο Βασίλειο, Καναδάς, Αυστραλία | [Αγγλικά (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 εκατ. | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 25 | Ηνωμένο Βασίλειο | [Ουαλικά (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 εκατ. | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 26 | Ηνωμένο Βασίλειο | [Σκωτικά Κελτικά (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 εκατ. | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 27 | Ιαπωνία | [Ιαπωνικά (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 εκατ. | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 28 | Ινδονησία | [Ινδονησιακά (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 εκατ. | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 29 | Ινδονησία | [Ιαβανικά (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 εκατ. | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 30 | Ινδονησία | [Σουνδανικά (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 εκατ. | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 31 | Ιράν, Αφγανιστάν | [Περσικά (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 εκατ. | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 32 | Ιρλανδία | [Ιρλανδικά (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 εκατ. | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 33 | Ισλανδία | [Ισλανδικά (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 εκατ. | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 34 | Ισπανία, Ανδόρα | [Καταλανικά (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 εκατ. | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 35 | Ισπανία, Μεξικό, Αργεντινή, Κολομβία | [Ισπανικά (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 εκατ. | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 36 | Ισπανία, Γαλλία | [Βασκικά (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 εκατ. | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 37 | Ισπανία | [Γαλικιανά (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 εκατ. | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 38 | Ισραήλ | [Εβραϊκά (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 εκατ. | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 39 | Ιταλία, Ελβετία | [Ιταλικά (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 εκατ. | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 40 | Κίνα, Καζακστάν | [Ουιγουρικά (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 εκατ. | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 41 | Κίνα, Ταϊβάν, Σιγκαπούρη | [Κινεζικά (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 εκατ. | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 42 | Καζακστάν | [Καζακικά (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 εκατ. | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 43 | Καμπότζη | [Χμερ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 εκατ. | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 44 | Κιργιστάν | [Κιργιζικά (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 εκατ. | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 45 | Κονγκό - Κινσάσα, Κονγκό - Μπραζαβίλ | [Λινγκάλα (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 εκατ. | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 46 | Κροατία, Βοσνία - Ερζεγοβίνη | [Κροατικά (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 εκατ. | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 47 | Λάος | [Λαοτινά (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 εκατ. | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 48 | Λετονία | [Λετονικά (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 εκατ. | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 49 | Λευκορωσία | [Λευκορωσικά (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 εκατ. | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 50 | Λιθουανία | [Λιθουανικά (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 εκατ. | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 51 | Μάλτα | [Μαλτεζικά (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 εκατ. | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 52 | Μαδαγασκάρη | [Μαλγασικά (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 εκατ. | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 53 | Μαλαισία, Μπρουνέι, Σιγκαπούρη | [Μαλαισιανά (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 εκατ. | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 54 | Μιανμάρ (Βιρμανία) | [Βιρμανικά (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 εκατ. | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 55 | Μογγολία, Κίνα | [Μογγολικά (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 εκατ. | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 56 | Μπανγκλαντές, Ινδία | [Βεγγαλικά (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 εκατ. | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 57 | Νέα Ζηλανδία | [Μαορί (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 εκατ. | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 58 | Νεπάλ, Ινδία, Μπουτάν | [Νεπαλικά (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 εκατ. | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 59 | Νιγηρία, Νίγηρας, Γκάνα | [Χάουσα (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 εκατ. | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 60 | Νιγηρία | [Ίγκμπο (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 εκατ. | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 61 | Νιγηρία, Μπενίν, Τόγκο | [Γιορούμπα (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 εκατ. | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 62 | Νορβηγία | [Νορβηγικά (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 εκατ. | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 63 | Νότια Αφρική, Ναμίμπια | [Αφρικάανς (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 εκατ. | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 64 | Νότια Αφρική | [Κόσα (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 εκατ. | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 65 | Νότια Αφρική | [Ζουλού (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 εκατ. | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 66 | Νότια Κορέα, Βόρεια Κορέα | [Κορεατικά (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 εκατ. | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 67 | Ολλανδία, Βέλγιο, Σουρινάμ | [Ολλανδικά (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 εκατ. | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 68 | Ουγγαρία | [Ουγγρικά (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 εκατ. | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 69 | Ουζμπεκιστάν, Αφγανιστάν | [Ουζμπεκικά (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 εκατ. | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 70 | Ουκρανία | [Ουκρανικά (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 εκατ. | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 71 | Πακιστάν, Ινδία | [Ούρντου (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 εκατ. | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 72 | Πακιστάν, Ινδία | [Σίντι (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 εκατ. | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 73 | Πακιστάν, Ινδία | [Παντζαπικά (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 εκατ. | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 74 | Παραγουάη, Αργεντινή | [Γκουαρανί (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 εκατ. | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 75 | Περού, Βολιβία, Ισημερινός | [Κέτσουα (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 εκατ. | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 76 | Πολωνία | [Πολωνικά (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 εκατ. | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 77 | Ρουάντα, Ουγκάντα, Κονγκό - Κινσάσα | [Κινιαρουάντα (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 εκατ. | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 78 | Ρουμανία, Μολδαβία | [Ρουμανικά (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 εκατ. | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 79 | Ρωσία | [Μπασκίρ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 εκατ. | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 80 | Ρωσία | [Τσετσενικά (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 εκατ. | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 81 | Ρωσία, Λευκορωσία, Καζακστάν | [Ρωσικά (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 εκατ. | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 82 | Ρωσία, Λευκορωσία, Ουκρανία, Σερβία | [Εκκλησιαστικά Σλαβικά (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | λειτουργική | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 83 | Ρωσία | [Ταταρικά (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 εκατ. | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 84 | Ρωσία | [Τσουβασικά (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 εκατ. | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 85 | Σερβία, Μαυροβούνιο, Βοσνία - Ερζεγοβίνη | [Σερβικά (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 εκατ. | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 86 | Σλοβακία | [Σλοβακικά (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 εκατ. | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 87 | Σλοβενία | [Σλοβενικά (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 εκατ. | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 88 | Σομαλία, Αιθιοπία, Τζιμπουτί | [Σομαλικά (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 εκατ. | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 89 | Σουηδία, Φινλανδία | [Σουηδικά (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 εκατ. | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 90 | Σρι Λάνκα | [Σινχαλεζικά (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 εκατ. | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 91 | Συρία, Ιράκ, Λίβανος | [Συριακά (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | λειτουργική | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 92 | Τανζανία, Κένυα, Ουγκάντα, Κονγκό - Κινσάσα | [Σουαχίλι (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 εκατ. | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 93 | Τατζικιστάν | [Τατζικικά (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 εκατ. | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 94 | Ταϊλάνδη | [Ταϊλανδικά (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 εκατ. | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 95 | Τουρκία, Ιράκ, Ιράν, Συρία | [Κουρδικά (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 εκατ. | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 96 | Τουρκία, Κύπρος | [Τουρκικά (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 εκατ. | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 97 | Τουρκμενιστάν | [Τουρκμενικά (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 εκατ. | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 98 | Τσεχία | [Τσεχικά (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 εκατ. | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 99 | Φιλιππίνες | [Σεμπουάνο (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 εκατ. | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 100 | Φιλιππίνες | [Φιλιππινικά (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 εκατ. | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 101 | Φινλανδία | [Φινλανδικά (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 εκατ. | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 102 | Ινδία | [Μαραθικά (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 εκατ. | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | Ινδία | [Χίντι (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 εκατ. | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | Ινδία | [Ασαμικά (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 εκατ. | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | Ινδία | [Γκουτζαρατικά (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 εκατ. | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | Ινδία | [Όντια (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 εκατ. | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | Ινδία, Σρι Λάνκα, Σιγκαπούρη | [Ταμιλικά (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 εκατ. | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | Ινδία | [Τελούγκου (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 εκατ. | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | Ινδία | [Κανάντα (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 εκατ. | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | Ινδία | [Μαλαγιαλαμικά (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 εκατ. | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
