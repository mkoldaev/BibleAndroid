# ශුද්ධ බයිබලය (Android) — සිංහල (`si`)

Android සඳහා නොබැඳි බයිබල් යෙදුම (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML මත ගොඩනගා ඇත.

- **භාෂා කේතය**: `si`
- **Android පැකේජය**: `site.theholybible.sibible`
- **Git ශාඛාව**: [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si)
- **රටවල්**: ශ්‍රී ලංකාව
- **කථිකයන්**: ~17 මිලියන
- **පරිවර්තනය**: Sinhala NRSV
- **අන්තර්ගතය**: **66 පොත්**, **1189 පරිච්ඡේද**, **31 102 පද**
- **වෙබ් අඩවිය**: [theholybible.site](https://theholybible.site)
- **රහස්‍යතා ප්‍රතිපත්තිය**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## ප්‍රධාන විශේෂාංග

- සරල පොත් ආකාර UI: තේමා 4ක් (ස්වයංක්‍රීය, කඩදාසි `#FAF8F4`, ආලෝකය `#FFFFFF`, අඳුරු `#141414`), පෙරනිමි අකුරු `21 pt` (`14..40 pt`), පිටු සලකුණු, පිටපත් සහ බෙදාගැනීම, කියවීමේ ස්ථානය සුරැකීම, RTL සහාය.
- ක්ෂණික නොබැඳි සම්පූර්ණ පෙළ සෙවුම (SQLite FTS5 + BM25): පෙර ගොඩනැගූ සූචිය (`0 ms`), නිවැරදි වාක්‍ය ඛණ්ඩ, පොත හෝ ගිවිසුම අනුව පෙරහන.
- 100% නොබැඳි සහ පුද්ගලික: `AndroidManifest.xml` හි **අවසර 0**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## කියවීමේ අභිනයන්

| අභිනය | ක්‍රියාව |
|---|---|
| ඇඟිල්ල 1 වමට ස්වයිප් (`←`) | ඊළඟ පරිච්ඡේදය |
| ඇඟිල්ල 1 දකුණට ස්වයිප් (`→`) | පෙර පරිච්ඡේදය |
| ඇඟිලි 2 වමට ස්වයිප් (`←`) | ඊළඟ පොත |
| ඇඟිලි 2 දකුණට ස්වයිප් (`→`) | පෙර පොත |
| ඇඟිලි 2 විවෘත / සමීප කිරීම | අකුරු ප්‍රමාණය විශාල / කුඩා කිරීම (`14..40 pt`) |

## ඉක්මන් ගොඩනැගීම (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) සහ `pillow` සහිත Python 3 අවශ්‍ය වේ.

```bash
git clone -b si --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## ලෝක ආවරණ සිතියම (භාෂා 110)

![ලෝක ආවරණ සිතියම (භාෂා 110)](./world_coverage_110.svg)

## ව්‍යාපෘතියේ සියලුම භාෂා 110 (රට අනුව)

| # | රට | භාෂාව | භාෂා කේතය | කථිකයන් | පරිච්ඡේද / පද | ශාඛාව | පරිවර්තනය |
|---:|---|---|---|---:|---:|---|---|
| 1 | අයර්ලන්තය | [අයර්ලන්ත (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 මිලියන | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 2 | අයිස්ලන්තය | [අයිස්ලන්ත (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 මිලියන | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 3 | අසර්බයිජානය | [අසර්බයිජාන් (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 මිලියන | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 4 | ආර්මේනියාව | [ආර්මේනියානු (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 මිලියන | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 5 | ඇල්බේනියාව, කොසෝවෝ | [ඇල්බේනියානු (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 මිලියන | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 6 | ඇෆ්ගනිස්ථානය, පාකිස්තානය | [පෂ්ටො (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 මිලියන | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 7 | ඉතාලිය, ස්විස්ටර්ලන්තය | [ඉතාලි (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 මිලියන | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 8 | ඉතියෝපියාව, කෙන්යාව | [ඔරොමෝ (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 මිලියන | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 9 | ඉතියෝපියාව | [ඇම්හාරික් (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 මිලියන | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 10 | ඉන්දුනීසියාව | [ඉන්දුනීසියානු (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 මිලියන | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 11 | ඉන්දුනීසියාව | [ජාවා (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 මිලියන | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 12 | ඉන්දුනීසියාව | [සන්ඩනීසියානු (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 මිලියන | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 13 | ඉරානය, ඇෆ්ගනිස්ථානය | [පර්සියානු (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 මිලියන | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 14 | ඊජිප්තුව, සෞදි අරාබිය, ඉරාකය, මොරොක්කෝව | [අරාබි (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 මිලියන | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 15 | ඊශ්‍රායලය | [හීබෲ (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 මිලියන | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 16 | උතුරු මැසිඩෝනියාව | [මැසිඩෝනියානු (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 මිලියන | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 17 | උස්බෙකිස්ථානය, ඇෆ්ගනිස්ථානය | [උස්බෙක් (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 මිලියන | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 18 | එක්සත් ජනපදය, එක්සත් රාජධානිය, කැනඩාව, ඕස්ට්‍රේලියාව | [ඉංග්‍රීසි (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 මිලියන | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 19 | එක්සත් රාජධානිය | [වෙල්ෂ් (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 මිලියන | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 20 | එක්සත් රාජධානිය | [ස්කොට්ටිශ් ගෙලික් (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 මිලියන | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 21 | එරිත්‍රියාව, ඉතියෝපියාව | [ටිග්‍රින්යා (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 මිලියන | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 22 | එස්තෝනියාව | [එස්තෝනියානු (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 මිලියන | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 23 | කසකස්තානය | [කසාඛ් (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 මිලියන | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 24 | ක්‍රොඒෂියාව, බොස්නියාව සහ හර්සගොවීනාව | [කෝඒෂියානු (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 මිලියන | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 25 | කාම්බෝජය | [කමර් (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 මිලියන | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 26 | කිර්ගිස්තානය | [කිර්ගිස් (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 මිලියන | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 27 | කොංගෝව (ඩීආර්සී), කොංගො - බ්‍රසාවිල් | [ලින්ගලා (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 මිලියන | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 28 | ග්‍රීසිය, සයිප්‍රසය | [ග්‍රීක (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 මිලියන | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 29 | චීනය, කසකස්තානය | [උයිගර් (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 මිලියන | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 30 | චීනය, තායිවානය, සිංගප්පූරුව | [චීන (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 මිලියන | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 31 | චෙචියාව | [චෙක් (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 මිලියන | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 32 | ජපානය | [ජපන් (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 මිලියන | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 33 | ජර්මනිය, ඔස්ට්‍රියාව, ස්විස්ටර්ලන්තය | [ජර්මන් (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 මිලියන | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 34 | ජාත්‍යන්තර | [එස්පැරන්ටෝ (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 මිලියන | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 35 | ජෝර්ජියාව | [ජෝර්ජියානු (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 මිලියන | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 36 | ටජිකිස්තානය | [ටජික් (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 මිලියන | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 37 | ටර්ක්මෙනිස්ථානය | [ටර්ක්මෙන් (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 මිලියන | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 38 | ටැන්සානියාව, කෙන්යාව, උගන්ඩාව, කොංගෝව (ඩීආර්සී) | [ස්වාහිලි (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 මිලියන | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 39 | ඩෙන්මාර්කය, ග්‍රීන්ලන්තය | [ඩැනිශ් (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 මිලියන | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 40 | තායිලන්තය | [තායි (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 මිලියන | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 41 | තුර්කිය, ඉරාකය, ඉරානය, සිරියාව | [කුර්දි (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 මිලියන | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 42 | තුර්කිය, සයිප්‍රසය | [තුර්කි (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 මිලියන | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 43 | දකුණු අප්‍රිකාව, නැමීබියාව | [අෆ්‍රිකාන්ස් (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 මිලියන | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 44 | දකුණු අප්‍රිකාව | [ශෝසා (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 මිලියන | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 45 | දකුණු අප්‍රිකාව | [සුලු (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 මිලියන | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 46 | දකුණු කොරියාව, උතුරු කොරියාව | [කොරියානු (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 මිලියන | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 47 | නයිජීරියාව, නයිජර්, ඝානාව | [හෝසා (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 මිලියන | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 48 | නයිජීරියාව | [ඉග්බෝ (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 මිලියන | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 49 | නයිජීරියාව, බෙනින්, ටොගෝ | [යොරූබා (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 මිලියන | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 50 | නවසීලන්තය | [මාවොරි (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 මිලියන | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 51 | නෙදර්ලන්තය, බෙල්ජියම, සුරිනාමය | [ලන්දේසි (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 මිලියන | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 52 | නේපාලය, ඉන්දියාව, භූතානය | [නේපාල (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 මිලියන | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 53 | නෝර්වේ | [නෝර්වීජියානු (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 මිලියන | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 54 | ප්‍රංශය, බෙල්ජියම, ස්විස්ටර්ලන්තය, කැනඩාව | [ප්‍රංශ (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 මිලියන | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 55 | පාකිස්තානය, ඉන්දියාව | [උර්දු (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 මිලියන | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 56 | පාකිස්තානය, ඉන්දියාව | [සින්ධි (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 මිලියන | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 57 | පාකිස්තානය, ඉන්දියාව | [පන්ජාබි (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 මිලියන | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 58 | පැරගුවේ, ආර්ජෙන්ටිනාව | [ගුවාරනි (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 මිලියන | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 59 | පිලිපීනය | [සෙබුඅනො (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 මිලියන | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | පිලිපීනය | [පිලිපීන (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 මිලියන | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | පේරු, බොලීවියාව, ඉක්වදෝරය | [ක්වීචුවා (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 මිලියන | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 62 | පෝලන්තය | [පෝලන්ත (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 මිලියන | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 63 | බංග්ලාදේශය, ඉන්දියාව | [බෙංගාලි (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 මිලියන | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 64 | බල්ගේරියාව | [බල්ගේරියානු (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 මිලියන | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 65 | බ්‍රසීලය, පෘතුගාලය, ඇන්ගෝලාව, මොසැම්බික් | [පෘතුගීසි (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 මිලියන | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 66 | බෙලරුස් | [බෙලරුසියානු (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 මිලියන | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 67 | බොස්නියාව සහ හර්සගොවීනාව | [බොස්නියානු (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 මිලියන | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 68 | මැඩගස්කරය | [මලගාසි (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 මිලියන | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 69 | මැලේසියාව, බෲනායි, සිංගප්පූරුව | [මැලේ (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 මිලියන | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 70 | මියන්මාරය (බුරුමය) | [බුරුම (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 මිලියන | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 71 | මොන්ගෝලියාව, චීනය | [මොංගෝලියානු (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 මිලියන | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 72 | මෝල්ටාව | [මොල්ටිස් (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 මිලියන | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 73 | යුක්රේනය | [යුක්රේනියානු (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 මිලියන | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 74 | රුමේනියාව, මොල්ඩෝවාව | [රොමේනියානු (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 මිලියන | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 75 | රුවන්ඩාව, උගන්ඩාව, කොංගෝව (ඩීආර්සී) | [කින්යර්වන්ඩා (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 මිලියන | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 76 | රුසියාව | [බාෂ්කිර් (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 මිලියන | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 77 | රුසියාව | [චෙච්නියානු (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 මිලියන | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 78 | රුසියාව, බෙලරුස්, කසකස්තානය | [රුසියානු (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 මිලියන | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 79 | රුසියාව, බෙලරුස්, යුක්රේනය, සර්බියාව | [චර්ච් ස්ලැවික් (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ආගමික | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 80 | රුසියාව | [ටාටර් (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 මිලියන | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 81 | රුසියාව | [චවේෂ් (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 මිලියන | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 82 | ලාඕසය | [ලාඕ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 මිලියන | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 83 | ලැට්වියාව | [ලැට්වියානු (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 මිලියන | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 84 | ලිතුවේනියාව | [ලිතුවේනියානු (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 මිලියන | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 85 | වතිකානු නගරය | [ලතින් (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ආගමික | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 86 | වියට්නාමය | [වියට්නාම් (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 මිලියන | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 87 | ශ්‍රී ලංකාව | **▶ සිංහල** | `si` | ~17 මිලියන | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 88 | සර්බියාව, මොන්ටෙනීග්‍රෝ, බොස්නියාව සහ හර්සගොවීනාව | [සර්බියානු (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 මිලියන | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 89 | ස්පාඤ්ඤය, ඇන්ඩෝරාව | [කැටලන් (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 මිලියන | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 90 | ස්පාඤ්ඤය, මෙක්සිකෝව, ආර්ජෙන්ටිනාව, කොළොම්බියාව | [ස්පාඤ්ඤ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 මිලියන | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 91 | ස්පාඤ්ඤය, ප්‍රංශය | [බාස්ක් (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 මිලියන | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 92 | ස්පාඤ්ඤය | [ගැලීසියානු (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 මිලියන | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 93 | ස්ලෝවැකියාව | [ස්ලෝවැක් (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 මිලියන | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 94 | ස්ලෝවේනියාව | [ස්ලෝවේනියානු (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 මිලියන | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 95 | ස්වීඩනය, ෆින්ලන්තය | [ස්වීඩන් (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 මිලියන | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 96 | සිම්බාබ්වේ, මොසැම්බික් | [ශෝනා (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 මිලියන | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 97 | සිරියාව, ඉරාකය, ලෙබනනය | [ස්‍රයෑක් (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ආගමික | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 98 | සෝමාලියාව, ඉතියෝපියාව, ජිබුටි | [සෝමාලි (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 මිලියන | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 99 | හන්ගේරියාව | [හන්ගේරියානු (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 මිලියන | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 100 | හයිටි | [හයිටි (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 මිලියන | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 101 | ෆින්ලන්තය | [ෆින්ලන්ත (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 මිලියන | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 102 | ඉන්දියාව | [මරාති (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 මිලියන | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ඉන්දියාව | [හින්දි (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 මිලියන | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ඉන්දියාව | [ඇසෑම් (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 මිලියන | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ඉන්දියාව | [ගුජරාටි (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 මිලියන | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ඉන්දියාව | [ඔඩියා (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 මිලියන | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ඉන්දියාව, ශ්‍රී ලංකාව, සිංගප්පූරුව | [දෙමළ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 මිලියන | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ඉන්දියාව | [තෙළිඟු (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 මිලියන | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ඉන්දියාව | [කණ්ණඩ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 මිලියන | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ඉන්දියාව | [මලයාලම් (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 මිලියන | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
