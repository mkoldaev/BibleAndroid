# ബൈബിൾ (Android) — മലയാളം (`ml`)

Android-നായുള്ള ഓഫ്‌ലൈൻ വിശുദ്ധ ബൈബിൾ ആപ്പ് (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML-ൽ നിന്ന് നിർമ്മിച്ചത്.

- **ഭാഷാ കോഡ്**: `ml`
- **Android പാക്കേജ്**: `site.theholybible.mlbible`
- **Git ബ്രാഞ്ച്**: [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml)
- **രാജ്യങ്ങൾ**: ഇന്ത്യ
- **സംസാരിക്കുന്നവർ**: ~38 ദശലക്ഷം
- **വിവർത്തനം**: Satyavedapustakam (1910)
- **ഉള്ളടക്കം**: **66 പുസ്തകങ്ങൾ**, **1189 അധ്യായങ്ങൾ**, **31 098 വാക്യങ്ങൾ**
- **വെബ്സൈറ്റ്**: [theholybible.site](https://theholybible.site)
- **സ്വകാര്യതാ നയം**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## പ്രധാന സവിശേഷതകൾ

- ലളിതമായ പുസ്തക ശൈലിയിലുള്ള UI: 4 തീമുകൾ (ഓട്ടോ, പേപ്പർ `#FAF8F4`, ലൈറ്റ് `#FFFFFF`, ഡാർക്ക് `#141414`), ഡിഫോൾട്ട് ഫോണ്ട് `21 pt` (`14..40 pt`), ബുക്ക്‌മാർക്കുകൾ, പകർത്തലും പങ്കിടലും, വായനാ സ്ഥാനം സംരക്ഷിക്കൽ, RTL പിന്തുണ.
- തൽക്ഷണ ഓഫ്‌ലൈൻ പൂർണ്ണ-വാചക തിരയൽ (SQLite FTS5 + BM25): മുൻകൂട്ടി നിർമ്മിച്ച ഇൻഡെക്സ് (`0 ms`), കൃത്യമായ വാക്യങ്ങൾ, പുസ്തകം അല്ലെങ്കിൽ നിയമം അനുസരിച്ച് ഫിൽട്ടർ.
- 100% ഓഫ്‌ലൈനും സ്വകാര്യവും: `AndroidManifest.xml`-ൽ **0 അനുമതികൾ**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## വായനാ ആംഗ്യങ്ങൾ

| ആംഗ്യം | പ്രവർത്തനം |
|---|---|
| 1 വിരൽ ഇടത്തോട്ട് സ്വൈപ്പ് (`←`) | അടുത്ത അധ്യായം |
| 1 വിരൽ വലത്തോട്ട് സ്വൈപ്പ് (`→`) | മുൻ അധ്യായം |
| 2 വിരലുകൾ ഇടത്തോട്ട് സ്വൈപ്പ് (`←`) | അടുത്ത പുസ്തകം |
| 2 വിരലുകൾ വലത്തോട്ട് സ്വൈപ്പ് (`→`) | മുൻ പുസ്തകം |
| 2 വിരലുകൾ അകറ്റുക / അടുപ്പിക്കുക | ഫോണ്ട് വലുപ്പം കൂട്ടുക / കുറയ്ക്കുക (`14..40 pt`) |

## വേഗത്തിലുള്ള ബിൽഡ് (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`), `pillow` ഉള്ള Python 3 ആവശ്യമാണ്.

```bash
git clone -b ml --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ലോക ഭൂപടം (110 ഭാഷകൾ)

![ലോക ഭൂപടം (110 ഭാഷകൾ)](./world_coverage_110.svg)

## പദ്ധതിയിലെ എല്ലാ 110 ഭാഷകളും (രാജ്യങ്ങൾ അനുസരിച്ച്)

| # | രാജ്യം | ഭാഷ | ഭാഷാ കോഡ് | സംസാരിക്കുന്നവർ | അധ്യായങ്ങൾ / വാക്യങ്ങൾ | ബ്രാഞ്ച് | വിവർത്തനം |
|---:|---|---|---|---:|---:|---|---|
| 1 | അന്താരാഷ്ട്ര | [എസ്‌പരാന്റോ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 ദശലക്ഷം | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 2 | അഫ്‌ഗാനിസ്ഥാൻ, പാക്കിസ്ഥാൻ | [പഷ്‌തോ (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 ദശലക്ഷം | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 3 | അമേരിക്കൻ ഐക്യനാടുകൾ, യുണൈറ്റഡ് കിംഗ്ഡം, കാനഡ, ഓസ്‌ട്രേലിയ | [ഇംഗ്ലീഷ് (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 ദശലക്ഷം | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 4 | അയർലൻഡ് | [ഐറിഷ് (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 ദശലക്ഷം | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 5 | അസർബൈജാൻ | [അസർബൈജാനി (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 ദശലക്ഷം | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 6 | അർമേനിയ | [അർമേനിയൻ (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 ദശലക്ഷം | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 7 | അൽബേനിയ, കൊസോവൊ | [അൽബേനിയൻ (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 ദശലക്ഷം | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 8 | ഇന്തോനേഷ്യ | [ഇന്തോനേഷ്യൻ (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 ദശലക്ഷം | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 9 | ഇന്തോനേഷ്യ | [ജാവനീസ് (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 ദശലക്ഷം | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 10 | ഇന്തോനേഷ്യ | [സുണ്ടാനീസ് (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 ദശലക്ഷം | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 11 | ഇറാൻ, അഫ്‌ഗാനിസ്ഥാൻ | [പേർഷ്യൻ (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 ദശലക്ഷം | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 12 | ഇറ്റലി, സ്വിറ്റ്സർലാൻഡ് | [ഇറ്റാലിയൻ (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 ദശലക്ഷം | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 13 | ഇസ്രായേൽ | [ഹീബ്രു (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 ദശലക്ഷം | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 14 | ഈജിപ്ത്, സൗദി അറേബ്യ, ഇറാഖ്, മൊറോക്കൊ | [അറബിക് (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 ദശലക്ഷം | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 15 | ഉക്രെയ്‌ൻ | [ഉക്രേനിയൻ (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 ദശലക്ഷം | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 16 | ഉസ്‌ബെക്കിസ്ഥാൻ, അഫ്‌ഗാനിസ്ഥാൻ | [ഉസ്‌ബെക്ക് (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 ദശലക്ഷം | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 17 | എത്യോപ്യ, കെനിയ | [ഒറോമോ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 ദശലക്ഷം | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 18 | എത്യോപ്യ | [അംഹാരിക് (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 ദശലക്ഷം | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 19 | എറിത്രിയ, എത്യോപ്യ | [ടൈഗ്രിന്യ (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 ദശലക്ഷം | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 20 | എസ്റ്റോണിയ‍ | [എസ്റ്റോണിയൻ (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 ദശലക്ഷം | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 21 | ഐസ്‌ലാന്റ് | [ഐസ്‌ലാൻഡിക് (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 ദശലക്ഷം | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 22 | കംബോഡിയ | [ഖമെർ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 ദശലക്ഷം | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 23 | കസാഖിസ്ഥാൻ | [കസാഖ് (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 ദശലക്ഷം | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 24 | കിർഗിസ്ഥാൻ | [കിർഗിസ് (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 ദശലക്ഷം | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 25 | കോംഗോ - കിൻഷാസ, കോംഗോ - ബ്രാസവില്ലി | [ലിംഗാല (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 ദശലക്ഷം | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 26 | ക്രൊയേഷ്യ, ബോസ്നിയയും ഹെർസഗോവിനയും | [ക്രൊയേഷ്യൻ (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 ദശലക്ഷം | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 27 | ഗ്രീസ്, സൈപ്രസ് | [ഗ്രീക്ക് (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 ദശലക്ഷം | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 28 | ചെക്കിയ | [ചെക്ക് (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 ദശലക്ഷം | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 29 | ചൈന, കസാഖിസ്ഥാൻ | [ഉയ്ഘുർ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 ദശലക്ഷം | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 30 | ചൈന, തായ്‌വാൻ, സിംഗപ്പൂർ | [ചൈനീസ് (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 ദശലക്ഷം | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 31 | ജപ്പാൻ | [ജാപ്പനീസ് (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 ദശലക്ഷം | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 32 | ജോർജ്ജിയ | [ജോർജിയൻ (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 ദശലക്ഷം | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 33 | ജർമ്മനി, ഓസ്ട്രിയ, സ്വിറ്റ്സർലാൻഡ് | [ജർമ്മൻ (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 ദശലക്ഷം | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 34 | ടാൻസാനിയ, കെനിയ, ഉഗാണ്ട, കോംഗോ - കിൻഷാസ | [സ്വാഹിലി (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 ദശലക്ഷം | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 35 | ഡെൻമാർക്ക്, ഗ്രീൻലാൻറ് | [ഡാനിഷ് (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 ദശലക്ഷം | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 36 | താജിക്കിസ്ഥാൻ | [താജിക് (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 ദശലക്ഷം | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 37 | തായ്‌ലാൻഡ് | [തായ് (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 ദശലക്ഷം | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 38 | തുർക്കി, ഇറാഖ്, ഇറാൻ, സിറിയ | [കുർദ്ദിഷ് (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 ദശലക്ഷം | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 39 | തുർക്കി, സൈപ്രസ് | [ടർക്കിഷ് (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 ദശലക്ഷം | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 40 | തുർക്ക്മെനിസ്ഥാൻ | [തുർക്‌മെൻ (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 ദശലക്ഷം | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 41 | ദക്ഷിണകൊറിയ, ഉത്തരകൊറിയ | [കൊറിയൻ (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 ദശലക്ഷം | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 42 | ദക്ഷിണാഫ്രിക്ക, നമീബിയ | [ആഫ്രിക്കാൻസ് (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 ദശലക്ഷം | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 43 | ദക്ഷിണാഫ്രിക്ക | [ഖോസ (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 ദശലക്ഷം | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 44 | ദക്ഷിണാഫ്രിക്ക | [സുലു (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 ദശലക്ഷം | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 45 | നെതർലാൻഡ്‌സ്, ബെൽജിയം, സുരിനാം | [ഡച്ച് (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 ദശലക്ഷം | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 46 | നേപ്പാൾ, ഇന്ത്യ, ഭൂട്ടാൻ | [നേപ്പാളി (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 ദശലക്ഷം | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 47 | നൈജീരിയ, നൈജർ, ഘാന | [ഹൗസ (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 ദശലക്ഷം | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 48 | നൈജീരിയ | [ഇഗ്ബോ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 ദശലക്ഷം | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 49 | നൈജീരിയ, ബെനിൻ, ടോഗോ | [യൊറൂബാ (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 ദശലക്ഷം | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 50 | നോർത്ത് മാസിഡോണിയ | [മാസിഡോണിയൻ (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 ദശലക്ഷം | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 51 | നോർവെ | [നോർവീജിയൻ (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 ദശലക്ഷം | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 52 | ന്യൂസിലാൻറ് | [മവോറി (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 ദശലക്ഷം | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 53 | പരാഗ്വേ, അർജന്റീന | [ഗ്വരനീ (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 ദശലക്ഷം | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 54 | പാക്കിസ്ഥാൻ, ഇന്ത്യ | [ഉറുദു (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 ദശലക്ഷം | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 55 | പാക്കിസ്ഥാൻ, ഇന്ത്യ | [സിന്ധി (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 ദശലക്ഷം | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 56 | പാക്കിസ്ഥാൻ, ഇന്ത്യ | [പഞ്ചാബി (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 ദശലക്ഷം | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 57 | പെറു, ബൊളീവിയ, ഇക്വഡോർ | [ക്വെച്ചുവ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 ദശലക്ഷം | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 58 | പോളണ്ട് | [പോളിഷ് (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 ദശലക്ഷം | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 59 | ഫിലിപ്പീൻസ് | [സെബുവാനോ (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 ദശലക്ഷം | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | ഫിലിപ്പീൻസ് | [ഫിലിപ്പിനോ (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 ദശലക്ഷം | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | ഫിൻലാൻഡ് | [ഫിന്നിഷ് (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 ദശലക്ഷം | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 62 | ഫ്രാൻസ്, ബെൽജിയം, സ്വിറ്റ്സർലാൻഡ്, കാനഡ | [ഫ്രഞ്ച് (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 ദശലക്ഷം | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 63 | ബംഗ്ലാദേശ്, ഇന്ത്യ | [ബംഗ്ലാ (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 ദശലക്ഷം | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 64 | ബെലറൂസ് | [ബെലാറുഷ്യൻ (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 ദശലക്ഷം | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 65 | ബോസ്നിയയും ഹെർസഗോവിനയും | [ബോസ്നിയൻ (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 ദശലക്ഷം | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 66 | ബ്രസീൽ, പോർച്ചുഗൽ, അംഗോള, മൊസാംബിക്ക് | [പോർച്ചുഗീസ് (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 ദശലക്ഷം | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 67 | ബൾഗേറിയ | [ബൾഗേറിയൻ (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 ദശലക്ഷം | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 68 | മംഗോളിയ, ചൈന | [മംഗോളിയൻ (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 ദശലക്ഷം | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 69 | മഡഗാസ്കർ | [മലഗാസി (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 ദശലക്ഷം | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 70 | മലേഷ്യ, ബ്രൂണൈ, സിംഗപ്പൂർ | [മലെയ് (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 ദശലക്ഷം | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 71 | മാൾട്ട | [മാൾട്ടീസ് (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 ദശലക്ഷം | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 72 | മ്യാൻമാർ (ബർമ്മ) | [ബർമീസ് (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 ദശലക്ഷം | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 73 | യുണൈറ്റഡ് കിംഗ്ഡം | [വെൽഷ് (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 ദശലക്ഷം | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 74 | യുണൈറ്റഡ് കിംഗ്ഡം | [സ്കോട്ടിഷ് ഗൈലിക് (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 ദശലക്ഷം | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 75 | റഷ്യ | [ബഷ്ഖിർ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 ദശലക്ഷം | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 76 | റഷ്യ | [ചെചൻ (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 ദശലക്ഷം | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 77 | റഷ്യ, ബെലറൂസ്, കസാഖിസ്ഥാൻ | [റഷ്യൻ (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 ദശലക്ഷം | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 78 | റഷ്യ, ബെലറൂസ്, ഉക്രെയ്‌ൻ, സെർബിയ | [ചർച്ച് സ്ലാവിക് (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ആരാധനാ | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 79 | റഷ്യ | [ടാട്ടർ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 ദശലക്ഷം | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 80 | റഷ്യ | [ചുവാഷ് (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 ദശലക്ഷം | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 81 | റുവാണ്ട, ഉഗാണ്ട, കോംഗോ - കിൻഷാസ | [കിന്യാർവാണ്ട (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 ദശലക്ഷം | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 82 | റൊമാനിയ, മൾഡോവ | [റൊമാനിയൻ (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 ദശലക്ഷം | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 83 | ലാറ്റ്വിയ | [ലാറ്റ്വിയൻ (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 ദശലക്ഷം | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 84 | ലാവോസ് | [ലാവോ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 ദശലക്ഷം | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 85 | ലിത്വാനിയ | [ലിത്വാനിയൻ (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 ദശലക്ഷം | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 86 | വത്തിക്കാൻ | [ലാറ്റിൻ (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ആരാധനാ | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 87 | വിയറ്റ്നാം | [വിയറ്റ്നാമീസ് (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 ദശലക്ഷം | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 88 | ശ്രീലങ്ക | [സിംഹള (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 ദശലക്ഷം | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 89 | സിംബാബ്‌വേ, മൊസാംബിക്ക് | [ഷോണ (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 ദശലക്ഷം | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 90 | സിറിയ, ഇറാഖ്, ലെബനൻ | [സുറിയാനി (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ആരാധനാ | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 91 | സെർബിയ, മോണ്ടെനെഗ്രോ, ബോസ്നിയയും ഹെർസഗോവിനയും | [സെർബിയൻ (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 ദശലക്ഷം | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 92 | സോമാലിയ, എത്യോപ്യ, ജിബൂത്തി | [സോമാലി (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 ദശലക്ഷം | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | സ്ലോവാക്യ | [സ്ലോവാക് (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 ദശലക്ഷം | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 94 | സ്ലോവേനിയ | [സ്ലോവേനിയൻ (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 ദശലക്ഷം | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 95 | സ്വീഡൻ, ഫിൻലാൻഡ് | [സ്വീഡിഷ് (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 ദശലക്ഷം | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 96 | സ്‌പെയിൻ, അൻഡോറ | [കറ്റാലാൻ (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 ദശലക്ഷം | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 97 | സ്‌പെയിൻ, മെക്സിക്കോ, അർജന്റീന, കൊളംബിയ | [സ്‌പാനിഷ് (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 ദശലക്ഷം | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 98 | സ്‌പെയിൻ, ഫ്രാൻസ് | [ബാസ്‌ക് (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 ദശലക്ഷം | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 99 | സ്‌പെയിൻ | [ഗലീഷ്യൻ (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 ദശലക്ഷം | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 100 | ഹംഗറി | [ഹംഗേറിയൻ (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 ദശലക്ഷം | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | ഹെയ്തി | [ഹെയ്‌തിയൻ ക്രിയോൾ (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 ദശലക്ഷം | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | ഇന്ത്യ | [മറാത്തി (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 ദശലക്ഷം | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ഇന്ത്യ | [ഹിന്ദി (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 ദശലക്ഷം | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ഇന്ത്യ | [ആസ്സാമീസ് (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 ദശലക്ഷം | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ഇന്ത്യ | [ഗുജറാത്തി (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 ദശലക്ഷം | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ഇന്ത്യ | [ഒഡിയ (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 ദശലക്ഷം | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ഇന്ത്യ, ശ്രീലങ്ക, സിംഗപ്പൂർ | [തമിഴ് (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 ദശലക്ഷം | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ഇന്ത്യ | [തെലുങ്ക് (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 ദശലക്ഷം | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ഇന്ത്യ | [കന്നഡ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 ദശലക്ഷം | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ഇന്ത്യ | **▶ മലയാളം** | `ml` | ~38 ദശലക്ഷം | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
