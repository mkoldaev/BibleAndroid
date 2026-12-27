# کتاب مقدس (Android) — فارسی (`fa`)

برنامه آفلاین کتاب مقدس برای اندروید (Kotlin + Jetpack Compose + SQLite FTS5) ساخته شده از BibleXML.

- **کد زبان**: `fa`
- **بسته اندروید**: `site.theholybible.fabible`
- **شاخه Git**: [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa)
- **کشورها**: ایران, افغانستان
- **گویشوران**: ~110 میلیون
- **ترجمه**: Tarjumeh-ye Qadim
- **محتوا**: **66 کتاب**, **1189 باب**, **31 052 آیه**
- **وب‌سایت**: [theholybible.site](https://theholybible.site)
- **سیاست حفظ حریم خصوصی**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ویژگی‌های کلیدی

- رابط کاربری کتابی مینیمال: ۴ پوسته (خودکار، کاغذ `#FAF8F4`، روشن `#FFFFFF`، تیره `#141414`)، اندازه فونت پیش‌فرض `21 pt` (`14..40 pt`)، نشانک‌ها، کپی و اشتراک‌گذاری، ذخیره دقیق موقعیت مطالعه، پشتیبانی کامل از RTL.
- جستجوی فوری آفلاین در کل متن (SQLite FTS5 + BM25): نمایه از پیش ساخته شده (`0 ms`)، عبارات دقیق، پیشوندها، حذف اعراب، فیلتر بر اساس کتاب یا عهد.
- ۱۰۰٪ آفلاین و خصوصی: **0 مجوز** در `AndroidManifest.xml`، اندروید 16 (`targetSdk = 36`, `minSdk = 24`)، اندازه صفحه 16 KB، Edge-to-edge، AAB.

## حرکات لمسی مطالعه

| حرکت لمسی | عملکرد |
|---|---|
| کشیدن ۱ انگشت به چپ (`←`) | باب بعدی |
| کشیدن ۱ انگشت به راست (`→`) | باب قبلی |
| کشیدن ۲ انگشت به چپ (`←`) | کتاب بعدی |
| کشیدن ۲ انگشت به راست (`→`) | کتاب قبلی |
| باز / بسته کردن ۲ انگشت | بزرگ / کوچک کردن فونت (`14..40 pt`) |

## ساخت سریع (Android)

نیازمند JDK 17، Android SDK (`platforms;android-36`, `build-tools;36.0.0`) و Python 3 با `pillow` است.

```bash
git clone -b fa --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## نقشه پوشش جهانی (۱۱۰ زبان)

![نقشه پوشش جهانی (۱۱۰ زبان)](./world_coverage_110.svg)

## هر ۱۱۰ زبان پروژه (گروه‌بندی بر اساس کشور)

| # | کشور | زبان | کد زبان | گویشوران | باب‌ها / آیات | شاخه | ترجمه |
|---:|---|---|---|---:|---:|---|---|
| 1 | آلبانی, کوزوو | [آلبانیایی (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 میلیون | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 2 | آلمان, اتریش, سوئیس | [آلمانی (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 میلیون | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 3 | اتیوپی, کنیا | [اورومویی (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 میلیون | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 4 | اتیوپی | [امهری (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 میلیون | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 5 | ارمنستان | [ارمنی (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 میلیون | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 6 | اریتره, اتیوپی | [تیگرینیایی (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 میلیون | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 7 | ازبکستان, افغانستان | [ازبکی (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 میلیون | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 8 | استونی | [استونیایی (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 میلیون | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 9 | اسرائیل | [عبری (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 میلیون | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 10 | اسلواکی | [اسلواکی (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 میلیون | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 11 | اسلوونی | [اسلوونیایی (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 میلیون | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 12 | اسپانیا, آندورا | [کاتالان (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 میلیون | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 13 | اسپانیا, مکزیک, آرژانتین, کلمبیا | [اسپانیایی (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 میلیون | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 14 | اسپانیا, فرانسه | [باسکی (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 میلیون | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 15 | اسپانیا | [گالیسیایی (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 میلیون | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 16 | افریقای جنوبی, نامیبیا | [آفریکانس (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 میلیون | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 17 | افریقای جنوبی | [خوسایی (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 میلیون | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 18 | افریقای جنوبی | [زولویی (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 میلیون | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 19 | افغانستان, پاکستان | [پشتو (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 میلیون | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 20 | اندونزی | [اندونزیایی (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 میلیون | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 21 | اندونزی | [جاوه‌ای (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 میلیون | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 22 | اندونزی | [سوندایی (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 میلیون | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 23 | اوکراین | [اوکراینی (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 میلیون | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 24 | ایالات متحده, بریتانیا, کانادا, استرالیا | [انگلیسی (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 میلیون | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 25 | ایتالیا, سوئیس | [ایتالیایی (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 میلیون | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 26 | ایران, افغانستان | **▶ فارسی** | `fa` | ~110 میلیون | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 27 | ایرلند | [ایرلندی (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 میلیون | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 28 | ایسلند | [ایسلندی (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 میلیون | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 29 | برزیل, پرتغال, آنگولا, موزامبیک | [پرتغالی (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 میلیون | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 30 | بریتانیا | [ولزی (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 میلیون | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 31 | بریتانیا | [گیلی اسکاتلندی (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 میلیون | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 32 | بلاروس | [بلاروسی (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 میلیون | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 33 | بلغارستان | [بلغاری (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 میلیون | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 34 | بنگلادش, هند | [بنگالی (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 میلیون | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 35 | بوسنی و هرزگوین | [بوسنیایی (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 میلیون | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 36 | بین‌المللی | [اسپرانتو (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 میلیون | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 37 | تاجیکستان | [تاجیکی (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 میلیون | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 38 | تانزانیا, کنیا, اوگاندا, کنگو - کینشاسا | [سواحیلی (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 میلیون | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 39 | تایلند | [تایلندی (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 میلیون | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 40 | ترکمنستان | [ترکمنی (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 میلیون | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 41 | ترکیه, عراق, ایران, سوریه | [کردی (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 میلیون | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 42 | ترکیه, قبرس | [ترکی استانبولی (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 میلیون | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 43 | جمهوری آذربایجان | [ترکی آذربایجانی (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 میلیون | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 44 | دانمارک, گرینلند | [دانمارکی (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 میلیون | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 45 | رواندا, اوگاندا, کنگو - کینشاسا | [کینیارواندایی (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 میلیون | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 46 | روسیه | [باشقیری (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 میلیون | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 47 | روسیه | [چچنی (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 میلیون | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 48 | روسیه, بلاروس, قزاقستان | [روسی (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 میلیون | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 49 | روسیه, بلاروس, اوکراین, صربستان | [اسلاوی کلیسایی (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | مذهبی | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 50 | روسیه | [تاتاری (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 میلیون | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 51 | روسیه | [چوواشی (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 میلیون | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 52 | رومانی, مولداوی | [رومانیایی (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 میلیون | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 53 | زیمبابوه, موزامبیک | [شونایی (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 میلیون | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 54 | سری‌لانکا | [سینهالی (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 میلیون | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 55 | سوئد, فنلاند | [سوئدی (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 میلیون | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 56 | سوریه, عراق, لبنان | [سریانی (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | مذهبی | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 57 | سومالی, اتیوپی, جیبوتی | [سومالیایی (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 میلیون | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 58 | صربستان, مونته‌نگرو, بوسنی و هرزگوین | [صربی (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 میلیون | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 59 | فرانسه, بلژیک, سوئیس, کانادا | [فرانسوی (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 میلیون | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 60 | فنلاند | [فنلاندی (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 میلیون | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 61 | فیلیپین | [سبویی (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 میلیون | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 62 | فیلیپین | [فیلیپینی (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 میلیون | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 63 | قرقیزستان | [قرقیزی (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 میلیون | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 64 | قزاقستان | [قزاقی (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 میلیون | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 65 | لائوس | [لائوسی (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 میلیون | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 66 | لتونی | [لتونیایی (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 میلیون | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 67 | لهستان | [لهستانی (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 میلیون | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 68 | لیتوانی | [لیتوانیایی (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 میلیون | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 69 | ماداگاسکار | [مالاگاسی (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 میلیون | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 70 | مالت | [مالتی (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 میلیون | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 71 | مالزی, برونئی, سنگاپور | [مالایی (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 میلیون | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 72 | مجارستان | [مجاری (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 میلیون | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 73 | مصر, عربستان سعودی, عراق, مراکش | [عربی (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 میلیون | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 74 | مغولستان, چین | [مغولی (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 میلیون | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 75 | مقدونیهٔ شمالی | [مقدونی (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 میلیون | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 76 | میانمار (برمه) | [برمه‌ای (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 میلیون | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 77 | نروژ | [نروژی (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 میلیون | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 78 | نپال, هند, بوتان | [نپالی (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 میلیون | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 79 | نیجریه, نیجر, غنا | [هوسایی (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 میلیون | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 80 | نیجریه | [ایگبویی (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 میلیون | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 81 | نیجریه, بنین, توگو | [یوروبایی (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 میلیون | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 82 | نیوزیلند | [مائوری (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 میلیون | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 83 | هائیتی | [هائیتیایی (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 میلیون | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 84 | هلند, بلژیک, سورینام | [هلندی (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 میلیون | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 85 | واتیکان | [لاتین (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | مذهبی | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 86 | ویتنام | [ویتنامی (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 میلیون | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 87 | پاراگوئه, آرژانتین | [گوارانی (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 میلیون | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 88 | پاکستان, هند | [اردو](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 میلیون | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 89 | پاکستان, هند | [سندی (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 میلیون | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 90 | پاکستان, هند | [پنجابی (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 میلیون | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 91 | پرو, بولیوی, اکوادور | [کچوایی (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 میلیون | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 92 | چک | [چکی (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 میلیون | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 93 | چین, قزاقستان | [اویغوری (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 میلیون | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 94 | چین, تایوان, سنگاپور | [چینی (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 میلیون | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 95 | ژاپن | [ژاپنی (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 میلیون | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 96 | کامبوج | [خمری (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 میلیون | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 97 | کرهٔ جنوبی, کرهٔ شمالی | [کره‌ای (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 میلیون | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 98 | کرواسی, بوسنی و هرزگوین | [کروات (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 میلیون | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 99 | کنگو - کینشاسا, کنگو - برازویل | [لینگالا (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 میلیون | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 100 | گرجستان | [گرجی (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 میلیون | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 101 | یونان, قبرس | [یونانی (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 میلیون | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 102 | هند | [مراتی (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 میلیون | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | هند | [هندی (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 میلیون | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | هند | [آسامی (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 میلیون | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | هند | [گجراتی (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 میلیون | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | هند | [اوریه‌ای (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 میلیون | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | هند, سری‌لانکا, سنگاپور | [تامیلی (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 میلیون | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | هند | [تلوگویی (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 میلیون | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | هند | [کانارا (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 میلیون | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | هند | [مالایالامی (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 میلیون | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
