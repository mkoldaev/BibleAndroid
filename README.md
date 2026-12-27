# বাইবেল (Android) — অসমীয়া (`as`)

Android-ৰ বাবে অফলাইন বাইবেল এপ (Kotlin + Jetpack Compose + SQLite FTS5), BibleXML-ৰ পৰা নিৰ্মিত।

- **ভাষাৰ ক'ড**: `as`
- **Android পেকেজ**: `site.theholybible.asbible`
- **Git শাখা**: [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as)
- **দেশসমূহ**: ভাৰত
- **ভাষী লোক**: ~15 নিযুত
- **অনুবাদ**: Assamese OV (BSI)
- **বিষয়বস্তু**: **66 খন কিতাপ**, **1189 অধ্যায়**, **31 093 পদ**
- **ৱেবছাইট**: [theholybible.site](https://theholybible.site)
- **গোপনীয়তা নীতি**: [theholybible.site/privacy.html](https://theholybible.site/privacy.html)

## মুখ্য বৈশিষ্ট্যসমূহ

- পঢ়াৰ বাবে সৰল কিতাপ-সদৃশ UI: ৪টা থিম (অট', কাগজ `#FAF8F4`, উজ্জ্বল `#FFFFFF`, ডাৰ্ক `#141414`), ডিফল্ট ফণ্ট `21 pt` (`14..40 pt`), বুকমাৰ্ক, কপি আৰু শ্বেয়াৰ, শেষ পঢ়া স্থান সংৰক্ষণ, RTL সমৰ্থন।
- তাৎক্ষণিক অফলাইন পূৰ্ণ-পাঠ সন্ধান (SQLite FTS5 + BM25): পূৰ্ব-নিৰ্মিত সূচী (`0 ms`), সঠিক বাক্যাংশ, উপসৰ্গ, কিতাপ বা নিয়ম অনুসৰি ফিল্টাৰ।
- ১০০% অফলাইন আৰু গোপনীয়: `AndroidManifest.xml`-ত **0 অনুমতি**, Android 16 (`targetSdk = 36`, `minSdk = 24`), 16 KB page size, Edge-to-edge, AAB।

## পঢ়াৰ জেছচাৰ

| জেছচাৰ | কাম |
|---|---|
| ১ আঙুলি বাঁওফালে চুইপ (`←`) | পৰৱৰ্তী অধ্যায় |
| ১ আঙুলি সোঁফালে চুইপ (`→`) | পূৰ্বৱৰ্তী অধ্যায় |
| ২ আঙুলি বাঁওফালে চুইপ (`←`) | পৰৱৰ্তী কিতাপ |
| ২ আঙুলি সোঁফালে চুইপ (`→`) | পূৰ্বৱৰ্তী কিতাপ |
| ২ আঙুলি মেলি দিয়া / চপাই অনা | ফণ্টৰ আকাৰ ডাঙৰ / সৰু কৰা (`14..40 pt`) |

## দ্ৰুত নিৰ্মাণ (Android)

JDK 17, Android SDK (`platforms;android-36`, `build-tools;36.0.0`) আৰু `pillow`-সহ Python 3 প্ৰয়োজন।

```bash
git clone -b as --single-branch https://github.com/mkoldaev/BibleAndroid.git
cd BibleAndroid
./gradlew assembleRelease bundleRelease
```

## বিশ্বব্যাপী বিস্তৃতিৰ মানচিত্ৰ (১১০ টা ভাষা)

![বিশ্বব্যাপী বিস্তৃতিৰ মানচিত্ৰ (১১০ টা ভাষা)](./world_coverage_110.svg)

## প্ৰকল্পৰ সকলো ১১০ টা ভাষা (দেশ অনুসৰি)

| # | দেশ | ভাষা | ভাষাৰ ক'ড | ভাষী লোক | অধ্যায় / পদ | শাখা | অনুবাদ |
|---:|---|---|---|---:|---:|---|---|
| 1 | আইচলেণ্ড | [আইচলেণ্ডিক (Íslenska)](https://github.com/mkoldaev/BibleAndroid/tree/is) | `is` | ~0.38 নিযুত | 1189 / 31 383 | [`is`](https://github.com/mkoldaev/BibleAndroid/tree/is) | Íslenska Biblían (1981) |
| 2 | আজাৰবেইজান | [আজেৰবাইজানী (Azərbaycan)](https://github.com/mkoldaev/BibleAndroid/tree/az) | `az` | ~35 নিযুত | 1189 / 31 057 | [`az`](https://github.com/mkoldaev/BibleAndroid/tree/az) | Müqəddəs Kitab |
| 3 | আন্তৰ্জাতিক | [এস্পেৰান্তো (Esperanto)](https://github.com/mkoldaev/BibleAndroid/tree/eo) | `eo` | ~2 নিযুত | 1189 / 31 102 | [`eo`](https://github.com/mkoldaev/BibleAndroid/tree/eo) | Londona Biblio (1926) |
| 4 | আফগানিস্তান, পাকিস্তান | [পুস্ত (پښتو)](https://github.com/mkoldaev/BibleAndroid/tree/ps) | `ps` | ~55 নিযুত | 1189 / 30 280 | [`ps`](https://github.com/mkoldaev/BibleAndroid/tree/ps) | Pashto Bible (2019) |
| 5 | আয়াৰলেণ্ড | [আইৰিচ (Gaeilge)](https://github.com/mkoldaev/BibleAndroid/tree/ga) | `ga` | ~1.8 নিযুত | 1189 / 31 102 | [`ga`](https://github.com/mkoldaev/BibleAndroid/tree/ga) | An Bíobla Naofa (1817) |
| 6 | আলবেনিয়া, কচ’ভ’ | [আলবেনীয় (Shqip)](https://github.com/mkoldaev/BibleAndroid/tree/sq) | `sq` | ~7.5 নিযুত | 1189 / 31 375 | [`sq`](https://github.com/mkoldaev/BibleAndroid/tree/sq) | Bibla Shqip |
| 7 | আৰ্মেনিয়া | [আৰ্মেনীয় (Հայերեն)](https://github.com/mkoldaev/BibleAndroid/tree/hy) | `hy` | ~6 নিযুত | 1195 / 31 544 | [`hy`](https://github.com/mkoldaev/BibleAndroid/tree/hy) | Etchmiadzin (1994) |
| 8 | ইউক্ৰেইন | [ইউক্ৰেইনীয় (Українська)](https://github.com/mkoldaev/BibleAndroid/tree/uk) | `uk` | ~35 নিযুত | 1190 / 31 171 | [`uk`](https://github.com/mkoldaev/BibleAndroid/tree/uk) | Переклад Івана Огієнка |
| 9 | ইজিপ্ত, চৌডি আৰবিয়া, ইৰাক, মৰক্কো | [আৰবী (العربية)](https://github.com/mkoldaev/BibleAndroid/tree/ara) | `ara` | ~380 নিযুত | 1189 / 31 102 | [`ara`](https://github.com/mkoldaev/BibleAndroid/tree/ara) | Smith & Van Dyke |
| 10 | ইজৰাইল | [হিব্ৰু (עברית)](https://github.com/mkoldaev/BibleAndroid/tree/heb) | `heb` | ~9.5 নিযুত | 1189 / 31 102 | [`heb`](https://github.com/mkoldaev/BibleAndroid/tree/heb) | Masoretic OT + NT |
| 11 | ইটালি, চুইজাৰলেণ্ড | [ইটালিয়ান (Italiano)](https://github.com/mkoldaev/BibleAndroid/tree/it) | `it` | ~68 নিযুত | 1189 / 31 102 | [`it`](https://github.com/mkoldaev/BibleAndroid/tree/it) | Riveduta / Diodati |
| 12 | ইণ্ডোনেচিয়া | [ইণ্ডোনেচিয় (Bahasa Indonesia)](https://github.com/mkoldaev/BibleAndroid/tree/id) | `id` | ~200 নিযুত | 1189 / 31 172 | [`id`](https://github.com/mkoldaev/BibleAndroid/tree/id) | Alkitab Indonesia (TL) |
| 13 | ইণ্ডোনেচিয়া | [জাভানী (Basa Jawa)](https://github.com/mkoldaev/BibleAndroid/tree/jv) | `jv` | ~80 নিযুত | 1189 / 31 172 | [`jv`](https://github.com/mkoldaev/BibleAndroid/tree/jv) | Kitab Suci (LAI) |
| 14 | ইণ্ডোনেচিয়া | [ছুণ্ডানীজ (Basa Sunda)](https://github.com/mkoldaev/BibleAndroid/tree/su) | `su` | ~42 নিযুত | 1189 / 30 247 | [`su`](https://github.com/mkoldaev/BibleAndroid/tree/su) | Kitab Suci (LAI) |
| 15 | ইথিঅ’পিয়া, কেনিয়া | [ওৰোমো (Afaan Oromoo)](https://github.com/mkoldaev/BibleAndroid/tree/om) | `om` | ~40 নিযুত | 1189 / 31 068 | [`om`](https://github.com/mkoldaev/BibleAndroid/tree/om) | Macaafa Qulqulluu |
| 16 | ইথিঅ’পিয়া | [আমহাৰিক (አማርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/am) | `am` | ~57 নিযুত | 1189 / 30 356 | [`am`](https://github.com/mkoldaev/BibleAndroid/tree/am) | Haile Selassie 1962 |
| 17 | ইষ্টোনিয়া | [এষ্টোনিয় (Eesti)](https://github.com/mkoldaev/BibleAndroid/tree/et) | `et` | ~1.1 নিযুত | 1189 / 31 458 | [`et`](https://github.com/mkoldaev/BibleAndroid/tree/et) | Eesti Piibel (1997) |
| 18 | ইৰান, আফগানিস্তান | [ফাৰ্ছী (فارسی)](https://github.com/mkoldaev/BibleAndroid/tree/fa) | `fa` | ~110 নিযুত | 1189 / 31 052 | [`fa`](https://github.com/mkoldaev/BibleAndroid/tree/fa) | Tarjumeh-ye Qadim |
| 19 | উজবেকিস্তান, আফগানিস্তান | [উজবেক (Oʻzbekcha)](https://github.com/mkoldaev/BibleAndroid/tree/uz) | `uz` | ~45 নিযুত | 1189 / 31 161 | [`uz`](https://github.com/mkoldaev/BibleAndroid/tree/uz) | Muqaddas Kitob (UZB) |
| 20 | উত্তৰ মেচিডোনীয়া | [মেচিডোনীয় (Македонски)](https://github.com/mkoldaev/BibleAndroid/tree/mk) | `mk` | ~2 নিযুত | 1189 / 31 373 | [`mk`](https://github.com/mkoldaev/BibleAndroid/tree/mk) | Македонска Библија |
| 21 | এৰিত্ৰিয়া, ইথিঅ’পিয়া | [টিগৰিনিয়া (ትግርኛ)](https://github.com/mkoldaev/BibleAndroid/tree/ti) | `ti` | ~9 নিযুত | 1189 / 30 740 | [`ti`](https://github.com/mkoldaev/BibleAndroid/tree/ti) | መጽሓፍ ቅዱስ (Tigrinya) |
| 22 | কঙ্গো - কিনচাছা, কঙ্গো - ব্রাজাভিল | [লিংগালা (Lingála)](https://github.com/mkoldaev/BibleAndroid/tree/ln) | `ln` | ~40 নিযুত | 1188 / 31 148 | [`ln`](https://github.com/mkoldaev/BibleAndroid/tree/ln) | Biblia Lingala (2020) |
| 23 | কম্বোডিয়া | [খমেৰ (ភាសាខ្មែរ)](https://github.com/mkoldaev/BibleAndroid/tree/km) | `km` | ~18 নিযুত | 1189 / 31 102 | [`km`](https://github.com/mkoldaev/BibleAndroid/tree/km) | Khmer Standard Version (2005) |
| 24 | কাজাখাস্তান | [কাজাখ (Қазақша)](https://github.com/mkoldaev/BibleAndroid/tree/kk) | `kk` | ~16 নিযুত | 1189 / 31 062 | [`kk`](https://github.com/mkoldaev/BibleAndroid/tree/kk) | Киелі Кітап |
| 25 | কিৰ্গিজস্তান | [কিৰ্গিজ (Кыргызча)](https://github.com/mkoldaev/BibleAndroid/tree/ky) | `ky` | ~5 নিযুত | 1189 / 31 129 | [`ky`](https://github.com/mkoldaev/BibleAndroid/tree/ky) | Ыйык Китеп (2004) |
| 26 | ক্ৰোৱেছিয়া, ব’ছনিয়া আৰু হাৰ্জেগ’ভিনা | [ক্ৰোৱেচিয়ান (Hrvatski)](https://github.com/mkoldaev/BibleAndroid/tree/hr) | `hr` | ~5.5 নিযুত | 1191 / 31 607 | [`hr`](https://github.com/mkoldaev/BibleAndroid/tree/hr) | Biblija (Hrvatski) |
| 27 | গ্ৰীচ, চাইপ্ৰাছ | [গ্ৰীক (Ελληνικά)](https://github.com/mkoldaev/BibleAndroid/tree/gr) | `gr` | ~13.5 নিযুত | 1189 / 31 102 | [`gr`](https://github.com/mkoldaev/BibleAndroid/tree/gr) | Vamvas |
| 28 | চিজেচিয়া | [চেক (Čeština)](https://github.com/mkoldaev/BibleAndroid/tree/cs) | `cs` | ~10.7 নিযুত | 1189 / 31 353 | [`cs`](https://github.com/mkoldaev/BibleAndroid/tree/cs) | Bible kralická (BKR) |
| 29 | চিৰিয়া, ইৰাক, লেবানন | [চিৰিয়াক (ܣܘܪܝܝܐ)](https://github.com/mkoldaev/BibleAndroid/tree/syr) | `syr` | ধৰ্মীয় | 1199 / 33 546 | [`syr`](https://github.com/mkoldaev/BibleAndroid/tree/syr) | Peshitta |
| 30 | চীন, কাজাখাস্তান | [উইঘুৰ (ئۇيغۇرچە)](https://github.com/mkoldaev/BibleAndroid/tree/ug) | `ug` | ~13 নিযুত | 1189 / 30 779 | [`ug`](https://github.com/mkoldaev/BibleAndroid/tree/ug) | Муқәддәс Китап |
| 31 | চীন, টাইৱান, ছিংগাপুৰ | [চীনা (中文)](https://github.com/mkoldaev/BibleAndroid/tree/zh) | `zh` | ~1 140 নিযুত | 1189 / 31 032 | [`zh`](https://github.com/mkoldaev/BibleAndroid/tree/zh) | 和合本 (CUV) |
| 32 | চুইডেন, ফিনলেণ্ড | [ছুইডিচ (Svenska)](https://github.com/mkoldaev/BibleAndroid/tree/sv) | `sv` | ~10.5 নিযুত | 1189 / 31 424 | [`sv`](https://github.com/mkoldaev/BibleAndroid/tree/sv) | Svenska 1917 |
| 33 | চোমালিয়া, ইথিঅ’পিয়া, জিবুটি | [ছোমালি (Soomaali)](https://github.com/mkoldaev/BibleAndroid/tree/so) | `so` | ~22 নিযুত | 1189 / 31 103 | [`so`](https://github.com/mkoldaev/BibleAndroid/tree/so) | Kitaabka Quduuska ah (2018) |
| 34 | ছাৰ্বিয়া, মণ্টেনেগ্ৰু, ব’ছনিয়া আৰু হাৰ্জেগ’ভিনা | [ছাৰ্বিয়ান (Српски)](https://github.com/mkoldaev/BibleAndroid/tree/sr) | `sr` | ~9 নিযুত | 1189 / 31 375 | [`sr`](https://github.com/mkoldaev/BibleAndroid/tree/sr) | Даничић–Караџић |
| 35 | জাপান | [জাপানী (日本語)](https://github.com/mkoldaev/BibleAndroid/tree/jap) | `jap` | ~125 নিযুত | 1189 / 31 387 | [`jap`](https://github.com/mkoldaev/BibleAndroid/tree/jap) | 口語訳聖書 (Kougo-yaku) |
| 36 | জাৰ্মানী, অষ্ট্ৰিয়া, চুইজাৰলেণ্ড | [জাৰ্মান (Deutsch)](https://github.com/mkoldaev/BibleAndroid/tree/de) | `de` | ~130 নিযুত | 1189 / 31 077 | [`de`](https://github.com/mkoldaev/BibleAndroid/tree/de) | Lutherbibel |
| 37 | জিম্বাবৱে, ম’জামবিক | [চোনা (chiShona)](https://github.com/mkoldaev/BibleAndroid/tree/sn) | `sn` | ~14 নিযুত | 1189 / 31 104 | [`sn`](https://github.com/mkoldaev/BibleAndroid/tree/sn) | Bhaibheri Dzvene (1949) |
| 38 | জৰ্জিয়া | [জৰ্জিয়ান (ქართული)](https://github.com/mkoldaev/BibleAndroid/tree/ka) | `ka` | ~4 নিযুত | 1191 / 31 319 | [`ka`](https://github.com/mkoldaev/BibleAndroid/tree/ka) | Georgian Patriarchate |
| 39 | ডেনমাৰ্ক, গ্ৰীণলেণ্ড | [ডেনিচ (Dansk)](https://github.com/mkoldaev/BibleAndroid/tree/da) | `da` | ~6 নিযুত | 1189 / 31 375 | [`da`](https://github.com/mkoldaev/BibleAndroid/tree/da) | Dansk Bibel (1931/1933) |
| 40 | তাজিকিস্তান | [তাজিক (Тоҷикӣ)](https://github.com/mkoldaev/BibleAndroid/tree/tg) | `tg` | ~10 নিযুত | 1189 / 31 164 | [`tg`](https://github.com/mkoldaev/BibleAndroid/tree/tg) | Китоби Муқаддас (1992) |
| 41 | তাঞ্জানিয়া, কেনিয়া, উগাণ্ডা, কঙ্গো - কিনচাছা | [স্বাহিলি (Kiswahili)](https://github.com/mkoldaev/BibleAndroid/tree/sw) | `sw` | ~100 নিযুত | 1189 / 31 052 | [`sw`](https://github.com/mkoldaev/BibleAndroid/tree/sw) | Swahili Union Version (SUV) |
| 42 | তুৰ্কমেনিস্তান | [তুৰ্কমেন (Türkmençe)](https://github.com/mkoldaev/BibleAndroid/tree/tk) | `tk` | ~7 নিযুত | 1189 / 30 540 | [`tk`](https://github.com/mkoldaev/BibleAndroid/tree/tk) | Mukaddes Kitap (2016) |
| 43 | তুৰ্কি, ইৰাক, ইৰান, চিৰিয়া | [কুৰ্ডিচ (Kurdî)](https://github.com/mkoldaev/BibleAndroid/tree/ku) | `ku` | ~30 নিযুত | 1189 / 31 103 | [`ku`](https://github.com/mkoldaev/BibleAndroid/tree/ku) | Kitêba Pîroz |
| 44 | তুৰ্কি, চাইপ্ৰাছ | [তুৰ্কী (Türkçe)](https://github.com/mkoldaev/BibleAndroid/tree/tr) | `tr` | ~88 নিযুত | 1189 / 29 688 | [`tr`](https://github.com/mkoldaev/BibleAndroid/tree/tr) | Kutsal Kitap (Yeni Çeviri) |
| 45 | থাইলেণ্ড | [থাই (ไทย)](https://github.com/mkoldaev/BibleAndroid/tree/th) | `th` | ~61 নিযুত | 1189 / 31 375 | [`th`](https://github.com/mkoldaev/BibleAndroid/tree/th) | Thai KJV |
| 46 | দক্ষিণ আফ্রিকা, নামিবিয়া | [আফ্ৰিকানছ্ (Afrikaans)](https://github.com/mkoldaev/BibleAndroid/tree/af) | `af` | ~17 নিযুত | 1189 / 31 203 | [`af`](https://github.com/mkoldaev/BibleAndroid/tree/af) | Afrikaans 1933/1953 |
| 47 | দক্ষিণ আফ্রিকা | [হোছা (isiXhosa)](https://github.com/mkoldaev/BibleAndroid/tree/xh) | `xh` | ~20 নিযুত | 1189 / 30 698 | [`xh`](https://github.com/mkoldaev/BibleAndroid/tree/xh) | IBhayibhile (1996) |
| 48 | দক্ষিণ আফ্রিকা | [ঝুলু (isiZulu)](https://github.com/mkoldaev/BibleAndroid/tree/zu) | `zu` | ~28 নিযুত | 1189 / 31 103 | [`zu`](https://github.com/mkoldaev/BibleAndroid/tree/zu) | IBhayibheli Elingcwele (2020) |
| 49 | দক্ষিণ কোৰিয়া, উত্তৰ কোৰিয়া | [কোৰিয়ান (한국어)](https://github.com/mkoldaev/BibleAndroid/tree/ko) | `ko` | ~82 নিযুত | 1189 / 31 287 | [`ko`](https://github.com/mkoldaev/BibleAndroid/tree/ko) | 개역한글판 (KRV 1961) |
| 50 | নাইজেৰিয়া, নাইজাৰ, ঘানা | [হাউছা (Hausa)](https://github.com/mkoldaev/BibleAndroid/tree/ha) | `ha` | ~75 নিযুত | 1189 / 31 087 | [`ha`](https://github.com/mkoldaev/BibleAndroid/tree/ha) | Littafi Mai-tsarki (2013) |
| 51 | নাইজেৰিয়া | [ইগ্বো (Igbo)](https://github.com/mkoldaev/BibleAndroid/tree/ig) | `ig` | ~30 নিযুত | 1189 / 31 103 | [`ig`](https://github.com/mkoldaev/BibleAndroid/tree/ig) | Baịbụl Nsọ (2006) |
| 52 | নাইজেৰিয়া, বেনিন, টোগো | [ইউৰুবা (Yorùbá)](https://github.com/mkoldaev/BibleAndroid/tree/yo) | `yo` | ~45 নিযুত | 1189 / 31 101 | [`yo`](https://github.com/mkoldaev/BibleAndroid/tree/yo) | Bíbélì Mímọ́ (2010) |
| 53 | নিউজিলেণ্ড | [মাওৰি (Te Reo Māori)](https://github.com/mkoldaev/BibleAndroid/tree/mi) | `mi` | ~0.2 নিযুত | 1189 / 31 102 | [`mi`](https://github.com/mkoldaev/BibleAndroid/tree/mi) | Te Paipera Tapu |
| 54 | নেডাৰলেণ্ড, বেলজিয়াম, ছুৰিনাম | [ডাচ (Nederlands)](https://github.com/mkoldaev/BibleAndroid/tree/du) | `du` | ~25 নিযুত | 1189 / 31 352 | [`du`](https://github.com/mkoldaev/BibleAndroid/tree/du) | Statenvertaling |
| 55 | নেপাল, ভাৰত, ভুটান | [নেপালী (नेपाली)](https://github.com/mkoldaev/BibleAndroid/tree/ne) | `ne` | ~25 নিযুত | 1189 / 30 548 | [`ne`](https://github.com/mkoldaev/BibleAndroid/tree/ne) | Nepali Bible (NBS) |
| 56 | নৰৱে | [নৰৱেজিয়ান (Norsk)](https://github.com/mkoldaev/BibleAndroid/tree/no) | `no` | ~5.5 নিযুত | 1189 / 31 836 | [`no`](https://github.com/mkoldaev/BibleAndroid/tree/no) | Det Norsk Bibelselskap (1930) |
| 57 | পাকিস্তান, ভাৰত | [উৰ্দু (اردو)](https://github.com/mkoldaev/BibleAndroid/tree/ur) | `ur` | ~230 নিযুত | 1189 / 30 679 | [`ur`](https://github.com/mkoldaev/BibleAndroid/tree/ur) | Urdu Revised Version (OV) |
| 58 | পাকিস্তান, ভাৰত | [সিন্ধী (سنڌي)](https://github.com/mkoldaev/BibleAndroid/tree/sd) | `sd` | ~35 নিযুত | 1189 / 31 103 | [`sd`](https://github.com/mkoldaev/BibleAndroid/tree/sd) | Sindhi Bible |
| 59 | পাকিস্তান, ভাৰত | [পাঞ্জাবী (ਪੰਜਾਬੀ)](https://github.com/mkoldaev/BibleAndroid/tree/pa) | `pa` | ~120 নিযুত | 1189 / 31 104 | [`pa`](https://github.com/mkoldaev/BibleAndroid/tree/pa) | Punjabi IRV |
| 60 | পাৰাগুৱে, আৰ্জেণ্টিনা | [গুৱাৰাণী (Avañe'ẽ)](https://github.com/mkoldaev/BibleAndroid/tree/gn) | `gn` | ~6.5 নিযুত | 1189 / 31 101 | [`gn`](https://github.com/mkoldaev/BibleAndroid/tree/gn) | Ñandejára Ñe'ẽ |
| 61 | পেৰু, বলিভিয়া, ইকুৱেডৰ | [কুৱেচুৱা (Runasimi)](https://github.com/mkoldaev/BibleAndroid/tree/qu) | `qu` | ~8 নিযুত | 1189 / 30 871 | [`qu`](https://github.com/mkoldaev/BibleAndroid/tree/qu) | Diospa Simin Qellqa (2010) |
| 62 | পোলেণ্ড | [প’লিচ (Polski)](https://github.com/mkoldaev/BibleAndroid/tree/pl) | `pl` | ~40 নিযুত | 1189 / 62 419 | [`pl`](https://github.com/mkoldaev/BibleAndroid/tree/pl) | Biblia Gdańska (1881) |
| 63 | ফিনলেণ্ড | [ফিনিচ (Suomi)](https://github.com/mkoldaev/BibleAndroid/tree/fi) | `fi` | ~5.5 নিযুত | 1189 / 31 360 | [`fi`](https://github.com/mkoldaev/BibleAndroid/tree/fi) | Pyhä Raamattu (1933/1938) |
| 64 | ফিলিপাইনছ | [চিবুৱানো (Cebuano)](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | `ceb` | ~25 নিযুত | 1189 / 31 102 | [`ceb`](https://github.com/mkoldaev/BibleAndroid/tree/ceb) | Ang Biblia (PBS) |
| 65 | ফিলিপাইনছ | [ফিলিপিনো (Tagalog)](https://github.com/mkoldaev/BibleAndroid/tree/tl) | `tl` | ~83 নিযুত | 1189 / 31 102 | [`tl`](https://github.com/mkoldaev/BibleAndroid/tree/tl) | Ang Dating Biblia (1905) |
| 66 | ফ্ৰান্স, বেলজিয়াম, চুইজাৰলেণ্ড, কানাডা | [ফ্ৰেন্স (Français)](https://github.com/mkoldaev/BibleAndroid/tree/fr) | `fr` | ~310 নিযুত | 1189 / 31 102 | [`fr`](https://github.com/mkoldaev/BibleAndroid/tree/fr) | Louis Segond (1910) |
| 67 | বাংলাদেশ, ভাৰত | [বাংলা](https://github.com/mkoldaev/BibleAndroid/tree/bn) | `bn` | ~270 নিযুত | 1189 / 30 491 | [`bn`](https://github.com/mkoldaev/BibleAndroid/tree/bn) | Bengali ERV |
| 68 | বুলগেৰিয়া | [বুলগেৰীয় (Български)](https://github.com/mkoldaev/BibleAndroid/tree/bg) | `bg` | ~8 নিযুত | 1189 / 31 101 | [`bg`](https://github.com/mkoldaev/BibleAndroid/tree/bg) | Българска Библия (1940) |
| 69 | বেলাৰুছ | [বেলাৰুছীয় (Беларуская)](https://github.com/mkoldaev/BibleAndroid/tree/be) | `be` | ~6 নিযুত | 1190 / 31 151 | [`be`](https://github.com/mkoldaev/BibleAndroid/tree/be) | Пераклад Васіля Сёмухі |
| 70 | ব্ৰাজিল, পৰ্তুগাল, এংগোলা, ম’জামবিক | [পৰ্তুগীজ (Português)](https://github.com/mkoldaev/BibleAndroid/tree/pt) | `pt` | ~265 নিযুত | 1189 / 31 100 | [`pt`](https://github.com/mkoldaev/BibleAndroid/tree/pt) | João Ferreira de Almeida |
| 71 | ব’ছনিয়া আৰু হাৰ্জেগ’ভিনা | [বছনীয় (Bosanski)](https://github.com/mkoldaev/BibleAndroid/tree/bs) | `bs` | ~2.5 নিযুত | 1189 / 31 103 | [`bs`](https://github.com/mkoldaev/BibleAndroid/tree/bs) | Biblija (Bosanski) |
| 72 | ভিয়েটনাম | [ভিয়েটনামী (Tiếng Việt)](https://github.com/mkoldaev/BibleAndroid/tree/vi) | `vi` | ~86 নিযুত | 1189 / 31 375 | [`vi`](https://github.com/mkoldaev/BibleAndroid/tree/vi) | Bản Truyền Thống (1934) |
| 73 | ভেটিকান চিটি | [লেটিন (Latina)](https://github.com/mkoldaev/BibleAndroid/tree/la) | `la` | ধৰ্মীয় | 1191 / 31 320 | [`la`](https://github.com/mkoldaev/BibleAndroid/tree/la) | Vulgata |
| 74 | মঙ্গোলিয়া, চীন | [মংগোলীয় (Монгол)](https://github.com/mkoldaev/BibleAndroid/tree/mn) | `mn` | ~6 নিযুত | 1189 / 31 104 | [`mn`](https://github.com/mkoldaev/BibleAndroid/tree/mn) | Ариун Библи (2013) |
| 75 | মাদাগাস্কাৰ | [মালাগাছী (Malagasy)](https://github.com/mkoldaev/BibleAndroid/tree/mg) | `mg` | ~25 নিযুত | 1188 / 30 951 | [`mg`](https://github.com/mkoldaev/BibleAndroid/tree/mg) | Ny Baiboly (1865) |
| 76 | মালয়েচিয়া, ব্ৰুনেই, ছিংগাপুৰ | [মালয় (Bahasa Melayu)](https://github.com/mkoldaev/BibleAndroid/tree/ms) | `ms` | ~30 নিযুত | 1189 / 31 074 | [`ms`](https://github.com/mkoldaev/BibleAndroid/tree/ms) | Alkitab Berita Baik (1996) |
| 77 | মাল্টা | [মাল্টিজ (Malti)](https://github.com/mkoldaev/BibleAndroid/tree/mt) | `mt` | ~0.5 নিযুত | 1191 / 31 416 | [`mt`](https://github.com/mkoldaev/BibleAndroid/tree/mt) | Il-Bibbja (GBM) |
| 78 | মাৰ্কিন যুক্তৰাষ্ট্ৰ, সংযুক্ত ৰাজ্য, কানাডা, অষ্ট্ৰেলিয়া | [ইংৰাজী (English)](https://github.com/mkoldaev/BibleAndroid/tree/en) | `en` | ~1 500 নিযুত | 1189 / 31 094 | [`en`](https://github.com/mkoldaev/BibleAndroid/tree/en) | King James Version (KJV) |
| 79 | ম্যানমাৰ (বাৰ্মা) | [বাৰ্মীজ (မြန်မာဘာသာ)](https://github.com/mkoldaev/BibleAndroid/tree/my) | `my` | ~43 নিযুত | 1189 / 29 046 | [`my`](https://github.com/mkoldaev/BibleAndroid/tree/my) | Judson Bible (1928) |
| 80 | লাওচ | [লাও (ພາສາລາວ)](https://github.com/mkoldaev/BibleAndroid/tree/lo) | `lo` | ~7 নিযুত | 1189 / 30 468 | [`lo`](https://github.com/mkoldaev/BibleAndroid/tree/lo) | Lao Revised Version (2012) |
| 81 | লাটভিয়া | [লাটভিয়ান (Latviešu)](https://github.com/mkoldaev/BibleAndroid/tree/lv) | `lv` | ~1.8 নিযুত | 1188 / 31 146 | [`lv`](https://github.com/mkoldaev/BibleAndroid/tree/lv) | Latviešu Bībele (1965) |
| 82 | লিথুৱানিয়া | [লিথুৱানিয়ান (Lietuvių)](https://github.com/mkoldaev/BibleAndroid/tree/lt) | `lt` | ~3 নিযুত | 1189 / 31 374 | [`lt`](https://github.com/mkoldaev/BibleAndroid/tree/lt) | Lietuviška Biblija |
| 83 | শ্রীলংকা | [সিংহলা (සිංහල)](https://github.com/mkoldaev/BibleAndroid/tree/si) | `si` | ~17 নিযুত | 1189 / 31 102 | [`si`](https://github.com/mkoldaev/BibleAndroid/tree/si) | Sinhala NRSV |
| 84 | শ্লোভাকিয়া | [শ্লোভাক (Slovenčina)](https://github.com/mkoldaev/BibleAndroid/tree/sk) | `sk` | ~5.4 নিযুত | 1197 / 31 711 | [`sk`](https://github.com/mkoldaev/BibleAndroid/tree/sk) | Katolícky preklad SSV |
| 85 | শ্লোভেনিয়া | [শ্লোভেনিয়ান (Slovenščina)](https://github.com/mkoldaev/BibleAndroid/tree/sl) | `sl` | ~2.5 নিযুত | 1189 / 31 102 | [`sl`](https://github.com/mkoldaev/BibleAndroid/tree/sl) | Slovenski standardni prevod |
| 86 | সংযুক্ত ৰাজ্য | [ৱেলচ (Cymraeg)](https://github.com/mkoldaev/BibleAndroid/tree/cy) | `cy` | ~0.9 নিযুত | 1189 / 30 764 | [`cy`](https://github.com/mkoldaev/BibleAndroid/tree/cy) | Beibl Cymraeg (2015) |
| 87 | সংযুক্ত ৰাজ্য | [স্কটিচ গেইলিক (Gàidhlig)](https://github.com/mkoldaev/BibleAndroid/tree/gd) | `gd` | ~0.1 নিযুত | 1189 / 31 104 | [`gd`](https://github.com/mkoldaev/BibleAndroid/tree/gd) | Am Bìoball Gàidhlig |
| 88 | স্পেইন, আন্দোৰা | [কাতালান (Català)](https://github.com/mkoldaev/BibleAndroid/tree/ca) | `ca` | ~10 নিযুত | 1189 / 31 012 | [`ca`](https://github.com/mkoldaev/BibleAndroid/tree/ca) | Bíblia Catalana Interconfessional |
| 89 | স্পেইন, মেক্সিকো, আৰ্জেণ্টিনা, কলম্বিয়া | [স্পেনিচ (Español)](https://github.com/mkoldaev/BibleAndroid/tree/es) | `es` | ~560 নিযুত | 1189 / 31 056 | [`es`](https://github.com/mkoldaev/BibleAndroid/tree/es) | Reina-Valera |
| 90 | স্পেইন, ফ্ৰান্স | [বাস্ক (Euskara)](https://github.com/mkoldaev/BibleAndroid/tree/eu) | `eu` | ~0.8 নিযুত | 1189 / 30 846 | [`eu`](https://github.com/mkoldaev/BibleAndroid/tree/eu) | Elizen Arteko Biblia (2008) |
| 91 | স্পেইন | [গেলিচিয়ান (Galego)](https://github.com/mkoldaev/BibleAndroid/tree/gl) | `gl` | ~2.4 নিযুত | 1188 / 31 280 | [`gl`](https://github.com/mkoldaev/BibleAndroid/tree/gl) | A Biblia Galega (SEPT) |
| 92 | হাংগেৰী | [হাঙ্গেৰিয়ান (Magyar)](https://github.com/mkoldaev/BibleAndroid/tree/hu) | `hu` | ~13 নিযুত | 1189 / 31 340 | [`hu`](https://github.com/mkoldaev/BibleAndroid/tree/hu) | Károli Gáspár |
| 93 | হাইটি | [হেইটিয়ান ক্ৰিয়ল (Kreyòl)](https://github.com/mkoldaev/BibleAndroid/tree/ht) | `ht` | ~12 নিযুত | 1189 / 31 103 | [`ht`](https://github.com/mkoldaev/BibleAndroid/tree/ht) | Bib La (BSA) |
| 94 | ৰাছিয়া | [বাছখিৰ (Башҡортса)](https://github.com/mkoldaev/BibleAndroid/tree/ba) | `ba` | ~1.2 নিযুত | 1189 / 30 909 | [`ba`](https://github.com/mkoldaev/BibleAndroid/tree/ba) | Изге Яҙма (2023) |
| 95 | ৰাছিয়া | [চেচেন (Нохчийн)](https://github.com/mkoldaev/BibleAndroid/tree/ce) | `ce` | ~1.5 নিযুত | 1189 / 31 160 | [`ce`](https://github.com/mkoldaev/BibleAndroid/tree/ce) | Делан Йозанаш |
| 96 | ৰাছিয়া, বেলাৰুছ, কাজাখাস্তান | [ৰাছিয়ান (Русский)](https://github.com/mkoldaev/BibleAndroid/tree/ru) | `ru` | ~255 নিযুত | 1191 / 31 274 | [`ru`](https://github.com/mkoldaev/BibleAndroid/tree/ru) | Синодальный перевод |
| 97 | ৰাছিয়া, বেলাৰুছ, ইউক্ৰেইন, ছাৰ্বিয়া | [চাৰ্চ শ্লেভিক (Словѣ́ньскъ)](https://github.com/mkoldaev/BibleAndroid/tree/cu) | `cu` | ধৰ্মীয় | 1192 / 31 307 | [`cu`](https://github.com/mkoldaev/BibleAndroid/tree/cu) | Елизаветинская Библия (1757) |
| 98 | ৰাছিয়া | [তাতাৰ (Татарча)](https://github.com/mkoldaev/BibleAndroid/tree/tt) | `tt` | ~5 নিযুত | 1189 / 31 078 | [`tt`](https://github.com/mkoldaev/BibleAndroid/tree/tt) | Изге Язма (2015) |
| 99 | ৰাছিয়া | [চুভাচ (Чӑвашла)](https://github.com/mkoldaev/BibleAndroid/tree/cv) | `cv` | ~1 নিযুত | 1189 / 31 054 | [`cv`](https://github.com/mkoldaev/BibleAndroid/tree/cv) | Сӑваплӑ Ҫыру |
| 100 | ৰোমানিয়া, মোলডোভা | [ৰোমানীয় (Română)](https://github.com/mkoldaev/BibleAndroid/tree/ro) | `ro` | ~24 নিযুত | 1189 / 31 375 | [`ro`](https://github.com/mkoldaev/BibleAndroid/tree/ro) | Dumitru Cornilescu |
| 101 | ৰোৱাণ্ডা, উগাণ্ডা, কঙ্গো - কিনচাছা | [কিনয়াৰোৱাণ্ডা (Ikinyarwanda)](https://github.com/mkoldaev/BibleAndroid/tree/rw) | `rw` | ~15 নিযুত | 1189 / 31 145 | [`rw`](https://github.com/mkoldaev/BibleAndroid/tree/rw) | Bibiliya Yera (2001) |
| 102 | ভাৰত | [মাৰাঠী (मराठी)](https://github.com/mkoldaev/BibleAndroid/tree/mr) | `mr` | ~95 নিযুত | 1189 / 30 441 | [`mr`](https://github.com/mkoldaev/BibleAndroid/tree/mr) | Marathi OV (BSI) |
| 103 | ভাৰত | [হিন্দী (हिन्दी)](https://github.com/mkoldaev/BibleAndroid/tree/hin) | `hin` | ~610 নিযুত | 1189 / 31 066 | [`hin`](https://github.com/mkoldaev/BibleAndroid/tree/hin) | Hindi OV (BSI) |
| 104 | ভাৰত | **▶ অসমীয়া** | `as` | ~15 নিযুত | 1189 / 31 093 | [`as`](https://github.com/mkoldaev/BibleAndroid/tree/as) | Assamese OV (BSI) |
| 105 | ভাৰত | [গুজৰাটী (ગુજરાતી)](https://github.com/mkoldaev/BibleAndroid/tree/gu) | `gu` | ~60 নিযুত | 1189 / 30 928 | [`gu`](https://github.com/mkoldaev/BibleAndroid/tree/gu) | Gujarati OV (BSI) |
| 106 | ভাৰত | [ওড়িয়া (ଓଡ଼ିଆ)](https://github.com/mkoldaev/BibleAndroid/tree/or) | `or` | ~35 নিযুত | 1189 / 31 102 | [`or`](https://github.com/mkoldaev/BibleAndroid/tree/or) | Odia OV (BSI) |
| 107 | ভাৰত, শ্রীলংকা, ছিংগাপুৰ | [তামিল (தமிழ்)](https://github.com/mkoldaev/BibleAndroid/tree/tam) | `tam` | ~85 নিযুত | 1189 / 31 303 | [`tam`](https://github.com/mkoldaev/BibleAndroid/tree/tam) | Tamil OV (BSI) |
| 108 | ভাৰত | [তেলুগু (తెలుగు)](https://github.com/mkoldaev/BibleAndroid/tree/te) | `te` | ~95 নিযুত | 1189 / 31 100 | [`te`](https://github.com/mkoldaev/BibleAndroid/tree/te) | Telugu OV (BSI) |
| 109 | ভাৰত | [কানাড়া (ಕನ್ನಡ)](https://github.com/mkoldaev/BibleAndroid/tree/kn) | `kn` | ~55 নিযুত | 1189 / 31 103 | [`kn`](https://github.com/mkoldaev/BibleAndroid/tree/kn) | Kannada BSI |
| 110 | ভাৰত | [মালায়ালম (മലയാളം)](https://github.com/mkoldaev/BibleAndroid/tree/ml) | `ml` | ~38 নিযুত | 1189 / 31 098 | [`ml`](https://github.com/mkoldaev/BibleAndroid/tree/ml) | Satyavedapustakam (1910) |
