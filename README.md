# مۇقەددەس كىتاب (Android) — ئۇيغۇرچە (`ug`)

BibleXML دىن قۇرۇلغان Android ئۈچۈن تورسىز مۇقەددەس كىتاب ئەپى (Kotlin + Jetpack Compose + SQLite FTS5).

- **تىل كودى**: `ug`
- **Android بوغچىسى**: `site.theholybible.ugbible`
- **Git تارمىقى**: [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug)
- **دۆلەتلەر**: جۇڭگو, قازاقىستان
- **سۆزلىگۈچىلەر**: ~13 مىليون
- **تەرجىمە**: Муқәддәс Китап
- **مەزمۇن**: **66 كىتاب**, **1189 باب**, **30 779 ئايەت**
- **تور بېكەت**: [theholybible.site](https://theholybible.site)
- **مەخپىيەتلىك سىياسىتى**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ئاساسلىق ئالاھىدىلىكلەر

- ئاددىي كىتاب كۆرۈنمە يۈزى: 4 تېما (ئاپتوماتىك، قەغەز `#FAF8F4`، يورۇق `#FFFFFF`، قاراڭغۇ `#141414`)، ئەسلى خەت چوڭلۇقى `21 pt` (`14..40 pt`)، خەتكۈچ، كۆچۈرۈش ۋە ھەمبەھىرلەش، ئوقۇش ئورنىنى ساقلاش، تولۇق RTL قوللاش.
- دەرھال تورسىز تولۇق تېكىست ئىزدەش (SQLite FTS5 + BM25): ئالدىن قۇرۇلغان كۆرسەتكۈچ (`0 ms`)، ئېنىق جۈملىلەر، كىتاب ياكى ئەھدە بويىچە سۈزۈش.
- 100% تورسىز ۋە شەخسىي: `AndroidManifest.xml` دا **0 ئىجازەت**، Android 16 (`targetSdk = 36`, `minSdk = 24`)، 16 KB page size، Edge-to-edge، AAB.

## ئوقۇش قول ئىشارەتلىرى

| ئىشارەت | مەشغۇلات |
|---|---|
| 1 بارماق سولغا سىيرىش (`←`) | كېيىنكى باب |
| 1 بارماق ئوڭغا سىيرىش (`→`) | ئالدىنقى باب |
| 2 بارماق سولغا سىيرىش (`←`) | كېيىنكى كىتاب |
| 2 بارماق ئوڭغا سىيرىش (`→`) | ئالدىنقى كىتاب |
| 2 بارماقنى ئېچىش / يېپىش | خەت چوڭلۇقىنى چوڭايتىش / كىچىكلىتىش (`14..40 pt`) |

## تېز قۇرۇش (Android)

JDK 17، Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ۋە `pillow` بار Python 3 كېرەك.

```bash
git clone -b ug --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## دۇنيا خەرىتىسى (110 تىل)

![دۇنيا خەرىتىسى (110 تىل)](./world_coverage_110.svg)

## تۈردىكى بارلىق 110 تىل (دۆلەتلەر بويىچە)

| # | دۆلەت | تىل | تىل كودى | سۆزلىگۈچىلەر | بابلار / ئايەتلەر | تارماق | تەرجىمە |
|---:|---|---|---|---:|---:|---|---|
| 1 | ئافغانىستان, پاكىستان | [پۇشتۇچە (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 مىليون | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 2 | ئالبانىيە, كوسوۋو | [ئالبانچە (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 مىليون | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 3 | ئامېرىكا قوشما ئىشتاتلىرى, بىرلەشمە پادىشاھلىق, كانادا, ئاۋسترالىيە | [ئىنگلىزچە (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 مىليون | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 4 | ئىتالىيە, شىۋېتسارىيە | [ئىتالىيانچە (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 مىليون | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 5 | ئىران, ئافغانىستان | [پارسچە (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 مىليون | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 6 | ئىرېلاندىيە | [ئىرېلاندچە (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 مىليون | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 7 | ئىسرائىلىيە | [ئىبرانىيچە (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 مىليون | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 8 | ئىسلاندىيە | [ئىسلاندچە (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 مىليون | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 9 | ئىسپانىيە, ئاندوررا | [كاتالانچە (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 مىليون | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 10 | ئىسپانىيە, مېكسىكا, ئارگېنتىنا, كولومبىيە | [ئىسپانچە (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 مىليون | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 11 | ئىسپانىيە, فىرانسىيە | [باسكىچە (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 مىليون | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 12 | ئىسپانىيە | [گالىچە (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 مىليون | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 13 | ئۆزبېكىستان, ئافغانىستان | [ئۆزبېكچە (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 مىليون | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 14 | ئۇكرائىنا | [ئۇكرائىنچە (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 مىليون | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 15 | ئېرىترىيە, ئېفىيوپىيە | [تىگرىنياچە (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 مىليون | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 16 | ئېستونىيە | [ئېستونچە (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 مىليون | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 17 | ئېفىيوپىيە, كېنىيە | [ئوروموچە (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 مىليون | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 18 | ئېفىيوپىيە | [ئامھارچە (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 مىليون | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 19 | ئەرمېنىيە | [ئەرمېنچە (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 مىليون | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 20 | ئەزەربەيجان | [ئەزەربەيجانچە (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 مىليون | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 21 | بوسىنىيە ۋە گېرتسېگوۋىنا | [بوسىنچە (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 مىليون | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 22 | بىرازىلىيە, پورتۇگالىيە, ئانگولا, موزامبىك | [پورتۇگالچە (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 مىليون | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 23 | بىرلەشمە پادىشاھلىق | [ۋېلشچە (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 مىليون | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 24 | بىرلەشمە پادىشاھلىق | [شوتلاندىيە گايلچىسى (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 مىليون | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 25 | بىرما | [بىرماچە (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 مىليون | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 26 | بۇلغارىيە | [بۇلغارچە (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 مىليون | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 27 | بېلارۇسىيە | [بېلارۇسچە (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 مىليون | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 28 | بېنگال, ھىندىستان | [بېنگالچە (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 مىليون | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 29 | تاجىكىستان | [تاجىكچە (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 مىليون | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 30 | تانزانىيە, كېنىيە, ئۇگاندا, كونگو - كىنشاسا | [سىۋاھىلچە (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 مىليون | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 31 | تايلاند | [تايلاندچە (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 مىليون | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 32 | تۈركمەنىستان | [تۈركمەنچە (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 مىليون | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 33 | تۈركىيە, ئىراق, ئىران, سۇرىيە | [كۇردچە (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 مىليون | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 34 | تۈركىيە, سىپرۇس | [تۈركچە (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 مىليون | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 35 | جۇڭگو, قازاقىستان | **▶ ئۇيغۇرچە** | `ug` | ~13 مىليون | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 36 | جۇڭگو, تەيۋەن, سىنگاپور | [خەنزۇچە (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 مىليون | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 37 | جەنۇبىي ئافرىقا, نامىبىيە | [ئافرىكانچە (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 مىليون | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 38 | جەنۇبىي ئافرىقا | [خوساچە (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 مىليون | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 39 | جەنۇبىي ئافرىقا | [زۇلۇچە (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 مىليون | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 40 | خەلقئارالىق | [ئېسپرانتوچە (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 مىليون | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 41 | دانىيە, گىرېنلاندىيە | [دانىشچە (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 مىليون | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 42 | رومىنىيە, مولدوۋا | [رومىنچە (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 مىليون | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 43 | رىۋاندا, ئۇگاندا, كونگو - كىنشاسا | [كېنىيەرىۋانداچە (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 مىليون | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 44 | رۇسىيە | [باشقىرتچە (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 مىليون | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 45 | رۇسىيە | [چېچىنچە (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 مىليون | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 46 | رۇسىيە, بېلارۇسىيە, قازاقىستان | [رۇسچە (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 مىليون | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 47 | رۇسىيە, بېلارۇسىيە, ئۇكرائىنا, سېربىيە | [قەدىمكى سلاۋيانچە (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | دىنىي | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 48 | رۇسىيە | [تاتارچە (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 مىليون | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 49 | رۇسىيە | [چۇۋاشچە (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 مىليون | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 50 | زىمبابۋې, موزامبىك | [شوناچە (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 مىليون | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 51 | سومالى, ئېفىيوپىيە, جىبۇتى | [سومالىچە (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 مىليون | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 52 | سىرىلانكا | [سىنگالچە (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 مىليون | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 53 | سىلوۋاكىيە | [سىلوۋاكچە (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 مىليون | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 54 | سىلوۋېنىيە | [سىلوۋېنچە (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 مىليون | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 55 | سۇرىيە, ئىراق, لىۋان | [سۇرىيەچە (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | دىنىي | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 56 | سېربىيە, قارا تاغ, بوسىنىيە ۋە گېرتسېگوۋىنا | [سېربچە (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 مىليون | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 57 | شىمالىي ماكېدونىيە | [ماكېدونچە (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 مىليون | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 58 | شىۋېتسىيە, فىنلاندىيە | [شىۋېدچە (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 مىليون | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 59 | فىرانسىيە, بېلگىيە, شىۋېتسارىيە, كانادا | [فىرانسۇزچە (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 مىليون | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 60 | فىلىپپىن | [سېبۇچە (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 مىليون | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 61 | فىلىپپىن | [فىلىپپىنچە (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 مىليون | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 62 | فىنلاندىيە | [فىنچە (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 مىليون | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 63 | قازاقىستان | [قازاقچە (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 مىليون | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 64 | قىرغىزىستان | [قىرغىزچە (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 مىليون | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 65 | كامبودژا | [كىمېرچە (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 مىليون | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 66 | كورېيە, چاۋشيەن | [كورېيەچە (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 مىليون | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 67 | كونگو - كىنشاسا, كونگو - بىراززاۋىل | [لىنگالاچە (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 مىليون | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 68 | كىرودىيە, بوسىنىيە ۋە گېرتسېگوۋىنا | [كىرودىچە (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 مىليون | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 69 | لائوس | [لائوسچە (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 مىليون | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 70 | لاتۋىيە | [لاتچە (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 مىليون | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 71 | لىتۋانىيە | [لىتۋانىچە (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 مىليون | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 72 | ماداغاسقار | [مالاگاسچە (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 مىليون | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 73 | مالايسىيا, بىرۇنېي, سىنگاپور | [مالايچە (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 مىليون | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 74 | مالتا | [مالتاچە (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 مىليون | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 75 | موڭغۇلىيە, جۇڭگو | [موڭغۇلچە (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 مىليون | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 76 | مىسىر, سەئۇدىي ئەرەبىستان, ئىراق, ماراكەش | [ئەرەبچە (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 مىليون | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 77 | نورۋېگىيە | [نورۋېگچە (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 مىليون | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 78 | نىگېرىيە, نىگېر, گانا | [خائۇساچە (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 مىليون | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 79 | نىگېرىيە | [ئىگبوچە (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 مىليون | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 80 | نىگېرىيە, بېنىن, توگو | [يورۇباچە (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 مىليون | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 81 | نېپال, ھىندىستان, بۇتان | [نېپالچە (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 مىليون | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 82 | ياپونىيە | [ياپونچە (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 مىليون | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 83 | يېڭى زېلاندىيە | [ماۋرىچە (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 مىليون | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 84 | پاراگۋاي, ئارگېنتىنا | [گۇئارانىچە (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 مىليون | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 85 | پاكىستان, ھىندىستان | [ئوردۇچە (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 مىليون | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 86 | پاكىستان, ھىندىستان | [سىندىچە (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 مىليون | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 87 | پاكىستان, ھىندىستان | [پەنجابچە (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 مىليون | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 88 | پولشا | [پولەكچە (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 مىليون | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 89 | پېرۇ, بولىۋىيە, ئېكۋاتور | [كېچىۋاچە (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 مىليون | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 90 | چېخ جۇمھۇرىيىتى | [چېخچە (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 مىليون | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 91 | گوللاندىيە, بېلگىيە, سۇرىنام | [گوللاندچە (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 مىليون | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 92 | گىرۇزىيە | [گىرۇزچە (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 مىليون | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 93 | گىرېتسىيە, سىپرۇس | [گىرېكچە (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 مىليون | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 94 | گېرمانىيە, ئاۋىستىرىيە, شىۋېتسارىيە | [گېرمانچە (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 مىليون | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 95 | ھايتى | [ھايتىچە (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 مىليون | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 96 | ھىندونېزىيە | [ھىندونېزچە (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 مىليون | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 97 | ھىندونېزىيە | [ياۋاچە (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 مىليون | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 98 | ھىندونېزىيە | [سۇنداچە (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 مىليون | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 99 | ۋاتىكان | [لاتىنچە (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | دىنىي | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 100 | ۋىيېتنام | [ۋىيېتنامچە (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 مىليون | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 101 | ۋېنگىرىيە | [ۋېنگىرچە (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 مىليون | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 102 | ھىندىستان | [ماراتىچە (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 مىليون | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ھىندىستان | [ھىندىچە (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 مىليون | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ھىندىستان | [ئاسامچە (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 مىليون | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ھىندىستان | [گۇجاراتچە (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 مىليون | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ھىندىستان | [ئودىياچە (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 مىليون | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ھىندىستان, سىرىلانكا, سىنگاپور | [تامىلچە (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 مىليون | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ھىندىستان | [تېلۇگۇچە (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 مىليون | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ھىندىستان | [كانناداچە (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 مىليون | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ھىندىستان | [مالايالامچە (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 مىليون | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
