# መጽሐፍ ቅዱስ (Android) — አማርኛ (`am`)

ከመስመር ውጭ የሚሰራ የAndroid መጽሐፍ ቅዱስ መተግበሪያ (Kotlin + Jetpack Compose + SQLite FTS5) ከBibleXML የተገነባ።

- **የቋንቋ ኮድ**: `am`
- **የAndroid ጥቅል**: `site.theholybible.ambible`
- **የGit ቅርንጫፍ**: [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am)
- **ሀገሮች**: ኢትዮጵያ
- **ተናጋሪዎች**: ~57 ሚሊዮን
- **ትርጉም**: Haile Selassie 1962
- **ይዘት**: **66 መጻሕፍት**, **1189 ምዕራፎች**, **30 356 ቁጥሮች**
- **ድረ-ገጽ**: [theholybible.site](https://theholybible.site)
- **የግላዊነት ፖሊሲ**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ዋና ዋና ባህሪያት

- ቀላል የመጽሐፍ ገጽታ፡ 4 ገጽታዎች (ራስ-ሰር፣ ወረቀት `#FAF8F4`፣ ብሩህ `#FFFFFF`፣ ጨለማ `#141414`)፣ ነባሪ የፊደል መጠን `21 pt` (`14..40 pt`)፣ Sans-Serif / Serif፣ ዕልባቶች፣ መቅዳትና ማጋራት፣ የንባብ ቦታ ማስታወስ፣ የRTL ድጋፍ።
- ፈጣን ከመስመር ውጭ ሙሉ ጽሑፍ ፍለጋ (SQLite FTS5 + BM25)፡ ቀድሞ የተዘጋጀ ኢንዴክስ (`0 ms`)፣ ትክክለኛ ሐረጎች፣ ቅድመ-ቅጥያዎች፣ በመጽሐፍ ወይም በኪዳን ማጣሪያ።
- 100% ከመስመር ውጭ እና የግል፡ በ`AndroidManifest.xml` ውስጥ **0 ፈቃዶች**፣ Android 16 (`targetSdk = 36`, `minSdk = 24`)፣ 16 KB page size፣ Edge-to-edge፣ AAB።

## የንባብ ምልክቶች

| ምልክት | ተግባር |
|---|---|
| 1 ጣት ወደ ግራ ማንሸራተት (`←`) | ቀጣይ ምዕራፍ |
| 1 ጣት ወደ ቀኝ ማንሸራተት (`→`) | ቀዳሚ ምዕራፍ |
| 2 ጣቶች ወደ ግራ ማንሸራተት (`←`) | ቀጣይ መጽሐፍ |
| 2 ጣቶች ወደ ቀኝ ማንሸራተት (`→`) | ቀዳሚ መጽሐፍ |
| 2 ጣቶች መዘርጋት / ማቀራረብ | የፊደል መጠን ማሳደግ / ማሳነስ (`14..40 pt`) |

## ፈጣን ግንባታ (Android)

JDK 17፣ Android SDK (`platforms;android-36`, `build-tools;36.0.0`) እና Python 3 ከ`pillow` ጋር ያስፈልጋል።

```bash
git clone -b am --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## የዓለም ሽፋን ካርታ (110 ቋንቋዎች)

![የዓለም ሽፋን ካርታ (110 ቋንቋዎች)](./world_coverage_110.svg)

## ሁሉም 110 የፕሮጀክቱ ቋንቋዎች (በሀገር የተመደቡ)

| # | ሀገር | ቋንቋ | የቋንቋ ኮድ | ተናጋሪዎች | ምዕራፎች / ቁጥሮች | ቅርንጫፍ | ትርጉም |
|---:|---|---|---|---:|---:|---|---|
| 1 | ሀንጋሪ | [ሀንጋሪኛ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ሚሊዮን | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 2 | ሀይቲ | [ሃይትኛ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ሚሊዮን | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 3 | ሊቱዌኒያ | [ሉቴንያንኛ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ሚሊዮን | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 4 | ላትቪያ | [ላትቪያን (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ሚሊዮን | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 5 | ላኦስ | [ላኦኛ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ሚሊዮን | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 6 | ማሌዢያ, ብሩኒ, ሲንጋፖር | [ማላይኛ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ሚሊዮን | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 7 | ማልታ | [ማልቲስኛ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ሚሊዮን | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 8 | ማይናማር(በርማ) | [ቡርማኛ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ሚሊዮን | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 9 | ማዳጋስካር | [ማላጋስኛ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ሚሊዮን | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 10 | ሞንጎሊያ, ቻይና | [ሞንጎሊያኛ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ሚሊዮን | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 11 | ሩስያ | [ባስኪርኛ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ሚሊዮን | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 12 | ሩስያ | [ችችን (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ሚሊዮን | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 13 | ሩስያ, ቤላሩስ, ካዛኪስታን | [ራሽያኛ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ሚሊዮን | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 14 | ሩስያ, ቤላሩስ, ዩክሬን, ሰርብያ | [ቸርች ስላቪክ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ሥነ-ሥርዓታዊ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 15 | ሩስያ | [ታታርኛ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ሚሊዮን | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 16 | ሩስያ | [ቹቫሽ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ሚሊዮን | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 17 | ሩዋንዳ, ዩጋንዳ, ኮንጎ-ኪንሻሳ | [ኪንያርዋንድኛ (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ሚሊዮን | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 18 | ሮሜኒያ, ሞልዶቫ | [ሮማኒያን (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ሚሊዮን | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 19 | ሰሜን መቄዶንያ | [ማሴዶንኛ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ሚሊዮን | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 20 | ሰርብያ, ሞንተኔግሮ, ቦስኒያ እና ሄርዞጎቪኒያ | [ሰርብያኛ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ሚሊዮን | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 21 | ሱማሌ, ኢትዮጵያ, ጂቡቲ | [ሱማልኛ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ሚሊዮን | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 22 | ሲሪላንካ | [ሲንሃልኛ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ሚሊዮን | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 23 | ሲሪያ, ኢራቅ, ሊባኖስ | [ሲሪያክ (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ሥነ-ሥርዓታዊ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 24 | ስሎቫኪያ | [ስሎቫክኛ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ሚሊዮን | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 25 | ስሎቬኒያ | [ስሎቪኛ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ሚሊዮን | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 26 | ስዊድን, ፊንላንድ | [ስዊድንኛ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ሚሊዮን | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 27 | ስፔን, አንዶራ | [ካታላንኛ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ሚሊዮን | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 28 | ስፔን, ሜክሲኮ, አርጀንቲና, ኮሎምቢያ | [ስፓንሽኛ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ሚሊዮን | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 29 | ስፔን, ፈረንሳይ | [ባስክኛ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ሚሊዮን | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 30 | ስፔን | [ጋሊሺያ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ሚሊዮን | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 31 | ቡልጌሪያ | [ቡልጋሪኛ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ሚሊዮን | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 32 | ባንግላዲሽ, ህንድ | [ቤንጋሊኛ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ሚሊዮን | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 33 | ቤላሩስ | [ቤላራሻኛ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ሚሊዮን | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 34 | ብራዚል, ፖርቱጋል, አንጐላ, ሞዛምቢክ | [ፖርቹጋልኛ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ሚሊዮን | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 35 | ቦስኒያ እና ሄርዞጎቪኒያ | [ቦስኒያንኛ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ሚሊዮን | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 36 | ቫቲካን ከተማ | [ላቲንኛ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ሥነ-ሥርዓታዊ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 37 | ቬትናም | [ቪየትናምኛ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ሚሊዮን | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 38 | ቱርክ, ኢራቅ, ኢራን, ሲሪያ | [ኩርድሽኛ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ሚሊዮን | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 39 | ቱርክ, ሳይፕረስ | [ቱርክኛ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ሚሊዮን | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 40 | ቱርክሜኒስታን | [ቱርክሜንኛ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ሚሊዮን | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 41 | ታንዛኒያ, ኬንያ, ዩጋንዳ, ኮንጎ-ኪንሻሳ | [ስዋሂሊኛ (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ሚሊዮን | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 42 | ታይላንድ | [ታይኛ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ሚሊዮን | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 43 | ታጃኪስታን | [ታጂኪኛ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ሚሊዮን | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 44 | ቻይና, ካዛኪስታን | [ኡዊግሁርኛ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ሚሊዮን | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 45 | ቻይና, ታይዋን, ሲንጋፖር | [ቻይንኛ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ሚሊዮን | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 46 | ቼቺያ | [ቼክኛ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ሚሊዮን | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 47 | ኒው ዚላንድ | [ማኦሪኛ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ሚሊዮን | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 48 | ናይጄሪያ, ኒጀር, ጋና | [ሃውሳኛ (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ሚሊዮን | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 49 | ናይጄሪያ | [ኢግቦኛ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ሚሊዮን | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 50 | ናይጄሪያ, ቤኒን, ቶጐ | [ዮሩባዊኛ (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ሚሊዮን | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 51 | ኔዘርላንድ, ቤልጄም, ሱሪናም | [ደች (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ሚሊዮን | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 52 | ኔፓል, ህንድ, ቡህታን | [ኔፓሊኛ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ሚሊዮን | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 53 | ኖርዌይ | [ኖርዌጂያን (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ሚሊዮን | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 54 | አልባኒያ, ኮሶቮ | [አልባንያንኛ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ሚሊዮን | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 55 | አርሜኒያ | [አርመናዊ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ሚሊዮን | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 56 | አዘርባጃን | [አዘርባጃንኛ (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ሚሊዮን | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 57 | አየርላንድ | [አይሪሽ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ሚሊዮን | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 58 | አይስላንድ | [አይስላንድኛ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ሚሊዮን | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 59 | አፍጋኒስታን, ፓኪስታን | [ፓሽቶኛ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ሚሊዮን | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 60 | ኡዝቤኪስታን, አፍጋኒስታን | [ኡዝቤክኛ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ሚሊዮን | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 61 | ኢራን, አፍጋኒስታን | [ፐርሺያኛ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ሚሊዮን | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 62 | ኢትዮጵያ, ኬንያ | [ኦሮሞኛ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ሚሊዮን | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 63 | ኢትዮጵያ | **▶ አማርኛ** | `am` | ~57 ሚሊዮን | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 64 | ኢንዶኔዢያ | [ኢንዶኔዥኛ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ሚሊዮን | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 65 | ኢንዶኔዢያ | [ጃቫንኛ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ሚሊዮን | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 66 | ኢንዶኔዢያ | [ሱዳንኛ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ሚሊዮን | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 67 | ኤርትራ, ኢትዮጵያ | [ትግርኛ](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ሚሊዮን | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 68 | ኤስቶኒያ | [ኢስቶኒያንኛ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ሚሊዮን | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 69 | እስራኤል | [ዕብራይስጥ﻿ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ሚሊዮን | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 70 | ኪርጊስታን | [ኪርጊዝኛ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ሚሊዮን | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 71 | ካምቦዲያ | [ክህመርኛ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ሚሊዮን | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 72 | ካዛኪስታን | [ካዛክኛ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ሚሊዮን | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 73 | ክሮኤሽያ, ቦስኒያ እና ሄርዞጎቪኒያ | [ክሮሽያንኛ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ሚሊዮን | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 74 | ኮንጎ-ኪንሻሳ, ኮንጎ ብራዛቪል | [ሊንጋላኛ (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ሚሊዮን | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 75 | ዓለም አቀፍ | [ኤስፐራንቶ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ሚሊዮን | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 76 | ዚምቧቤ, ሞዛምቢክ | [ሾናኛ (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ሚሊዮን | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 77 | ዩናይትድ ስቴትስ, ዩናይትድ ኪንግደም, ካናዳ, አውስትራልያ | [እንግሊዝኛ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ሚሊዮን | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 78 | ዩናይትድ ኪንግደም | [ወልሽ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ሚሊዮን | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 79 | ዩናይትድ ኪንግደም | [የስኮቲሽ ጌልክኛ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ሚሊዮን | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 80 | ዩክሬን | [ዩክሬንኛ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ሚሊዮን | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 81 | ደቡብ አፍሪካ, ናሚቢያ | [አፍሪካንኛ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ሚሊዮን | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 82 | ደቡብ አፍሪካ | [ዞሳኛ (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ሚሊዮን | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 83 | ደቡብ አፍሪካ | [ዙሉኛ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ሚሊዮን | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 84 | ደቡብ ኮሪያ, ሰሜን ኮሪያ | [ኮሪያኛ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ሚሊዮን | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 85 | ዴንማርክ, ግሪንላንድ | [ዴኒሽ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ሚሊዮን | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 86 | ጀርመን, ኦስትሪያ, ስዊዘርላንድ | [ጀርመን (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ሚሊዮን | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 87 | ጃፓን | [ጃፓንኛ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ሚሊዮን | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 88 | ጆርጂያ | [ጆርጂያን (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ሚሊዮን | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 89 | ግሪክ, ሳይፕረስ | [ግሪክኛ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ሚሊዮን | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 90 | ግብጽ, ሳውድአረቢያ, ኢራቅ, ሞሮኮ | [ዓረብኛ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ሚሊዮን | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 91 | ጣሊያን, ስዊዘርላንድ | [ጣሊያንኛ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ሚሊዮን | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 92 | ፈረንሳይ, ቤልጄም, ስዊዘርላንድ, ካናዳ | [ፈረንሳይኛ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ሚሊዮን | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 93 | ፊሊፒንስ | [ካቡዋኖ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ሚሊዮን | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 94 | ፊሊፒንስ | [ፊሊፒንኛ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ሚሊዮን | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 95 | ፊንላንድ | [ፊኒሽ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ሚሊዮን | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 96 | ፓራጓይ, አርጀንቲና | [ጓራኒኛ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ሚሊዮን | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 97 | ፓኪስታን, ህንድ | [ኡርዱኛ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ሚሊዮን | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 98 | ፓኪስታን, ህንድ | [ሲንድሂኛ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ሚሊዮን | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 99 | ፓኪስታን, ህንድ | [ፑንጃብኛ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ሚሊዮን | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 100 | ፔሩ, ቦሊቪያ, ኢኳዶር | [ኵቿኛ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ሚሊዮን | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 101 | ፖላንድ | [ፖሊሽኛ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ሚሊዮን | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 102 | ህንድ | [ማራቲኛ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ሚሊዮን | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ህንድ | [ሒንዱኛ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ሚሊዮን | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ህንድ | [አሳሜዛዊ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ሚሊዮን | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ህንድ | [ጉጃርቲኛ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ሚሊዮን | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ህንድ | [ኦዲያኛ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ሚሊዮን | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ህንድ, ሲሪላንካ, ሲንጋፖር | [ታሚልኛ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ሚሊዮን | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ህንድ | [ተሉጉኛ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ሚሊዮን | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ህንድ | [ካናዳኛ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ሚሊዮን | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ህንድ | [ማላያላምኛ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ሚሊዮን | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
