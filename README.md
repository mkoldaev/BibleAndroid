# الكتاب المقدس (Android) — العربية (`ara`)

تطبيق الكتاب المقدس لنظام أندرويد يعمل دون اتصال بالإنترنت (Kotlin + Jetpack Compose + SQLite FTS5) مبني من BibleXML.

- **رمز اللغة**: `ara`
- **حزمة أندرويد**: `site.theholybible.arabible`
- **فرع Git**: [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara)
- **الدول**: مصر, المملكة العربية السعودية, العراق, المغرب
- **المتحدثون**: ~380 مليون
- **الترجمة**: Smith & Van Dyke
- **المحتوى**: **66 سفراً**, **1189 إصحاحاً**, **31 102 آية**
- **الموقع الإلكتروني**: [theholybible.site](https://theholybible.site)
- **سياسة الخصوصية**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## الميزات الرئيسية

- واجهة قراءة كتابية بسيطة: 4 سمات (تلقائي، ورق `#FAF8F4`، فاتح `#FFFFFF`، داكن `#141414`)، حجم الخط الافتراضي `21 pt` (`14..40 pt`)، Sans-Serif / Serif، إشارات مرجعية، نسخ ومشاركة، حفظ موضع القراءة بدقة، دعم كامل لاتجاه RTL.
- بحث فوري في النص الكامل دون إنترنت (SQLite FTS5 + BM25): فهرس مُعد مسبقاً (`0 ms`)، عبارات دقيقة، بادئات، إزالة التشكيل والحركات، تصفية حسب السفر أو العهد.
- يعمل 100% دون اتصال وبخصوصية تامة: **0 أذونات** في `AndroidManifest.xml`، أندرويد 16 (`targetSdk = 36`, `minSdk = 24`)، حجم صفحة 16 KB، Edge-to-edge، AAB.

## إيماءات القراءة

| الإيماءة | الإجراء |
|---|---|
| السحب بإصبع واحد لليسار (`←`) | الإصحاح التالي |
| السحب بإصبع واحد لليمين (`→`) | الإصحاح السابق |
| السحب بإصبعين لليسار (`←`) | السفر التالي |
| السحب بإصبعين لليمين (`→`) | السفر السابق |
| التباعد / التقريب بإصبعين | تكبير / تصغير حجم الخط (`14..40 pt`) |

## البناء السريع (Android)

يتطلب JDK 17 وAndroid SDK (`platforms;android-36`, `build-tools;36.0.0`) وPython 3 مع `pillow`.

```bash
git clone -b ara --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## خريطة التغطية العالمية (110 لغات)

![خريطة التغطية العالمية (110 لغات)](./world_coverage_110.svg)

## جميع لغات المشروع الـ 110 (مجمّعة حسب الدولة)

| # | الدولة | اللغة | رمز اللغة | المتحدثون | الإصحاحات / الآيات | الفرع | الترجمة |
|---:|---|---|---|---:|---:|---|---|
| 1 | آيسلندا | [الأيسلندية (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 مليون | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 2 | أذربيجان | [الأذربيجانية (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 مليون | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | أرمينيا | [الأرمنية (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 مليون | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | أفغانستان, باكستان | [البشتو (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 مليون | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | ألبانيا, كوسوفو | [الألبانية (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 مليون | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 6 | ألمانيا, النمسا, سويسرا | [الألمانية (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 مليون | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 7 | أوزبكستان, أفغانستان | [الأوزبكية (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 مليون | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 8 | أوكرانيا | [الأوكرانية (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 مليون | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 9 | أيرلندا | [الأيرلندية (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 مليون | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 10 | إثيوبيا, كينيا | [الأورومية (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 مليون | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 11 | إثيوبيا | [الأمهرية (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 مليون | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 12 | إريتريا, إثيوبيا | [التغرينية (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 مليون | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 13 | إسبانيا, أندورا | [الكتالانية (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 مليون | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 14 | إسبانيا, المكسيك, الأرجنتين, كولومبيا | [الإسبانية (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 مليون | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 15 | إسبانيا, فرنسا | [الباسكية (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 مليون | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 16 | إسبانيا | [الجاليكية (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 مليون | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 17 | إستونيا | [الإستونية (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 مليون | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 18 | إسرائيل | [العبرية (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 مليون | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 19 | إندونيسيا | [الإندونيسية (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 مليون | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 20 | إندونيسيا | [الجاوية (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 مليون | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 21 | إندونيسيا | [السوندانية (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 مليون | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 22 | إيران, أفغانستان | [الفارسية (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 مليون | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 23 | إيطاليا, سويسرا | [الإيطالية (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 مليون | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 24 | البرازيل, البرتغال, أنغولا, موزمبيق | [البرتغالية (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 مليون | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 25 | البوسنة والهرسك | [البوسنية (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 مليون | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 26 | التشيك | [التشيكية (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 مليون | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 27 | الدانمرك, غرينلاند | [الدانمركية (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 مليون | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 28 | السويد, فنلندا | [السويدية (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 مليون | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 29 | الصومال, إثيوبيا, جيبوتي | [الصومالية (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 مليون | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 30 | الصين, كازاخستان | [الأويغورية (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 مليون | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 31 | الصين, تايوان, سنغافورة | [الصينية (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 مليون | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 32 | الفاتيكان | [اللاتينية (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | طقسية | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 33 | الفلبين | [السيبيوانية (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 مليون | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 34 | الفلبين | [الفلبينية (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 مليون | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 35 | الكونغو - كينشاسا, الكونغو - برازافيل | [اللينجالا (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 مليون | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 36 | المملكة المتحدة | [الويلزية (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 مليون | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 37 | المملكة المتحدة | [الغيلية الأسكتلندية (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 مليون | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 38 | النرويج | [النرويجية (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 مليون | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 39 | الولايات المتحدة, المملكة المتحدة, كندا, أستراليا | [الإنجليزية (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 مليون | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 40 | اليابان | [اليابانية (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 مليون | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 41 | اليونان, قبرص | [اليونانية (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 مليون | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 42 | باراغواي, الأرجنتين | [الغوارانية (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 مليون | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 43 | باكستان, الهند | [الأوردية (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 مليون | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 44 | باكستان, الهند | [السندية (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 مليون | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 45 | باكستان, الهند | [البنجابية (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 مليون | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 46 | بلغاريا | [البلغارية (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 مليون | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 47 | بنغلاديش, الهند | [البنغالية (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 مليون | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 48 | بولندا | [البولندية (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 مليون | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 49 | بيرو, بوليفيا, الإكوادور | [الكويتشوا (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 مليون | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 50 | بيلاروس | [البيلاروسية (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 مليون | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 51 | تايلاند | [التايلاندية (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 مليون | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 52 | تركمانستان | [التركمانية (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 مليون | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 53 | تركيا, العراق, إيران, سوريا | [الكردية (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 مليون | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 54 | تركيا, قبرص | [التركية (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 مليون | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 55 | تنزانيا, كينيا, أوغندا, الكونغو - كينشاسا | [السواحلية (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 مليون | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 56 | جنوب أفريقيا, ناميبيا | [الأفريقانية (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 مليون | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 57 | جنوب أفريقيا | [الخوسا (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 مليون | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 58 | جنوب أفريقيا | [الزولو (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 مليون | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 59 | جورجيا | [الجورجية (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 مليون | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 60 | دولي | [الإسبرانتو (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 مليون | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 61 | رواندا, أوغندا, الكونغو - كينشاسا | [الكينيارواندا (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 مليون | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 62 | روسيا | [الباشكيرية (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 مليون | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 63 | روسيا | [الشيشانية (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 مليون | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 64 | روسيا, بيلاروس, كازاخستان | [الروسية (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 مليون | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 65 | روسيا, بيلاروس, أوكرانيا, صربيا | [سلافية كنسية (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | طقسية | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 66 | روسيا | [التترية (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 مليون | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 67 | روسيا | [التشوفاشي (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 مليون | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 68 | رومانيا, مولدوفا | [الرومانية (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 مليون | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 69 | زيمبابوي, موزمبيق | [الشونا (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 مليون | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 70 | سريلانكا | [السنهالية (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 مليون | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 71 | سلوفاكيا | [السلوفاكية (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 مليون | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 72 | سلوفينيا | [السلوفانية (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 مليون | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 73 | سوريا, العراق, لبنان | [السريانية (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | طقسية | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 74 | صربيا, الجبل الأسود, البوسنة والهرسك | [الصربية (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 مليون | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 75 | طاجيكستان | [الطاجيكية (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 مليون | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 76 | فرنسا, بلجيكا, سويسرا, كندا | [الفرنسية (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 مليون | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 77 | فنلندا | [الفنلندية (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 مليون | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 78 | فيتنام | [الفيتنامية (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 مليون | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 79 | قيرغيزستان | [القيرغيزية (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 مليون | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 80 | كازاخستان | [الكازاخستانية (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 مليون | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 81 | كرواتيا, البوسنة والهرسك | [الكرواتية (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 مليون | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 82 | كمبوديا | [الخميرية (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 مليون | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 83 | كوريا الجنوبية, كوريا الشمالية | [الكورية (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 مليون | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 84 | لاتفيا | [اللاتفية (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 مليون | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 85 | لاوس | [اللاوية (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 مليون | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 86 | ليتوانيا | [الليتوانية (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 مليون | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 87 | مالطا | [المالطية (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 مليون | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 88 | ماليزيا, بروناي, سنغافورة | [الماليزية (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 مليون | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 89 | مدغشقر | [الملغاشي (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 مليون | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 90 | مصر, المملكة العربية السعودية, العراق, المغرب | **▶ العربية** | `ara` | ~380 مليون | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 91 | مقدونيا الشمالية | [المقدونية (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 مليون | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 92 | منغوليا, الصين | [المنغولية (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 مليون | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 93 | ميانمار (بورما) | [البورمية (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 مليون | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 94 | نيبال, الهند, بوتان | [النيبالية (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 مليون | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 95 | نيجيريا, النيجر, غانا | [الهوسا (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 مليون | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 96 | نيجيريا | [الإيجبو (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 مليون | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 97 | نيجيريا, بنين, توغو | [اليوروبا (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 مليون | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 98 | نيوزيلندا | [الماورية (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 مليون | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 99 | هايتي | [الكريولية الهايتية (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 مليون | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 100 | هنغاريا | [الهنغارية (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 مليون | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | هولندا, بلجيكا, سورينام | [الهولندية (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 مليون | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 102 | الهند | [الماراثية (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 مليون | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | الهند | [الهندية (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 مليون | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | الهند | [الأسامية (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 مليون | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | الهند | [الغوجاراتية (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 مليون | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | الهند | [الأورية (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 مليون | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | الهند, سريلانكا, سنغافورة | [التاميلية (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 مليون | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | الهند | [التيلوغوية (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 مليون | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | الهند | [الكانادا (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 مليون | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | الهند | [المالايالامية (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 مليون | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
