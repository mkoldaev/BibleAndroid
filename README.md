# बाइबल (Android) — नेपाली (`ne`)

Android को लागि अफलाइन पवित्र बाइबल एप (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML बाट निर्मित।

- **भाषा कोड**: `ne`
- **Android प्याकेज**: `site.theholybible.nebible`
- **Git ब्रान्च**: [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne)
- **देशहरू**: नेपाल, भारत, भुटान
- **वक्ताहरू**: ~25 मिलियन
- **अनुवाद**: Nepali Bible (NBS)
- **विवरण**: **66 पुस्तकहरू**, **1189 अध्यायहरू**, **30 548 पदहरू**
- **वेबसाइट**: [theholybible.site](https://theholybible.site)
- **गोपनीयता नीति**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## मुख्य विशेषताहरू

- सरल पुस्तक-शैली UI: ४ थिमहरू (अटो, पेपर `#FAF8F4`, लाइट `#FFFFFF`, डार्क `#141414`), डिफल्ट फन्ट `21 pt` (`14..40 pt`), बुकमार्क, कपी र सेयर, पठन स्थान सुरक्षित, RTL समर्थन।
- तत्काल अफलाइन पूर्ण-पाठ खोज (SQLite FTS5 + BM25): पूर्व-निर्मित इन्डेक्स (`0 ms`), सटीक वाक्यांश, पुस्तक वा करार अनुसार फिल्टर।
- १००% अफलाइन र निजी: `AndroidManifest.xml` मा **० अनुमति**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB।

## पठन इसाराहरू

| इसारा | कार्य |
|---|---|
| १ औँला बायाँ स्वाइप (`←`) | अर्को अध्याय |
| १ औँला दायाँ स्वाइप (`→`) | अघिल्लो अध्याय |
| २ औँला बायाँ स्वाइप (`←`) | अर्को पुस्तक |
| २ औँला दायाँ स्वाइप (`→`) | अघिल्लो पुस्तक |
| २ औँला फैलाउनु / खुम्च्याउनु | फन्ट आकार बढाउनु / घटाउनु (`14..40 pt`) |

## द्रुत बिल्ड (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) र `pillow` सहित Python 3 आवश्यक छ।

```bash
git clone -b ne --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## विश्वव्यापी कभरेज नक्सा (११० भाषाहरू)

![विश्वव्यापी कभरेज नक्सा (११० भाषाहरू)](./world_coverage_110.svg)

## परियोजनाका सबै ११० भाषाहरू (देश अनुसार)

| # | देश | भाषा | भाषा कोड | वक्ताहरू | अध्याय / पद | ब्रान्च | अनुवाद |
|---:|---|---|---|---:|---:|---|---|
| 1 | अजरबैजान | [अजरबैजानी (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 मिलियन | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | अन्तर्राष्ट्रिय | [एस्पेरान्तो (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 मिलियन | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 3 | अफगानिस्तान, पाकिस्तान | [पास्तो (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 मिलियन | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 4 | अल्बेनिया, कोसोभो | [अल्बानियाली (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 मिलियन | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 5 | आइस्ल्याण्ड | [आइसल्यान्डियाली (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 मिलियन | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 6 | आयरल्याण्ड | [आइरिस (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 मिलियन | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 7 | आर्मेनिया | [आर्मेनियाली (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 मिलियन | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 8 | इजरायल | [हिब्रु (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 मिलियन | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 9 | इजिप्ट, साउदी अरब, इराक, मोरोक्को | [अरबी (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 मिलियन | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 10 | इटली, स्विजरल्याण्ड | [इटालेली (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 मिलियन | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 11 | इथियोपिया, केन्या | [ओरोमो (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 मिलियन | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 12 | इथियोपिया | [अम्हारिक (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 मिलियन | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 13 | इन्डोनेशिया | [इन्डोनेसियाली (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 मिलियन | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 14 | इन्डोनेशिया | [जाभानी (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 मिलियन | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 15 | इन्डोनेशिया | [सुडानी (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 मिलियन | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 16 | इरान, अफगानिस्तान | [फारसी (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 मिलियन | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 17 | इस्टोनिया | [इस्टोनियन (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 मिलियन | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 18 | उज्बेकिस्तान, अफगानिस्तान | [उज्बेकी (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 मिलियन | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 19 | उत्तर म्यासेडोनिया | [म्यासेडोनियन (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 मिलियन | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 20 | एरिट्रीया, इथियोपिया | [टिग्रिन्या (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 मिलियन | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 21 | कङ्गो - किन्शासा, कङ्गो ब्राजाभिल | [लिङ्गाला (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 मिलियन | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 22 | कम्बोडिया | [खमेर (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 मिलियन | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 23 | काजाकस्तान | [काजाख (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 मिलियन | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 24 | किर्गिस्तान | [किर्गिज (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 मिलियन | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 25 | क्रोएशिया, बोस्निया एण्ड हर्जगोभिनिया | [क्रोयसियाली (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 मिलियन | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 26 | ग्रीस, साइप्रस | [ग्रीक (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 मिलियन | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 27 | चीन, काजाकस्तान | [उइघुर (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 मिलियन | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 28 | चीन, ताइवान, सिङ्गापुर | [चिनियाँ (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 मिलियन | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 29 | चेकिया | [चेक (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 मिलियन | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 30 | जर्जिया | [जर्जियाली (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 मिलियन | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 31 | जर्मनी, अष्ट्रिया, स्विजरल्याण्ड | [जर्मन (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 मिलियन | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 32 | जापान | [जापानी (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 मिलियन | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 33 | जिम्बाबवे, मोजाम्बिक | [शोना (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 मिलियन | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 34 | टर्की, इराक, इरान, सिरिया | [कुर्दी (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 मिलियन | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 35 | टर्की, साइप्रस | [टर्किश (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 मिलियन | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 36 | डेनमार्क, ग्रिनल्याण्ड | [डेनिस (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 मिलियन | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 37 | ताजिकिस्तान | [ताजिक (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 मिलियन | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 38 | तान्जानिया, केन्या, युगाण्डा, कङ्गो - किन्शासा | [स्वाहिली (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 मिलियन | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 39 | तुर्कमेनिस्तान | [टर्कमेन (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 मिलियन | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 40 | थाइल्याण्ड | [थाई (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 मिलियन | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 41 | दक्षिण अफ्रिका, नामिबिया | [अफ्रिकान्स (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 मिलियन | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 42 | दक्षिण अफ्रिका | [खोसा (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 मिलियन | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 43 | दक्षिण अफ्रिका | [जुलु (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 मिलियन | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 44 | दक्षिण कोरिया, उत्तर कोरिया | [कोरियाली (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 मिलियन | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 45 | नर्वे | [नर्वेली (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 मिलियन | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 46 | नाइजेरिया, नाइजर, घाना | [हाउसा (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 मिलियन | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 47 | नाइजेरिया | [इग्बो (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 मिलियन | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 48 | नाइजेरिया, बेनिन, टोगो | [योरूवा (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 मिलियन | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 49 | नेदरल्याण्ड, बेल्जियम, सुरिनेम | [डच (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 मिलियन | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 50 | नेपाल, भारत, भुटान | **▶ नेपाली** | `ne` | ~25 मिलियन | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 51 | न्युजिल्याण्ड | [माओरी (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 मिलियन | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 52 | पाकिस्तान, भारत | [उर्दु (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 मिलियन | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 53 | पाकिस्तान, भारत | [सिन्धी (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 मिलियन | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 54 | पाकिस्तान, भारत | [पंजाबी (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 मिलियन | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 55 | पेरू, बोलिभिया, इक्वेडोर | [क्वेचुवा (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 मिलियन | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 56 | पोल्याण्ड | [पोलिस (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 मिलियन | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 57 | प्याराग्वे, अर्जेन्टिना | [गुवारानी (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 मिलियन | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 58 | फिनल्याण्ड | [फिनिस (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 मिलियन | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 59 | फिलिपिन्स | [सेबुआनो (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 मिलियन | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | फिलिपिन्स | [फिलिपिनी (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 मिलियन | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | फ्रान्स, बेल्जियम, स्विजरल्याण्ड, क्यानाडा | [फ्रान्सेली (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 मिलियन | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 62 | बङ्गलादेश, भारत | [बंगाली (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 मिलियन | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 63 | बुल्गेरिया | [बुल्गेरियाली (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 मिलियन | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 64 | बेलारूस | [बेलारुसी (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 मिलियन | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 65 | बोस्निया एण्ड हर्जगोभिनिया | [बोस्नियाली (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 मिलियन | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 66 | ब्राजिल, पोर्चुगल, अङ्गोला, मोजाम्बिक | [पोर्तुगी (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 मिलियन | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 67 | भिएतनाम | [भियतनामी (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 मिलियन | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 68 | भेटिकन सिटी | [ल्याटिन (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | धार्मिक | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 69 | मङ्गोलिया, चीन | [मङ्गोलियाली (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 मिलियन | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 70 | मलेसिया, ब्रुनाइ, सिङ्गापुर | [मलाय (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 मिलियन | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 71 | माडागास्कर | [मलागासी (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 मिलियन | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 72 | माल्टा | [माल्टिज (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 मिलियन | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 73 | म्यान्मार (बर्मा) | [बर्मेली (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 मिलियन | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 74 | युक्रेन | [युक्रेनी (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 मिलियन | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 75 | रवाण्डा, युगाण्डा, कङ्गो - किन्शासा | [किन्यारवान्डा (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 मिलियन | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 76 | रूस | [बास्किर (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 मिलियन | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 77 | रूस | [चेचेन (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 मिलियन | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 78 | रूस, बेलारूस, काजाकस्तान | [रसियाली (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 मिलियन | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 79 | रूस, बेलारूस, युक्रेन, सर्बिया | [चर्च स्लाभिक (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | धार्मिक | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 80 | रूस | [तातार (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 मिलियन | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 81 | रूस | [चुभास (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 मिलियन | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 82 | रोमेनिया, माल्डोभा | [रोमानियाली (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 मिलियन | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 83 | लाओस | [लाओ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 मिलियन | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 84 | लाट्भिया | [लात्भियाली (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 मिलियन | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 85 | लिथुएनिया | [लिथुआनियाली (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 मिलियन | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 86 | श्रीलङ्का | [सिन्हाली (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 मिलियन | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 87 | संयुक्त अधिराज्य | [वेल्श (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 मिलियन | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 88 | संयुक्त अधिराज्य | [स्कटिस गाएलिक (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 मिलियन | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 89 | संयुक्त राज्य, संयुक्त अधिराज्य, क्यानाडा, अस्ट्रेलिया | [अङ्ग्रेजी (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 मिलियन | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 90 | सर्बिया, मोन्टेनिग्रो, बोस्निया एण्ड हर्जगोभिनिया | [सर्बियाली (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 मिलियन | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 91 | सिरिया, इराक, लेबनन | [सिरियाक (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | धार्मिक | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 92 | सोमालिया, इथियोपिया, डिजिबुटी | [सोमाली (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 मिलियन | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | स्पेन, अन्डोर्रा | [क्याटालन (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 मिलियन | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 94 | स्पेन, मेक्सिको, अर्जेन्टिना, कोलोम्बिया | [स्पेनी (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 मिलियन | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 95 | स्पेन, फ्रान्स | [बास्क (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 मिलियन | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 96 | स्पेन | [गलिसियाली (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 मिलियन | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 97 | स्लोभाकिया | [स्लोभाकियाली (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 मिलियन | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 98 | स्लोभेनिया | [स्लोभेनियाली (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 मिलियन | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 99 | स्विडेन, फिनल्याण्ड | [स्विडिस (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 मिलियन | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 100 | हङ्गेरी | [हङ्गेरियाली (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 मिलियन | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | हैटी | [हैटियाली क्रियोल (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 मिलियन | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | भारत | [मराठी](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 मिलियन | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | भारत | [हिन्दी](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 मिलियन | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | भारत | [आसामी (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 मिलियन | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | भारत | [गुजराती (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 मिलियन | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | भारत | [उडिया (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 मिलियन | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | भारत, श्रीलङ्का, सिङ्गापुर | [तामिल (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 मिलियन | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | भारत | [तेलुगु (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 मिलियन | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | भारत | [कन्नाडा (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 मिलियन | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | भारत | [मलयालम (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 मिलियन | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
