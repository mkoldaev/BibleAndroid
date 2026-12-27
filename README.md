# תנ"ך והברית החדשה (Android) — עברית (`heb`)

אפליקציית תנ״ך לא מקוונת לאנדרואיד (Kotlin + Jetpack Compose + SQLite FTS5) הבנויה מ-BibleXML.

- **קוד שפה**: `heb`
- **חבילת אנדרואיד**: `site.theholybible.hebbible`
- **ענף Git**: [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb)
- **מדינות**: ישראל
- **דוברים**: ~9.5 מיליון
- **תרגום**: Masoretic OT + NT
- **תוכן**: **66 ספרים**, **1189 פרקים**, **31 102 פסוקים**
- **אתר אינטרנט**: [theholybible.site](https://theholybible.site)
- **מדיניות פרטיות**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## תכונות עיקריות

- ממשק קריאה מינימליסטי דמוי ספר: 4 ערכות נושא (אוטומטי, נייר `#FAF8F4`, בהיר `#FFFFFF`, כהה `#141414`), גודל גופן ברירת מחדל `21 pt` (`14..40 pt`), סימניות, העתקה ושיתוף, שמירת מיקום קריאה מדויק, תמיכה מלאה ב-RTL.
- חיפוש טקסט מלא מיידי ללא אינטרנט (SQLite FTS5 + BM25): אינדקס בנוי מראש (`0 ms`), ביטויים מדויקים, הסרת ניקוד, סינון לפי ספר או ברית.
- 100% לא מקוון ופרטי: **0 הרשאות** ב-`AndroidManifest.xml`, אנדרואיד 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## מחוות קריאה

| מחווה | פעולה |
|---|---|
| החלקה עם אצבע אחת שמאלה (`←`) | הפרק הבא |
| החלקה עם אצבע אחת ימינה (`→`) | הפרק הקודם |
| החלקה עם 2 אצבעות שמאלה (`←`) | הספר הבא |
| החלקה עם 2 אצבעות ימינה (`→`) | הספר הקודם |
| פתיחה / צביטה ב-2 אצבעות | הגדלת / הקטנת גודל הגופן (`14..40 pt`) |

## בנייה מהירה (Android)

דורש JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ו-Python 3 עם `pillow`.

```bash
git clone -b heb --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## מפת כיסוי עולמית (110 שפות)

![מפת כיסוי עולמית (110 שפות)](./world_coverage_110.svg)

## כל 110 השפות בפרויקט (מקובצות לפי מדינה)

| # | מדינה | שפה | קוד שפה | דוברים | פרקים / פסוקים | ענף | תרגום |
|---:|---|---|---|---:|---:|---|---|
| 1 | אוזבקיסטן, אפגניסטן | [אוזבקית (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 מיליון | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 2 | אוקראינה | [אוקראינית (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 מיליון | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 3 | אזרבייג׳ן | [אזרית (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 מיליון | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 4 | איטליה, שווייץ | [איטלקית (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 מיליון | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 5 | אינדונזיה | [אינדונזית (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 מיליון | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 6 | אינדונזיה | [יאוואית (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 מיליון | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 7 | אינדונזיה | [סונדנזית (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 מיליון | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 8 | איסלנד | [איסלנדית (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 מיליון | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 9 | איראן, אפגניסטן | [פרסית (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 מיליון | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 10 | אירלנד | [אירית (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 מיליון | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 11 | אלבניה, קוסובו | [אלבנית (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 מיליון | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 12 | אסטוניה | [אסטונית (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 מיליון | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 13 | אפגניסטן, פקיסטן | [פאשטו (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 מיליון | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 14 | אריתריאה, אתיופיה | [תיגרינית (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 מיליון | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 15 | ארמניה | [ארמנית (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 מיליון | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 16 | ארצות הברית, בריטניה, קנדה, אוסטרליה | [אנגלית (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 מיליון | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 17 | אתיופיה, קניה | [אורומו (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 מיליון | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 18 | אתיופיה | [אמהרית (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 מיליון | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 19 | בולגריה | [בולגרית (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 מיליון | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 20 | בוסניה והרצגובינה | [בוסנית (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 מיליון | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 21 | בינלאומי | [אספרנטו (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 מיליון | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 22 | בלארוס | [בלארוסית (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 מיליון | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 23 | בנגלדש, הודו | [בנגלית (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 מיליון | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 24 | ברזיל, פורטוגל, אנגולה, מוזמביק | [פורטוגזית (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 מיליון | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 25 | בריטניה | [וולשית (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 מיליון | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 26 | בריטניה | [גאלית סקוטית (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 מיליון | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 27 | גאורגיה | [גאורגית (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 מיליון | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 28 | גרמניה, אוסטריה, שווייץ | [גרמנית (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 מיליון | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 29 | דנמרק, גרינלנד | [דנית (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 מיליון | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 30 | דרום אפריקה, נמיביה | [אפריקאנס (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 מיליון | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 31 | דרום אפריקה | [קוסה (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 מיליון | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 32 | דרום אפריקה | [זולו (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 מיליון | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 33 | האיטי | [קריאולית (האיטי) (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 מיליון | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 34 | הוותיקן | [לטינית (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ליטורגית | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 35 | הולנד, בלגיה, סורינאם | [הולנדית (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 מיליון | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 36 | הונגריה | [הונגרית (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 מיליון | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 37 | הפיליפינים | [סבואנו (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 מיליון | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 38 | הפיליפינים | [פיליפינית (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 מיליון | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 39 | וייטנאם | [וייטנאמית (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 מיליון | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 40 | זימבבואה, מוזמביק | [שונה (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 מיליון | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 41 | טג׳יקיסטן | [טג׳יקית (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 מיליון | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 42 | טורקיה, עיראק, איראן, סוריה | [כורדית (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 מיליון | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 43 | טורקיה, קפריסין | [טורקית (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 מיליון | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 44 | טורקמניסטן | [טורקמנית (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 מיליון | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 45 | טנזניה, קניה, אוגנדה, קונגו - קינשאסה | [סווהילי (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 מיליון | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 46 | יוון, קפריסין | [יוונית (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 מיליון | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 47 | יפן | [יפנית (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 מיליון | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 48 | ישראל | **▶ עברית** | `heb` | ~9.5 מיליון | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 49 | לאוס | [לאו (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 מיליון | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 50 | לטביה | [לטבית (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 מיליון | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 51 | ליטא | [ליטאית (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 מיליון | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 52 | מדגסקר | [מלגשית (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 מיליון | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 53 | מונגוליה, סין | [מונגולית (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 מיליון | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 54 | מיאנמר (בורמה) | [בורמזית (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 מיליון | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 55 | מלזיה, ברוניי, סינגפור | [מלאית (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 מיליון | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 56 | מלטה | [מלטית (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 מיליון | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 57 | מצרים, ערב הסעודית, עיראק, מרוקו | [ערבית (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 מיליון | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 58 | מקדוניה הצפונית | [מקדונית (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 מיליון | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 59 | נורווגיה | [נורווגית (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 מיליון | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 60 | ניגריה, ניז׳ר, גאנה | [האוסה (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 מיליון | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 61 | ניגריה | [איגבו (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 מיליון | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 62 | ניגריה, בנין, טוגו | [יורובה (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 מיליון | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 63 | ניו זילנד | [מאורית (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 מיליון | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 64 | נפאל, הודו, בהוטן | [נפאלית (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 מיליון | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 65 | סומליה, אתיופיה, ג׳יבוטי | [סומלית (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 מיליון | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 66 | סוריה, עיראק, לבנון | [סורית (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ליטורגית | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 67 | סין, קזחסטן | [אויגורית (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 מיליון | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 68 | סין, טייוואן, סינגפור | [סינית (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 מיליון | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 69 | סלובניה | [סלובנית (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 מיליון | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 70 | סלובקיה | [סלובקית (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 מיליון | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 71 | ספרד, אנדורה | [קטלאנית (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 מיליון | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 72 | ספרד, מקסיקו, ארגנטינה, קולומביה | [ספרדית (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 מיליון | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 73 | ספרד, צרפת | [בסקית (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 מיליון | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 74 | ספרד | [גליציאנית (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 מיליון | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 75 | סרביה, מונטנגרו, בוסניה והרצגובינה | [סרבית (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 מיליון | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 76 | סרי לנקה | [סינהלה (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 מיליון | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 77 | פולין | [פולנית (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 מיליון | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 78 | פינלנד | [פינית (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 מיליון | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 79 | פקיסטן, הודו | [אורדו (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 מיליון | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 80 | פקיסטן, הודו | [סינדהית (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 מיליון | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 81 | פקיסטן, הודו | [פנג׳אבי (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 מיליון | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 82 | פרגוואי, ארגנטינה | [גוארני (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 מיליון | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 83 | פרו, בוליביה, אקוודור | [קצ׳ואה (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 מיליון | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 84 | צרפת, בלגיה, שווייץ, קנדה | [צרפתית (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 מיליון | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 85 | צ׳כיה | [צ׳כית (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 מיליון | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 86 | קונגו - קינשאסה, קונגו - ברזאויל | [לינגלה (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 מיליון | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 87 | קוריאה הדרומית, קוריאה הצפונית | [קוריאנית (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 מיליון | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 88 | קזחסטן | [קזחית (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 מיליון | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 89 | קירגיזסטן | [קירגיזית (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 מיליון | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 90 | קמבודיה | [חמרית (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 מיליון | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 91 | קרואטיה, בוסניה והרצגובינה | [קרואטית (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 מיליון | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 92 | רואנדה, אוגנדה, קונגו - קינשאסה | [קנירואנדית (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 מיליון | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 93 | רומניה, מולדובה | [רומנית (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 מיליון | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 94 | רוסיה | [בשקירית (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 מיליון | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 95 | רוסיה | [צ׳צ׳נית (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 מיליון | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 96 | רוסיה, בלארוס, קזחסטן | [רוסית (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 מיליון | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 97 | רוסיה, בלארוס, אוקראינה, סרביה | [סלאבית כנסייתית עתיקה (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ליטורגית | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 98 | רוסיה | [טטרית (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 מיליון | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 99 | רוסיה | [צ׳ובאש (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 מיליון | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 100 | שוודיה, פינלנד | [שוודית (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 מיליון | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 101 | תאילנד | [תאית (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 מיליון | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 102 | הודו | [מראטהי (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 מיליון | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | הודו | [הינדי (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 מיליון | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | הודו | [אסאמית (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 מיליון | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | הודו | [גוג׳ארטי (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 מיליון | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | הודו | [אורייה (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 מיליון | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | הודו, סרי לנקה, סינגפור | [טמילית (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 מיליון | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | הודו | [טלוגו (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 מיליון | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | הודו | [קנאדה (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 מיליון | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | הודו | [מליאלאם (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 מיליון | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
