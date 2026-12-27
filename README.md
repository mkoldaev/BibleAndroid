# መጽሓፍ ቅዱስ (Android) — ትግርኛ (`ti`)

ብዘይ ኢንተርነት ዝሰርሕ ናይ Android መጽሓፍ ቅዱስ መተግበሪ (Kotlin + Jetpack Compose + SQLite FTS5) ካብ BibleXML ዝተሃንጸ።

- **ኮድ ቋንቋ**: `ti`
- **ጥቕላላ Android**: `site.theholybible.tibible`
- **ጨንፈር Git**: [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti)
- **ሃገራት**: ኤርትራ, ኢትዮጵያ
- **ተዛረብቲ**: ~9 ሚልዮን
- **ትርጉም**: መጽሓፍ ቅዱስ (Tigrinya)
- **ትሕዝቶ**: **66 መጻሕፍቲ**, **1189 ምዕራፋት**, **30 740 ፍቕድታት**
- **መርበብ ሓበሬታ**: [theholybible.site](https://theholybible.site)
- **ፖሊሲ ብሕትውና**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ቀንዲ ባህርያት

- ቀሊል ናይ መጽሓፍ ትርኢት፡ 4 ቴማታት (ኣውቶ፣ ወረቐት `#FAF8F4`፣ ብሩህ `#FFFFFF`፣ ጸሊም `#141414`)፣ ዓቐን ፊደል `21 pt` (`14..40 pt`)፣ ምልክታት፣ ምቅዳሕን ምክፋልን፣ ቦታ ንባብ ምዕቃብ፣ ደገፍ RTL።
- ቅልጡፍ ብዘይ ኢንተርነት ምሉእ ጽሑፍ ምድላይ (SQLite FTS5 + BM25)፡ ኣቐዲሙ ዝተዳለወ ኢንዴክስ (`0 ms`)፣ ቅኑዕ ሓረጋት፣ ብመጽሓፍ ወይ ኪዳን ምጽራይ።
- 100% ብዘይ ኢንተርነትን ብሕታውን፡ ኣብ `AndroidManifest.xml` **0 ፍቓዳት**፣ Android 16 (`targetSdk = 36`, `minSdk = 24`)፣ 16 KB page size፣ Edge-to-edge፣ AAB።

## ምልክታት ንባብ

| ምልክት | ተግባር |
|---|---|
| 1 ኣጻብዕ ናብ ጸጋም ምንሽርታት (`←`) | ዝቕጽል ምዕራፍ |
| 1 ኣጻብዕ ናብ የማን ምንሽርታት (`→`) | ዝሓለፈ ምዕራፍ |
| 2 ኣጻብዕ ናብ ጸጋም ምንሽርታት (`←`) | ዝቕጽል መጽሓፍ |
| 2 ኣጻብዕ ናብ የማን ምንሽርታት (`→`) | ዝሓለፈ መጽሓፍ |
| 2 ኣጻብዕ ምዝርጋሕ / ምቕርራብ | ዓቐን ፊደል ምዕባይ / ምንኣስ (`14..40 pt`) |

## ቅልጡፍ ህንጸት (Android)

JDK 17፣ Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ከምኡውን Python 3 ምስ `pillow` የድሊ።

```bash
git clone -b ti --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ካርታ ዓለም (110 ቋንቋታት)

![ካርታ ዓለም (110 ቋንቋታት)](./world_coverage_110.svg)

## ኩሎም 110 ቋንቋታት እቲ ፕሮጀክት (ብሃገር)

| # | ሃገር | ቋንቋ | ኮድ ቋንቋ | ተዛረብቲ | ምዕራፋት / ፍቕድታት | ጨንፈር | ትርጉም |
|---:|---|---|---|---:|---:|---|---|
| 1 | ሃንጋሪ | [ሃንጋርኛ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ሚልዮን | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 2 | ሃይቲ | [ክርዮል ሃይትኛ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ሚልዮን | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 3 | ሊትዌንያ | [ሊትዌንኛ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ሚልዮን | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 4 | ላትቭያ | [ላትቭኛ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ሚልዮን | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 5 | ላኦስ | [ላኦ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ሚልዮን | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 6 | ሚያንማር (በርማ) | [በርምኛ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ሚልዮን | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 7 | ማለዥያ, ብሩነይ, ሲንጋፖር | [ማላይኛ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ሚልዮን | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 8 | ማልታ | [ማልትኛ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ሚልዮን | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 9 | ማዳጋስካር | [ማላጋሲ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ሚልዮን | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 10 | ሞንጎልያ, ቻይና | [ሞንጎልኛ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ሚልዮን | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 11 | ሩማንያ, ሞልዶቫ | [ሩማንኛ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ሚልዮን | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 12 | ሩስያ | [Башҡортса](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ሚልዮን | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 13 | ሩስያ | [ቸቸንይና (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ሚልዮን | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 14 | ሩስያ, ቤላሩስ, ካዛኪስታን | [ሩስኛ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ሚልዮን | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 15 | ሩስያ, ቤላሩስ, ዩክሬን, ሰርብያ | [ቤተ-ክርስትያን ስላቭኛ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ቤተ-ክርስትያናዊ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 16 | ሩስያ | [ታታር (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ሚልዮን | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 17 | ሩስያ | [Чӑвашла](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ሚልዮን | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 18 | ርዋንዳ, ኡጋንዳ, ደሞክራስያዊት ሪፓብሊክ ኮንጎ | [ኪንያርዋንዳ (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ሚልዮን | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 19 | ሰሜን መቄዶንያ | [መቄዶንኛ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ሚልዮን | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 20 | ሰርብያ, ሞንተኔግሮ, ቦዝንያን ሄርዘጎቪናን | [ሰርብኛ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ሚልዮን | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 21 | ስሎቫክያ | [ስሎቫክኛ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ሚልዮን | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 22 | ስሎቬንያ | [ስሎቬንኛ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ሚልዮን | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 23 | ስሪ ላንካ | [ሲንሃላ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ሚልዮን | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 24 | ስጳኛ, ኣንዶራ | [ካታላን (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ሚልዮን | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 25 | ስጳኛ, ሜክሲኮ, ኣርጀንቲና, ኮሎምብያ | [ስጳንኛ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ሚልዮን | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 26 | ስጳኛ, ፈረንሳ | [ባስክኛ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ሚልዮን | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 27 | ስጳኛ | [ጋሊሽያን (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ሚልዮን | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 28 | ሶማልያ, ኢትዮጵያ, ጅቡቲ | [ሶማሊ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ሚልዮን | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 29 | ሶርያ, ዒራቕ, ሊባኖስ | [ܣܘܪܝܝܐ](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ቤተ-ክርስትያናዊ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 30 | ሽወደን, ፊንላንድ | [ስዊድንኛ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ሚልዮን | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 31 | ቡልጋርያ | [ቡልጋርኛ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ሚልዮን | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 32 | ባንግላደሽ, ህንዲ | [በንጋሊ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ሚልዮን | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 33 | ቤላሩስ | [ቤላሩስኛ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ሚልዮን | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 34 | ብሪጣንያ | [ዌልስኛ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ሚልዮን | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 35 | ብሪጣንያ | [ስኮትላንዳዊ ጋኤሊክኛ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ሚልዮን | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 36 | ብራዚል, ፖርቱጋል, ኣንጎላ, ሞዛምቢክ | [ፖርቱጊዝኛ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ሚልዮን | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 37 | ቦዝንያን ሄርዘጎቪናን | [ቦዝንኛ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ሚልዮን | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 38 | ቬትናም | [ቬትናምኛ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ሚልዮን | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 39 | ቱርኪ, ዒራቕ, ኢራን, ሶርያ | [ኩርዲሽ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ሚልዮን | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 40 | ቱርኪ, ቆጵሮስ | [ቱርክኛ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ሚልዮን | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 41 | ቱርክመኒስታን | [ቱርክመንኛ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ሚልዮን | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 42 | ታንዛንያ, ኬንያ, ኡጋንዳ, ደሞክራስያዊት ሪፓብሊክ ኮንጎ | [ስዋሂሊ (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ሚልዮን | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 43 | ታይላንድ | [ታይኛ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ሚልዮን | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 44 | ታጂኪስታን | [ታጂክኛ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ሚልዮን | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 45 | ቸክያ | [ቸክኛ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ሚልዮን | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 46 | ቻይና, ካዛኪስታን | [ኡይጉር (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ሚልዮን | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 47 | ቻይና, ታይዋን, ሲንጋፖር | [ቻይንኛ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ሚልዮን | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 48 | ኒው ዚላንድ | [ማኦሪ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ሚልዮን | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 49 | ናይጀርያ, ኒጀር, ጋና | [ሃውሳ (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ሚልዮን | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 50 | ናይጀርያ | [ኢግቦ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ሚልዮን | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 51 | ናይጀርያ, ቤኒን, ቶጎ | [ዮሩባ (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ሚልዮን | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 52 | ኔዘርላንድ, ቤልጅዩም, ሱሪናም | [ዳች (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ሚልዮን | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 53 | ኔፓል, ህንዲ, ቡታን | [ኔፓሊ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ሚልዮን | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 54 | ኖርወይ | [ኖርወይኛ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ሚልዮን | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 55 | ኡዝበኪስታን, ኣፍጋኒስታን | [ኡዝበክኛ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ሚልዮን | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 56 | ኢራን, ኣፍጋኒስታን | [ፋርስኛ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ሚልዮን | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 57 | ኢትዮጵያ, ኬንያ | [ኦሮሞ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ሚልዮን | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 58 | ኢትዮጵያ | [ኣምሓርኛ (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ሚልዮን | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 59 | ኢንዶነዥያ | [ኢንዶነዥኛ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ሚልዮን | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 60 | ኢንዶነዥያ | [ጃቫንኛ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ሚልዮን | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 61 | ኢንዶነዥያ | [ሱንዳንኛ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ሚልዮን | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 62 | ኢጣልያ, ስዊዘርላንድ | [ጥልያን (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ሚልዮን | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 63 | ኣልባንያ, ኮሶቮ | [ኣልባንኛ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ሚልዮን | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 64 | ኣመሪካ, ብሪጣንያ, ካናዳ, ኣውስትራልያ | [እንግሊዝኛ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ሚልዮን | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 65 | ኣርሜንያ | [ኣርሜንኛ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ሚልዮን | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 66 | ኣዘርባጃን | [ኣዘርባጃንኛ (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ሚልዮን | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 67 | ኣየርላንድ | [ኣየርላንድኛ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ሚልዮን | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 68 | ኣይስላንድ | [ኣይስላንድኛ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ሚልዮን | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 69 | ኣፍጋኒስታን, ፓኪስታን | [ፓሽቶ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ሚልዮን | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 70 | ኤርትራ, ኢትዮጵያ | **▶ ትግርኛ** | `ti` | ~9 ሚልዮን | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 71 | ኤስቶንያ | [ኤስቶንኛ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ሚልዮን | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 72 | እስራኤል | [እብራይስጢ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ሚልዮን | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 73 | ከተማ ቫቲካን | [ላቲን (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ቤተ-ክርስትያናዊ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 74 | ኪርጊዝስታን | [ኪርጊዝኛ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ሚልዮን | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 75 | ካምቦድያ | [ክመር (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ሚልዮን | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 76 | ካዛኪስታን | [ካዛክ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ሚልዮን | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 77 | ክሮኤሽያ, ቦዝንያን ሄርዘጎቪናን | [ክሮኤሽያን (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ሚልዮን | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 78 | ዓለምለኻዊ | [ኤስፐራንቶ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ሚልዮን | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 79 | ዚምባብዌ, ሞዛምቢክ | [ሾና (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ሚልዮን | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 80 | ዩክሬን | [ዩክረይንኛ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ሚልዮን | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 81 | ደሞክራስያዊት ሪፓብሊክ ኮንጎ, ኮንጎ | [ሊንጋላ (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ሚልዮን | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 82 | ደቡብ ኣፍሪቃ, ናሚብያ | [ኣፍሪካንስ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ሚልዮን | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 83 | ደቡብ ኣፍሪቃ | [ኮሳ (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ሚልዮን | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 84 | ደቡብ ኣፍሪቃ | [ዙሉ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ሚልዮን | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 85 | ደቡብ ኮርያ, ሰሜን ኮርያ | [ኮርይኛ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ሚልዮን | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 86 | ደንማርክ, ግሪንላንድ | [ዳኒሽ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ሚልዮን | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 87 | ጀርመን, ኦስትርያ, ስዊዘርላንድ | [ጀርመን (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ሚልዮን | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 88 | ጃፓን | [ጃፓንኛ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ሚልዮን | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 89 | ጆርጅያ | [ጆርጅያንኛ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ሚልዮን | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 90 | ግሪኽ, ቆጵሮስ | [ግሪኽኛ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ሚልዮን | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 91 | ግብጺ, ስዑዲ ዓረብ, ዒራቕ, ሞሮኮ | [ዓረብ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ሚልዮን | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 92 | ፈረንሳ, ቤልጅዩም, ስዊዘርላንድ, ካናዳ | [ፈረንሳይኛ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ሚልዮን | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 93 | ፊሊፒንስ | [ሰብዋኖ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ሚልዮን | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 94 | ፊሊፒንስ | [ፊሊፒንኛ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ሚልዮን | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 95 | ፊንላንድ | [ፊንላንድኛ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ሚልዮን | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 96 | ፓራጓይ, ኣርጀንቲና | [ጓራኒ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ሚልዮን | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 97 | ፓኪስታን, ህንዲ | [ኡርዱ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ሚልዮን | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 98 | ፓኪስታን, ህንዲ | [ሲንድሂ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ሚልዮን | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 99 | ፓኪስታን, ህንዲ | [ፑንጃቢ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ሚልዮን | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 100 | ፔሩ, ቦሊቭያ, ኤኳዶር | [ቀችዋ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ሚልዮን | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 101 | ፖላንድ | [ፖሊሽ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ሚልዮን | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 102 | ህንዲ | [ማራቲ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ሚልዮን | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ህንዲ | [ሂንዲ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ሚልዮን | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ህንዲ | [ኣሳሜዝኛ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ሚልዮን | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ህንዲ | [ጉጃራቲ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ሚልዮን | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ህንዲ | [ኦድያ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ሚልዮን | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ህንዲ, ስሪ ላንካ, ሲንጋፖር | [ታሚል (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ሚልዮን | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ህንዲ | [ተሉጉ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ሚልዮን | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ህንዲ | [ካንናዳ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ሚልዮን | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ህንዲ | [ማላያላም (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ሚልዮን | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
