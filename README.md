# مقدس ڪتاب (Android) — سنڌي (`sd`)

Android لاءِ آف لائن بائيبل ايپ (Kotlin + Jetpack Compose + SQLite FTS5) جيڪا BibleXML مان ٺهيل آهي.

- **ٻولي جو ڪوڊ**: `sd`
- **Android پيڪيج**: `site.theholybible.sdbible`
- **Git شاخ**: [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd)
- **ملڪ**: پاڪستان, ڀارت
- **ڳالهائيندڙ**: ~35 ملين
- **ترجمو**: Sindhi Bible
- **مواد**: **66 ڪتاب**, **1189 باب**, **31 103 آيتون**
- **ويب سائيٽ**: [theholybible.site](https://theholybible.site)
- **رازداري پاليسي**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## اهم خاصيتون

- سادي ڪتابي انٽرفيس: 4 ٿيم (آٽو، پيپر `#FAF8F4`، روشن `#FFFFFF`، اونداهو `#141414`)، ڊيفالٽ فانٽ `21 pt` (`14..40 pt`)، بڪ مارڪس، ڪاپي ۽ شيئر، پڙهڻ جي جاءِ محفوظ ڪرڻ، مڪمل RTL سپورٽ.
- فوري آف لائن مڪمل متن ڳولا (SQLite FTS5 + BM25): اڳواٽ ٺهيل انڊيڪس (`0 ms`)، صحيح جملا، ڪتاب يا عهد نامي مطابق فلٽر.
- 100% آف لائن ۽ نجي: `AndroidManifest.xml` ۾ **0 اجازتون**، Android 16 (`targetSdk = 36`, `minSdk = 24`)، 16 KB page size، Edge-to-edge، AAB.

## پڙهڻ جا اشارا

| اشارو | عمل |
|---|---|
| 1 آڱر کاٻي طرف سوائپ (`←`) | اڳيون باب |
| 1 آڱر ساڄي طرف سوائپ (`→`) | پويون باب |
| 2 آڱريون کاٻي طرف سوائپ (`←`) | اڳيون ڪتاب |
| 2 آڱريون ساڄي طرف سوائپ (`→`) | پويون ڪتاب |
| 2 آڱريون کولڻ / ملائڻ | فانٽ سائيز وڌائڻ / گهٽائڻ (`14..40 pt`) |

## تيز بلڊ (Android)

JDK 17، Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ۽ `pillow` سان Python 3 گهربل آهي.

```bash
git clone -b sd --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## دنيا جو نقشو (110 ٻوليون)

![دنيا جو نقشو (110 ٻوليون)](./world_coverage_110.svg)

## پروجيڪٽ جون سڀ 110 ٻوليون (ملڪن موجب)

| # | ملڪ | ٻولي | ٻولي جو ڪوڊ | ڳالهائيندڙ | باب / آيتون | شاخ | ترجمو |
|---:|---|---|---|---:|---:|---|---|
| 1 | آئرلينڊ | [آئرش (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ملين | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 2 | آئس لينڊ | [آئيس لينڊڪ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ملين | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 3 | آذربائيجان | [آزربائيجاني (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ملين | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 4 | آمريڪا جون گڏيل رياستون, برطانيہ, ڪينيڊا, آسٽريليا | [انگريزي (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ملين | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 5 | اتر مقدونيا | [ميسي ڊونيائي (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ملين | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 6 | ارمینیا | [ارماني (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ملين | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 7 | ازبڪستان, افغانستان | [ازبڪ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ملين | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 8 | اسرائيل | [عبراني (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ملين | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 9 | اسپين, اندورا | [ڪيٽالان (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ملين | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 10 | اسپين, ميڪسيڪو, ارجنٽينا, ڪولمبيا | [هسپانوي (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ملين | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 11 | اسپين, فرانس | [باسق (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ملين | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 12 | اسپين | [گليشئين (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ملين | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 13 | افغانستان, پاڪستان | [پشتو (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ملين | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 14 | البانيا, ڪوسووو | [الباني (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ملين | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 15 | انڊونيشيا | [انڊونيشي (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ملين | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 16 | انڊونيشيا | [جاونيز (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ملين | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 17 | انڊونيشيا | [سوڊاني (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ملين | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 18 | ايران, افغانستان | [فارسي (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ملين | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 19 | ايريٽيريا, ايٿوپيا | [تگرينيائي (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ملين | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 20 | ايسٽونيا | [ايستونائي (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ملين | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 21 | ايٿوپيا, ڪينيا | [اورومو (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ملين | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 22 | ايٿوپيا | [امهاري (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ملين | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 23 | اٽلي, سوئزرلينڊ | [اطالوي (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ملين | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 24 | برازيل, پرتگال, انگولا, موزمبیق | [پورٽگليز (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ملين | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 25 | برطانيہ | [ويلش (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ملين | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 26 | برطانيہ | [اسڪاٽش گيلڪ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ملين | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 27 | بلغاريا | [بلغاريائي (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ملين | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 28 | بنگلاديش, ڀارت | [بنگلا (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ملين | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 29 | بوسنيا ۽ ھرزيگوينا | [بوسنيائي (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ملين | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 30 | بين الاقوامي | [ايسپرانٽو (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ملين | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 31 | بیلارس | [بيلاروسي (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ملين | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 32 | تاجڪستان | [تاجڪ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ملين | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 33 | ترڪمانستان | [ترڪمين (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ملين | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 34 | ترڪي, عراق, ايران, شام | [ڪردي (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ملين | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 35 | ترڪي, سائپرس | [ترڪش (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ملين | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 36 | تنزانيا, ڪينيا, يوگنڊا, ڪانگو -ڪنشاسا | [سواحيلي (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ملين | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 37 | جارجيا | [جارجيائي (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ملين | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 38 | جاپان | [جاپاني (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ملين | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 39 | جرمني, آسٽريا, سوئزرلينڊ | [جرمن (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ملين | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 40 | روانڊا, يوگنڊا, ڪانگو -ڪنشاسا | [ڪنيار وانڊا (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ملين | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 41 | روس | [ڪينيڊا (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ملين | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 42 | روس | [چیچن (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ملين | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 43 | روس, بیلارس, قازقستان | [روسي (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ملين | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 44 | روس, بیلارس, يوڪرين, سربيا | [چرچ سلاوی (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | مذهبي | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 45 | روس | [تاتار (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ملين | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 46 | روس | [چو واش (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ملين | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 47 | رومانيا, مالدووا | [روماني (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ملين | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 48 | زمبابوي, موزمبیق | [شونا (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ملين | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 49 | سربيا, مونٽي نيگرو, بوسنيا ۽ ھرزيگوينا | [سربيائي (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ملين | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 50 | سري لنڪا | [سنهالا (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ملين | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 51 | سلوواڪيا | [سلواڪي (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ملين | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 52 | سلوینیا | [سلوويني (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ملين | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 53 | سوئيڊن, فن لينڊ | [سويڊش (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ملين | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 54 | سوماليا, ايٿوپيا, ڊجبيوتي | [سومالي (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ملين | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 55 | شام, عراق, لبنان | [شامي (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | مذهبي | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 56 | فرانس, بيلجيم, سوئزرلينڊ, ڪينيڊا | [فرانسيسي (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ملين | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 57 | فلپائن | [سبوانو (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ملين | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 58 | فلپائن | [فلپائني (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ملين | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 59 | فن لينڊ | [فنش (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ملين | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 60 | قازقستان | [قازق (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ملين | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 61 | لائوس | [لائو (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ملين | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 62 | لاتويا | [لاتوين (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ملين | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 63 | لٿونيا | [ليٿونيائي (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ملين | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 64 | مالٽا | [مالٽي (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ملين | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 65 | مدگاسڪر | [ملاگاسي (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ملين | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 66 | مصر, سعودي عرب, عراق, مراڪش | [عربي (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ملين | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 67 | ملائيشيا, برونائي, سنگاپور | [ملي (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ملين | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 68 | منگوليا, چين | [منگولي (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ملين | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 69 | ميانمار (برما) | [برمي (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ملين | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 70 | نائيجيريا, نائيجر, گهانا | [هوسا (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ملين | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 71 | نائيجيريا | [اگبو (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ملين | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 72 | نائيجيريا, بينن, ٽوگو | [يوروبا (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ملين | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 73 | ناروي | [Norsk](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ملين | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 74 | نيدرلينڊ, بيلجيم, سورينام | [ڊچ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ملين | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 75 | نيو زيلينڊ | [مائوري (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ملين | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 76 | نيپال, ڀارت, ڀوٽان | [نيپالي (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ملين | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 77 | هنگري | [هنگري (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ملين | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 78 | هيٽي | [هيٽي ڪرولي (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ملين | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 79 | ويتنام | [ويتنامي (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ملين | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 80 | ويٽڪين سٽي | [لاطيني (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | مذهبي | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 81 | يونان, سائپرس | [يوناني (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ملين | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 82 | يوڪرين | [يوڪراني (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ملين | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 83 | پاڪستان, ڀارت | [اردو](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ملين | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 84 | پاڪستان, ڀارت | **▶ سنڌي** | `sd` | ~35 ملين | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 85 | پاڪستان, ڀارت | [پنجابي (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ملين | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 86 | پولينڊ | [پولش (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ملين | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 87 | پيراگوءِ, ارجنٽينا | [گواراني (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ملين | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 88 | پيرو, بوليويا, ايڪواڊور | [ڪيچوا (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ملين | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 89 | ٿائيليند | [ٿائي (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ملين | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 90 | چين, قازقستان | [يوغور (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ملين | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 91 | چين, تائیوان, سنگاپور | [چيني (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ملين | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 92 | چيڪيا | [چيڪ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ملين | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 93 | ڊينمارڪ, گرين لينڊ | [ڊينش (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ملين | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 94 | ڏکڻ آفريقا, نيميبيا | [آفريڪي (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ملين | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 95 | ڏکڻ آفريقا | [زھوسا (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ملين | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 96 | ڏکڻ آفريقا | [زولو (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ملين | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 97 | ڏکڻ ڪوريا, اتر ڪوريا | [ڪوريائي (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ملين | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 98 | ڪانگو -ڪنشاسا, ڪانگو - برازاویل | [لنگالا (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ملين | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 99 | ڪرغستان | [ڪرغيز (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ملين | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 100 | ڪروئيشيا, بوسنيا ۽ ھرزيگوينا | [ڪروشيائي (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ملين | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 101 | ڪمبوڊيا | [خمر (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ملين | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 102 | ڀارت | [مراٺي (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ملين | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ڀارت | [هندي (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ملين | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ڀارت | [آسامي (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ملين | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ڀارت | [گجراتي (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ملين | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ڀارت | [اوڊيا (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ملين | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ڀارت, سري لنڪا, سنگاپور | [تامل (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ملين | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ڀارت | [تلگو (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ملين | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ڀارت | [ڪناڊا (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ملين | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ڀارت | [مليالم (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ملين | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
