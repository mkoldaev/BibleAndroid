# ବାଇବଲ (Android) — ଓଡ଼ିଆ (`or`)

Android ପାଇଁ ଅଫଲାଇନ୍ ପବିତ୍ର ବାଇବଲ ଆପ୍ (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML ରୁ ନିର୍ମିତ।

- **ଭାଷା କୋଡ୍**: `or`
- **Android ପ୍ୟାକେଜ୍**: `site.theholybible.orbible`
- **Git ଶାଖା**: [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or)
- **ଦେଶସମୂହ**: ଭାରତ
- **ଭାଷାଭାଷୀ**: ~35 ନିୟୁତ
- **ଅନୁବାଦ**: Odia OV (BSI)
- **ବିଷୟବସ୍ତୁ**: **66 ପୁସ୍ତକ**, **1189 ଅଧ୍ୟାୟ**, **31 102 ପଦ**
- **ୱେବସାଇଟ୍**: [theholybible.site](https://theholybible.site)
- **ଗୋପନୀୟତା ନୀତି**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ମୁଖ୍ୟ ବୈଶିଷ୍ଟ୍ୟ

- ସରଳ ପୁସ୍ତକ-ଶୈଳୀ UI: 4 ଥିମ୍ (ଅଟୋ, କାଗଜ `#FAF8F4`, ହାଲୁକା `#FFFFFF`, ଗାଢ଼ `#141414`), ଡିଫଲ୍ଟ ଫଣ୍ଟ `21 pt` (`14..40 pt`), ବୁକମାର୍କ, କପି ଏବଂ ସେୟାର, ପଠନ ସ୍ଥାନ ସଂରକ୍ଷଣ, RTL ସମର୍ଥନ।
- ତୁରନ୍ତ ଅଫଲାଇନ୍ ପୂର୍ଣ୍ଣ-ପାଠ ସନ୍ଧାନ (SQLite FTS5 + BM25): ପୂର୍ବ-ନିର୍ମିତ ସୂଚୀ (`0 ms`), ସଠିକ୍ ବାକ୍ୟାଂଶ, ପୁସ୍ତକ କିମ୍ବା ନିୟମ ଅନୁସାରେ ଫିଲ୍ଟର।
- 100% ଅଫଲାଇନ୍ ଏବଂ ବ୍ୟକ୍ତିଗତ: `AndroidManifest.xml` ରେ **0 ଅନୁମତି**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB।

## ପଠନ ଇଙ୍ଗିତ

| ଇଙ୍ଗିତ | କାର୍ଯ୍ୟ |
|---|---|
| 1 ଆଙ୍ଗୁଠି ବାମକୁ ସ୍ୱାଇପ୍ (`←`) | ପରବର୍ତ୍ତୀ ଅଧ୍ୟାୟ |
| 1 ଆଙ୍ଗୁଠି ଡାହାଣକୁ ସ୍ୱାଇପ୍ (`→`) | ପୂର୍ବବର୍ତ୍ତୀ ଅଧ୍ୟାୟ |
| 2 ଆଙ୍ଗୁଠି ବାମକୁ ସ୍ୱାଇପ୍ (`←`) | ପରବର୍ତ୍ତୀ ପୁସ୍ତକ |
| 2 ଆଙ୍ଗୁଠି ଡାହାଣକୁ ସ୍ୱାଇପ୍ (`→`) | ପୂର୍ବବର୍ତ୍ତୀ ପୁସ୍ତକ |
| 2 ଆଙ୍ଗୁଠି ମେଲାଇବା / ସଙ୍କୁଚିତ କରିବା | ଫଣ୍ଟ ଆକାର ବଢ଼ାଇବା / କମାଇବା (`14..40 pt`) |

## ଦ୍ରୁତ ବିଲ୍ଡ (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ଏବଂ `pillow` ସହିତ Python 3 ଆବଶ୍ୟକ।

```bash
git clone -b or --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ବିଶ୍ୱ ମାନଚିତ୍ର (୧୧୦ ଭାଷା)

![ବିଶ୍ୱ ମାନଚିତ୍ର (୧୧୦ ଭାଷା)](./world_coverage_110.svg)

## ପ୍ରକଳ୍ପର ସମସ୍ତ ୧୧୦ ଭାଷା (ଦେଶ ଅନୁଯାୟୀ)

| # | ଦେଶ | ଭାଷା | ଭାଷା କୋଡ୍ | ଭାଷାଭାଷୀ | ଅଧ୍ୟାୟ / ପଦ | ଶାଖା | ଅନୁବାଦ |
|---:|---|---|---|---:|---:|---|---|
| 1 | ଆଇସଲ୍ୟାଣ୍ଡ | [ଆଇସଲାଣ୍ଡିକ୍ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ନିୟୁତ | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 2 | ଆଜେରବାଇଜାନ୍ | [ଆଜେରବାଇଜାନି (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ନିୟୁତ | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | ଆନ୍ତର୍ଜାତୀୟ | [ଏସ୍ପାରେଣ୍ଟୋ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ନିୟୁତ | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 4 | ଆଫଗାନିସ୍ତାନ୍, ପାକିସ୍ତାନ | [ପାସ୍ତୋ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ନିୟୁତ | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | ଆର୍ମେନିଆ | [ଆର୍ମେନିଆନ୍ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ନିୟୁତ | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 6 | ଆଲବାନିଆ, କୋସୋଭୋ | [ଆଲବାନିଆନ୍ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ନିୟୁତ | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 7 | ଆୟରଲ୍ୟାଣ୍ଡ | [ଇରିସ୍ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ନିୟୁତ | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 8 | ଇଜିପ୍ଟ, ସାଉଦି ଆରବିଆ, ଇରାକ୍, ମୋରୋକ୍କୋ | [ଆରବିକ୍ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ନିୟୁତ | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 9 | ଇଟାଲୀ, ସ୍ୱିଜରଲ୍ୟାଣ୍ଡ | [ଇଟାଲୀୟ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ନିୟୁତ | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 10 | ଇଣ୍ଡୋନେସିଆ | [ଇଣ୍ଡୋନେସୀୟ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ନିୟୁତ | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 11 | ଇଣ୍ଡୋନେସିଆ | [ଜାଭାନୀଜ୍ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ନିୟୁତ | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 12 | ଇଣ୍ଡୋନେସିଆ | [ସୁଦାନୀଜ୍ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ନିୟୁତ | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 13 | ଇଥିଓପିଆ, କେନିୟା | [ଓରୋମୋ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ନିୟୁତ | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 14 | ଇଥିଓପିଆ | [ଆମହାରକି (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ନିୟୁତ | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 15 | ଇରାନ, ଆଫଗାନିସ୍ତାନ୍ | [ପର୍ସିଆନ୍ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ନିୟୁତ | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 16 | ଇରିଟ୍ରିୟା, ଇଥିଓପିଆ | [ଟ୍ରିଗିନିଆ (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ନିୟୁତ | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 17 | ଇସ୍ରାଏଲ୍ | [ହେବ୍ର୍ୟୁ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ନିୟୁତ | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 18 | ଉଜବେକିସ୍ତାନ, ଆଫଗାନିସ୍ତାନ୍ | [ଉଜବେକ୍ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ନିୟୁତ | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 19 | ଉତ୍ତର ମାସେଡୋନିଆ | [ମାସେଡୋନିଆନ୍ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ନିୟୁତ | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 20 | ଏସ୍ତୋନିଆ | [ଏସ୍ତୋନିଆନ୍ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ନିୟୁତ | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 21 | କଙ୍ଗୋ (ଡିଆରସି), କଙ୍ଗୋ-ବ୍ରାଜିଭିଲ୍ଲେ | [ଲିଙ୍ଗାଲା (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ନିୟୁତ | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 22 | କାଜାକାସ୍ତାନ | [କାଜାକ୍ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ନିୟୁତ | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 23 | କାମ୍ବୋଡିଆ | [ଖାମେର୍ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ନିୟୁତ | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 24 | କିର୍ଗିଜିସ୍ତାନ | [କୀରଗୀଜ୍ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ନିୟୁତ | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 25 | କ୍ରୋଏସିଆ, ବୋସନିଆ ଏବଂ ହର୍ଜଗୋଭିନା | [କ୍ରୋଆଟିଆନ୍ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ନିୟୁତ | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 26 | ଗ୍ରୀସ୍, ସାଇପ୍ରସ୍ | [ଗ୍ରୀକ୍ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ନିୟୁତ | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 27 | ଚିନ୍, କାଜାକାସ୍ତାନ | [ୟୁଘୁର୍ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ନିୟୁତ | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 28 | ଚିନ୍, ତାଇୱାନ, ସିଙ୍ଗାପୁର୍ | [ଚାଇନିଜ୍‌ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ନିୟୁତ | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 29 | ଚେଚିଆ | [ଚେକ୍ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ନିୟୁତ | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 30 | ଜର୍ଜିଆ | [ଜର୍ଜିୟ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ନିୟୁତ | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 31 | ଜର୍ମାନୀ, ଅଷ୍ଟ୍ରିଆ, ସ୍ୱିଜରଲ୍ୟାଣ୍ଡ | [ଜର୍ମାନ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ନିୟୁତ | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 32 | ଜାପାନ | [ଜାପାନୀ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ନିୟୁତ | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 33 | ଜିମ୍ବାୱେ, ମୋଜାମ୍ବିକ୍‌ | [ଶୋନା (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ନିୟୁତ | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 34 | ଡେନମାର୍କ, ଗ୍ରୀନଲ୍ୟାଣ୍ଡ | [ଡାନ୍ନିସ୍ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ନିୟୁତ | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 35 | ତାଜିକିସ୍ଥାନ୍ | [ତାଜିକ୍ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ନିୟୁତ | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 36 | ତାଞ୍ଜାନିଆ, କେନିୟା, ଉଗାଣ୍ଡା, କଙ୍ଗୋ (ଡିଆରସି) | [ସ୍ୱାହିଲ୍ (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ନିୟୁତ | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 37 | ତୁର୍କମେନିସ୍ତାନ | [ତୁର୍କମେନ୍ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ନିୟୁତ | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 38 | ତୁର୍କୀ, ଇରାକ୍, ଇରାନ, ସିରିଆ | [କୁର୍ଦ୍ଦିଶ୍ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ନିୟୁତ | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 39 | ତୁର୍କୀ, ସାଇପ୍ରସ୍ | [ତୁର୍କିସ୍ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ନିୟୁତ | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 40 | ଥାଇଲ୍ୟାଣ୍ଡ | [ଥାଇ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ନିୟୁତ | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 41 | ଦକ୍ଷିଣ ଆଫ୍ରିକା, ନାମିବିଆ | [ଆଫ୍ରିକୀୟ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ନିୟୁତ | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 42 | ଦକ୍ଷିଣ ଆଫ୍ରିକା | [ଖୋସା (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ନିୟୁତ | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 43 | ଦକ୍ଷିଣ ଆଫ୍ରିକା | [ଜୁଲୁ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ନିୟୁତ | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 44 | ଦକ୍ଷିଣ କୋରିଆ, ଉତ୍ତର କୋରିଆ | [କୋରିଆନ୍ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ନିୟୁତ | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 45 | ନରୱେ | [ନରୱେଜିଆନ୍ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ନିୟୁତ | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 46 | ନାଇଜେରିଆ, ନାଇଜର, ଘାନା | [ହୌସା (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ନିୟୁତ | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 47 | ନାଇଜେରିଆ | [ଇଗବୋ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ନିୟୁତ | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 48 | ନାଇଜେରିଆ, ବେନିନ୍, ଟୋଗୋ | [ୟୋରୁବା (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ନିୟୁତ | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 49 | ନେଦରଲ୍ୟାଣ୍ଡ, ବେଲଜିୟମ୍, ସୁରିନାମ | [ଡଚ୍ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ନିୟୁତ | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 50 | ନେପାଳ, ଭାରତ, ଭୁଟାନ | [ନେପାଳୀ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ନିୟୁତ | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 51 | ନ୍ୟୁଜିଲାଣ୍ଡ | [ମାଓରୀ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ନିୟୁତ | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 52 | ପାକିସ୍ତାନ, ଭାରତ | [ଉର୍ଦ୍ଦୁ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ନିୟୁତ | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 53 | ପାକିସ୍ତାନ, ଭାରତ | [ସିନ୍ଧୀ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ନିୟୁତ | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 54 | ପାକିସ୍ତାନ, ଭାରତ | [ପଞ୍ଜାବୀ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ନିୟୁତ | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 55 | ପାରାଗୁଏ, ଆର୍ଜେଣ୍ଟିନା | [ଗୁଆରାନୀ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ନିୟୁତ | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 56 | ପେରୁ, ବୋଲଭିଆ, ଇକ୍ୱାଡୋର୍ | [କ୍ୱେଚୁଆ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ନିୟୁତ | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 57 | ପୋଲାଣ୍ଡ | [ପୋଲିଶ୍ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ନିୟୁତ | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 58 | ଫିନଲ୍ୟାଣ୍ଡ | [ଫିନ୍ନିସ୍ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ନିୟୁତ | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 59 | ଫିଲିପାଇନସ୍ | [ସୀବୁଆନୋ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ନିୟୁତ | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | ଫିଲିପାଇନସ୍ | [ଫିଲିପିନୋ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ନିୟୁତ | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | ଫ୍ରାନ୍ସ, ବେଲଜିୟମ୍, ସ୍ୱିଜରଲ୍ୟାଣ୍ଡ, କାନାଡା | [ଫରାସୀ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ନିୟୁତ | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 62 | ବାଂଲାଦେଶ, ଭାରତ | [ବଙ୍ଗଳା (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ନିୟୁତ | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 63 | ବୁଲଗେରିଆ | [ବୁଲଗେରିଆନ୍ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ନିୟୁତ | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 64 | ବେଲାରୁଷ୍ | [ବେଲାରୁଷିଆନ୍ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ନିୟୁତ | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 65 | ବୋସନିଆ ଏବଂ ହର୍ଜଗୋଭିନା | [ବୋସନିଆନ୍ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ନିୟୁତ | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 66 | ବ୍ରାଜିଲ୍, ପର୍ତ୍ତୁଗାଲ୍, ଆଙ୍ଗୋଲା, ମୋଜାମ୍ବିକ୍‌ | [ପର୍ତ୍ତୁଗୀଜ୍‌ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ନିୟୁତ | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 67 | ଭାଟିକାନ୍ ସିଟି | [ଲାଟିନ୍ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ଧାର୍ମିକ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 68 | ଭିଏତନାମ୍ | [ଭିଏତନାମିଜ୍ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ନିୟୁତ | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 69 | ମଙ୍ଗୋଲିଆ, ଚିନ୍ | [ମଙ୍ଗୋଳିୟ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ନିୟୁତ | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 70 | ମାଡାଗାସ୍କର୍ | [ମାଲାଗାସୀ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ନିୟୁତ | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 71 | ମାଲେସିଆ, ବ୍ରୁନେଇ, ସିଙ୍ଗାପୁର୍ | [ମାଲୟ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ନିୟୁତ | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 72 | ମାଲ୍ଟା | [ମାଲଟୀଜ୍ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ନିୟୁତ | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 73 | ମିଆଁମାର | [ବର୍ମୀଜ୍ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ନିୟୁତ | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 74 | ଯୁକ୍ତ ରାଷ୍ଟ୍ର, ଯୁକ୍ତରାଜ୍ୟ, କାନାଡା, ଅଷ୍ଟ୍ରେଲିଆ | [ଇଂରାଜୀ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ନିୟୁତ | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 75 | ଯୁକ୍ତରାଜ୍ୟ | [ୱେଲ୍ସ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ନିୟୁତ | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 76 | ଯୁକ୍ତରାଜ୍ୟ | [ସ୍କଟିସ୍ ଗାଏଲିକ୍ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ନିୟୁତ | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 77 | ରାୱାଣ୍ଡା, ଉଗାଣ୍ଡା, କଙ୍ଗୋ (ଡିଆରସି) | [କିନ୍ୟାରୱାଣ୍ଡା (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ନିୟୁତ | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 78 | ରୁଷିଆ | [ବାଶକିର୍ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ନିୟୁତ | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 79 | ରୁଷିଆ | [ଚେଚନ୍ (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ନିୟୁତ | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 80 | ରୁଷିଆ, ବେଲାରୁଷ୍, କାଜାକାସ୍ତାନ | [ରୁଷିୟ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ନିୟୁତ | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 81 | ରୁଷିଆ, ବେଲାରୁଷ୍, ୟୁକ୍ରେନ୍, ସର୍ବିଆ | [ଚର୍ଚ୍ଚ ସ୍ଲାଭିକ୍ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ଧାର୍ମିକ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 82 | ରୁଷିଆ | [ତାତାର୍ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ନିୟୁତ | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 83 | ରୁଷିଆ | [ଚୁଭାଶ୍ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ନିୟୁତ | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 84 | ରୋମାନିଆ, ମୋଲଡୋଭା | [ରୋମାନିଆନ୍ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ନିୟୁତ | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 85 | ଲାଓସ୍ | [ଲାଓ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ନିୟୁତ | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 86 | ଲାଟଭିଆ | [ଲାଟଭିଆନ୍ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ନିୟୁତ | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 87 | ଲିଥୁଆନିଆ | [ଲିଥୁଆନିଆନ୍ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ନିୟୁତ | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 88 | ଶ୍ରୀଲଙ୍କା | [ସିଂହଳ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ନିୟୁତ | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 89 | ସର୍ବିଆ, ମଣ୍ଟେନିଗ୍ରୋ, ବୋସନିଆ ଏବଂ ହର୍ଜଗୋଭିନା | [ସର୍ବିୟ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ନିୟୁତ | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 90 | ସିରିଆ, ଇରାକ୍, ଲେବାନନ୍ | [ସିରିକ୍ (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ଧାର୍ମିକ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 91 | ସୋମାଲିଆ, ଇଥିଓପିଆ, ଜିବୋଟି | [ସୋମାଲିଆ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ନିୟୁତ | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 92 | ସ୍ପେନ୍, ଆଣ୍ଡୋରା | [କାଟାଲାନ୍ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ନିୟୁତ | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 93 | ସ୍ପେନ୍, ମେକ୍ସିକୋ, ଆର୍ଜେଣ୍ଟିନା, କୋଲମ୍ବିଆ | [ସ୍ପେନିୟ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ନିୟୁତ | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 94 | ସ୍ପେନ୍, ଫ୍ରାନ୍ସ | [ବାସ୍କ୍ୱି (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ନିୟୁତ | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 95 | ସ୍ପେନ୍ | [ଗାଲସିଆନ୍ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ନିୟୁତ | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 96 | ସ୍ଲୋଭାକିଆ | [ସ୍ଲୋଭାକ୍ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ନିୟୁତ | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 97 | ସ୍ଲୋଭେନିଆ | [ସ୍ଲୋଭେନିଆନ୍ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ନିୟୁତ | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 98 | ସ୍ୱେଡେନ୍, ଫିନଲ୍ୟାଣ୍ଡ | [ସ୍ୱେଡିସ୍ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ନିୟୁତ | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 99 | ହଙ୍ଗେରୀ | [ହଙ୍ଗେରୀୟ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ନିୟୁତ | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 100 | ହାଇତି | [ହୈତାୟିନ୍ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ନିୟୁତ | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 101 | ୟୁକ୍ରେନ୍ | [ୟୁକ୍ରାନିଆନ୍ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ନିୟୁତ | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 102 | ଭାରତ | [ମରାଠୀ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ନିୟୁତ | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ଭାରତ | [ହିନ୍ଦୀ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ନିୟୁତ | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ଭାରତ | [ଆସାମୀୟ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ନିୟୁତ | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ଭାରତ | [ଗୁଜୁରାଟୀ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ନିୟୁତ | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ଭାରତ | **▶ ଓଡ଼ିଆ** | `or` | ~35 ନିୟୁତ | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ଭାରତ, ଶ୍ରୀଲଙ୍କା, ସିଙ୍ଗାପୁର୍ | [ତାମିଲ୍ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ନିୟୁତ | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ଭାରତ | [ତେଲୁଗୁ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ନିୟୁତ | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ଭାରତ | [କନ୍ନଡ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ନିୟୁତ | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ଭାରତ | [ମାଲାୟଲମ୍ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ନିୟୁତ | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
