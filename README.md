# बाइबिल (Android) — हिन्दी (`hin`)

Android के लिए ऑफ़लाइन पवित्र बाइबिल ऐप (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML से निर्मित।

- **भाषा कोड**: `hin`
- **Android पैकेज**: `site.theholybible.hinbible`
- **Git ब्रांच**: [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin)
- **देश**: भारत
- **बोलने वाले**: ~610 मिलियन
- **अनुवाद**: Hindi OV (BSI)
- **विवरण**: **66 पुस्तकें**, **1189 अध्याय**, **31 066 पद**
- **वेबसाइट**: [theholybible.site](https://theholybible.site)
- **गोपनीयता नीति**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## मुख्य विशेषताएँ

- सरल पुस्तक-शैली UI: 4 थीम (ऑटो, पेपर `#FAF8F4`, लाइट `#FFFFFF`, डार्क `#141414`), डिफ़ॉल्ट फ़ॉन्ट `21 pt` (`14..40 pt`), Sans-Serif / Serif, बुकमार्क, कॉपी और शेयर, पढ़ने की सटीक स्थिति सहेजना, RTL समर्थन।
- तुरंत ऑफ़लाइन पूर्ण-पाठ खोज (SQLite FTS5 + BM25): पहले से निर्मित इंडेक्स (`0 ms`), सटीक वाक्यांश, उपसर्ग, पुस्तक या नियम के अनुसार फ़िल्टर।
- 100% ऑफ़लाइन और निजी: `AndroidManifest.xml` में **0 अनुमतियाँ**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB।

## पढ़ने के जेस्चर

| जेस्चर | क्रिया |
|---|---|
| 1 उंगली से बाईं ओर स्वाइप (`←`) | अगला अध्याय |
| 1 उंगली से दाईं ओर स्वाइप (`→`) | पिछला अध्याय |
| 2 उंगलियों से बाईं ओर स्वाइप (`←`) | अगली पुस्तक |
| 2 उंगलियों से दाईं ओर स्वाइप (`→`) | पिछली पुस्तक |
| 2 उंगलियाँ फैलाना / सिकोड़ना | फ़ॉन्ट आकार बढ़ाना / घटाना (`14..40 pt`) |

## त्वरित बिल्ड (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) और `pillow` के साथ Python 3 आवश्यक है।

```bash
git clone -b hin --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## विश्व कवरेज मानचित्र (110 भाषाएँ)

![विश्व कवरेज मानचित्र (110 भाषाएँ)](./world_coverage_110.svg)

## परियोजना की सभी 110 भाषाएँ (देश के अनुसार)

| # | देश | भाषा | भाषा कोड | बोलने वाले | अध्याय / पद | ब्रांच | अनुवाद |
|---:|---|---|---|---:|---:|---|---|
| 1 | अंतर्राष्ट्रीय | [एस्पेरेंतो (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 मिलियन | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 2 | अज़रबैजान | [अज़रबैजानी (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 मिलियन | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | अफ़गानिस्तान, पाकिस्तान | [पश्तो (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 मिलियन | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 4 | अल्बानिया, कोसोवो | [अल्बानियाई (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 मिलियन | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 5 | आइसलैंड | [आइसलैंडिक (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 मिलियन | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 6 | आयरलैंड | [आयरिश (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 मिलियन | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 7 | आर्मेनिया | [आर्मेनियाई (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 मिलियन | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 8 | इंडोनेशिया | [इंडोनेशियाई (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 मिलियन | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 9 | इंडोनेशिया | [जावानीज़ (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 मिलियन | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 10 | इंडोनेशिया | [सुंडानी (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 मिलियन | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 11 | इज़राइल | [हिब्रू (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 मिलियन | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 12 | इटली, स्विट्ज़रलैंड | [इतालवी (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 मिलियन | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 13 | इथियोपिया, केन्या | [ओरोमो (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 मिलियन | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 14 | इथियोपिया | [अम्हेरी (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 मिलियन | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 15 | इरिट्रिया, इथियोपिया | [तिग्रीन्या (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 मिलियन | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 16 | ईरान, अफ़गानिस्तान | [फ़ारसी (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 मिलियन | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 17 | उज़्बेकिस्तान, अफ़गानिस्तान | [उज़्बेक (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 मिलियन | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 18 | उत्तरी मकदूनिया | [मकदूनियाई (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 मिलियन | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 19 | एस्टोनिया | [एस्टोनियाई (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 मिलियन | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 20 | कंबोडिया | [खमेर (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 मिलियन | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 21 | कज़ाखस्तान | [कज़ाख़ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 मिलियन | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 22 | कांगो - किंशासा, कांगो – ब्राज़ाविल | [लिंगाला (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 मिलियन | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 23 | किर्गिज़स्तान | [किर्गीज़ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 मिलियन | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 24 | क्रोएशिया, बोस्निया और हर्ज़ेगोविना | [क्रोएशियाई (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 मिलियन | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 25 | चीन, कज़ाखस्तान | [उइगर (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 मिलियन | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 26 | चीन, ताइवान, सिंगापुर | [चीनी (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 मिलियन | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 27 | चेकिया | [चेक (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 मिलियन | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 28 | जर्मनी, ऑस्ट्रिया, स्विट्ज़रलैंड | [जर्मन (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 मिलियन | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 29 | ज़िम्बाब्वे, मोज़ांबिक | [शोणा (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 मिलियन | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 30 | जापान | [जापानी (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 मिलियन | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 31 | जॉर्जिया | [जॉर्जियाई (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 मिलियन | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 32 | डेनमार्क, ग्रीनलैंड | [डेनिश (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 मिलियन | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 33 | तंज़ानिया, केन्या, युगांडा, कांगो - किंशासा | [स्वाहिली (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 मिलियन | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 34 | ताज़िकिस्तान | [ताजिक (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 मिलियन | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 35 | तुर्कमेनिस्तान | [तुर्कमेन (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 मिलियन | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 36 | तुर्की, इराक, ईरान, सीरिया | [कुर्दिश (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 मिलियन | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 37 | तुर्की, साइप्रस | [तुर्की (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 मिलियन | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 38 | थाईलैंड | [थाई (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 मिलियन | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 39 | दक्षिण अफ़्रीका, नामीबिया | [अफ़्रीकी (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 मिलियन | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 40 | दक्षिण अफ़्रीका | [ख़ोसा (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 मिलियन | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 41 | दक्षिण अफ़्रीका | [ज़ुलू (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 मिलियन | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 42 | दक्षिण कोरिया, उत्तर कोरिया | [कोरियाई (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 मिलियन | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 43 | नाइजीरिया, नाइजर, घाना | [हौसा (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 मिलियन | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 44 | नाइजीरिया | [ईग्बो (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 मिलियन | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 45 | नाइजीरिया, बेनिन, टोगो | [योरूबा (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 मिलियन | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 46 | नीदरलैंड, बेल्जियम, सूरीनाम | [डच (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 मिलियन | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 47 | नेपाल, भारत, भूटान | [नेपाली](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 मिलियन | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 48 | नॉर्वे | [नॉर्वेजियाई (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 मिलियन | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 49 | न्यूज़ीलैंड | [माओरी (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 मिलियन | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 50 | पराग्वे, अर्जेंटीना | [गुआरानी (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 मिलियन | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 51 | पाकिस्तान, भारत | [उर्दू (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 मिलियन | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 52 | पाकिस्तान, भारत | [सिंधी (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 मिलियन | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 53 | पाकिस्तान, भारत | [पंजाबी (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 मिलियन | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 54 | पेरू, बोलीविया, इक्वाडोर | [क्वेचुआ (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 मिलियन | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 55 | पोलैंड | [पोलिश (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 मिलियन | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 56 | फ़िनलैंड | [फ़िनिश (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 मिलियन | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 57 | फ़िलिपींस | [सिबुआनो (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 मिलियन | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 58 | फ़िलिपींस | [फ़िलिपीनो (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 मिलियन | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 59 | फ़्रांस, बेल्जियम, स्विट्ज़रलैंड, कनाडा | [फ़्रेंच (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 मिलियन | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 60 | बांग्लादेश, भारत | [बंगाली (বাংলা)](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 मिलियन | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 61 | बुल्गारिया | [बुल्गारियाई (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 मिलियन | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 62 | बेलारूस | [बेलारूसी (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 मिलियन | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 63 | बोस्निया और हर्ज़ेगोविना | [बोस्नियाई (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 मिलियन | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 64 | ब्राज़ील, पुर्तगाल, अंगोला, मोज़ांबिक | [पुर्तगाली (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 मिलियन | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 65 | मंगोलिया, चीन | [मंगोलियाई (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 मिलियन | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 66 | मलेशिया, ब्रूनेई, सिंगापुर | [मलय (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 मिलियन | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 67 | माल्टा | [माल्टीज़ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 मिलियन | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 68 | मिस्र, सऊदी अरब, इराक, मोरक्को | [अरबी (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 मिलियन | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 69 | मेडागास्कर | [मालागासी (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 मिलियन | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 70 | म्यांमार (बर्मा) | [बर्मीज़ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 मिलियन | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 71 | यूक्रेन | [यूक्रेनियाई (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 मिलियन | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 72 | यूनाइटेड किंगडम | [वेल्श (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 मिलियन | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 73 | यूनाइटेड किंगडम | [स्कॉटिश गाएलिक (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 मिलियन | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 74 | यूनान, साइप्रस | [यूनानी (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 मिलियन | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 75 | रवांडा, युगांडा, कांगो - किंशासा | [किन्यारवांडा (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 मिलियन | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 76 | रूस | [बशख़िर (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 मिलियन | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 77 | रूस | [चेचन (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 मिलियन | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 78 | रूस, बेलारूस, कज़ाखस्तान | [रूसी (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 मिलियन | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 79 | रूस, बेलारूस, यूक्रेन, सर्बिया | [चर्च साल्विक (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | धार्मिक | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 80 | रूस | [तातार (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 मिलियन | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 81 | रूस | [चूवाश (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 मिलियन | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 82 | रोमानिया, मॉल्डोवा | [रोमानियाई (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 मिलियन | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 83 | लाओस | [लाओ (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 मिलियन | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 84 | लातविया | [लातवियाई (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 मिलियन | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 85 | लिथुआनिया | [लिथुआनियाई (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 मिलियन | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 86 | वियतनाम | [वियतनामी (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 मिलियन | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 87 | वेटिकन सिटी | [लैटिन (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | धार्मिक | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 88 | श्रीलंका | [सिंहली (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 मिलियन | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 89 | संयुक्त राज्य, यूनाइटेड किंगडम, कनाडा, ऑस्ट्रेलिया | [अंग्रेज़ी (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 मिलियन | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 90 | सर्बिया, मोंटेनेग्रो, बोस्निया और हर्ज़ेगोविना | [सर्बियाई (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 मिलियन | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 91 | सीरिया, इराक, लेबनान | [सिरिएक (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | धार्मिक | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 92 | सोमालिया, इथियोपिया, जिबूती | [सोमाली (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 मिलियन | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 93 | स्पेन, एंडोरा | [कातालान (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 मिलियन | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 94 | स्पेन, मैक्सिको, अर्जेंटीना, कोलंबिया | [स्पेनी (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 मिलियन | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 95 | स्पेन, फ़्रांस | [बास्क (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 मिलियन | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 96 | स्पेन | [गैलिशियन (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 मिलियन | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 97 | स्लोवाकिया | [स्लोवाक (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 मिलियन | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 98 | स्लोवेनिया | [स्लोवेनियाई (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 मिलियन | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 99 | स्वीडन, फ़िनलैंड | [स्वीडिश (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 मिलियन | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 100 | हंगरी | [हंगेरियाई (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 मिलियन | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 101 | हैती | [हैतियाई (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 मिलियन | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 102 | भारत | [मराठी](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 मिलियन | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | भारत | **▶ हिन्दी** | `hin` | ~610 मिलियन | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | भारत | [असमिया (অসমীয়া)](https://github.com/mkoldaev/BibleAndroid/tree/as) | `as` | ~15 मिलियन | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | भारत | [गुजराती (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 मिलियन | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | भारत | [उड़िया (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 मिलियन | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | भारत, श्रीलंका, सिंगापुर | [तमिल (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 मिलियन | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | भारत | [तेलुगू (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 मिलियन | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | भारत | [कन्नड़ (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 मिलियन | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | भारत | [मलयालम (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 मिलियन | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
