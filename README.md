# बायबल (Android) — मराठी (`mr`)

Android साठी ऑफलाइन पवित्र बायबल ॲप (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML पासून तयार केलेले.

- **भाषा कोड**: `mr`
- **Android पॅकेज**: `site.theholybible.mrbible`
- **Git शाखा**: [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr)
- **देश**: भारत
- **भाषिक**: ~95 दशलक्ष
- **भाषांतर**: Marathi OV (BSI)
- **तपशील**: **66 पुस्तके**, **1189 अध्याय**, **30 441 वचने**
- **वेबसाइट**: [theholybible.site](https://theholybible.site)
- **गोपनीयता धोरण**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## मुख्य वैशिष्ट्ये

- सोपे पुस्तक-शैली UI: 4 थीम (ऑटो, पेपर `#FAF8F4`, लाइट `#FFFFFF`, डार्क `#141414`), डीफॉल्ट फॉन्ट `21 pt` (`14..40 pt`), बुकमार्क, कॉपी व शेअर, वाचनाची अचूक स्थिती जतन, RTL समर्थन.
- त्वरित ऑफलाइन पूर्ण-मजकूर शोध (SQLite FTS5 + BM25): पूर्वनिर्मित निर्देशांक (`0 ms`), अचूक वाक्ये, पुस्तक किंवा कराराप्रमाणे फिल्टर.
- 100% ऑफलाइन आणि खाजगी: `AndroidManifest.xml` मध्ये **0 परवानग्या**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB.

## वाचनाचे जेश्चर

| जेश्चर | कृती |
|---|---|
| 1 बोट डावीकडे स्वाइप (`←`) | पुढील अध्याय |
| 1 बोट उजवीकडे स्वाइप (`→`) | मागील अध्याय |
| 2 बोटे डावीकडे स्वाइप (`←`) | पुढील पुस्तक |
| 2 बोटे उजवीकडे स्वाइप (`→`) | मागील पुस्तक |
| 2 बोटे पसरवणे / जवळ आणणे | फॉन्ट आकार मोठा / लहान करणे (`14..40 pt`) |

## जलद बिल्ड (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) आणि `pillow` सह Python 3 आवश्यक आहे.

```bash
git clone -b mr --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## जागतिक व्याप्ती नकाशा (110 भाषा)

![जागतिक व्याप्ती नकाशा (110 भाषा)](./world_coverage_110.svg)

## प्रकल्पातील सर्व 110 भाषा (देशानुसार)

| # | देश | भाषा | भाषा कोड | भाषिक | अध्याय / वचने | शाखा | भाषांतर |
|---:|---|---|---|---:|---:|---|---|
| 1 | अझरबैजान | [अझरबैजानी (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 दशलक्ष | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 2 | अफगाणिस्तान, पाकिस्तान | [पश्तो (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 दशलक्ष | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 3 | अर्मेनिया | [आर्मेनियन (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 दशलक्ष | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 4 | अल्बानिया, कोसोव्हो | [अल्बानियन (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 दशलक्ष | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 5 | आंतरराष्ट्रीय | [एस्परान्टो (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 दशलक्ष | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 6 | आइसलँड | [आईसलँडिक (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 दशलक्ष | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 7 | आयर्लंड | [आयरिश (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 दशलक्ष | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 8 | इंडोनेशिया | [इंडोनेशियन (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 दशलक्ष | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 9 | इंडोनेशिया | [जावानीज (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 दशलक्ष | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 10 | इंडोनेशिया | [सुंदानीज (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 दशलक्ष | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 11 | इजिप्त, सौदी अरब, इराक, मोरोक्को | [अरबी (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 दशलक्ष | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 12 | इटली, स्वित्झर्लंड | [इटालियन (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 दशलक्ष | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 13 | इथिओपिया, केनिया | [ओरोमो (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 दशलक्ष | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 14 | इथिओपिया | [अम्हारिक (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 दशलक्ष | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 15 | इराण, अफगाणिस्तान | [फारसी (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 दशलक्ष | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 16 | इस्त्राइल | [हिब्रू (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 दशलक्ष | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 17 | उझबेकिस्तान, अफगाणिस्तान | [उझ्बेक (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 दशलक्ष | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 18 | उत्तर मॅसेडोनिया | [मॅसेडोनियन (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 दशलक्ष | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 19 | एरिट्रिया, इथिओपिया | [तिग्रिन्या (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 दशलक्ष | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 20 | एस्टोनिया | [इस्टोनियन (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 दशलक्ष | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 21 | कंबोडिया | [ख्मेर (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 दशलक्ष | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 22 | कझाकस्तान | [कझाक (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 दशलक्ष | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 23 | काँगो - किंशासा, काँगो - ब्राझाविले | [लिंगाला (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 दशलक्ष | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 24 | किरगिझस्तान | [किरगीझ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 दशलक्ष | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 25 | क्रोएशिया, बोस्निया अणि हर्जेगोविना | [क्रोएशियन (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 दशलक्ष | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 26 | ग्रीस, सायप्रस | [ग्रीक (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 दशलक्ष | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 27 | चीन, कझाकस्तान | [उइगुर (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 दशलक्ष | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 28 | चीन, तैवान, सिंगापूर | [चीनी (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 दशलक्ष | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 29 | जपान | [जपानी (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 दशलक्ष | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 30 | जर्मनी, ऑस्ट्रिया, स्वित्झर्लंड | [जर्मन (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 दशलक्ष | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 31 | जॉर्जिया | [जॉर्जियन (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 दशलक्ष | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 32 | झिम्बाब्वे, मोझाम्बिक | [शोना (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 दशलक्ष | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 33 | झेकिया | [झेक (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 दशलक्ष | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 34 | टांझानिया, केनिया, युगांडा, काँगो - किंशासा | [स्वाहिली (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 दशलक्ष | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 35 | डेन्मार्क, ग्रीनलंड | [डॅनिश (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 दशलक्ष | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 36 | ताजिकिस्तान | [ताजिक (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 दशलक्ष | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 37 | तुर्कमेनिस्तान | [तुर्कमेन (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 दशलक्ष | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 38 | तुर्की, इराक, इराण, सीरिया | [कुर्दिश (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 दशलक्ष | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 39 | तुर्की, सायप्रस | [तुर्की (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 दशलक्ष | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 40 | थायलंड | [थाई (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 दशलक्ष | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 41 | दक्षिण आफ्रिका, नामिबिया | [अफ्रिकान्स (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 दशलक्ष | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 42 | दक्षिण आफ्रिका | [खोसा (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 दशलक्ष | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 43 | दक्षिण आफ्रिका | [झुलू (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 दशलक्ष | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 44 | दक्षिण कोरिया, उत्तर कोरिया | [कोरियन (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 दशलक्ष | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 45 | नायजेरिया, नाइजर, घाना | [हौसा (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 दशलक्ष | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 46 | नायजेरिया | [ईग्बो (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 दशलक्ष | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 47 | नायजेरिया, बेनिन, टोगो | [योरुबा (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 दशलक्ष | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 48 | नेदरलँड, बेल्जियम, सुरिनाम | [डच (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 दशलक्ष | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 49 | नेपाळ, भारत, भूतान | [नेपाळी (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 दशलक्ष | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 50 | नॉर्वे | [नोर्वेजियन (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 दशलक्ष | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 51 | न्यूझीलंड | [माओरी (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 दशलक्ष | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 52 | पराग्वे, अर्जेंटिना | [गुआरनी (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 दशलक्ष | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 53 | पाकिस्तान, भारत | [उर्दू (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 दशलक्ष | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 54 | पाकिस्तान, भारत | [सिंधी (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 दशलक्ष | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 55 | पाकिस्तान, भारत | [पंजाबी (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 दशलक्ष | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 56 | पेरू, बोलिव्हिया, इक्वाडोर | [क्वेचुआ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 दशलक्ष | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 57 | पोलंड | [पोलिश (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 दशलक्ष | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 58 | फिनलंड | [फिन्निश (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 दशलक्ष | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 59 | फिलिपिन्स | [सिबुआनो (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 दशलक्ष | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 60 | फिलिपिन्स | [फिलिपिनो (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 दशलक्ष | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 61 | फ्रान्स, बेल्जियम, स्वित्झर्लंड, कॅनडा | [फ्रेंच (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 दशलक्ष | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 62 | बल्गेरिया | [बल्गेरियन (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 दशलक्ष | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 63 | बांगलादेश, भारत | [बंगाली (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 दशलक्ष | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 64 | बेलारूस | [बेलारुशियन (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 दशलक्ष | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 65 | बोस्निया अणि हर्जेगोविना | [बोस्नियन (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 दशलक्ष | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 66 | ब्राझिल, पोर्तुगाल, अंगोला, मोझाम्बिक | [पोर्तुगीज (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 दशलक्ष | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 67 | मंगोलिया, चीन | [मंगोलियन (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 दशलक्ष | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 68 | मलेशिया, ब्रुनेई, सिंगापूर | [मलय (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 दशलक्ष | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 69 | मादागास्कर | [मलागसी (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 दशलक्ष | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 70 | माल्टा | [माल्टिज् (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 दशलक्ष | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 71 | म्यानमार (बर्मा) | [बर्मी (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 दशलक्ष | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 72 | युक्रेन | [युक्रेनियन (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 दशलक्ष | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 73 | युनायटेड किंगडम | [वेल्श (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 दशलक्ष | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 74 | युनायटेड किंगडम | [स्कॉटिश गेलिक (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 दशलक्ष | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 75 | युनायटेड स्टेट्स, युनायटेड किंगडम, कॅनडा, ऑस्ट्रेलिया | [इंग्रजी (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 दशलक्ष | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 76 | रवांडा, युगांडा, काँगो - किंशासा | [किन्यार्वान्डा (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 दशलक्ष | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 77 | रशिया | [बष्किर (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 दशलक्ष | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 78 | रशिया | [चेचेन (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 दशलक्ष | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 79 | रशिया, बेलारूस, कझाकस्तान | [रशियन (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 दशलक्ष | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 80 | रशिया, बेलारूस, युक्रेन, सर्बिया | [चर्च स्लाव्हिक (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | धार्मिक | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 81 | रशिया | [तातर (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 दशलक्ष | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 82 | रशिया | [चूवाश (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 दशलक्ष | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 83 | रोमानिया, मोल्डोव्हा | [रोमानियन (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 दशलक्ष | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 84 | लाओस | [लाओ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 दशलक्ष | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 85 | लाटव्हिया | [लात्व्हियन (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 दशलक्ष | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 86 | लिथुआनिया | [लिथुआनियन (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 दशलक्ष | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 87 | व्हिएतनाम | [व्हिएतनामी (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 दशलक्ष | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 88 | व्हॅटिकन सिटी | [लॅटिन (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | धार्मिक | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 89 | श्रीलंका | [सिंहला (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 दशलक्ष | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 90 | सर्बिया, मोंटेनेग्रो, बोस्निया अणि हर्जेगोविना | [सर्बियन (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 दशलक्ष | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 91 | सीरिया, इराक, लेबनॉन | [सिरियाक (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | धार्मिक | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 92 | सोमालिया, इथिओपिया, जिबौटी | [सोमाली (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 दशलक्ष | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | स्पेन, अँडोरा | [कातालान (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 दशलक्ष | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 94 | स्पेन, मेक्सिको, अर्जेंटिना, कोलम्बिया | [स्पॅनिश (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 दशलक्ष | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 95 | स्पेन, फ्रान्स | [बास्क (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 दशलक्ष | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 96 | स्पेन | [गॅलिशियन (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 दशलक्ष | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 97 | स्लोव्हाकिया | [स्लोव्हाक (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 दशलक्ष | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 98 | स्लोव्हेनिया | [स्लोव्हेनियन (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 दशलक्ष | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 99 | स्वीडन, फिनलंड | [स्वीडिश (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 दशलक्ष | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 100 | हंगेरी | [हंगेरियन (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 दशलक्ष | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | हैती | [हैतीयन क्रेओल (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 दशलक्ष | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | भारत | **▶ मराठी** | `mr` | ~95 दशलक्ष | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | भारत | [हिंदी (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 दशलक्ष | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | भारत | [आसामी (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 दशलक्ष | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | भारत | [गुजराती (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 दशलक्ष | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | भारत | [उडिया (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 दशलक्ष | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | भारत, श्रीलंका, सिंगापूर | [तामिळ (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 दशलक्ष | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | भारत | [तेलगू (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 दशलक्ष | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | भारत | [कन्नड (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 दशलक्ष | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | भारत | [मल्याळम (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 दशलक्ष | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
