# ಬೈಬಲ್ (Android) — ಕನ್ನಡ (`kn`)

Android ಗಾಗಿ ಆಫ್‌ಲೈನ್ ಪವಿತ್ರ ಬೈಬಲ್ ಅಪ್ಲಿಕೇಶನ್ (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML ನಿಂದ ನಿರ್ಮಿಸಲಾಗಿದೆ.

- **ಭಾಷಾ ಕೋಡ್**: `kn`
- **Android ಪ್ಯಾಕೇಜ್**: `site.theholybible.knbible`
- **Git ಶಾಖೆ**: [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn)
- **ದೇಶಗಳು**: ಭಾರತ
- **ಮಾತನಾಡುವವರು**: ~55 ಮಿಲಿಯನ್
- **ಅನುವಾದ**: Kannada BSI
- **ವಿಷಯ**: **66 ಪುಸ್ತಕಗಳು**, **1189 ಅಧ್ಯಾಯಗಳು**, **31 103 ವಚನಗಳು**
- **ವೆಬ್‌ಸೈಟ್**: [theholybible.site](https://theholybible.site)
- **ಗೌಪ್ಯತಾ ನೀತಿ**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ಪ್ರಮುಖ ವೈಶಿಷ್ಟ್ಯಗಳು

- ಸರಳ ಪುಸ್ತಕ ಶೈಲಿಯ UI: 4 ಥೀಮ್‌ಗಳು (ಆಟೋ, ಪೇಪರ್ `#FAF8F4`, ಲೈಟ್ `#FFFFFF`, ಡಾರ್ಕ್ `#141414`), ಡೀಫಾಲ್ಟ್ ಫಾಂಟ್ `21 pt` (`14..40 pt`), ಬುಕ್‌ಮಾರ್ಕ್, ನಕಲಿಸಿ ಮತ್ತು ಹಂಚಿಕೊಳ್ಳಿ, ಓದುವ ಸ್ಥಾನ ಉಳಿಸುವಿಕೆ, RTL ಬೆಂಬಲ.
- ತಕ್ಷಣದ ಆಫ್‌ಲೈನ್ ಪೂರ್ಣ-ಪಠ್ಯ ಹುಡುಕಾಟ (SQLite FTS5 + BM25): ಮುಂಚಿತವಾಗಿ ನಿರ್ಮಿಸಿದ ಸೂಚ್ಯಂಕ (`0 ms`), ನಿಖರ ಪದಗುಚ್ಛಗಳು, ಪುಸ್ತಕ ಅಥವಾ ಒಡಂಬಡಿಕೆಯ ಫಿಲ್ಟರ್.
- 100% ಆಫ್‌ಲೈನ್ ಮತ್ತು ಖಾಸಗಿ: `AndroidManifest.xml` ನಲ್ಲಿ **0 ಅನುಮತಿಗಳು**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## ಓದುವ ಸನ್ನೆಗಳು

| ಸನ್ನೆ | ಕ್ರಿಯೆ |
|---|---|
| 1 ಬೆರಳಿನಿಂದ ಎಡಕ್ಕೆ ಸ್ವೈಪ್ (`←`) | ಮುಂದಿನ ಅಧ್ಯಾಯ |
| 1 ಬೆರಳಿನಿಂದ ಬಲಕ್ಕೆ ಸ್ವೈಪ್ (`→`) | ಹಿಂದಿನ ಅಧ್ಯಾಯ |
| 2 ಬೆರಳುಗಳಿಂದ ಎಡಕ್ಕೆ ಸ್ವೈಪ್ (`←`) | ಮುಂದಿನ ಪುಸ್ತಕ |
| 2 ಬೆರಳುಗಳಿಂದ ಬಲಕ್ಕೆ ಸ್ವೈಪ್ (`→`) | ಹಿಂದಿನ ಪುಸ್ತಕ |
| 2 ಬೆರಳುಗಳನ್ನು ಅಗಲಿಸಿ / ಹತ್ತಿರ ತನ್ನಿ | ಫಾಂಟ್ ಗಾತ್ರ ಹೆಚ್ಚಿಸಿ / ಕಡಿಮೆ ಮಾಡಿ (`14..40 pt`) |

## ವೇಗದ ಬಿಲ್ಡ್ (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) ಮತ್ತು `pillow` ಜೊತೆಗೆ Python 3 ಅಗತ್ಯವಿದೆ.

```bash
git clone -b kn --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ವಿಶ್ವ ವ್ಯಾಪ್ತಿ ನಕ್ಷೆ (110 ಭಾಷೆಗಳು)

![ವಿಶ್ವ ವ್ಯಾಪ್ತಿ ನಕ್ಷೆ (110 ಭಾಷೆಗಳು)](./world_coverage_110.svg)

## ಯೋಜನೆಯ ಎಲ್ಲಾ 110 ಭಾಷೆಗಳು (ದೇಶವಾರು)

| # | ದೇಶ | ಭಾಷೆ | ಭಾಷಾ ಕೋಡ್ | ಮಾತನಾಡುವವರು | ಅಧ್ಯಾಯಗಳು / ವಚನಗಳು | ಶಾಖೆ | ಅನುವಾದ |
|---:|---|---|---|---:|---:|---|---|
| 1 | ಅಂತರರಾಷ್ಟ್ರೀಯ | [ಎಸ್ಪೆರಾಂಟೊ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 2 | ಅಜರ್ಬೈಜಾನ್ | [ಅಜೆರ್ಬೈಜಾನಿ (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ಮಿಲಿಯನ್ | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | ಅಫಘಾನಿಸ್ಥಾನ, ಪಾಕಿಸ್ತಾನ | [ಪಾಷ್ಟೋ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ಮಿಲಿಯನ್ | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 4 | ಅಲ್ಬೇನಿಯಾ, ಕೊಸೊವೊ | [ಅಲ್ಬೇನಿಯನ್ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ಮಿಲಿಯನ್ | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 5 | ಆರ್ಮೇನಿಯ | [ಅರ್ಮೇನಿಯನ್ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ಮಿಲಿಯನ್ | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 6 | ಇಂಡೋನೇಶಿಯಾ | [ಇಂಡೋನೇಶಿಯನ್ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ಮಿಲಿಯನ್ | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 7 | ಇಂಡೋನೇಶಿಯಾ | [ಜಾವಾನೀಸ್ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ಮಿಲಿಯನ್ | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 8 | ಇಂಡೋನೇಶಿಯಾ | [ಸುಂಡಾನೀಸ್ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ಮಿಲಿಯನ್ | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 9 | ಇಟಲಿ, ಸ್ವಿಟ್ಜರ್ಲ್ಯಾಂಡ್ | [ಇಟಾಲಿಯನ್ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 10 | ಇಥಿಯೋಪಿಯಾ, ಕೀನ್ಯಾ | [ಒರೊಮೊ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ಮಿಲಿಯನ್ | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 11 | ಇಥಿಯೋಪಿಯಾ | [ಅಂಹರಿಕ್ (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ಮಿಲಿಯನ್ | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 12 | ಇರಾನ್, ಅಫಘಾನಿಸ್ಥಾನ | [ಪರ್ಶಿಯನ್ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ಮಿಲಿಯನ್ | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 13 | ಇಸ್ರೇಲ್ | [ಹೀಬ್ರೂ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 14 | ಈಜಿಪ್ಟ್, ಸೌದಿ ಅರೇಬಿಯಾ, ಇರಾಕ್, ಮೊರಾಕ್ಕೊ | [ಅರೇಬಿಕ್ (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 15 | ಉಕ್ರೈನ್ | [ಉಕ್ರೇನಿಯನ್ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ಮಿಲಿಯನ್ | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 16 | ಉಜ್ಬೇಕಿಸ್ಥಾನ್, ಅಫಘಾನಿಸ್ಥಾನ | [ಉಜ್ಬೇಕ್ (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ಮಿಲಿಯನ್ | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 17 | ಉತ್ತರ ಮ್ಯಾಸಿಡೋನಿಯಾ | [ಮೆಸಿಡೋನಿಯನ್ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ಮಿಲಿಯನ್ | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 18 | ಎರಿಟ್ರಿಯಾ, ಇಥಿಯೋಪಿಯಾ | [ಟಿಗ್ರಿನ್ಯಾ (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ಮಿಲಿಯನ್ | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 19 | ಎಸ್ಟೋನಿಯಾ | [ಎಸ್ಟೊನಿಯನ್ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ಮಿಲಿಯನ್ | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | ಐರ್ಲೆಂಡ್ | [ಐರಿಷ್ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 21 | ಐಸ್‌ಲ್ಯಾಂಡ್ | [ಐಸ್‌ಲ್ಯಾಂಡಿಕ್ (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ಮಿಲಿಯನ್ | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 22 | ಕಝಾಕಿಸ್ಥಾನ್ | [ಕಝಕ್ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ಮಿಲಿಯನ್ | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 23 | ಕಾಂಗೋ - ಕಿನ್ಶಾಸಾ, ಕಾಂಗೋ - ಬ್ರಾಜಾವಿಲ್ಲೇ | [ಲಿಂಗಾಲ (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ಮಿಲಿಯನ್ | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 24 | ಕಾಂಬೋಡಿಯಾ | [ಖಮೇರ್ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 25 | ಕಿರ್ಗಿಸ್ಥಾನ್ | [ಕಿರ್ಗಿಜ್ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ಮಿಲಿಯನ್ | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 26 | ಕ್ರೊಯೇಷಿಯಾ, ಬೋಸ್ನಿಯಾ ಮತ್ತು ಹರ್ಜೆಗೋವಿನಾ | [ಕ್ರೊಯೇಶಿಯನ್ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ಮಿಲಿಯನ್ | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 27 | ಗ್ರೀಸ್, ಸೈಪ್ರಸ್ | [ಗ್ರೀಕ್ (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 28 | ಚೀನಾ, ಕಝಾಕಿಸ್ಥಾನ್ | [ಉಯಿಘರ್ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ಮಿಲಿಯನ್ | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 29 | ಚೀನಾ, ತೈವಾನ್, ಸಿಂಗಪುರ್ | [ಚೈನೀಸ್ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ಮಿಲಿಯನ್ | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 30 | ಜಪಾನ್ | [ಜಾಪನೀಸ್ (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ಮಿಲಿಯನ್ | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 31 | ಜರ್ಮನಿ, ಆಸ್ಟ್ರಿಯಾ, ಸ್ವಿಟ್ಜರ್ಲ್ಯಾಂಡ್ | [ಜರ್ಮನ್ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ಮಿಲಿಯನ್ | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 32 | ಜಾರ್ಜಿಯಾ | [ಜಾರ್ಜಿಯನ್ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ಮಿಲಿಯನ್ | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 33 | ಜಿಂಬಾಬ್ವೆ, ಮೊಜಾಂಬಿಕ್ | [ಶೋನಾ (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ಮಿಲಿಯನ್ | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 34 | ಝೆಕಿಯಾ | [ಜೆಕ್ (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ಮಿಲಿಯನ್ | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 35 | ಟರ್ಕಿ, ಇರಾಕ್, ಇರಾನ್, ಸಿರಿಯಾ | [ಕುರ್ದಿಷ್ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 36 | ಟರ್ಕಿ, ಸೈಪ್ರಸ್ | [ಟರ್ಕಿಶ್ (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ಮಿಲಿಯನ್ | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 37 | ಡೆನ್ಮಾರ್ಕ್, ಗ್ರೀನ್‌ಲ್ಯಾಂಡ್ | [ಡ್ಯಾನಿಶ್ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ಮಿಲಿಯನ್ | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 38 | ತಜಿಕಿಸ್ತಾನ್ | [ತಾಜಿಕ್ (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ಮಿಲಿಯನ್ | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 39 | ತಾಂಜೇನಿಯಾ, ಕೀನ್ಯಾ, ಉಗಾಂಡಾ, ಕಾಂಗೋ - ಕಿನ್ಶಾಸಾ | [ಸ್ವಹಿಲಿ (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ಮಿಲಿಯನ್ | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 40 | ತುರ್ಕಮೆನಿಸ್ತಾನ್ | [ಟರ್ಕ್‌ಮೆನ್ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ಮಿಲಿಯನ್ | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 41 | ಥೈಲ್ಯಾಂಡ್ | [ಥಾಯ್ (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ಮಿಲಿಯನ್ | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 42 | ದಕ್ಷಿಣ ಆಫ್ರಿಕಾ, ನಮೀಬಿಯಾ | [ಆಫ್ರಿಕಾನ್ಸ್ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ಮಿಲಿಯನ್ | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 43 | ದಕ್ಷಿಣ ಆಫ್ರಿಕಾ | [ಕ್ಸೋಸ (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ಮಿಲಿಯನ್ | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 44 | ದಕ್ಷಿಣ ಆಫ್ರಿಕಾ | [ಜುಲು (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 45 | ದಕ್ಷಿಣ ಕೊರಿಯಾ, ಉತ್ತರ ಕೊರಿಯಾ | [ಕೊರಿಯನ್ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ಮಿಲಿಯನ್ | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 46 | ನಾರ್ವೆ | [ನಾರ್ವೇಜಿಯನ್ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ಮಿಲಿಯನ್ | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 47 | ನೆದರ್‌ಲ್ಯಾಂಡ್ಸ್, ಬೆಲ್ಜಿಯಮ್, ಸುರಿನಾಮ್ | [ಡಚ್ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ಮಿಲಿಯನ್ | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 48 | ನೇಪಾಳ, ಭಾರತ, ಭೂತಾನ್ | [ನೇಪಾಳಿ (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ಮಿಲಿಯನ್ | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 49 | ನೈಜೀರಿಯಾ, ನೈಜರ್, ಘಾನಾ | [ಹೌಸಾ (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ಮಿಲಿಯನ್ | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 50 | ನೈಜೀರಿಯಾ | [ಇಗ್ಬೊ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 51 | ನೈಜೀರಿಯಾ, ಬೆನಿನ್, ಟೋಗೋ | [ಯೊರುಬಾ (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ಮಿಲಿಯನ್ | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 52 | ನ್ಯೂಜಿಲೆಂಡ್ | [ಮಾವೋರಿ (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 53 | ಪರಾಗ್ವೇ, ಅರ್ಜೆಂಟಿನಾ | [ಗೌರಾನಿ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ಮಿಲಿಯನ್ | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 54 | ಪಾಕಿಸ್ತಾನ, ಭಾರತ | [ಉರ್ದು (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ಮಿಲಿಯನ್ | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 55 | ಪಾಕಿಸ್ತಾನ, ಭಾರತ | [ಸಿಂಧಿ (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 56 | ಪಾಕಿಸ್ತಾನ, ಭಾರತ | [ಪಂಜಾಬಿ (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ಮಿಲಿಯನ್ | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 57 | ಪೆರು, ಬೊಲಿವಿಯಾ, ಈಕ್ವೆಡಾರ್ | [ಕ್ವೆಚುವಾ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ಮಿಲಿಯನ್ | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 58 | ಪೋಲ್ಯಾಂಡ್ | [ಪೊಲಿಶ್ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ಮಿಲಿಯನ್ | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 59 | ಫಿನ್‌ಲ್ಯಾಂಡ್ | [ಫಿನ್ನಿಶ್ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ಮಿಲಿಯನ್ | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 60 | ಫಿಲಿಫೈನ್ಸ್ | [ಸೆಬುವಾನೊ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 61 | ಫಿಲಿಫೈನ್ಸ್ | [ಫಿಲಿಪಿನೊ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 62 | ಫ್ರಾನ್ಸ್, ಬೆಲ್ಜಿಯಮ್, ಸ್ವಿಟ್ಜರ್ಲ್ಯಾಂಡ್, ಕೆನಡಾ | [ಫ್ರೆಂಚ್ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 63 | ಬಲ್ಗೇರಿಯಾ | [ಬಲ್ಗೇರಿಯನ್ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ಮಿಲಿಯನ್ | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 64 | ಬಾಂಗ್ಲಾದೇಶ, ಭಾರತ | [ಬಾಂಗ್ಲಾ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ಮಿಲಿಯನ್ | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 65 | ಬೆಲಾರಸ್ | [ಬೆಲರೂಸಿಯನ್ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ಮಿಲಿಯನ್ | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 66 | ಬೋಸ್ನಿಯಾ ಮತ್ತು ಹರ್ಜೆಗೋವಿನಾ | [ಬೋಸ್ನಿಯನ್ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 67 | ಬ್ರೆಜಿಲ್, ಪೋರ್ಚುಗಲ್, ಅಂಗೋಲಾ, ಮೊಜಾಂಬಿಕ್ | [ಪೋರ್ಚುಗೀಸ್ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ಮಿಲಿಯನ್ | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 68 | ಮಂಗೋಲಿಯಾ, ಚೀನಾ | [ಮಂಗೋಲಿಯನ್ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ಮಿಲಿಯನ್ | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 69 | ಮಡಗಾಸ್ಕರ್ | [ಮಲಗಾಸಿ (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ಮಿಲಿಯನ್ | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 70 | ಮಯನ್ಮಾರ್ (ಬರ್ಮಾ) | [ಬರ್ಮೀಸ್ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ಮಿಲಿಯನ್ | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 71 | ಮಲೇಶಿಯಾ, ಬ್ರೂನಿ, ಸಿಂಗಪುರ್ | [ಮಲಯ್ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ಮಿಲಿಯನ್ | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 72 | ಮಾಲ್ಟಾ | [ಮಾಲ್ಟೀಸ್ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ಮಿಲಿಯನ್ | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 73 | ಯುನೈಟೆಡ್ ಕಿಂಗ್‌ಡಮ್ | [ವೆಲ್ಶ್ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ಮಿಲಿಯನ್ | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 74 | ಯುನೈಟೆಡ್ ಕಿಂಗ್‌ಡಮ್ | [ಸ್ಕಾಟಿಶ್ ಗೆಲಿಕ್ (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ಮಿಲಿಯನ್ | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 75 | ಯುನೈಟೆಡ್ ಸ್ಟೇಟ್ಸ್, ಯುನೈಟೆಡ್ ಕಿಂಗ್‌ಡಮ್, ಕೆನಡಾ, ಆಸ್ಟ್ರೇಲಿಯಾ | [ಇಂಗ್ಲಿಷ್ (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ಮಿಲಿಯನ್ | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 76 | ರಷ್ಯಾ | [ಬಶ್ಕಿರ್ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ಮಿಲಿಯನ್ | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 77 | ರಷ್ಯಾ | [ಚಚೆನ್ (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ಮಿಲಿಯನ್ | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 78 | ರಷ್ಯಾ, ಬೆಲಾರಸ್, ಕಝಾಕಿಸ್ಥಾನ್ | [ರಷ್ಯನ್ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ಮಿಲಿಯನ್ | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 79 | ರಷ್ಯಾ, ಬೆಲಾರಸ್, ಉಕ್ರೈನ್, ಸೆರ್ಬಿಯಾ | [ಚರ್ಚ್ ಸ್ಲಾವಿಕ್ (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ಧಾರ್ಮಿಕ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 80 | ರಷ್ಯಾ | [ಟಾಟರ್ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ಮಿಲಿಯನ್ | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 81 | ರಷ್ಯಾ | [ಚುವಾಶ್ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ಮಿಲಿಯನ್ | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 82 | ರುವಾಂಡಾ, ಉಗಾಂಡಾ, ಕಾಂಗೋ - ಕಿನ್ಶಾಸಾ | [ಕಿನ್ಯಾರ್‌ವಾಂಡಾ (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ಮಿಲಿಯನ್ | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 83 | ರೊಮೇನಿಯಾ, ಮೊಲ್ಡೋವಾ | [ರೊಮೇನಿಯನ್ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ಮಿಲಿಯನ್ | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 84 | ಲಾಟ್ವಿಯಾ | [ಲಾಟ್ವಿಯನ್ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ಮಿಲಿಯನ್ | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 85 | ಲಾವೋಸ್ | [ಲಾವೋ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ಮಿಲಿಯನ್ | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 86 | ಲಿಥುವೇನಿಯಾ | [ಲಿಥುವೇನಿಯನ್ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ಮಿಲಿಯನ್ | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 87 | ವಿಯೆಟ್ನಾಮ್ | [ವಿಯೆಟ್ನಾಮೀಸ್ (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ಮಿಲಿಯನ್ | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 88 | ವ್ಯಾಟಿಕನ್ ಸಿಟಿ | [ಲ್ಯಾಟಿನ್ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ಧಾರ್ಮಿಕ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 89 | ಶ್ರೀಲಂಕಾ | [ಸಿಂಹಳ (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 90 | ಸಿರಿಯಾ, ಇರಾಕ್, ಲೆಬನಾನ್ | [ಸಿರಿಯಾಕ್ (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ಧಾರ್ಮಿಕ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 91 | ಸೆರ್ಬಿಯಾ, ಮೊಂಟೆನೆಗ್ರೋ, ಬೋಸ್ನಿಯಾ ಮತ್ತು ಹರ್ಜೆಗೋವಿನಾ | [ಸೆರ್ಬಿಯನ್ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ಮಿಲಿಯನ್ | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 92 | ಸೊಮಾಲಿಯಾ, ಇಥಿಯೋಪಿಯಾ, ಜಿಬೂಟಿ | [ಸೊಮಾಲಿ (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | ಸ್ಪೇನ್, ಅಂಡೋರಾ | [ಕೆಟಲಾನ್ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ಮಿಲಿಯನ್ | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 94 | ಸ್ಪೇನ್, ಮೆಕ್ಸಿಕೊ, ಅರ್ಜೆಂಟಿನಾ, ಕೊಲಂಬಿಯಾ | [ಸ್ಪ್ಯಾನಿಷ್ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ಮಿಲಿಯನ್ | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 95 | ಸ್ಪೇನ್, ಫ್ರಾನ್ಸ್ | [ಬಾಸ್ಕ್ (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ಮಿಲಿಯನ್ | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 96 | ಸ್ಪೇನ್ | [ಗ್ಯಾಲಿಶಿಯನ್ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ಮಿಲಿಯನ್ | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 97 | ಸ್ಲೊವಾಕಿಯಾ | [ಸ್ಲೋವಾಕ್ (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ಮಿಲಿಯನ್ | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 98 | ಸ್ಲೋವೇನಿಯಾ | [ಸ್ಲೋವೇನಿಯನ್ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 99 | ಸ್ವೀಡನ್, ಫಿನ್‌ಲ್ಯಾಂಡ್ | [ಸ್ವೀಡಿಷ್ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ಮಿಲಿಯನ್ | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 100 | ಹಂಗೇರಿ | [ಹಂಗೇರಿಯನ್ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ಮಿಲಿಯನ್ | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | ಹೈಟಿ | [ಹೈಟಿಯನ್ ಕ್ರಿಯೋಲಿ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | ಭಾರತ | [ಮರಾಠಿ (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ಮಿಲಿಯನ್ | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ಭಾರತ | [ಹಿಂದಿ (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ಮಿಲಿಯನ್ | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ಭಾರತ | [ಅಸ್ಸಾಮೀಸ್ (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ಮಿಲಿಯನ್ | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ಭಾರತ | [ಗುಜರಾತಿ (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ಮಿಲಿಯನ್ | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ಭಾರತ | [ಒಡಿಯ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ಮಿಲಿಯನ್ | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ಭಾರತ, ಶ್ರೀಲಂಕಾ, ಸಿಂಗಪುರ್ | [ತಮಿಳು (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ಮಿಲಿಯನ್ | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ಭಾರತ | [ತೆಲುಗು (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ಮಿಲಿಯನ್ | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ಭಾರತ | **▶ ಕನ್ನಡ** | `kn` | ~55 ಮಿಲಿಯನ್ | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ಭಾರತ | [ಮಲಯಾಳಂ (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 ಮಿಲಿಯನ್ | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
