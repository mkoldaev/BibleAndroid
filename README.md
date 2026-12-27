# مقدس کتاب (Android) — پښتو (`ps`)

د Android لپاره آفلاین مقدس کتاب اپلیکیشن (Kotlin + Jetpack Compose + SQLite FTS5) چې له BibleXML څخه جوړ شوی.

- **د ژبې کوډ**: `ps`
- **د Android بسته**: `site.theholybible.psbible`
- **د Git څانګه**: [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps)
- **هېوادونه**: افغانستان, پاکستان
- **ویونکي**: ~55 میلیون
- **ژباړه**: Pashto Bible (2019)
- **منځپانګه**: **66 کتابونه**, **1189 فصلونه**, **30 280 آیتونه**
- **ویب پاڼه**: [theholybible.site](https://theholybible.site)
- **د محرمیت تګلاره**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## اصلي ځانګړتیاوې

- ساده کتابي بڼه: ۴ رنګونه (اتومات، کاغذ `#FAF8F4`، روښانه `#FFFFFF`، تیاره `#141414`)، اصلي فونټ `21 pt` (`14..40 pt`)، نښې، کاپي او شریکول، د لوستلو ځای ساتل، بشپړ RTL ملاتړ.
- چټکه آفلاین بشپړ متن لټون (SQLite FTS5 + BM25): مخکې جوړ شوی فهرست (`0 ms`)، دقیقې جملې، د کتاب یا عهد له مخې فلټر.
- ۱۰۰٪ آفلاین او شخصي: په `AndroidManifest.xml` کې **0 اجازې**، Android 16 (`targetSdk = 36`, `minSdk = 24`)، 16 KB page size، Edge-to-edge، AAB.

## د لوستلو اشارې

| اشاره | عمل |
|---|---|
| ۱ ګوته کیڼ لور ته کشول (`←`) | راتلونکی فصل |
| ۱ ګوته ښي لور ته کشول (`→`) | تېر فصل |
| ۲ ګوتې کیڼ لور ته کشول (`←`) | راتلونکی کتاب |
| ۲ ګوتې ښي لور ته کشول (`→`) | تېر کتاب |
| ۲ ګوتې خلاصول / نږدې کول | د فونټ اندازه لویه / کوچنۍ کول (`14..40 pt`) |

## چټک جوړول (Android)

JDK 17، Android SDK (`platforms;android-36`, `build-tools;36.0.0`) او له `pillow` سره Python 3 ته اړتیا ده.

```bash
git clone -b ps --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## د نړۍ د پوښښ نقشه (۱۱۰ ژبې)

![د نړۍ د پوښښ نقشه (۱۱۰ ژبې)](./world_coverage_110.svg)

## د پروژې ټولې ۱۱۰ ژبې (د هېوادونو له مخې)

| # | هېواد | ژبه | د ژبې کوډ | ویونکي | فصلونه / آیتونه | څانګه | ژباړه |
|---:|---|---|---|---:|---:|---|---|
| 1 | آيرلېنډ | [ائيرلېنډي (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 میلیون | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 2 | آیسلینډ | [ايسلنډي (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 میلیون | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 3 | اذربايجان | [اذربایجاني (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 میلیون | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 4 | ارمنستان | [آرمينيايي (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 میلیون | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | اریتره, حبشه | [تيګريني (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 میلیون | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 6 | استونیا | [حبشي (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 میلیون | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 7 | اسراييل | [عبراني (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 میلیون | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 8 | افغانستان, پاکستان | **▶ پښتو** | `ps` | ~55 میلیون | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 9 | البانیه, کوسوو | [الباني (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 میلیون | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 10 | المان, اتریش, سویس | [الماني (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 میلیون | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 11 | اندونیزیا | [انډونېزي (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 میلیون | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 12 | اندونیزیا | [جاوايي (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 میلیون | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 13 | اندونیزیا | [سوډاني (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 میلیون | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 14 | اوزبکستان, افغانستان | [اوزبکي (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 میلیون | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 15 | اوکراین | [اوکرايني (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 میلیون | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 16 | ايران, افغانستان | [فارسي (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 میلیون | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 17 | ایټالیه, سویس | [ایټالوي (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 میلیون | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 18 | برازیل, پورتګال, انګولا, موزمبيق | [پورتګالي (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 میلیون | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 19 | برتانیه | [ويلشي (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 میلیون | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 20 | برتانیه | [سکاټلېنډي ګېلک (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 میلیون | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 21 | بلغاریه | [بلغاري (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 میلیون | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 22 | بنگله دېش, هند | [بنگالي (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 میلیون | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 23 | بوسنيا او هېرزګوينا | [بوسني (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 میلیون | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 24 | بیلاروس | [بېلاروسي (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 میلیون | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 25 | تاجکستان | [تاجکي (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 میلیون | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 26 | ترکي, عراق, ايران, سوریه | [کردي (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 میلیون | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 27 | ترکي, قبرس | [ترکي (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 میلیون | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 28 | تنزانیا, کینیا, یوګانډا, کانګو - کینشاسا | [سواهېلي (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 میلیون | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 29 | تهايلنډ | [تايلېنډي (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 میلیون | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 30 | تورکمنستان | [ترکمني (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 میلیون | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 31 | جاپان | [جاپاني (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 میلیون | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | حبشه, کینیا | [اورومو (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 میلیون | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 33 | حبشه | [امهاري (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 میلیون | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 34 | روسیه | [باشکير (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 میلیون | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 35 | روسیه | [چيچني (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 میلیون | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 36 | روسیه, بیلاروس, قزاقستان | [روسي (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 میلیون | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 37 | روسیه, بیلاروس, اوکراین, سربيا | [د کليسا سلاوي (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | مذهبي | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 38 | روسیه | [تاتار (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 میلیون | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 39 | روسیه | [چوواشي (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 میلیون | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 40 | رومانیا, مولدوا | [رومانیایی (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 میلیون | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 41 | روندا, یوګانډا, کانګو - کینشاسا | [کینیارونډا (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 میلیون | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 42 | زیمبابوی, موزمبيق | [شونا (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 میلیون | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 43 | سربيا, مونټینیګرو, بوسنيا او هېرزګوينا | [سربيائي (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 میلیون | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 44 | سريلنکا | [سينهالي (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 میلیون | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 45 | سلوانیا | [سلوواني (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 میلیون | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 46 | سلواکیا | [سلوواکي (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 میلیون | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 47 | سوریه, عراق, لبنان | [سوریاني (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | مذهبي | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 48 | سومالیا, حبشه, جبوتي | [سومالي (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 میلیون | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 49 | سویلي افریقا, نیمبیا | [افریکانسي (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 میلیون | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 50 | سویلي افریقا | [خوسا (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 میلیون | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 51 | سویلي افریقا | [زولو (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 میلیون | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 52 | سویلي کوریا, شمالی کوریا | [کوریایی (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 میلیون | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 53 | سویډن, فنلینډ | [سویډنی (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 میلیون | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 54 | شمالي مقدونيه | [مقدوني (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 میلیون | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 55 | فرانسه, بیلجیم, سویس, کاناډا | [فرانسوي (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 میلیون | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 56 | فلپين | [سیبوانوي (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 میلیون | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 57 | فلپين | [فلیپیني (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 میلیون | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 58 | فنلینډ | [فینلنډي (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 میلیون | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 59 | قرغزستان | [کرغيزي (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 میلیون | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 60 | قزاقستان | [قازق (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 میلیون | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 61 | لاوس | [لاو (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 میلیون | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 62 | ليتهويا | [لېټواني (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 میلیون | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 63 | لیتوانیا | [ليتواني (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 میلیون | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 64 | مالټا | [مالټايي (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 میلیون | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 65 | مالیزیا, برونائي, سينگاپور | [ملایا (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 میلیون | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 66 | متحده آيالات, برتانیه, کاناډا, آسټرالیا | [انګليسي (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 میلیون | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 67 | مجارستان | [هنګري (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 میلیون | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 68 | مدغاسکر | [ملغاسي (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 میلیون | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 69 | مصر, سعودي عربستان, عراق, مراکش | [عربي (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 میلیون | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 70 | منګوليا, چین | [منګولیایی (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 میلیون | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 71 | ميانمار (برما) | [برمایی (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 میلیون | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 72 | ناروۍ | [ناروېئي (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 میلیون | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 73 | نایجیریا, نايجير, ګانا | [هوسا (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 میلیون | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 74 | نایجیریا | [اګبو (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 میلیون | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 75 | نایجیریا, بینن, ټوګو | [یوروبا (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 میلیون | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 76 | نړیوال | [اسپرانتو (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 میلیون | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 77 | نیوزیلنډ | [ماوري (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 میلیون | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 78 | نیپال, هند, بهوټان | [نېپالي (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 میلیون | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 79 | هالېنډ, بیلجیم, سورینام | [هالېنډي (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 میلیون | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 80 | هایټي | [هيټي کريول (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 میلیون | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 81 | هسپانیه, اندورا | [کټلاني (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 میلیون | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 82 | هسپانیه, میکسیکو, ارجنټاين, کولمبیا | [هسپانوي (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 میلیون | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 83 | هسپانیه, فرانسه | [باسکي (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 میلیون | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 84 | هسپانیه | [ګلېشيايي (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 میلیون | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 85 | واتیکان ښار | [لاتیني (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | مذهبي | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 86 | وېتنام | [وېتنامي (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 میلیون | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 87 | پاراګوی, ارجنټاين | [ګوراني (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 میلیون | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 88 | پاکستان, هند | [اردو](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 میلیون | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 89 | پاکستان, هند | [سندهي (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 میلیون | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 90 | پاکستان, هند | [پنجابي (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 میلیون | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 91 | پولنډ | [پولنډي (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 میلیون | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 92 | پیرو, بولیویا, اکوادور | [کېچوا (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 میلیون | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 93 | چکیا | [چېکي (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 میلیون | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 94 | چین, قزاقستان | [اويغوري (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 میلیون | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 95 | چین, تائيوان, سينگاپور | [چیني (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 میلیون | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 96 | ډنمارک, ګرینلینډ | [ډنمارکي (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 میلیون | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 97 | کانګو - کینشاسا, کانګو - بروزوییل | [لنګالا (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 میلیون | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 98 | کرواشيا, بوسنيا او هېرزګوينا | [کروايشيايي (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 میلیون | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 99 | کمبودیا | [خمر (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 میلیون | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 100 | گورجستان | [جورجيائي (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 میلیون | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 101 | یونان, قبرس | [یوناني (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 میلیون | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 102 | هند | [مراټهي (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 میلیون | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | هند | [هندي (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 میلیون | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | هند | [اسامي (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 میلیون | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | هند | [ګجراتي (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 میلیون | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | هند | [اوڊيا (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 میلیون | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | هند, سريلنکا, سينگاپور | [تامل (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 میلیون | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | هند | [تېليګو (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 میلیون | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | هند | [کناډا (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 میلیون | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | هند | [مالايالم (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 میلیون | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
