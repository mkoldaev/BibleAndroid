# ਬਾਈਬਲ (Android) — ਪੰਜਾਬੀ (`pa`)

Android ਲਈ ਆਫ਼ਲਾਈਨ ਪਵਿੱਤਰ ਬਾਈਬਲ ਐਪ (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML ਤੋਂ ਬਣਾਈ ਗਈ।

- **ਭਾਸ਼ਾ ਕੋਡ**: `pa`
- **Android ਪੈਕੇਜ**: `site.theholybible.pabible`
- **Git ਸ਼ਾਖਾ**: [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa)
- **ਦੇਸ਼**: ਪਾਕਿਸਤਾਨ, ਭਾਰਤ
- **ਬੋਲਣ ਵਾਲੇ**: ~120 ਮਿਲੀਅਨ
- **ਅਨੁਵਾਦ**: Punjabi IRV
- **ਵੇਰਵਾ**: **66 ਪੁਸਤਕਾਂ**, **1189 ਅਧਿਆਇ**, **31 104 ਆਇਤਾਂ**
- **ਵੈੱਬਸਾਈਟ**: [theholybible.site](https://theholybible.site)
- **ਗੋਪਨੀਯਤਾ ਨੀਤੀ**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ਮੁੱਖ ਵਿਸ਼ੇਸ਼ਤਾਵਾਂ

- ਸਾਦਾ ਕਿਤਾਬ-ਸ਼ੈਲੀ UI: 4 ਥੀਮ (ਆਟੋ, ਕਾਗਜ਼ `#FAF8F4`, ਲਾਈਟ `#FFFFFF`, ਡਾਰਕ `#141414`), ਡਿਫਾਲਟ ਫ਼ੌਂਟ `21 pt` (`14..40 pt`), ਬੁੱਕਮਾਰਕ, ਕਾਪੀ ਅਤੇ ਸਾਂਝਾ ਕਰੋ, ਪੜ੍ਹਨ ਦੀ ਸਹੀ ਥਾਂ ਸੰਭਾਲਣਾ, RTL ਸਹਾਇਤਾ।
- ਤੁਰੰਤ ਆਫ਼ਲਾਈਨ ਪੂਰਾ-ਪਾਠ ਖੋਜ (SQLite FTS5 + BM25): ਪਹਿਲਾਂ ਤੋਂ ਬਣਿਆ ਇੰਡੈਕਸ (`0 ms`), ਸਹੀ ਵਾਕੰਸ਼, ਕਿਤਾਬ ਜਾਂ ਨੇਮ ਅਨੁਸਾਰ ਫਿਲਟਰ।
- 100% ਆਫ਼ਲਾਈਨ ਅਤੇ ਨਿੱਜੀ: `AndroidManifest.xml` ਵਿੱਚ **0 ਇਜਾਜ਼ਤਾਂ**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB।

## ਪੜ੍ਹਨ ਦੇ ਇਸ਼ਾਰੇ

| ਇਸ਼ਾਰਾ | ਕਾਰਵਾਈ |
|---|---|
| 1 ਉਂਗਲ ਖੱਬੇ ਸਵਾਈਪ (`←`) | ਅਗਲਾ ਅਧਿਆਇ |
| 1 ਉਂਗਲ ਸੱਜੇ ਸਵਾਈਪ (`→`) | ਪਿਛਲਾ ਅਧਿਆਇ |
| 2 ਉਂਗਲਾਂ ਖੱਬੇ ਸਵਾਈਪ (`←`) | ਅਗਲੀ ਕਿਤਾਬ |
| 2 ਉਂਗਲਾਂ ਸੱਜੇ ਸਵਾਈਪ (`→`) | ਪਿਛਲੀ ਕਿਤਾਬ |
| 2 ਉਂਗਲਾਂ ਫੈਲਾਉਣਾ / ਸੁੰਗੇੜਨਾ | ਫ਼ੌਂਟ ਦਾ ਆਕਾਰ ਵਧਾਉਣਾ / ਘਟਾਉਣਾ (`14..40 pt`) |

## ਤੇਜ਼ ਬਿਲਡ (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ਅਤੇ `pillow` ਸਮੇਤ Python 3 ਲੋੜੀਂਦਾ ਹੈ।

```bash
git clone -b pa --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ਵਿਸ਼ਵ ਕਵਰੇਜ ਨਕਸ਼ਾ (110 ਭਾਸ਼ਾਵਾਂ)

![ਵਿਸ਼ਵ ਕਵਰੇਜ ਨਕਸ਼ਾ (110 ਭਾਸ਼ਾਵਾਂ)](./world_coverage_110.svg)

## ਪ੍ਰੋਜੈਕਟ ਦੀਆਂ ਸਾਰੀਆਂ 110 ਭਾਸ਼ਾਵਾਂ (ਦੇਸ਼ ਅਨੁਸਾਰ)

| # | ਦੇਸ਼ | ਭਾਸ਼ਾ | ਭਾਸ਼ਾ ਕੋਡ | ਬੋਲਣ ਵਾਲੇ | ਅਧਿਆਇ / ਆਇਤਾਂ | ਸ਼ਾਖਾ | ਅਨੁਵਾਦ |
|---:|---|---|---|---:|---:|---|---|
| 1 | ਅਜ਼ਰਬਾਈਜਾਨ | [ਅਜ਼ਰਬਾਈਜਾਨੀ (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ਮਿਲੀਅਨ | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | ਅਫ਼ਗਾਨਿਸਤਾਨ, ਪਾਕਿਸਤਾਨ | [ਪਸ਼ਤੋ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ਮਿਲੀਅਨ | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 3 | ਅਰਮੀਨੀਆ | [ਅਰਮੀਨੀਆਈ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ਮਿਲੀਅਨ | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | ਅਲਬਾਨੀਆ, ਕੋਸੋਵੋ | [ਅਲਬਾਨੀਆਈ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ਮਿਲੀਅਨ | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 5 | ਅੰਤਰਰਾਸ਼ਟਰੀ | [ਇਸਪੇਰਾਂਟੋ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ਮਿਲੀਅਨ | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 6 | ਆਇਰਲੈਂਡ | [ਆਇਰਸ਼ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ਮਿਲੀਅਨ | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 7 | ਆਈਸਲੈਂਡ | [ਆਈਸਲੈਂਡਿਕ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ਮਿਲੀਅਨ | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 8 | ਇਜ਼ਰਾਈਲ | [ਹਿਬਰੂ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ਮਿਲੀਅਨ | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 9 | ਇਟਲੀ, ਸਵਿਟਜ਼ਰਲੈਂਡ | [ਇਤਾਲਵੀ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ਮਿਲੀਅਨ | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 10 | ਇਥੋਪੀਆ, ਕੀਨੀਆ | [ਓਰੋਮੋ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ਮਿਲੀਅਨ | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 11 | ਇਥੋਪੀਆ | [ਅਮਹਾਰਿਕ (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ਮਿਲੀਅਨ | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 12 | ਇਰੀਟ੍ਰਿਆ, ਇਥੋਪੀਆ | [ਤਿਗ੍ਰੀਨਿਆ (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ਮਿਲੀਅਨ | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 13 | ਇਸਟੋਨੀਆ | [ਇਸਟੋਨੀਆਈ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ਮਿਲੀਅਨ | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 14 | ਇੰਡੋਨੇਸ਼ੀਆ | [ਇੰਡੋਨੇਸ਼ੀਆਈ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ਮਿਲੀਅਨ | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 15 | ਇੰਡੋਨੇਸ਼ੀਆ | [ਜਾਵਾਨੀਜ਼ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ਮਿਲੀਅਨ | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 16 | ਇੰਡੋਨੇਸ਼ੀਆ | [ਸੂੰਡਾਨੀ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ਮਿਲੀਅਨ | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 17 | ਈਰਾਨ, ਅਫ਼ਗਾਨਿਸਤਾਨ | [ਫ਼ਾਰਸੀ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ਮਿਲੀਅਨ | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 18 | ਉਜ਼ਬੇਕਿਸਤਾਨ, ਅਫ਼ਗਾਨਿਸਤਾਨ | [ਉਜ਼ਬੇਕ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ਮਿਲੀਅਨ | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 19 | ਉੱਤਰੀ ਮੈਕਡੋਨੀਆ | [ਮੈਕਡੋਨੀਆਈ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ਮਿਲੀਅਨ | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 20 | ਕਜ਼ਾਖਸਤਾਨ | [ਕਜ਼ਾਖ਼ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ਮਿਲੀਅਨ | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 21 | ਕਰੋਏਸ਼ੀਆ, ਬੋਸਨੀਆ ਅਤੇ ਹਰਜ਼ੇਗੋਵੀਨਾ | [ਕ੍ਰੋਏਸ਼ਿਆਈ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ਮਿਲੀਅਨ | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 22 | ਕਾਂਗੋ - ਕਿੰਸ਼ਾਸਾ, ਕਾਂਗੋ - ਬ੍ਰਾਜ਼ਾਵਿਲੇ | [ਲਿੰਗਾਲਾ (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ਮਿਲੀਅਨ | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 23 | ਕਿਰਗਿਜ਼ਸਤਾਨ | [ਕਿਰਗੀਜ਼ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ਮਿਲੀਅਨ | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 24 | ਕੰਬੋਡੀਆ | [ਖਮੇਰ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ਮਿਲੀਅਨ | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 25 | ਗ੍ਰੀਸ, ਸਾਇਪ੍ਰਸ | [ਯੂਨਾਨੀ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ਮਿਲੀਅਨ | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 26 | ਚੀਨ, ਕਜ਼ਾਖਸਤਾਨ | [ਉਇਗੁਰ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ਮਿਲੀਅਨ | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 27 | ਚੀਨ, ਤਾਇਵਾਨ, ਸਿੰਗਾਪੁਰ | [ਚੀਨੀ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ਮਿਲੀਅਨ | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 28 | ਚੈਕੀਆ | [ਚੈੱਕ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ਮਿਲੀਅਨ | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 29 | ਜਪਾਨ | [ਜਪਾਨੀ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ਮਿਲੀਅਨ | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 30 | ਜਰਮਨੀ, ਆਸਟਰੀਆ, ਸਵਿਟਜ਼ਰਲੈਂਡ | [ਜਰਮਨ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ਮਿਲੀਅਨ | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 31 | ਜ਼ਿੰਬਾਬਵੇ, ਮੋਜ਼ਾਮਬੀਕ | [ਸ਼ੋਨਾ (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ਮਿਲੀਅਨ | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 32 | ਜਾਰਜੀਆ | [ਜਾਰਜੀਆਈ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ਮਿਲੀਅਨ | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 33 | ਡੈਨਮਾਰਕ, ਗ੍ਰੀਨਲੈਂਡ | [ਡੈਨਿਸ਼ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ਮਿਲੀਅਨ | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 34 | ਤਨਜ਼ਾਨੀਆ, ਕੀਨੀਆ, ਯੂਗਾਂਡਾ, ਕਾਂਗੋ - ਕਿੰਸ਼ਾਸਾ | [ਸਵਾਹਿਲੀ (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ਮਿਲੀਅਨ | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 35 | ਤਾਜਿਕਿਸਤਾਨ | [ਤਾਜਿਕ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ਮਿਲੀਅਨ | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 36 | ਤੁਰਕਮੇਨਿਸਤਾਨ | [ਤੁਰਕਮੇਨ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ਮਿਲੀਅਨ | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 37 | ਤੁਰਕੀ, ਇਰਾਕ, ਈਰਾਨ, ਸੀਰੀਆ | [ਕੁਰਦਿਸ਼ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ਮਿਲੀਅਨ | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 38 | ਤੁਰਕੀ, ਸਾਇਪ੍ਰਸ | [ਤੁਰਕੀ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ਮਿਲੀਅਨ | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 39 | ਥਾਈਲੈਂਡ | [ਥਾਈ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ਮਿਲੀਅਨ | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 40 | ਦੱਖਣ ਕੋਰੀਆ, ਉੱਤਰ ਕੋਰੀਆ | [ਕੋਰੀਆਈ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ਮਿਲੀਅਨ | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 41 | ਦੱਖਣੀ ਅਫਰੀਕਾ, ਨਾਮੀਬੀਆ | [ਅਫ਼ਰੀਕੀ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ਮਿਲੀਅਨ | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 42 | ਦੱਖਣੀ ਅਫਰੀਕਾ | [ਖੋਸਾ (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ਮਿਲੀਅਨ | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 43 | ਦੱਖਣੀ ਅਫਰੀਕਾ | [ਜ਼ੁਲੂ (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ਮਿਲੀਅਨ | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 44 | ਨਾਈਜੀਰੀਆ, ਨਾਈਜਰ, ਘਾਨਾ | [ਹੌਸਾ (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ਮਿਲੀਅਨ | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 45 | ਨਾਈਜੀਰੀਆ | [ਇਗਬੋ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ਮਿਲੀਅਨ | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 46 | ਨਾਈਜੀਰੀਆ, ਬੇਨਿਨ, ਟੋਗੋ | [ਯੋਰੂਬਾ (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ਮਿਲੀਅਨ | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 47 | ਨਾਰਵੇ | [ਨਾਰਵੇਜਿਆਈ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ਮਿਲੀਅਨ | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 48 | ਨਿਊਜ਼ੀਲੈਂਡ | [ਮਾਉਰੀ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ਮਿਲੀਅਨ | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 49 | ਨੀਦਰਲੈਂਡ, ਬੈਲਜੀਅਮ, ਸੂਰੀਨਾਮ | [ਡੱਚ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ਮਿਲੀਅਨ | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 50 | ਨੇਪਾਲ, ਭਾਰਤ, ਭੂਟਾਨ | [ਨੇਪਾਲੀ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ਮਿਲੀਅਨ | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 51 | ਪਾਕਿਸਤਾਨ, ਭਾਰਤ | [ਉਰਦੂ (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ਮਿਲੀਅਨ | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 52 | ਪਾਕਿਸਤਾਨ, ਭਾਰਤ | [ਸਿੰਧੀ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ਮਿਲੀਅਨ | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 53 | ਪਾਕਿਸਤਾਨ, ਭਾਰਤ | **▶ ਪੰਜਾਬੀ** | `pa` | ~120 ਮਿਲੀਅਨ | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 54 | ਪੇਰੂ, ਬੋਲੀਵੀਆ, ਇਕਵੇਡੋਰ | [ਕਕੇਸ਼ੁਆ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ਮਿਲੀਅਨ | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 55 | ਪੈਰਾਗਵੇ, ਅਰਜਨਟੀਨਾ | [ਗੁਆਰਾਨੀ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ਮਿਲੀਅਨ | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 56 | ਪੋਲੈਂਡ | [ਪੋਲੈਂਡੀ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ਮਿਲੀਅਨ | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 57 | ਫ਼ਰਾਂਸ, ਬੈਲਜੀਅਮ, ਸਵਿਟਜ਼ਰਲੈਂਡ, ਕੈਨੇਡਾ | [ਫਰਾਂਸੀਸੀ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ਮਿਲੀਅਨ | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 58 | ਫਿਨਲੈਂਡ | [ਫਿਨਿਸ਼ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ਮਿਲੀਅਨ | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 59 | ਫਿਲੀਪੀਨਜ | [ਸੀਬੂਆਨੋ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ਮਿਲੀਅਨ | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | ਫਿਲੀਪੀਨਜ | [ਫਿਲੀਪਿਨੋ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ਮਿਲੀਅਨ | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | ਬੁਲਗਾਰੀਆ | [ਬੁਲਗਾਰੀਆਈ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ਮਿਲੀਅਨ | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 62 | ਬੇਲਾਰੂਸ | [ਬੇਲਾਰੂਸੀ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ਮਿਲੀਅਨ | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 63 | ਬੋਸਨੀਆ ਅਤੇ ਹਰਜ਼ੇਗੋਵੀਨਾ | [ਬੋਸਨੀਆਈ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ਮਿਲੀਅਨ | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 64 | ਬ੍ਰਾਜ਼ੀਲ, ਪੁਰਤਗਾਲ, ਅੰਗੋਲਾ, ਮੋਜ਼ਾਮਬੀਕ | [ਪੁਰਤਗਾਲੀ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ਮਿਲੀਅਨ | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 65 | ਬੰਗਲਾਦੇਸ਼, ਭਾਰਤ | [ਬੰਗਾਲੀ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ਮਿਲੀਅਨ | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 66 | ਮਲੇਸ਼ੀਆ, ਬਰੂਨੇਈ, ਸਿੰਗਾਪੁਰ | [ਮਲਯ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ਮਿਲੀਅਨ | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 67 | ਮਾਲਟਾ | [ਮਾਲਟੀਜ਼ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ਮਿਲੀਅਨ | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 68 | ਮਿਆਂਮਾਰ (ਬਰਮਾ) | [ਬਰਮੀ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ਮਿਲੀਅਨ | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 69 | ਮਿਸਰ, ਸਾਊਦੀ ਅਰਬ, ਇਰਾਕ, ਮੋਰੱਕੋ | [ਅਰਬੀ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ਮਿਲੀਅਨ | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 70 | ਮੈਡਾਗਾਸਕਰ | [ਮਾਲਾਗੈਸੀ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ਮਿਲੀਅਨ | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 71 | ਮੰਗੋਲੀਆ, ਚੀਨ | [ਮੰਗੋਲੀ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ਮਿਲੀਅਨ | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 72 | ਯੂਕਰੇਨ | [ਯੂਕਰੇਨੀਆਈ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ਮਿਲੀਅਨ | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 73 | ਯੂਨਾਈਟਡ ਕਿੰਗਡਮ | [ਵੈਲਸ਼ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ਮਿਲੀਅਨ | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 74 | ਯੂਨਾਈਟਡ ਕਿੰਗਡਮ | [ਸਕਾਟਿਸ਼ ਗੇਲਿਕ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ਮਿਲੀਅਨ | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 75 | ਰਵਾਂਡਾ, ਯੂਗਾਂਡਾ, ਕਾਂਗੋ - ਕਿੰਸ਼ਾਸਾ | [ਕਿਨਿਆਰਵਾਂਡਾ (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ਮਿਲੀਅਨ | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 76 | ਰੂਸ | [ਬਸ਼ਕੀਰ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ਮਿਲੀਅਨ | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 77 | ਰੂਸ | [ਚੇਚਨ (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ਮਿਲੀਅਨ | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 78 | ਰੂਸ, ਬੇਲਾਰੂਸ, ਕਜ਼ਾਖਸਤਾਨ | [ਰੂਸੀ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ਮਿਲੀਅਨ | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 79 | ਰੂਸ, ਬੇਲਾਰੂਸ, ਯੂਕਰੇਨ, ਸਰਬੀਆ | [ਚਰਚ ਸਲਾਵੀ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ਧਾਰਮਿਕ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 80 | ਰੂਸ | [ਤਤਾਰ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ਮਿਲੀਅਨ | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 81 | ਰੂਸ | [ਚੁਵਾਸ਼ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ਮਿਲੀਅਨ | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 82 | ਰੋਮਾਨੀਆ, ਮੋਲਡੋਵਾ | [ਰੋਮਾਨੀਆਈ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ਮਿਲੀਅਨ | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 83 | ਲਾਓਸ | [ਲਾਓ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ਮਿਲੀਅਨ | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 84 | ਲਾਤਵੀਆ | [ਲਾਤੀਵੀ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ਮਿਲੀਅਨ | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 85 | ਲਿਥੁਆਨੀਆ | [ਲਿਥੁਆਨੀਅਨ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ਮਿਲੀਅਨ | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 86 | ਵੀਅਤਨਾਮ | [ਵੀਅਤਨਾਮੀ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ਮਿਲੀਅਨ | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 87 | ਵੈਟੀਕਨ ਸਿਟੀ | [ਲਾਤੀਨੀ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ਧਾਰਮਿਕ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 88 | ਸਪੇਨ, ਅੰਡੋਰਾ | [ਕੈਟਾਲਾਨ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ਮਿਲੀਅਨ | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 89 | ਸਪੇਨ, ਮੈਕਸੀਕੋ, ਅਰਜਨਟੀਨਾ, ਕੋਲੰਬੀਆ | [ਸਪੇਨੀ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ਮਿਲੀਅਨ | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 90 | ਸਪੇਨ, ਫ਼ਰਾਂਸ | [ਬਾਸਕ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ਮਿਲੀਅਨ | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 91 | ਸਪੇਨ | [ਗੈਲਿਸ਼ਿਅਨ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ਮਿਲੀਅਨ | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 92 | ਸਰਬੀਆ, ਮੋਂਟੇਨੇਗਰੋ, ਬੋਸਨੀਆ ਅਤੇ ਹਰਜ਼ੇਗੋਵੀਨਾ | [ਸਰਬੀਆਈ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ਮਿਲੀਅਨ | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 93 | ਸਲੋਵਾਕੀਆ | [ਸਲੋਵਾਕ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ਮਿਲੀਅਨ | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 94 | ਸਲੋਵੇਨੀਆ | [ਸਲੋਵੇਨੀਆਈ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ਮਿਲੀਅਨ | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 95 | ਸਵੀਡਨ, ਫਿਨਲੈਂਡ | [ਸਵੀਡਿਸ਼ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ਮਿਲੀਅਨ | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 96 | ਸੀਰੀਆ, ਇਰਾਕ, ਲੈਬਨਾਨ | [ਸੀਰੀਆਈ (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ਧਾਰਮਿਕ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 97 | ਸੋਮਾਲੀਆ, ਇਥੋਪੀਆ, ਜ਼ੀਬੂਤੀ | [ਸੋਮਾਲੀ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ਮਿਲੀਅਨ | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 98 | ਸ੍ਰੀ ਲੰਕਾ | [ਸਿੰਹਾਲਾ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ਮਿਲੀਅਨ | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 99 | ਸੰਯੁਕਤ ਰਾਜ, ਯੂਨਾਈਟਡ ਕਿੰਗਡਮ, ਕੈਨੇਡਾ, ਆਸਟ੍ਰੇਲੀਆ | [ਅੰਗਰੇਜ਼ੀ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ਮਿਲੀਅਨ | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 100 | ਹੈਤੀ | [ਹੈਤੀਆਈ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ਮਿਲੀਅਨ | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 101 | ਹੰਗਰੀ | [ਹੰਗਰੀਆਈ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ਮਿਲੀਅਨ | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 102 | ਭਾਰਤ | [ਮਰਾਠੀ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ਮਿਲੀਅਨ | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ਭਾਰਤ | [ਹਿੰਦੀ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ਮਿਲੀਅਨ | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ਭਾਰਤ | [ਅਸਾਮੀ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ਮਿਲੀਅਨ | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ਭਾਰਤ | [ਗੁਜਰਾਤੀ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ਮਿਲੀਅਨ | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ਭਾਰਤ | [ਉੜੀਆ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ਮਿਲੀਅਨ | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ਭਾਰਤ, ਸ੍ਰੀ ਲੰਕਾ, ਸਿੰਗਾਪੁਰ | [ਤਮਿਲ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ਮਿਲੀਅਨ | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ਭਾਰਤ | [ਤੇਲਗੂ (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ਮਿਲੀਅਨ | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ਭਾਰਤ | [ਕੰਨੜ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ਮਿਲੀਅਨ | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ਭਾਰਤ | [ਮਲਿਆਲਮ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ਮਿਲੀਅਨ | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
