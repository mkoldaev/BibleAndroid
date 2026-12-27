# بائبل مقدس (Android) — اردو (`ur`)

Android کے لیے آف لائن مقدس بائبل ایپ (Kotlin + Jetpack Compose + SQLite FTS5) جو BibleXML سے بنائی گئی ہے۔

- **زبان کا کوڈ**: `ur`
- **Android پیکج**: `site.theholybible.urbible`
- **Git برانچ**: [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur)
- **ممالک**: پاکستان, بھارت
- **بولنے والے**: ~230 ملین
- **ترجمہ**: Urdu Revised Version (OV)
- **مواد**: **66 کتابیں**, **1189 ابواب**, **30 679 آیات**
- **ویب سائٹ**: [theholybible.site](https://theholybible.site)
- **رازداری کی پالیسی**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## اہم خصوصیات

- سادہ کتابی انٹرفیس: 4 تھیمز (آٹو، پیپر `#FAF8F4`، لائٹ `#FFFFFF`، ڈارک `#141414`)، ڈیفالٹ فونٹ `21 pt` (`14..40 pt`)، بک مارکس، کاپی اور شیئر، پڑھنے کی درست جگہ محفوظ کرنا، مکمل RTL سپورٹ۔
- فوری آف لائن مکمل متن تلاش (SQLite FTS5 + BM25): پہلے سے تیار انڈیکس (`0 ms`)، درست جملے، کتاب یا عہد نامے کے مطابق فلٹر۔
- 100% آف لائن اور نجی: `AndroidManifest.xml` میں **0 اجازتیں**، Android 16 (`targetSdk = 36`, `minSdk = 24`)، 16 KB page size، Edge-to-edge، AAB۔

## پڑھنے کے اشارے

| اشارہ | عمل |
|---|---|
| 1 انگلی بائیں سوائپ (`←`) | اگلا باب |
| 1 انگلی دائیں سوائپ (`→`) | پچھلا باب |
| 2 انگلیاں بائیں سوائپ (`←`) | اگلی کتاب |
| 2 انگلیاں دائیں سوائپ (`→`) | پچھلی کتاب |
| 2 انگلیاں پھیلانا / ملانا | فونٹ کا سائز بڑھانا / گھٹانا (`14..40 pt`) |

## فوری بلڈ (Android)

JDK 17، Android SDK (`platforms;android-36`, `build-tools;36.0.0`) اور `pillow` کے ساتھ Python 3 درکار ہے۔

```bash
git clone -b ur --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## عالمی نقشہ (110 زبانیں)

![عالمی نقشہ (110 زبانیں)](./world_coverage_110.svg)

## منصوبے کی تمام 110 زبانیں (ممالک کے لحاظ سے)

| # | ملک | زبان | زبان کا کوڈ | بولنے والے | ابواب / آیات | برانچ | ترجمہ |
|---:|---|---|---|---:|---:|---|---|
| 1 | آئرلینڈ | [آئرش (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ملین | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 2 | آئس لینڈ | [آئس لینڈک (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ملین | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 3 | آذربائیجان | [آذربائیجانی (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ملین | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 4 | آرمینیا | [آرمینیائی (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ملین | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | اریٹیریا, ایتھوپیا | [ٹگرینیا (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ملین | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 6 | ازبکستان, افغانستان | [ازبیک (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ملین | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 7 | اسرائیل | [عبرانی (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ملین | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 8 | اسٹونیا | [اسٹونین (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ملین | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 9 | افغانستان, پاکستان | [پشتو (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ملین | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 10 | البانیہ, کوسووو | [البانی (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ملین | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 11 | انڈونیشیا | [انڈونیثیائی (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ملین | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 12 | انڈونیشیا | [جاوی (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ملین | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 13 | انڈونیشیا | [سنڈانیز (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ملین | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 14 | اٹلی, سوئٹزر لینڈ | [اطالوی (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ملین | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 15 | ایتھوپیا, کینیا | [اورومو (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ملین | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 16 | ایتھوپیا | [امہاری (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ملین | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 17 | ایران, افغانستان | [فارسی](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ملین | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 18 | برازیل, پرتگال, انگولا, موزمبیق | [پُرتگالی (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ملین | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 19 | بلغاریہ | [بلغاری (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ملین | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 20 | بنگلہ دیش, بھارت | [بنگلہ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ملین | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 21 | بوسنیا اور ہرزیگووینا | [بوسنیائی (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ملین | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 22 | بیلاروس | [بیلاروسی (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ملین | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 23 | بین الاقوامی | [ایسپرانٹو (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ملین | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 24 | تاجکستان | [تاجک (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ملین | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 25 | ترکمانستان | [ترکمان (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ملین | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 26 | ترکی, عراق, ایران, شام | [کردش (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ملین | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 27 | ترکی, قبرص | [ترکی (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ملین | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 28 | تنزانیہ, کینیا, یوگنڈا, کانگو - کنشاسا | [سواحلی (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ملین | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 29 | تھائی لینڈ | [تھائی (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ملین | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 30 | جارجیا | [جارجیائی (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ملین | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 31 | جاپان | [جاپانی (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ملین | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | جرمنی, آسٹریا, سوئٹزر لینڈ | [جرمن (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ملین | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 33 | جنوبی افریقہ, نامیبیا | [افریقی (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ملین | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 34 | جنوبی افریقہ | [ژوسا (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ملین | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 35 | جنوبی افریقہ | [زولو (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ملین | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 36 | جنوبی کوریا, شمالی کوریا | [کوریائی (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ملین | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 37 | روانڈا, یوگنڈا, کانگو - کنشاسا | [کینیاروانڈا (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ملین | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 38 | روس | [باشکیر (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ملین | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 39 | روس | [چیچن (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ملین | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 40 | روس, بیلاروس, قزاخستان | [روسی (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ملین | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 41 | روس, بیلاروس, یوکرین, سربیا | [چرچ سلاوک (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | مذہبی | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 42 | روس | [تاتار (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ملین | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 43 | روس | [چوواش (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ملین | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 44 | رومانیہ, مالدووا | [رومینین (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ملین | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 45 | ریاست ہائے متحدہ امریکہ, سلطنت متحدہ, کینیڈا, آسٹریلیا | [انگریزی (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ملین | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 46 | زمبابوے, موزمبیق | [شونا (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ملین | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 47 | سربیا, مونٹے نیگرو, بوسنیا اور ہرزیگووینا | [سربین (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ملین | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 48 | سری لنکا | [سنہالا (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ملین | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 49 | سلطنت متحدہ | [ویلش (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ملین | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 50 | سلطنت متحدہ | [سکاٹش گیلک (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ملین | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 51 | سلوواکیہ | [سلوواک (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ملین | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 52 | سلووینیا | [سلووینیائی (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ملین | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 53 | سویڈن, فن لینڈ | [سویڈش (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ملین | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 54 | شام, عراق, لبنان | [سریانی (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | مذہبی | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 55 | شمالی مقدونیہ | [مقدونیائی (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ملین | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 56 | صومالیہ, ایتھوپیا, جبوتی | [صومالی (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ملین | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 57 | فرانس, بیلجیم, سوئٹزر لینڈ, کینیڈا | [فرانسیسی (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ملین | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 58 | فلپائن | [سیبوآنو (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ملین | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 59 | فلپائن | [فلیپینو (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ملین | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 60 | فن لینڈ | [فینیش (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ملین | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 61 | قزاخستان | [قزاخ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ملین | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 62 | لاؤس | [لاؤ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ملین | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 63 | لٹویا | [لیٹوین (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ملین | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 64 | لیتھونیا | [لیتھوینین (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ملین | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 65 | مالٹا | [مالٹی (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ملین | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 66 | مصر, سعودی عرب, عراق, مراکش | [عربی (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ملین | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 67 | ملائشیا, برونائی, سنگاپور | [مالے (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ملین | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 68 | منگولیا, چین | [منگولین (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ملین | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 69 | مڈغاسکر | [ملاگاسی (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ملین | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 70 | میانمار (برما) | [برمی (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ملین | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 71 | نائجیریا, نائجر, گھانا | [ہؤسا (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ملین | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 72 | نائجیریا | [اِگبو (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ملین | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 73 | نائجیریا, بینن, ٹوگو | [یوروبا (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ملین | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 74 | ناروے | [نارویجین (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ملین | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 75 | نیدر لینڈز, بیلجیم, سورینام | [ڈچ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ملین | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 76 | نیوزی لینڈ | [ماؤری (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ملین | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 77 | نیپال, بھارت, بھوٹان | [نیپالی (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ملین | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 78 | ویتنام | [ویتنامی (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ملین | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 79 | ویٹیکن سٹی | [لاطینی (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | مذہبی | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 80 | پاکستان, بھارت | **▶ اردو** | `ur` | ~230 ملین | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 81 | پاکستان, بھارت | [سندھی (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ملین | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 82 | پاکستان, بھارت | [پنجابی (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ملین | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 83 | پولینڈ | [پولش (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ملین | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 84 | پیراگوئے, ارجنٹینا | [گُارانی (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ملین | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 85 | پیرو, بولیویا, ایکواڈور | [کویچوآ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ملین | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 86 | چین, قزاخستان | [یوئگہر (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ملین | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 87 | چین, تائیوان, سنگاپور | [چینی (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ملین | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 88 | چیکیا | [چیک (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ملین | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 89 | ڈنمارک, گرین لینڈ | [ڈینش (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ملین | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 90 | کانگو - کنشاسا, کانگو - برازاویلے | [لِنگَلا (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ملین | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 91 | کرغزستان | [کرغیزی (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ملین | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 92 | کروشیا, بوسنیا اور ہرزیگووینا | [کراتی (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ملین | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 93 | کمبوڈیا | [خمیر (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ملین | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 94 | ہسپانیہ, انڈورا | [کیٹالان (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ملین | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 95 | ہسپانیہ, میکسیکو, ارجنٹینا, کولمبیا | [ہسپانوی (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ملین | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 96 | ہسپانیہ, فرانس | [باسکی (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ملین | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 97 | ہسپانیہ | [گالیشیائی (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ملین | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 98 | ہنگری | [ہنگیرین (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ملین | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 99 | ہیٹی | [ہیتی (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ملین | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 100 | یونان, قبرص | [یونانی (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ملین | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 101 | یوکرین | [یوکرینیائی (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ملین | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 102 | بھارت | [مراٹهی (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ملین | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | بھارت | [ہندی (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ملین | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | بھارت | [آسامی (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ملین | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | بھارت | [گجراتی (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ملین | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | بھارت | [اڑیہ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ملین | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | بھارت, سری لنکا, سنگاپور | [تمل (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ملین | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | بھارت | [تیلگو (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ملین | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | بھارت | [کنّاڈا (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ملین | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | بھارت | [مالایالم (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ملین | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
